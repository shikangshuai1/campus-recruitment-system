<template>
  
  <div class="job-list-container">
    <el-card shadow="hover">
      <div slot="header" class="clearfix">
        <span><b>最新职位大厅</b></span>
      </div>
      <div style="margin-bottom: 20px; display: flex; gap: 10px;">
      <el-input 
        v-model="searchQuery.companyName" 
        placeholder="请输入企业名称搜索" 
        prefix-icon="el-icon-search"
        style="width: 250px;"
        clearable
        @clear="loadJobs" 
        @keyup.enter.native="loadJobs">
      </el-input>
      <el-button type="primary" icon="el-icon-search" @click="loadJobs">搜 索</el-button>
    </div>
      <el-table :data="tableData.slice((currentPage - 1) * pageSize, currentPage * pageSize)" border stripe style="width: 100%">
        <el-table-column prop="jobTitle" label="职位名称" width="180"></el-table-column>
        <el-table-column prop="companyName" label="发布企业" width="180" align="center">
          <template slot-scope="scope">
            <el-tag type="success" plain size="small" v-if="scope.row.companyName">
              <i class="el-icon-office-building"></i> {{ scope.row.companyName }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="jobType" label="类型" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="scope.row.jobType === '全职' ? 'primary' : 'warning'">{{ scope.row.jobType }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="salaryRange" label="薪资范围" width="150" align="center"></el-table-column>
        <el-table-column prop="location" label="工作地点" width="150" align="center"></el-table-column>
        <el-table-column prop="requirement" label="职位要求"></el-table-column>
        
       <el-table-column label="操作" width="220" align="center" fixed="right">
          <template slot-scope="scope">
            
            <template v-if="currentUser.roleType === 1">
              <el-button type="info" size="mini" plain icon="el-icon-office-building" @click="viewCompany(scope.row.companyId)">企业详情</el-button>
              <el-button type="success" size="mini" @click="applyJob(scope.row)">投递简历</el-button>
            </template>

            <template v-else-if="currentUser.roleType === 2">
              <el-button 
                v-if="scope.row.companyId === currentUser.id" 
                type="danger" 
                size="mini" 
                icon="el-icon-delete" 
                plain 
                @click="deleteMyJob(scope.row.id, scope.row.jobTitle)">
                下架职位
              </el-button>
              <span v-else style="color: #909399; font-size: 12px;">其他企业职位</span>
            </template>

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
          :total="tableData.length"> </el-pagination>
      </div>
    </el-card>

    <el-dialog title="🏢 企业详细名片" :visible.sync="companyDialogVisible" width="600px">
  
  <div v-if="companyInfo && companyInfo.companyName" style="line-height: 2;">
    <el-descriptions :column="1" border size="medium">
      <el-descriptions-item label="企业/HR名称">
        <el-tag size="small">{{ companyInfo.companyName }}</el-tag>
      </el-descriptions-item>
      <el-descriptions-item label="所属行业">
        {{ companyInfo.industry || '暂无信息' }}
      </el-descriptions-item>
      <el-descriptions-item label="企业规模">
        <el-tag type="info" size="small" v-if="companyInfo.scale">{{ companyInfo.scale }}</el-tag>
        <span v-else>暂无信息</span>
      </el-descriptions-item>
      <el-descriptions-item label="详细地址">
        <i class="el-icon-location-information"></i> {{ companyInfo.address || '暂无信息' }}
      </el-descriptions-item>
      <el-descriptions-item label="联系电话">
        <i class="el-icon-phone-outline"></i> {{ companyInfo.contactPhone || '未填写' }}
      </el-descriptions-item>
      <el-descriptions-item label="官方邮箱">
        <i class="el-icon-message"></i> {{ companyInfo.email || '未填写' }}
      </el-descriptions-item>
      <el-descriptions-item label="企业简介">
        <div style="line-height: 1.6; color: #666; max-height: 150px; overflow-y: auto;">
          {{ companyInfo.description || '这家企业很低调，暂未填写简介。' }}
        </div>
      </el-descriptions-item>
    </el-descriptions>
  </div>

  <div v-else style="text-align: center; color: #909399; padding: 30px;">
    <i class="el-icon-warning-outline" style="font-size: 40px; margin-bottom: 10px;"></i>
    <br/>该企业/HR 尚未完善详细资料
  </div>

  <span slot="footer" class="dialog-footer">
    <el-button type="primary" @click="companyDialogVisible = false">关 闭</el-button>
  </span>
</el-dialog>

  </div>
  
</template>

<script>
import axios from 'axios'

export default {
  name: 'JobList',
  data() {
    return {
      tableData: [],
      currentUser: {},
      
      // 👇 新增的弹窗控制变量和数据源
      companyDialogVisible: false,
      companyInfo: {},
      // 👇 新增分页控制变量
      currentPage: 1, // 默认打开第 1 页
      pageSize: 10,   // 默认每页显示 10 条数据
      searchQuery: {
        companyName: '' // 用来绑定搜索框的值
      },
      jobList: []
    }
  },
  mounted() {
    this.currentUser = JSON.parse(localStorage.getItem('user') || '{}');
    this.fetchJobs();
  },
  methods: {
    // 拉取职位列表
    fetchJobs() {
      axios.get('http://localhost:8080/api/jobs/list/active').then(res => {
        if(res.data.code === 200) this.tableData = res.data.data;
      });
    },

    // 投递简历
    applyJob(row) {
      this.$confirm(`确认向【${row.jobTitle}】投递简历吗？`, '投递确认', {
        confirmButtonText: '确定投递',
        cancelButtonText: '取消',
        type: 'info'
      }).then(() => {
        const applyData = {
          studentId: this.currentUser.id,
          jobId: row.id,
          companyId: row.companyId
        };
        
        axios.post('http://localhost:8080/api/application/apply', applyData)
          .then(res => {
            if (res.data.code === 200) {
              this.$message.success(res.data.message);
            } else {
              this.$message.warning(res.data.message); // 重复投递会在这里提示
            }
          });
      }).catch(() => {});
    },

    // 查看企业详情
    viewCompany(companyId) {
      if (!companyId) {
        return this.$message.error('由于历史数据原因，该职位暂未绑定企业联系人ID');
      }
      
      // 1. 先清空上一次看的数据
      this.companyInfo = {};
      
      // 2. 借用复用之前写好的 profile 接口
      axios.get(`http://localhost:8080/api/user/companyInfo/${companyId}`).then(res => {
        if (res.data.code === 200 && res.data.data) {
          this.companyInfo = res.data.data; 
        } else {
          this.companyInfo = {};
        }
        // 3. 弹开面板
        this.companyDialogVisible = true;
      });
    },
    //HR下架自己的职位
    deleteMyJob(jobId, jobTitle) {
      this.$confirm(`确定要下架【${jobTitle}】吗？下架后学生将无法在职位大厅看到该岗位。`, '下架确认', {
        type: 'warning',
        confirmButtonText: '确定下架',
        cancelButtonText: '取消'
      }).then(() => {
        axios.delete(`http://localhost:8080/api/jobs/del/${jobId}`).then(res => {
          if (res.data.code === 200) {
            this.$message.success('职位已成功下架！');
            this.fetchJobs(); // 重新拉取最新列表，刷新页面
          } else {
            this.$message.error(res.data.message || '操作失败');
          }
        });
      }).catch(() => {});
    },
    // ================= 分页专属方法 =================
    // 改变每页显示多少条
    handleSizeChange(val) {
      this.pageSize = val;
      this.currentPage = 1; // 每次改变条数，都强制回到第一页
    },
    // 翻页（点击第几页）
    handleCurrentChange(val) {
      this.currentPage = val;
      // 可选体验优化：翻页后自动让页面滚动到最上面
      window.scrollTo({ top: 0, behavior: 'smooth' });
    },
    // 获取职位列表的方法
    // 获取职位列表的方法
    loadJobs() {
      // 👇 完美拼接后的真实地址！
      axios.get('http://localhost:8080/api/jobs/list/active', {
        params: {
          companyName: this.searchQuery.companyName 
        }
      }).then(res => {
        if (res.data.code === 200) {
          this.tableData = res.data.data;
        }
      });
    },
  }
}
</script>

<style scoped>
/* 稍微优化一下弹窗内部的边距 */
.el-dialog__body {
  padding: 20px 30px;
}
</style>