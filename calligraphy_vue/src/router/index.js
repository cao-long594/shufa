import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    redirect: '/home'
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/Register.vue')
  },
  {
    path: '/home',
    name: 'Home',
    component: () => import('@/views/Home.vue')
  },
  {
    path: '/list',
    name: 'CalligraphyList',
    component: () => import('@/views/CalligraphyList.vue')
  },
  {
    path: '/detail/:id',
    name: 'CalligraphyDetail',
    component: () => import('@/views/CalligraphyDetail.vue')
  },
  {
    path: '/profile',
    name: 'Profile',
    component: () => import('@/views/Profile.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/masters',
    name: 'MasterList',
    component: () => import('@/views/MasterList.vue')
  },
  {
    path: '/master/:id',
    name: 'MasterDetail',
    component: () => import('@/views/MasterDetail.vue')
  },
  {
    path: '/forum',
    name: 'ForumList',
    component: () => import('@/views/ForumList.vue')
  },
  {
    path: '/forum/:id',
    name: 'ForumDetail',
    component: () => import('@/views/ForumDetail.vue')
  },
  {
    path: '/history',
    name: 'History',
    component: () => import('@/views/History.vue')
  },
  {
    path: '/ai-assistant',
    name: 'AiAssistant',
    component: () => import('@/views/AiAssistant.vue')
  },
  // ========== 管理员端路由 ==========
  {
    path: '/admin/login',
    name: 'AdminLogin',
    component: () => import('@/views/admin/AdminLogin.vue')
  },
  {
    path: '/admin',
    component: () => import('@/views/admin/AdminLayout.vue'),
    meta: { requiresAdminAuth: true },
    children: [
      {
        path: '',
        redirect: '/admin/dashboard'
      },
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/admin/Dashboard.vue')
      },
      {
        path: 'users',
        name: 'UserManage',
        component: () => import('@/views/admin/UserManage.vue')
      },
      {
        path: 'works',
        name: 'WorkManage',
        component: () => import('@/views/admin/WorkManage.vue')
      },
      {
        path: 'calligraphers',
        name: 'CalligrapherManage',
        component: () => import('@/views/admin/CalligrapherManage.vue')
      },
      {
        path: 'banners',
        name: 'BannerManage',
        component: () => import('@/views/admin/BannerManage.vue')
      },
      {
        path: 'forum/categories',
        name: 'ForumCategoryManage',
        component: () => import('@/views/admin/ForumCategoryManage.vue')
      },
      {
        path: 'forum/posts',
        name: 'ForumPostManage',
        component: () => import('@/views/admin/ForumPostManage.vue')
      },
      {
        path: 'forum/comments',
        name: 'ForumCommentManage',
        component: () => import('@/views/admin/ForumCommentManage.vue')
      },
      {
        path: 'history',
        name: 'HistoryManage',
        component: () => import('@/views/admin/HistoryManage.vue')
      },
      {
        path: 'profile',
        name: 'AdminProfile',
        component: () => import('@/views/admin/AdminProfile.vue')
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  // 用户端登录验证
  const token = localStorage.getItem('token')
  if (to.meta.requiresAuth && !token) {
    next('/login')
    return
  }
  
  // 管理员端登录验证
  const adminToken = localStorage.getItem('adminToken')
  if (to.meta.requiresAdminAuth && !adminToken) {
    next('/admin/login')
    return
  }
  
  next()
})

export default router
