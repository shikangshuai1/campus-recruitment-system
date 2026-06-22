<template>
  <div class="login-container">
    <el-card class="box-card">
      <h2 style="text-align: center; margin-bottom: 20px;">如梦之舟 - 注册</h2>
      <el-form ref="form" :model="form" label-width="80px">
        <el-form-item label="账号">
          <el-input v-model="form.username" placeholder="设置用户名"></el-input>
        </el-form-item>
        <el-form-item label="密码">
          <el-input type="password" v-model="form.password" placeholder="设置密码"></el-input>
        </el-form-item>
        <el-form-item label="身份类型">
          <el-radio-group v-model="form.roleType">
            <el-radio :label="1">学生(求职者)</el-radio>
            <el-radio :label="2">企业(招聘方)</el-radio>
          </el-radio-group>
        </el-form-item>

        <el-form-item label="企业名称" v-if="form.roleType === 2">
          <el-input v-model="form.companyName" placeholder="请输入企业名称（必填）"></el-input>
        </el-form-item>

        <el-form-item>
          <el-button type="success" @click="handleRegister" style="width: 100%;">注 册</el-button>
        </el-form-item>
        <div style="text-align: right; font-size: 14px;">
          已有账号？<el-link type="primary" @click="$router.push('/login')">返回登录</el-link>
        </div>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  data() {
    return {
      // 👇 新增：在表单数据里加上 companyName 字段，默认为空
      form: { username: '', password: '', roleType: 1, companyName: '' } 
    }
  },
  methods: {
    handleRegister() {
      // 👇 新增：注册前的基础校验，防止什么都不填就乱点注册
      if (!this.form.username || !this.form.password) {
        this.$message.warning('请填写账号和密码！');
        return;
      }
      
      // 👇 新增：如果是企业角色，拦截校验是否填写了企业名称！
      if (this.form.roleType === 2 && !this.form.companyName.trim()) {
        this.$message.warning('注册企业账号必须填写企业名称！');
        return;
      }

      // 校验通过，发送请求
      axios.post('http://localhost:8080/api/user/register', this.form)
        .then(res => {
          if (res.data.code === 200) {
            this.$message.success('注册成功，请登录！');
            this.$router.push('/login');
          } else {
            this.$message.error(res.data.message);
          }
        });
    }
  }
}
</script>

<style scoped>
.login-container { display: flex; justify-content: center; align-items: center; height: 100vh; }
.box-card { width: 400px; padding: 20px; }
</style>