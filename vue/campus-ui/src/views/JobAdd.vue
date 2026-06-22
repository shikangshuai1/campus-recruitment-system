<template>
  <el-card shadow="hover">
    <div slot="header" class="clearfix">
      <span><b>发布新职位</b></span>
    </div>
    
    <el-form ref="jobForm" :model="form" label-width="100px" style="max-width: 600px; margin-top: 20px;">
      <el-form-item label="职位名称" required>
        <el-input v-model="form.jobTitle" placeholder="例如：Java高级开发工程师"></el-input>
      </el-form-item>
      
      <el-form-item label="职位类型" required>
        <el-radio-group v-model="form.jobType">
          <el-radio label="全职">全职</el-radio>
          <el-radio label="实习">实习</el-radio>
        </el-radio-group>
      </el-form-item>
      
      <el-form-item label="薪资范围" required>
        <el-input v-model="form.salaryRange" placeholder="例如：15k-25k"></el-input>
      </el-form-item>
      
      <el-form-item label="工作地点" required>
        <el-input v-model="form.location" placeholder="例如：北京/上海/杭州"></el-input>
      </el-form-item>
      
      <el-form-item label="职位要求" required>
        <el-input type="textarea" :rows="5" v-model="form.requirement" placeholder="请详细描述该职位的技能要求、岗位职责等..."></el-input>
      </el-form-item>
      
      <el-form-item>
        <el-button type="success" @click="submitJob" icon="el-icon-upload">立 即 发 布</el-button>
      </el-form-item>
    </el-form>
  </el-card>
</template>

<script>
import axios from 'axios'

export default {
  name: 'JobAdd',
  data() {
    return {
      currentUser: {},
      form: {
        companyId: null, // 关联发布该职位的企业账号ID
        jobTitle: '',
        jobType: '全职',
        salaryRange: '',
        location: '',
        requirement: ''
      }
    }
  },
  mounted() {
    // 从本地存储获取当前登录的HR信息
    this.currentUser = JSON.parse(localStorage.getItem('user') || '{}');
    if (this.currentUser.id) {
      this.form.companyId = this.currentUser.id;
    }
  },
  methods: {
    submitJob() {
      // 简单拦截校验
      if (!this.form.jobTitle || !this.form.salaryRange || !this.form.requirement) {
        return this.$message.warning('请填写完整的职位信息！');
      }

      // 调用后端新增接口
      axios.post('http://localhost:8080/api/jobs/add', this.form)
        .then(res => {
          if (res.data.code === 200) {
            this.$message.success(res.data.message);
            // 发布成功后，自动跳转回“职位大厅”去看看刚发出的职位
            this.$router.push('/home/jobs');
          } else {
            this.$message.error(res.data.message);
          }
        })
        .catch(() => {
          this.$message.error('网络请求失败');
        });
    }
  }
}
</script>