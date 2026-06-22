<template>
  <el-card shadow="never">
    <div slot="header">
      <i class="el-icon-user-solid"></i> <b>系统用户管理总台</b>
    </div>
    <div style="margin-bottom: 20px; display: flex; align-items: center;">
      <el-input
        v-model="searchName"
        placeholder="请输入账号名称进行快速查找..."
        clearable
        style="width: 300px; box-shadow: 0 2px 4px rgba(0, 0, 0, .12);">
      </el-input>
      </div>
    <el-table ref="userTable" :data="userList.filter(item => !searchName || item.username.includes(searchName)).slice((currentPage - 1) * pageSize, currentPage * pageSize)" border stripe @expand-change="handleExpand">
      
      <el-table-column type="expand">
        <template slot-scope="props">
          <div v-if="props.row.roleType === 1" style="padding: 15px 40px; background-color: #f8f9fb;">
            <h4 style="margin-top: 0;"><i class="el-icon-s-promotion"></i> 【{{props.row.username}}】的投递记录明细</h4>
            <el-table :data="props.row.activities || []" border size="mini" v-loading="props.row.loading">
              <el-table-column label="应聘职位名称" width="200">
                <template slot-scope="scope">
                  <span v-if="scope.row.jobTitle" style="font-weight: bold;">{{ scope.row.jobTitle }}</span>
                  <el-tag v-else type="info" size="mini" effect="plain">
                    <i class="el-icon-delete"></i> 该职位已下架
                  </el-tag>
                </template>
              </el-table-column>
              <el-table-column prop="applyTime" label="投递时间" width="180" :formatter="formatDate"></el-table-column>
              <el-table-column prop="status" label="当前进度" width="120" align="center">
                <template slot-scope="scope">
                  <el-tag v-if="scope.row.status === 0" type="info" size="mini">待HR处理</el-tag>
                  <el-tag v-else-if="scope.row.status === 1" type="primary" size="mini">HR已阅</el-tag>
                  <el-tag v-else-if="scope.row.status === 2" type="warning" size="mini">已发面试邀请</el-tag>
                  <el-tag v-else-if="scope.row.status === 4" type="success" size="mini">✅已接受</el-tag>
                  <el-tag v-else type="danger" size="mini">已婉拒</el-tag>
                </template>
              </el-table-column>
            </el-table>
            <div v-if="props.row.activities && props.row.activities.length === 0" style="color: #909399; font-size: 13px; margin-top: 10px;">该用户暂无投递记录</div>
          </div>

          <div v-else-if="props.row.roleType === 2" style="padding: 15px 40px; background-color: #f8f9fb;">
            <h4 style="margin-top: 0;"><i class="el-icon-message"></i> 【{{props.row.username}}】收到的简历明细</h4>
            <el-table :data="props.row.activities || []" border size="mini" v-loading="props.row.loading">
              <el-table-column prop="jobTitle" label="发布的职位" width="200">
                <template slot-scope="scope">
                  <span v-if="scope.row.jobTitle" style="font-weight: bold;">
                    {{ scope.row.jobTitle }}
                  </span>
                  <el-tag v-else type="info" size="mini" effect="plain">
                    <i class="el-icon-delete"></i> 该职位已下架
                  </el-tag>
                </template></el-table-column>
              <el-table-column prop="studentName" label="投递人姓名" width="150" align="center"></el-table-column>
              <el-table-column prop="applyTime" label="收到时间" width="180"></el-table-column>
              <el-table-column prop="status" label="处理状态" width="120" align="center">
                <template slot-scope="scope">
                  <el-tag v-if="scope.row.status === 0" type="info" size="mini">未处理</el-tag>
                  <el-tag v-else-if="scope.row.status === 4" type="success" size="mini">面试已确认</el-tag>
                  <el-tag v-else type="primary" size="mini">已处理</el-tag>
                </template>
              </el-table-column>

            </el-table>
            <div v-if="props.row.activities && props.row.activities.length === 0" style="color: #909399; font-size: 13px; margin-top: 10px;">该企业暂未收到任何简历</div>
          </div>
          
          <div v-else style="padding: 20px; color: #909399; text-align: center;">
            <i class="el-icon-info"></i> 管理员账号无业务动作
          </div>

        </template>
      </el-table-column>

      <el-table-column prop="id" label="用户ID" width="100" align="center"></el-table-column>
      <el-table-column prop="username" label="账号名称"></el-table-column>
      
      <el-table-column label="身份角色" width="150" align="center">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.roleType === 0" type="danger" effect="dark">系统管理员</el-tag>
          <el-tag v-else-if="scope.row.roleType === 1" type="success" plain>求职者(学生)</el-tag>
          <el-tag v-else type="warning" plain>招聘方(企业)</el-tag>
        </template>
      </el-table-column>

      <el-table-column label="账号状态" width="100" align="center">
        <template slot-scope="scope">
          <el-switch
            v-if="scope.row.roleType !== 0"
            v-model="scope.row.status"
            :active-value="1"
            :inactive-value="0"
            active-color="#13ce66"
            inactive-color="#ff4949"
            @change="changeUserStatus(scope.row)">
          </el-switch>
          <span v-else style="color: #909399; font-size: 12px;">正常</span>
        </template>
      </el-table-column>

      <el-table-column prop="createTime" label="注册时间" width="180" :formatter="formatDate"></el-table-column>

      <el-table-column label="操作" width="200" align="center" fixed="right">
        <template slot-scope="scope">
          
          <el-button 
            type="text" 
            size="small" 
            @click="toggleExpand(scope.row)">
            查看详情
          </el-button>

          <el-button 
            type="text" 
            size="small" 
            style="color: #F56C6C; margin-left: 15px;"
            @click="deleteUser(scope.row.id)"
            v-if="scope.row.roleType !== 0">
            注销
          </el-button>
          
        </template>
      </el-table-column>

    </el-table>
    <div style="margin-top: 20px; display: flex; justify-content: flex-end;">
      <el-pagination
        background
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="currentPage"
        :page-sizes="[5, 10, 15, 20]"
        :page-size="pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="userList.filter(item => !searchName || item.username.includes(searchName)).length"> 
        </el-pagination>
    </div>
  </el-card>
</template>

<script>
import axios from 'axios'

export default {
  name: 'AdminUser',
  data() {
    return {
      userList: [],
      searchName: '',
      currentPage: 1, // 当前页码
      pageSize: 10,   // 每页显示多少条
    }
  },
  mounted() {
    this.loadUsers()
  },
  methods: {
    // 1. 获取用户列表 (复用已有的 /api/user/list 接口)
    loadUsers() {
      axios.get('http://localhost:8080/api/user/list').then(res => {
        if (res.data.code === 200) {
          this.userList = res.data.data;
        }
      })
    },

    // 2. 核心联动：点击"查看详情"按钮时，用代码控制表格展开
    toggleExpand(row) {
      this.$refs.userTable.toggleRowExpansion(row);
    },

    // 3. 懒加载拉取活动数据
    handleExpand(row, expandedRows) {
      // 检查当前动作是“展开”还是“收起”
      const isExpanded = expandedRows.some(r => r.id === row.id);
      
      // 如果是展开，且还没有加载过该用户的活动记录
      if (isExpanded && !row.activities) {
        this.$set(row, 'loading', true); // 开启加载动画
        
        if (row.roleType === 1) {
          // 查学生投递记录
          axios.get(`http://localhost:8080/api/application/student/${row.id}`).then(res => {
            if(res.data.code === 200) this.$set(row, 'activities', res.data.data);
            this.$set(row, 'loading', false);
          }).catch(() => { this.$set(row, 'loading', false); });

        } else if (row.roleType === 2) {
          // 查企业收到的简历记录
          axios.get(`http://localhost:8080/api/application/company/${row.id}`).then(res => {
            if(res.data.code === 200) this.$set(row, 'activities', res.data.data);
            this.$set(row, 'loading', false);
          }).catch(() => { this.$set(row, 'loading', false); });

        } else {
          // 管理员自己不用查
          this.$set(row, 'loading', false);
        }
      }
    },

    // 4. 注销账号
    deleteUser(id) {
      this.$confirm('此操作将永久注销该账号并清除关联记录, 是否继续?', '系统警告', {
        type: 'warning'
      }).then(() => {
        axios.delete(`http://localhost:8080/api/user/${id}`).then(res => {
          if(res.data.code === 200) {
            this.$message.success('清理完毕！');
            this.loadUsers();
          }
        });
      }).catch(() => {});
    },
    // 改变用户状态
    changeUserStatus(row) {
      axios.put('http://localhost:8080/api/user/status', {
        id: row.id,
        status: row.status
      }).then(res => {
        if (res.data.code === 200) {
          this.$message.success(`已成功${row.status === 1 ? '启用' : '禁用'}账号【${row.username}】！`);
        } else {
          this.$message.error('操作失败');
          // 如果后端失败了，把前端的开关状态再弹回去
          row.status = row.status === 1 ? 0 : 1; 
        }
      }).catch(() => {
        row.status = row.status === 1 ? 0 : 1; 
      });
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
    },
    // ================= 分页专属方法 =================
    handleSizeChange(val) {
      this.pageSize = val;
      this.currentPage = 1; // 切换条数后回到第一页
    },
    handleCurrentChange(val) {
      this.currentPage = val;
      window.scrollTo({ top: 0, behavior: 'smooth' }); // 翻页后优雅地滚动回顶部
    },
  }
}
</script>

<style scoped>
/* 让展开后的表格看起来更紧凑美观一点 */
.el-table__expanded-cell {
  padding: 0 !important; 
}
</style>