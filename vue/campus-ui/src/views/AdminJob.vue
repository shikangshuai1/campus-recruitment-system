<template>
  <div class="admin-job-container">
    <el-card shadow="never">
      <div slot="header" class="clearfix">
        <i class="el-icon-s-order"></i> <b>全站职位监控中心</b>
      </div>

      <div style="margin-bottom: 20px;">
        <el-input 
          v-model="searchKeyword" 
          placeholder="输入企业名称,职位，工作地点进行快速检索..." 
          prefix-icon="el-icon-search" 
          clearable
          @keyup.enter.native="loadAllJobs"
          @clear="loadAllJobs"
          style="width: 350px;">
        </el-input>
        <el-button type="primary" icon="el-icon-search" @click="loadAllJobs" style="margin-left: 10px;">搜 索</el-button>
      </div>

      <el-table :data="jobList.slice((currentPage - 1) * pageSize, currentPage * pageSize)" border stripe @expand-change="handleExpand">
        <el-table-column prop="id" label="职位ID" width="80" align="center"></el-table-column>
        <el-table-column prop="jobTitle" label="发布职位名称" min-width="180"></el-table-column>
        <el-table-column prop="companyName" label="发布企业/HR" width="180" align="center">
          <template slot-scope="scope">
            <el-tag type="success" plain size="small" v-if="scope.row.companyName">
              <i class="el-icon-office-building"></i> {{ scope.row.companyName }}
            </el-tag>
            <span v-else style="color: #909399; font-size: 12px;">未知企业</span>
          </template>
        </el-table-column>
        <el-table-column prop="jobType" label="性质" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="scope.row.jobType === '实习' ? 'warning' : 'success'">
              {{ scope.row.jobType }}
            </el-tag>
          </template>
        </el-table-column>
        
        <el-table-column prop="salaryRange" label="薪资待遇" width="150" align="center"></el-table-column>
        <el-table-column prop="location" label="工作地点" width="150" align="center"></el-table-column>
        
        <el-table-column prop="companyId" label="发布企业ID" width="100" align="center"></el-table-column>

        <el-table-column label="管理员操作" width="220" align="center" fixed="right">
          <template slot-scope="scope">
            <el-button 
              type="info" 
              size="mini" 
              plain
              icon="el-icon-office-building"
              @click="viewCompany(scope.row.companyId)">
              企业详情
            </el-button>

            <el-button 
              type="danger" 
              size="mini" 
              icon="el-icon-delete"
              plain
              @click="deleteJob(scope.row.id, scope.row.jobTitle)">
              违规下架
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <div v-if="jobList.length === 0 && !loading" style="text-align: center; color: #909399; padding: 30px;">
        当前平台暂无任何企业发布职位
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
    <div style="margin-top: 20px; display: flex; justify-content: flex-end;">
      <el-pagination
        background
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="currentPage"
        :page-sizes="[5, 10, 15, 20]"
        :page-size="pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="jobList.length"> 
        </el-pagination>
    </div>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'AdminJob',
  data() {
    return {
      jobList: [],
      loading: false,
      searchKeyword: '',
      
      companyDialogVisible: false,
      companyInfo: {},
      currentPage: 1, // 当前页码
      pageSize: 10,   // 每页显示多少条
    }
  },
  
  mounted() {
    this.loadAllJobs();
  },
  methods: {
    // 获取全站职位
    loadAllJobs() {
      this.loading = true;
      axios.get('http://localhost:8080/api/jobs/list',{params: {
          // 这里假设你的搜索框绑定的变量叫 searchQuery.companyName
          // (如果你的变量叫别的，比如 keyword，这里就换成 this.keyword)
         keyword: this.searchKeyword
      }
        }).then(res => {
        if (res.data.code === 200) {
          this.jobList = res.data.data;
        }
        this.loading = false;
      }).catch(() => { this.loading = false; })
    },
    // 强制下架(删除)职位
    deleteJob(id, title) {
      this.$confirm(`此操作将强制下架【${title}】该职位, 且不可恢复。是否继续?`, '系统警告', {
        type: 'warning',
        confirmButtonText: '强制下架',
        cancelButtonText: '取消'
      }).then(() => {
        // 👉 注意看这里的地址，必须是 /api/jobs/del ！！！
        axios.delete(`http://localhost:8080/api/jobs/del/${id}`).then(res => {
          if (res.data.code === 200) {
            this.$message.success('该职位已被成功强制下架！');
            this.loadAllJobs(); // 刷新列表
          } else {
            // 如果后端返回了失败，直接把后端的失败原因弹出来
            this.$message.error('后端拒绝下架: ' + (res.data.message || '未知错误'));
          }
        }).catch(err => {
          // 如果网络断了或者跨域了，把红色错误弹到屏幕上！
          this.$message.error('请求崩溃啦！请按 F12 打开控制台查看红字报错！');
          console.error("具体的错误信息：", err);
        });
      }).catch(() => {
        this.$message.info('已取消下架');
      });
    },

    // 查看企业详情名片
    viewCompany(companyId) {
      // 1. 先把旧数据清空，防止点开时闪烁上一个人的信息
      this.companyInfo = {}; 
      
      // 2. 打开弹窗
      this.companyDialogVisible = true;
      
      //  3. 派发请求去咱们刚写的企业专属接口拿数据！
      axios.get(`http://localhost:8080/api/user/companyInfo/${companyId}`).then(res => {
        if (res.data.code === 200 && res.data.data) {
          // 拿到数据，完美赋值！弹窗会瞬间变成豪华版
          this.companyInfo = res.data.data; 
        } else {
          // 如果后端没查到（比如真的是个空壳账号），就保持空对象，展示兜底提示
          this.companyInfo = {};
        }
      });
    },
    // ================= 分页专属方法 =================
    handleSizeChange(val) {
      this.pageSize = val;
      this.currentPage = 1; // 切换条数后回到第一页
    },
    handleCurrentChange(val) {
      this.currentPage = val;
      window.scrollTo({ top: 0, behavior: 'smooth' }); // 翻页后优雅地滚动回顶部
    }
  }
}
</script>

