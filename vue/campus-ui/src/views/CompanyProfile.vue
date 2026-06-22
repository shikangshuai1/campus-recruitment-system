<template>
  <el-card shadow="never" style="margin: 20px;">
    <div slot="header" class="clearfix">
      <i class="el-icon-office-building"></i> <b>企业/HR 资料认证</b>
    </div>
    
    <div style="width: 550px; margin: 40px auto;">
      <el-form label-width="120px" :model="form">
        
        <el-form-item label="企业/HR名称" required>
          <el-input v-model="form.companyName" placeholder="例如：腾讯科技 HR李女士"></el-input>
        </el-form-item>

        <el-form-item label="所属行业">
          <el-input v-model="form.industry" placeholder="例如：互联网/电子商务、新能源等"></el-input>
        </el-form-item>

        <el-form-item label="企业规模">
          <el-select v-model="form.scale" placeholder="请选择企业规模" style="width: 100%;">
            <el-option label="0-20人" value="0-20人"></el-option>
            <el-option label="20-99人" value="20-99人"></el-option>
            <el-option label="100-499人" value="100-499人"></el-option>
            <el-option label="500-999人" value="500-999人"></el-option>
            <el-option label="1000-9999人" value="1000-9999人"></el-option>
            <el-option label="10000人以上" value="10000人以上"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="企业详细地址">
          <el-input v-model="form.address" placeholder="请输入公司详细地址"></el-input>
        </el-form-item>
        
        <el-form-item label="官方联系电话" required>
          <el-input v-model="form.contactPhone" placeholder="请输入用于接收学生咨询的电话"></el-input>
        </el-form-item>
        
        <el-form-item label="官方招聘邮箱">
          <el-input v-model="form.email" placeholder="请输入企业邮箱"></el-input>
        </el-form-item>

        <el-form-item label="企业简介">
          <el-input 
            type="textarea" 
            :rows="5" 
            v-model="form.description" 
            placeholder="请输入企业简介、发展历程、福利待遇等信息...">
          </el-input>
        </el-form-item>
        
        <el-form-item>
          <el-button type="primary" @click="saveCompanyInfo" style="width: 100%;">
            <i class="el-icon-check"></i> 保存企业完整名片
          </el-button>
        </el-form-item>
      </el-form>
    </div>
  </el-card>
</template>

<script>
import axios from 'axios'

export default {
  name: 'CompanyProfile',
  data() {
    return {
      currentUser: {},
      form: {
        companyName: '',
        industry: '',    // 👇 新增绑定的变量
        scale: '',       // 👇 新增绑定的变量
        address: '',     // 👇 新增绑定的变量
        description: '', // 👇 新增绑定的变量
        contactPhone: '',
        email: ''
      }
    }
  },
  mounted() {
    this.currentUser = JSON.parse(localStorage.getItem('user') || '{}');
    if (this.currentUser && this.currentUser.id) {
      this.loadCompanyInfo();
    }
  },
  methods: {
    loadCompanyInfo() {
      axios.get(`http://localhost:8080/api/user/companyInfo/${this.currentUser.id}`).then(res => {
        if (res.data.code === 200 && res.data.data) {
          // 这里拿到后端数据后，会自动把所有字段填入上面对应的输入框中
          this.form = res.data.data; 
        }
      });
    },

    saveCompanyInfo() {
      if (!this.form.companyName || !this.form.contactPhone) {
        return this.$message.warning('请填写必填项（名称和电话）！');
      }
      
      this.form.userId = this.currentUser.id; 
      
      axios.post('http://localhost:8080/api/user/companyInfo/save', this.form).then(res => {
        if (res.data.code === 200) {
          this.$message.success('企业名片更新成功！');
        } else {
          this.$message.error(res.data.message || '保存失败');
        }
      });
    }
  }
}
</script>