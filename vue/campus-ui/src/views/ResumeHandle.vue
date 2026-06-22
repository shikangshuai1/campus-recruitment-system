<template>
  <el-card shadow="hover">
    <div slot="header" class="clearfix">
      <span><b>企业收件箱 - 简历处理</b></span>
    </div>
    
    <el-table :data="tableData" border stripe style="width: 100%">
      <el-table-column label="应聘职位" min-width="150">
        <template slot-scope="scope">
          <span v-if="scope.row.jobTitle" style="font-weight: bold;">
            {{ scope.row.jobTitle }}
          </span>
          <el-tag v-else type="info" size="small" effect="plain">
            <i class="el-icon-delete"></i> 该职位已下架
          </el-tag>
        </template>
      </el-table-column>      <el-table-column prop="studentName" label="投递人姓名" width="120" align="center"></el-table-column>
      <el-table-column prop="applyTime" label="投递时间" width="180" align="center" :formatter="formatDate"></el-table-column>
      
      <el-table-column prop="status" label="当前状态" width="120" align="center">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status === 0" type="info">未查看</el-tag>
          <el-tag v-else-if="scope.row.status === 1" type="primary">已查看</el-tag>
          <el-tag v-else-if="scope.row.status === 2" type="warning">已发邀请(待确认)</el-tag>
          <el-tag v-else-if="scope.row.status === 4" type="success" effect="dark">✅ 学生已同意</el-tag>
          <el-tag v-else type="danger">已婉拒</el-tag>
        </template>
      </el-table-column>
      <!-- :disabled="scope.row.status !== 0"
      :disabled="scope.row.status >= 2" -->
      <el-table-column label="HR操作" align="center" min-width="300">
        <template slot-scope="scope">
          <el-button size="mini" type="info" icon="el-icon-view" plain @click="viewResume(scope.row.studentId)">查看简历</el-button>
          <el-button :disabled="!scope.row.jobTitle || scope.row.status !== 0" size="mini" type="primary" plain @click="changeStatus(scope.row.id, 1)" >标记已阅</el-button>
          <el-button :disabled="!scope.row.jobTitle || scope.row.status >= 2" size="mini" type="warning" @click="changeStatus(scope.row.id, 2)" >邀请面试</el-button>
          <el-button :disabled="!scope.row.jobTitle || scope.row.status >= 2" size="mini" type="danger" @click="changeStatus(scope.row.id, 3)" >婉拒</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog title="求职者简历预览" :visible.sync="resumeDialogVisible" width="600px">
      <div v-if="!resumeData.basic.realName" style="text-align: center; color: #909399; padding: 30px;">
        <i class="el-icon-warning-outline" style="font-size: 40px; margin-bottom: 10px;"></i><br/>
        该求职者尚未完善在线简历
      </div>
      
      <div v-else class="resume-preview">
        <h4><i class="el-icon-user"></i> 基本信息</h4>
        <el-descriptions :column="2" border size="small">
          <el-descriptions-item label="真实姓名">{{ resumeData.basic.realName }}</el-descriptions-item>
          <el-descriptions-item label="性别">{{ resumeData.basic.gender }}</el-descriptions-item>
          <el-descriptions-item label="联系电话">{{ resumeData.basic.phone }}</el-descriptions-item>
          <el-descriptions-item label="联系邮箱">{{ resumeData.basic.email }}</el-descriptions-item>
        </el-descriptions>

        <el-divider></el-divider>

        <h4><i class="el-icon-reading"></i> 教育经历</h4>
        <el-timeline v-if="resumeData.eduList.length > 0" style="margin-top: 15px;">
          <el-timeline-item v-for="edu in resumeData.eduList" :key="edu.id" :timestamp="edu.startTime + ' 年至 ' + edu.endTime + ' 年'" type="success">
            <b>{{ edu.schoolName }}</b> <span style="color: #666;">| {{ edu.degree }} | {{ edu.major }}</span>
          </el-timeline-item>
        </el-timeline>
        <div v-else style="color: #999; font-size: 13px;">暂无教育经历</div>

        <el-divider></el-divider>

        <h4><i class="el-icon-suitcase"></i> 项目经验</h4>
        <el-timeline v-if="resumeData.projectList.length > 0" style="margin-top: 15px;">
          <el-timeline-item v-for="proj in resumeData.projectList" :key="proj.id" :timestamp="proj.projectName" type="warning">
            <b>担任角色：{{ proj.role }}</b>
            <p style="white-space: pre-wrap; color: #666; font-size: 13px; margin-top: 8px;">{{ proj.description }}</p>
          </el-timeline-item>
        </el-timeline>
        <div v-else style="color: #999; font-size: 13px;">暂无项目经验</div>
      </div>
      <el-divider><i class="el-icon-trophy"></i> 获奖与荣誉</el-divider>
        
        <div style="padding: 0 20px;">
          <el-timeline v-if="resumeData && resumeData.awardList && resumeData.awardList.length > 0">
            <el-timeline-item 
              v-for="(award, index) in resumeData.awardList" 
              :key="index" 
              :timestamp="award.awardTime" 
              placement="top"
              type="primary"
              size="large">
              <el-card shadow="hover">
                <h4 style="margin-top: 0; color: #409EFF;">{{ award.awardName }}</h4>
                <p style="color: #666; line-height: 1.6;">{{ award.description }}</p>
              </el-card>
            </el-timeline-item>
          </el-timeline>
          
          <el-empty v-else description="该求职者十分低调，暂未填写获奖经历" :image-size="80"></el-empty>
        </div>
      <span slot="footer" class="dialog-footer">
        <el-button type="primary" @click="resumeDialogVisible = false">阅毕关闭</el-button>
      </span>
    </el-dialog>

  </el-card>
</template>

<script>
import axios from 'axios'

export default {
  name: 'ResumeHandle',
  data() {
    return {
      tableData: [],
      currentUser: {},
      resumeDetail: {},
      
      // 简历预览相关数据
      resumeDialogVisible: false,
      resumeData: {
        basic: {},
        eduList: [],
        projectList: []
      }
    }
  },
  mounted() {
    this.currentUser = JSON.parse(localStorage.getItem('user') || '{}');
    if (this.currentUser.roleType === 2) this.fetchApplications();
  },
  methods: {
    // 拉取收件箱列表
    fetchApplications() {
      axios.get(`http://localhost:8080/api/application/company/${this.currentUser.id}`)
        .then(res => { if (res.data.code === 200) this.tableData = res.data.data; });
    },
    // 修改简历状态
    changeStatus(appId, newStatus) {
      axios.post('http://localhost:8080/api/application/status', { id: appId, status: newStatus })
        .then(res => {
          if (res.data.code === 200) {
            this.$message.success('状态已更新');
            this.fetchApplications();
          }
        });
    },
    
    // 👉 核心魔法：查看简历按钮点击事件
    viewResume(studentId) {
      // 1. 先把旧数据清空，防止闪烁
      this.resumeData = { basic: {}, eduList: [], projectList: [], awardList: [] };
      // 2. 弹开对话框
      this.resumeDialogVisible = true;
      
      // 3. 并发三个请求，分别去查这个学生的基本信息、教育、项目
      axios.get(`http://localhost:8080/api/profile/${studentId}`).then(res => {
        if (res.data.code === 200 && res.data.data) this.resumeData.basic = res.data.data;
      });
      axios.get(`http://localhost:8080/api/resume/edu/${studentId}`).then(res => {
        if (res.data.code === 200) this.resumeData.eduList = res.data.data;
      });
      axios.get(`http://localhost:8080/api/resume/project/${studentId}`).then(res => {
        if (res.data.code === 200) this.resumeData.projectList = res.data.data;
      });
      // 第四个请求：去查这个学生的获奖与荣誉
      axios.get(`http://localhost:8080/api/award/list/${studentId}`).then(res => {
        if (res.data.code === 200) this.resumeData.awardList = res.data.data;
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
  }
}
</script>

<style scoped>
.resume-preview h4 {
  margin: 0 0 10px 0;
  color: #303133;
}
.el-divider {
  margin: 20px 0;
}
</style>