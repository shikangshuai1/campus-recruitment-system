<template>
  <el-card shadow="hover">
    <div slot="header" class="clearfix">
      <span><b>我的投递记录</b></span>
    </div>
    
    <el-table :data="tableData" border stripe style="width: 100%">
       <el-table-column label="投递的职位" min-width="180">
        <template slot-scope="scope">
          <span v-if="scope.row.jobTitle" style="font-weight: bold;">
            {{ scope.row.jobTitle }}
          </span>
          <el-tag v-else type="info" size="small" effect="plain">
            <i class="el-icon-warning-outline"></i> 该职位已被企业下架
          </el-tag>
        </template>
      </el-table-column>     
       <el-table-column prop="applyTime" label="投递时间" width="200" align="center" :formatter="formatDate"></el-table-column>
      
      <el-table-column prop="status" label="当前进度" width="150" align="center">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status === 0" type="info">已投递，待查看</el-tag>
          <el-tag v-else-if="scope.row.status === 1" type="primary">HR 已查看</el-tag>
          <el-tag v-else-if="scope.row.status === 2" type="warning" effect="dark">🎉 收到面试邀请</el-tag>
          <el-tag v-else-if="scope.row.status === 4" type="success" effect="dark">✅ 已接受面试</el-tag>
          <el-tag v-else type="danger">遗憾婉拒</el-tag>
        </template>
      </el-table-column>
      
      <el-table-column label="操作" align="center">
        <template slot-scope="scope">
          <el-button 
            v-if="scope.row.status === 2" 
            type="success" 
            size="mini" 
            @click="acceptInterview(scope.row)">
            接受面试
          </el-button>
          
          <span v-else-if="scope.row.status === 4" style="color: #67C23A; font-size: 13px; font-weight: bold;">期待您的表现</span>
          
          <span v-else-if="scope.row.status === 3" style="color: #C0C4CC; font-size: 13px;">流程已结束</span>
          
          <span v-else style="color: #909399; font-size: 13px;">等待HR处理</span>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script>
import axios from 'axios'

export default {
  name: 'MyApplyList',
  data() {
    return {
      tableData: [],
      currentUser: {}
    }
  },
  mounted() {
    this.currentUser = JSON.parse(localStorage.getItem('user') || '{}');
    if (this.currentUser.roleType === 1) {
      this.fetchMyApps();
    }
  },
  methods: {
    fetchMyApps() {
      axios.get(`http://localhost:8080/api/application/student/${this.currentUser.id}`)
        .then(res => {
          if (res.data.code === 200) this.tableData = res.data.data;
        });
    },
    acceptInterview(row) {
      this.$confirm(`确认接受【${row.jobTitle}】的面试邀请吗？`, '面试确认', {
        confirmButtonText: '确定接受',
        cancelButtonText: '再想想',
        type: 'success'
      }).then(() => {
        axios.post('http://localhost:8080/api/application/status', { id: row.id, status: 4 })
          .then(res => {
            if (res.data.code === 200) {
              this.$message.success('已成功接受面试！HR将收到您的确认。');
              this.fetchMyApps(); 
            }
          });
      }).catch(() => {});
    },
    // 将13位时间戳格式化为 年-月-日 时:分:秒
    formatDate(row, column, cellValue) {
      if (!cellValue) return '暂无时间';
      
      let date = new Date(cellValue);
      let Y = date.getFullYear() + '-';
      let M = String(date.getMonth() + 1).padStart(2, '0') + '-';
      let D = String(date.getDate()).padStart(2, '0') + ' ';
      let h = String(date.getHours()).padStart(2, '0') + ':';
      let m = String(date.getMinutes()).padStart(2, '0') + ':';
      let s = String(date.getSeconds()).padStart(2, '0');
      
      return Y + M + D + h + m + s;
    }
  }
}
</script>