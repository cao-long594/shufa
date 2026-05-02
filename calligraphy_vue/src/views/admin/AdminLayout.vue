<template>
  <div class="admin-layout">
    <!-- 侧边栏 -->
    <aside class="admin-sidebar" :class="{ collapsed: isCollapsed }">
      <div class="sidebar-header">
        <div class="logo-icon">墨</div>
        <span v-if="!isCollapsed" class="logo-text">墨韵管理</span>
      </div>
      
      <el-menu
        :default-active="activeMenu"
        :collapse="isCollapsed"
        class="sidebar-menu"
        background-color="#4a3728"
        text-color="#d4c4a8"
        active-text-color="#f5f0e6"
        router
      >
        <el-menu-item index="/admin/dashboard">
          <el-icon><DataAnalysis /></el-icon>
          <span>数据统计</span>
        </el-menu-item>
        
        <el-menu-item index="/admin/users">
          <el-icon><User /></el-icon>
          <span>用户管理</span>
        </el-menu-item>
        
        <el-menu-item index="/admin/works">
          <el-icon><Picture /></el-icon>
          <span>作品管理</span>
        </el-menu-item>
        
        <el-menu-item index="/admin/calligraphers">
          <el-icon><Avatar /></el-icon>
          <span>书法家管理</span>
        </el-menu-item>
        
        <el-menu-item index="/admin/banners">
          <el-icon><PictureFilled /></el-icon>
          <span>轮播图管理</span>
        </el-menu-item>
        
        <el-sub-menu index="forum">
          <template #title>
            <el-icon><ChatDotRound /></el-icon>
            <span>论坛管理</span>
          </template>
          <el-menu-item index="/admin/forum/categories">分类管理</el-menu-item>
          <el-menu-item index="/admin/forum/posts">帖子管理</el-menu-item>
          <el-menu-item index="/admin/forum/comments">评论管理</el-menu-item>
        </el-sub-menu>
        
        <el-menu-item index="/admin/history">
          <el-icon><Clock /></el-icon>
          <span>历史管理</span>
        </el-menu-item>
      </el-menu>
    </aside>
    
    <!-- 主内容区 -->
    <div class="admin-main">
      <!-- 顶部导航 -->
      <header class="admin-header">
        <div class="header-left">
          <el-icon class="collapse-btn" @click="toggleCollapse">
            <Fold v-if="!isCollapsed" />
            <Expand v-else />
          </el-icon>
          <el-breadcrumb separator="/">
            <el-breadcrumb-item :to="{ path: '/admin/dashboard' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item v-if="currentTitle">{{ currentTitle }}</el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        
        <div class="header-right">
          <el-dropdown @command="handleCommand">
            <div class="user-info">
              <el-avatar :size="36" :src="adminInfo?.avatar || '/images/avatar.png'" />
              <span class="username">{{ adminInfo?.nickname || '管理员' }}</span>
              <el-icon><ArrowDown /></el-icon>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">
                  <el-icon><UserFilled /></el-icon>个人中心
                </el-dropdown-item>
                <el-dropdown-item command="home">
                  <el-icon><HomeFilled /></el-icon>前往用户端
                </el-dropdown-item>
                <el-dropdown-item command="logout" divided>
                  <el-icon><SwitchButton /></el-icon>退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </header>
      
      <!-- 内容区 -->
      <main class="admin-content">
        <router-view />
      </main>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAdminStore } from '@/stores/admin'
import { ElMessageBox } from 'element-plus'

const route = useRoute()
const router = useRouter()
const adminStore = useAdminStore()

const isCollapsed = ref(false)
const adminInfo = computed(() => adminStore.adminInfo)
const activeMenu = computed(() => route.path)

const menuTitles = {
  '/admin/dashboard': '数据统计',
  '/admin/users': '用户管理',
  '/admin/works': '作品管理',
  '/admin/calligraphers': '书法家管理',
  '/admin/banners': '轮播图管理',
  '/admin/forum/categories': '分类管理',
  '/admin/forum/posts': '帖子管理',
  '/admin/forum/comments': '评论管理',
  '/admin/history': '历史管理',
  '/admin/profile': '个人中心'
}

const currentTitle = computed(() => menuTitles[route.path] || '')

const toggleCollapse = () => {
  isCollapsed.value = !isCollapsed.value
}

const handleCommand = (command) => {
  if (command === 'logout') {
    ElMessageBox.confirm('确定要退出登录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      adminStore.logout()
      router.push('/admin/login')
    })
  } else if (command === 'home') {
    router.push('/home')
  } else if (command === 'profile') {
    router.push('/admin/profile')
  }
}
</script>

<style scoped>
.admin-layout {
  display: flex;
  min-height: 100vh;
  background: #f5f0e6;
}

.admin-sidebar {
  width: 220px;
  background: linear-gradient(180deg, #4a3728 0%, #3d2d1f 100%);
  transition: width 0.3s;
  flex-shrink: 0;
  position: fixed;
  top: 0;
  left: 0;
  height: 100vh;
  z-index: 100;
  overflow-y: auto;
}

.admin-sidebar.collapsed {
  width: 64px;
}

.sidebar-header {
  height: 64px;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
  border-bottom: 1px solid rgba(212, 196, 168, 0.2);
}

.logo-icon {
  width: 40px;
  height: 40px;
  background: #c41e3a;
  color: #fff;
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 24px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 8px;
  flex-shrink: 0;
}

.logo-text {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 20px;
  color: #f5f0e6;
  letter-spacing: 2px;
}

.sidebar-menu {
  border-right: none;
}

.sidebar-menu:not(.el-menu--collapse) {
  width: 220px;
}

:deep(.el-menu-item),
:deep(.el-sub-menu__title) {
  font-family: 'ZCOOL XiaoWei', serif;
}

:deep(.el-menu-item.is-active) {
  background: rgba(196, 30, 58, 0.3) !important;
}

:deep(.el-menu-item:hover),
:deep(.el-sub-menu__title:hover) {
  background: rgba(139, 115, 85, 0.3) !important;
}

.admin-main {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  margin-left: 220px;
  transition: margin-left 0.3s;
}

.admin-sidebar.collapsed + .admin-main {
  margin-left: 64px;
}

.admin-header {
  height: 64px;
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  box-shadow: 0 2px 8px rgba(74, 55, 40, 0.1);
}

.header-left {
  display: flex;
  align-items: center;
  gap: 16px;
}

.collapse-btn {
  font-size: 20px;
  color: #4a3728;
  cursor: pointer;
  transition: color 0.3s;
}

.collapse-btn:hover {
  color: #c41e3a;
}

:deep(.el-breadcrumb__inner) {
  font-family: 'ZCOOL XiaoWei', serif;
  color: #8b7355;
}

:deep(.el-breadcrumb__inner.is-link:hover) {
  color: #c41e3a;
}

.header-right {
  display: flex;
  align-items: center;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  padding: 8px 12px;
  border-radius: 8px;
  transition: background 0.3s;
}

.user-info:hover {
  background: #f5f0e6;
}

.username {
  font-family: 'ZCOOL XiaoWei', serif;
  color: #4a3728;
}

.admin-content {
  flex: 1;
  padding: 24px;
  overflow-y: auto;
}
</style>
