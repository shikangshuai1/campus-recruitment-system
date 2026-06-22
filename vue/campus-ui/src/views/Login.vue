<template>
  <div class="login-container">
    <el-card class="box-card">
      <h2 style="text-align: center; margin-bottom: 20px;">如梦之舟 - 登录</h2>
      <el-form ref="form" :model="form" label-width="60px">
        <el-form-item label="账号">
          <el-input v-model="form.username" placeholder="请输入用户名"></el-input>
        </el-form-item>
        <el-form-item label="密码">
          <el-input type="password" v-model="form.password" placeholder="请输入密码"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleLogin" style="width: 100%;">登 录</el-button>
        </el-form-item>
        <div style="text-align: right; font-size: 14px;">
          还没有账号？<el-link type="primary" @click="$router.push('/register')">立即注册</el-link>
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
      form: { username: '', password: '' }
    }
  },
  methods: {
    handleLogin() {
      axios.post('http://localhost:8080/api/user/login', this.form)
        .then(res => {
          if (res.data.code === 200) {
            this.$message.success('登录成功！');
            // 将用户信息存入本地存储
            localStorage.setItem('user', JSON.stringify(res.data.data));
            // 跳转到首页（职位列表）
            this.$router.push('/home');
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