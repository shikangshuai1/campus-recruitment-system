<template>
    <div id="app" style="padding: 20px;">
      <h2>就业引航平台 - 最新职位</h2>
      
      <el-table
        :data="tableData"
        border
        stripe
        style="width: 100%">
        
        <el-table-column prop="jobTitle" label="职位名称" width="180"></el-table-column>
        <el-table-column prop="jobType" label="类型" width="100"></el-table-column>
        <el-table-column prop="salaryRange" label="薪资范围" width="150"></el-table-column>
        <el-table-column prop="location" label="工作地点" width="150"></el-table-column>
        <el-table-column prop="requirement" label="职位要求"></el-table-column>
        
        <el-table-column label="操作" width="150">
          <template slot-scope="scope">
            <el-button type="primary" size="mini" @click="applyJob(scope.row)">投递简历</el-button>
          </template>
        </el-table-column>
        
      </el-table>
    </div>
  </template>
  
  <script>
  import axios from 'axios'
  
  export default {
    name: 'App',
    data() {
      return {
        tableData: [] // 存放后端传来的职位数据
      }
    },
    mounted() {
      this.fetchJobs();
    },
    methods: {
      // 调用后端接口
      fetchJobs() {
        axios.get('http://localhost:8080/api/jobs/list')
          .then(response => {
            // 因为后端使用了 FastJSON 封装，状态码为 200 时取 data
            if(response.data.code === 200) {
               this.tableData = response.data.data;
            }
          })
          .catch(error => {
            this.$message.error('获取职位信息失败！请检查后端是否启动。');
            console.error(error);
          });
      },
      applyJob(row) {
        this.$message.success('成功投递职位：' + row.jobTitle);
        // 实际开发中这里会再调一个后端的 insert 接口，写入 job_application 表
      }
    }
  }
  </script>
  
  <style>
  body { margin: 0; font-family: "Helvetica Neue",Helvetica,"PingFang SC","Hiragino Sans GB","Microsoft YaHei","微软雅黑",Arial,sans-serif; }
  </style>