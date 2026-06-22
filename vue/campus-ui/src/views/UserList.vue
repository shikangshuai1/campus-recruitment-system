<template>
  <el-card shadow="hover">
    <div slot="header" class="clearfix">
      <span><b>系统用户管理</b></span>
    </div>
    
    <el-table :data="tableData" border stripe style="width: 100%">
      <el-table-column prop="id" label="用户ID" width="80" align="center"></el-table-column>
      <el-table-column prop="username" label="账号名称" width="180"></el-table-column>
      
      <el-table-column prop="roleType" label="身份角色" width="120" align="center">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.roleType === 0" type="danger" effect="dark">系统管理员</el-tag>
          <el-tag v-else-if="scope.row.roleType === 1" type="success">求职者(学生)</el-tag>
          <el-tag v-else type="warning">招聘方(企业)</el-tag>
        </template>
      </el-table-column>
      
      <el-table-column prop="status" label="账号状态" width="100" align="center">
        <template slot-scope="scope">
          <el-switch
            v-model="scope.row.status"
            :active-value="1"
            :inactive-value="0"
            active-color="#13ce66"
            inactive-color="#ff4949"
            @change="handleStatusChange(scope.row)">
          </el-switch>
        </template>
      </el-table-column>
      
      <el-table-column prop="createTime" label="注册时间"></el-table-column>
      
      <el-table-column label="操作" width="150" align="center">
        <template slot-scope="scope">
          <el-button type="text" size="small" @click="viewDetails(scope.row)">查看详情</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script>
import axios from 'axios'

export default {
  name: 'UserList',
  data() {
    return {
      tableData: []
    }
  },
  mounted() {
    this.fetchUsers();
  },
  methods: {
    fetchUsers() {
      axios.get('http://localhost:8080/api/user/list')
        .then(res => {
          if (res.data.code === 200) {
            // 后端的时间戳处理一下格式，如果是标准的 Date 格式 Vue 会直接显示
            this.tableData = res.data.data;
          }
        })
        .catch(() => {
          this.$message.error('获取用户数据失败');
        });
    },
    handleStatusChange(row) {
      // 这里可以预留一个封号/解封的接口调用
      const action = row.status === 1 ? '解封' : '禁用';
      this.$message.success(`已${action}账号：${row.username}`);
    },
    viewDetails(row) {
      this.$message.info(`预留功能：查看【${row.username}】的详细投递/发布记录`);
    }
  }
}
</script>