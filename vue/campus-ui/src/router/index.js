import Vue from 'vue'
import VueRouter from 'vue-router'
import Login from '../views/Login.vue'
import Register from '../views/Register.vue'
import Home from '../views/Home.vue'
import JobList from '../views/JobList.vue'  
import Profile from '../views/Profile.vue'
import JobAdd from '../views/JobAdd.vue'
import UserList from '../views/UserList.vue'
import ResumeHandle from '../views/ResumeHandle.vue' // 引入收件箱组件
import MyApplyList from '../views/MyApplyList.vue' // 引入我的申请列表组件
import AdminUser from '@/views/AdminUser.vue'
import AdminJob from '@/views/AdminJob.vue'
Vue.use(VueRouter)

const routes = [
  { path: '/', redirect: '/login' }, // 默认打开直接跳到登录页
  { path: '/login', component: Login },
  { path: '/register', component: Register },
  { path: '/home', component: Home ,
    redirect: '/home/jobs', // 默认打开主页时显示职位列表`
    children: [
      { path: 'jobs', component: JobList },
      { path: 'profile', component: Profile },
      { path: 'job-add', component: JobAdd },
      { path: 'users', component: UserList } ,
      { path: 'resume', component: ResumeHandle },// 增加收件箱路由
      { path: 'my-apps', component: MyApplyList }, // 增加我的投递路由
      { path: 'admin-user', name: 'AdminUser',component: () => import('../views/AdminUser.vue') }, // 增加管理员用户管理路由
      {
        path: 'job-list',  // 注意：这个路径必须和你 Home.vue 里管理员菜单写的 index 一致
        name: 'AdminJob',
        component: () => import('../views/AdminJob.vue')
      },
      {
        path: 'company-profile',
        name: 'CompanyProfile',
        component: () => import('../views/CompanyProfile.vue')
      }
    ]
  }
]

const router = new VueRouter({
  mode: 'history',
  routes
})

export default router