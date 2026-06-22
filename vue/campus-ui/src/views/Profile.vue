<template>
  <div class="resume-container">
    <el-card shadow="hover">
      <div slot="header" class="clearfix">
        <span><b><i class="el-icon-document"></i> 我的在线微简历</b></span>
      </div>

      <el-tabs v-model="activeName" type="border-card">
        
        <el-tab-pane label="基本信息" name="basic">
          <el-form ref="basicForm" :model="basicForm" label-width="100px" style="max-width: 500px; margin-top: 20px;">
            <el-form-item label="真实姓名"><el-input v-model="basicForm.realName" placeholder="请输入真实姓名"></el-input></el-form-item>
            <el-form-item label="性别">
              <el-radio-group v-model="basicForm.gender">
                <el-radio label="男">男</el-radio>
                <el-radio label="女">女</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="联系电话"><el-input v-model="basicForm.phone" placeholder="请输入手机号"></el-input></el-form-item>
            <el-form-item label="联系邮箱"><el-input v-model="basicForm.email" placeholder="请输入邮箱"></el-input></el-form-item>
            <el-form-item>
              <el-button type="primary" @click="saveBasicInfo" icon="el-icon-check">保存基本信息</el-button>
            </el-form-item>
          </el-form>
        </el-tab-pane>

        <el-tab-pane label="教育经历" name="edu">
          <div style="margin-bottom: 20px;">
            <el-button type="success" size="small" icon="el-icon-plus" @click="eduDialogVisible = true">新增教育经历</el-button>
          </div>
          <el-timeline>
            <el-timeline-item v-for="edu in eduList" :key="edu.id" :timestamp="edu.startTime + ' 至 ' + edu.endTime" placement="top" type="success">
              <el-card shadow="hover">
                <h4 style="margin-top: 0;">{{ edu.schoolName }} <el-tag size="mini" type="success" style="margin-left: 10px;">{{ edu.degree }}</el-tag></h4>
                <p style="color: #666; font-size: 14px;">主修专业：{{ edu.major }}</p>
                <el-button type="text" style="color: #F56C6C; float: right; padding: 0;" @click="deleteEdu(edu.id)">删除该经历</el-button>
              </el-card>
            </el-timeline-item>
          </el-timeline>
          <div v-if="eduList.length === 0" style="color: #909399; text-align: center; padding: 30px;">暂无教育经历，请点击上方按钮添加</div>
        </el-tab-pane>

        <el-tab-pane label="项目经验" name="project">
          <div style="margin-bottom: 20px;">
            <el-button type="warning" size="small" icon="el-icon-plus" @click="projectDialogVisible = true">新增项目经验</el-button>
          </div>
          <el-timeline>
            <el-timeline-item v-for="proj in projectList" :key="proj.id" :timestamp="proj.projectName" placement="top" type="warning">
              <el-card shadow="hover">
                <h4 style="margin-top: 0;">担任角色：{{ proj.role }}</h4>
                <p style="color: #666; font-size: 14px; white-space: pre-wrap;">{{ proj.description }}</p>
                <el-button type="text" style="color: #F56C6C; float: right; padding: 0;" @click="deleteProject(proj.id)">删除该项目</el-button>
              </el-card>
            </el-timeline-item>
          </el-timeline>
          <div v-if="projectList.length === 0" style="color: #909399; text-align: center; padding: 30px;">暂无项目经验，请点击上方按钮添加</div>
        </el-tab-pane>
        <el-tab-pane label="获奖与荣誉" name="award">
        <div style="margin-bottom: 20px;">
          <el-button type="primary" size="small" icon="el-icon-plus" @click="showAddAwardDialog">添加获奖经历</el-button>
        </div>
        
        <el-table :data="awardList" border stripe empty-text="暂无获奖经历，快去添加吧！">
          <el-table-column prop="awardDate" label="获奖时间" width="180"></el-table-column>
          <el-table-column prop="awardName" label="奖项名称" width="250" style="font-weight: bold;"></el-table-column>
          <el-table-column prop="description" label="详细描述 / 自我评价"></el-table-column>
          <el-table-column label="操作" width="120" align="center">
            <template slot-scope="scope">
              <el-button type="danger" size="mini" icon="el-icon-delete" @click="deleteAward(scope.row.id)"></el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>
      </el-tabs>
    </el-card>

    <el-dialog title="添加教育经历" :visible.sync="eduDialogVisible" width="500px">
      <el-form label-width="80px">
        <el-form-item label="学校名称"><el-input v-model="eduForm.schoolName" placeholder="如：南阳师范学院"></el-input></el-form-item>
        <el-form-item label="学历层次">
          <el-select v-model="eduForm.degree" placeholder="请选择学历" style="width: 100%;">
            <el-option label="大专" value="大专"></el-option>
            <el-option label="本科" value="本科"></el-option>
            <el-option label="硕士" value="硕士"></el-option>
            <el-option label="博士" value="博士"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="专业名称"><el-input v-model="eduForm.major" placeholder="如：软件工程"></el-input></el-form-item>
        <el-form-item label="入学年份"><el-date-picker v-model="eduForm.startTime" type="year" value-format="yyyy" placeholder="选择年份" style="width: 100%;"></el-date-picker></el-form-item>
        <el-form-item label="毕业年份"><el-date-picker v-model="eduForm.endTime" type="year" value-format="yyyy" placeholder="选择年份" style="width: 100%;"></el-date-picker></el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="eduDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitEdu">确 定</el-button>
      </span>
    </el-dialog>

    <el-dialog title="添加项目经验" :visible.sync="projectDialogVisible" width="500px">
      <el-form label-width="80px">
        <el-form-item label="项目名称"><el-input v-model="projectForm.projectName" placeholder="如：如梦之舟校园招聘系统"></el-input></el-form-item>
        <el-form-item label="担任角色"><el-input v-model="projectForm.role" placeholder="如：全栈开发工程师"></el-input></el-form-item>
        <el-form-item label="项目描述"><el-input type="textarea" :rows="4" v-model="projectForm.description" placeholder="请详细描述该项目的功能以及你负责的核心工作..."></el-input></el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="projectDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitProject">确 定</el-button>
      </span>
    </el-dialog>
      <el-dialog title="🏆 添加获奖与荣誉" :visible.sync="awardDialogVisible" width="500px">
      <el-form :model="awardForm" label-width="100px">
        <el-form-item label="获奖时间" required>
          <el-date-picker
            v-model="awardForm.awardDate"
            type="month"
            placeholder="选择年月"
            value-format="yyyy-MM"
            style="width: 100%;">
          </el-date-picker>
        </el-form-item>
        
        <el-form-item label="奖项名称" required>
          <el-input v-model="awardForm.awardName" placeholder="例如：国家励志奖学金、蓝桥杯省一等奖"></el-input>
        </el-form-item>
        
        <el-form-item label="详细描述">
          <el-input 
            type="textarea" 
            :rows="4" 
            v-model="awardForm.description" 
            placeholder="简单描述一下这个奖项或者你的参赛心得（选填）">
          </el-input>
        </el-form-item>
      </el-form>
      
      <div slot="footer" class="dialog-footer">
        <el-button @click="awardDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="saveAward">确 定 保 存</el-button>
      </div>
    </el-dialog>
    </div> 
</template>


<script>
import axios from 'axios'

export default {
  name: 'UserProfile',
  data() {
    return {
      currentUser: {},
      activeName: 'basic', // 默认打开基本信息 Tab
      
      // 基本信息表单
      basicForm: { userId: null, realName: '', gender: '男', phone: '', email: '' },
      
      // 教育经历数据
      eduList: [],
      eduDialogVisible: false,
      eduForm: { userId: null, schoolName: '', degree: '', major: '', startTime: '', endTime: '' },
      
      // 项目经验数据
      projectList: [],
      projectDialogVisible: false,
      projectForm: { userId: null, projectName: '', role: '', description: '' },
      // 👇 新增的获奖模块数据
      awardList: [],             // 存放从后端拉取回来的获奖列表
      awardDialogVisible: false, // 控制那个弹窗显示还是隐藏
      awardForm: {               // 弹窗里绑定的表单数据
        awardDate: '',
        awardName: '',
        description: ''
      }
    
    }
  },
  mounted() {
    this.currentUser = JSON.parse(localStorage.getItem('user') || '{}');
    if (this.currentUser.id) {
      this.basicForm.userId = this.currentUser.id;
      this.eduForm.userId = this.currentUser.id;
      this.projectForm.userId = this.currentUser.id;
      
      // 页面加载时，把三块数据全部拉取下来
      this.loadBasicInfo();
      this.loadEduList();
      this.loadProjectList();
      this.fetchAwards();
    }
  },
  methods: {
    // ======== 1. 基本信息相关 ========
    loadBasicInfo() {
      axios.get(`http://localhost:8080/api/profile/${this.currentUser.id}`).then(res => {
        if (res.data.code === 200 && res.data.data) {
          this.basicForm = Object.assign(this.basicForm, res.data.data);
        }
      });
    },
    saveBasicInfo() {
      if (!this.basicForm.realName) return this.$message.warning('真实姓名不能为空！');
      axios.post('http://localhost:8080/api/profile/save', this.basicForm).then(res => {
        if (res.data.code === 200) this.$message.success(res.data.message);
      });
    },

    // ======== 2. 教育经历相关 ========
    loadEduList() {
      axios.get(`http://localhost:8080/api/resume/edu/${this.currentUser.id}`).then(res => {
        if (res.data.code === 200) this.eduList = res.data.data;
      });
    },
    submitEdu() {
      if (!this.eduForm.schoolName || !this.eduForm.degree) return this.$message.warning('请填写完整学校和学历！');
      axios.post('http://localhost:8080/api/resume/edu/add', this.eduForm).then(res => {
        if (res.data.code === 200) {
          this.$message.success('教育经历添加成功');
          this.eduDialogVisible = false; // 关闭弹窗
          this.eduForm = { userId: this.currentUser.id, schoolName: '', degree: '', major: '', startTime: '', endTime: '' }; // 清空表单
          this.loadEduList(); // 刷新时间轴
        }
      });
    },
    deleteEdu(id) {
      this.$confirm('确定要删除这条教育经历吗?', '提示', { type: 'warning' }).then(() => {
        axios.delete(`http://localhost:8080/api/resume/edu/del/${id}`).then(res => {
          if (res.data.code === 200) {
            this.$message.success('删除成功');
            this.loadEduList();
          }
        });
      }).catch(() => {});
    },

    // ======== 3. 项目经验相关 ========
    loadProjectList() {
      axios.get(`http://localhost:8080/api/resume/project/${this.currentUser.id}`).then(res => {
        if (res.data.code === 200) this.projectList = res.data.data;
      });
    },
    submitProject() {
      if (!this.projectForm.projectName) return this.$message.warning('请填写项目名称！');
      axios.post('http://localhost:8080/api/resume/project/add', this.projectForm).then(res => {
        if (res.data.code === 200) {
          this.$message.success('项目经验添加成功');
          this.projectDialogVisible = false;
          this.projectForm = { userId: this.currentUser.id, projectName: '', role: '', description: '' };
          this.loadProjectList();
        }
      });
    },
    deleteProject(id) {
      this.$confirm('确定要删除这条项目经验吗?', '提示', { type: 'warning' }).then(() => {
        axios.delete(`http://localhost:8080/api/resume/project/del/${id}`).then(res => {
          if (res.data.code === 200) {
            this.$message.success('删除成功');
            this.loadProjectList();
          }
        });
      }).catch(() => {});
    },
    // ================= 🏆 获奖经历专属方法 =================

    // 1. 获取该学生所有的获奖记录
    fetchAwards() {
      // 假设你的当前登录用户信息存在 currentUser 里，如果没有，用 localStorage 取一下
      const user = JSON.parse(localStorage.getItem('user') || '{}');
      if (!user.id) return;
      
      axios.get(`http://localhost:8080/api/award/list/${user.id}`).then(res => {
        if (res.data.code === 200 && res.data.data) {
          this.awardList = res.data.data;
        }
      });
    },

    // 2. 点击【添加获奖经历】按钮，打开弹窗并清空上次填的内容
    showAddAwardDialog() {
      this.awardForm = { awardDate: '', awardName: '', description: '' }; 
      this.awardDialogVisible = true;
    },

    // 3. 点击【确定保存】按钮，提交给后端
    saveAward() {
      if (!this.awardForm.awardDate || !this.awardForm.awardName) {
        return this.$message.warning('请务必填写获奖时间和奖项名称哦！');
      }
      
      const user = JSON.parse(localStorage.getItem('user') || '{}');
      // 组装最终发给后端的数据，把 userId 带上
      const submitData = {
        userId: user.id,
        awardDate: this.awardForm.awardDate,
        awardName: this.awardForm.awardName,
        description: this.awardForm.description
      };

      axios.post('http://localhost:8080/api/award/save', submitData).then(res => {
        if (res.data.code === 200) {
          this.$message.success('获奖经历添加成功！');
          this.awardDialogVisible = false; // 关掉弹窗
          this.fetchAwards();              // 重新拉取最新列表刷新页面
        } else {
          this.$message.error(res.data.message || '添加失败');
        }
      });
    },

    // 4. 点击垃圾桶图标，删除该记录
    deleteAward(id) {
      this.$confirm('确定要删除这条闪耀的荣誉记录吗？', '系统提示', {
        type: 'warning'
      }).then(() => {
        axios.delete(`http://localhost:8080/api/award/del/${id}`).then(res => {
          if (res.data.code === 200) {
            this.$message.success('删除成功！');
            this.fetchAwards(); // 重新拉取最新列表
          } else {
            this.$message.error('删除失败');
          }
        });
      }).catch(() => {});
    },
  }
}
</script>

<style scoped>
/* 稍微优化一下时间轴和卡片的样式 */
.el-timeline { padding-top: 10px; }
.el-card { border-radius: 8px; }
</style>