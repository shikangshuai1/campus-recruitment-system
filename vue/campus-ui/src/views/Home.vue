<template>
  <el-container class="home-container">
    <el-header class="header">
      <div class="logo">
        <i class="el-icon-ship"></i> 如梦之舟就业引航平台
      </div>
      
      <div class="user-info">
        <span class="welcome-text">
          欢迎您，<b style="color: #409EFF;">{{ currentUser.username }}</b> 
          <el-tag size="small" type="success" style="margin-left: 10px;">
            {{ currentUser.roleType === 1 ? '求职者' : (currentUser.roleType === 2 ? '企业HR' : '管理员') }}
          </el-tag>
        </span>
        <el-button type="warning" size="small" icon="el-icon-key" @click="pwdDialogVisible = true" style="margin-left: 20px;">修改密码</el-button>
        <el-button type="danger" size="small" icon="el-icon-switch-button" @click="handleLogout" style="margin-left: 20px;">退出登录</el-button>
      </div>
      
    </el-header>

    <el-container>
      <el-aside width="200px" style="background-color: #545c64;">
        <el-menu
          default-active="/home/jobs"
          class="el-menu-vertical"
          background-color="#545c64"
          text-color="#fff"
          active-text-color="#ffd04b"
          router>
          <el-menu-item index="/home/jobs">
            <i class="el-icon-s-home"></i>
            <span slot="title">职位大厅</span>
          </el-menu-item>
          <el-menu-item index="/home/profile" v-if="currentUser.roleType === 1">
            <i class="el-icon-user-solid"></i>
            <span slot="title">个人信息</span>
          </el-menu-item>
          <el-menu-item index="/home/my-apps" v-if="currentUser.roleType === 1">
            <i class="el-icon-s-promotion"></i>
            <span slot="title">投递记录</span>
          </el-menu-item>
            <el-menu-item index="/home/job-add" v-if="currentUser.roleType === 2">
                <i class="el-icon-document-add"></i>
                <span slot="title">发布职位</span>
            </el-menu-item>
          
          <el-menu-item index="/home/resume" v-if="currentUser.roleType === 2">
            <i class="el-icon-message"></i>
            <span slot="title">简历收件箱</span>
          </el-menu-item>
          <el-menu-item index="/home/admin-user" v-if="currentUser.roleType === 0">
            <i class="el-icon-s-promotion"></i>
            <span slot="title">全校用户管理</span>
            </el-menu-item>
          <el-menu-item index="/home/company-profile" v-if="currentUser.roleType === 2">
            <i class="el-icon-office-building"></i>
            <span slot="title">企业资料完善</span>
          </el-menu-item>
            <el-menu-item index="/home/job-list" v-if="currentUser.roleType === 0">
            <i class="el-icon-document"></i>
            <span slot="title">全校职位监控</span>
            </el-menu-item>
        </el-menu>
      </el-aside>

      <el-main>
        <router-view></router-view>
      </el-main>
    </el-container>
    <el-dialog title="账号安全 - 修改密码" :visible.sync="pwdDialogVisible" width="450px" append-to-body>
      <el-form ref="pwdForm" :model="pwdForm" :rules="pwdRules" label-width="100px">
        
        <el-form-item label="原密码" prop="oldPassword">
          <el-input v-model="pwdForm.oldPassword" placeholder="请输入当前使用的密码" show-password clearable></el-input>
        </el-form-item>
        
        <el-form-item label="新密码" prop="newPassword">
          <el-input v-model="pwdForm.newPassword" placeholder="请输入新密码" show-password clearable></el-input>
        </el-form-item>
        
        <el-form-item label="确认新密码" prop="confirmPassword">
          <el-input v-model="pwdForm.confirmPassword" placeholder="请再次输入新密码" show-password clearable></el-input>
        </el-form-item>

      </el-form>
      
      <div slot="footer" class="dialog-footer">
        <el-button @click="pwdDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="pwdLoading" @click="submitPwd">确认修改</el-button>
      </div>
    </el-dialog>
  </el-container>
  
</template>

<script>
import axios from 'axios'
export default {
  name: 'SystemHome',
  data() {
    return {
      currentUser: {},
      // ======== 修改密码的变量 ======== 
      pwdDialogVisible: false,
      pwdLoading: false,
      pwdForm: {
        oldPassword: '',
        newPassword: '',
        confirmPassword: ''
      },
      pwdRules: {
        oldPassword: [{ required: true, message: '原密码不能为空', trigger: 'blur' }],
        newPassword: [
          { required: true, message: '新密码不能为空', trigger: 'blur' },
          { min: 6, max: 20, message: '密码长度需在 6 到 20 个字符之间', trigger: 'blur' }
        ],
        confirmPassword: [{ required: true, message: '请确认新密码', trigger: 'blur' }]
      }
    }
  },
  created() {
    const userStr = localStorage.getItem('user');
    if (userStr) {
      this.currentUser = JSON.parse(userStr);
    } else {
      this.$message.error('非法访问，请先登录！');
      this.$router.push('/login');
    }
  },
  methods: {
    handleLogout() {
      this.$confirm('确定要退出登录吗?', '提示', { type: 'warning' }).then(() => {
        localStorage.removeItem('user');
        this.$message.success('已安全退出');
        this.$router.push('/login');
      }).catch(() => {});
    },
    // 提交修改密码方法
     submitPwd() {
      this.$refs.pwdForm.validate(valid => {
        if (valid) {
          if (this.pwdForm.newPassword !== this.pwdForm.confirmPassword) {
            this.$message.error('两次输入的新密码不一致，请重新输入！');
            return;
          }
          this.pwdLoading = true;
          const payload = {
            userId: this.currentUser.id, 
            oldPassword: this.pwdForm.oldPassword,
            newPassword: this.pwdForm.newPassword
          };

          axios.put('http://localhost:8080/api/user/password', payload).then(res => {
            if (res.data.code === 200) {
              this.$message.success(res.data.message);
              this.pwdDialogVisible = false;
              // 密码修改成功后，强制退出重新登录
              localStorage.removeItem('user');
              setTimeout(() => {
                this.$router.push('/login'); 
              }, 1000);
            } else {
              this.$message.error(res.data.message);
            }
            this.pwdLoading = false;
          }).catch(() => {
            this.$message.error('网络异常，修改失败');
            this.pwdLoading = false;
          });
        }
      });
    }
  },
   
   
    
}
</script>

<style scoped>
.home-container { height: 100vh; background-color: #f0f2f5; }
.header { background-color: #2b3643; color: white; display: flex; justify-content: space-between; align-items: center; box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1); z-index: 10; }
.logo { font-size: 20px; font-weight: bold; letter-spacing: 1px; }
.user-info { display: flex; align-items: center; }
.welcome-text { font-size: 14px; }
.el-menu-vertical { border-right: none; height: 100%; }
.el-aside { height: calc(100vh - 60px); }
.el-main { padding: 20px; height: calc(100vh - 60px); overflow-y: auto; }
</style>