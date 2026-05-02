<template>
  <header class="nav-header">
    <div class="header-content">
      <div class="logo" @click="router.push('/home')">
        <span class="logo-icon">墨</span>
        <span class="logo-text">墨韵书法鉴赏</span>
      </div>
      
      <nav class="nav-menu">
        <router-link to="/home" class="nav-item">首页</router-link>
        <router-link to="/list" class="nav-item">书法作品</router-link>
        <router-link to="/masters" class="nav-item">书法名家</router-link>
        <router-link to="/history" class="nav-item">书法历史</router-link>
        <router-link to="/forum" class="nav-item">书法论坛</router-link>
        <router-link to="/ai-assistant" class="nav-item ai-nav">
          <el-icon><ChatDotRound /></el-icon>
          AI助手
        </router-link>
      </nav>
      
      <div class="user-area">
        <template v-if="userStore.isLoggedIn">
          <el-dropdown @command="handleCommand">
            <div class="user-info">
              <el-avatar :src="userStore.userInfo?.avatar" :size="36" />
              <span class="username">{{ userStore.userInfo?.nickname }}</span>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">个人中心</el-dropdown-item>
                <el-dropdown-item command="logout" divided>退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </template>
        <template v-else>
          <el-button class="vintage-btn" @click="router.push('/login')">登录</el-button>
          <el-button class="register-btn" @click="router.push('/register')">注册</el-button>
        </template>
      </div>
    </div>
  </header>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'
import { ChatDotRound } from '@element-plus/icons-vue'

const router = useRouter()
const userStore = useUserStore()

const handleCommand = (command) => {
  if (command === 'profile') {
    router.push('/profile')
  } else if (command === 'logout') {
    userStore.logout()
    ElMessage.success('已退出登录')
    router.push('/home')
  }
}
</script>

<style scoped>
.nav-header {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  height: 70px;
  background: linear-gradient(135deg, #4a3728 0%, #6b5344 100%);
  box-shadow: 0 2px 12px rgba(74, 55, 40, 0.3);
  z-index: 1000;
}

.header-content {
  max-width: 1400px;
  margin: 0 auto;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 40px;
}

.logo {
  display: flex;
  align-items: center;
  cursor: pointer;
  gap: 12px;
}

.logo-icon {
  width: 45px;
  height: 45px;
  background: #c41e3a;
  color: #fff;
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 28px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 6px;
  box-shadow: 2px 2px 8px rgba(0, 0, 0, 0.3);
}

.logo-text {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 26px;
  color: #f5f0e6;
  letter-spacing: 4px;
}

.nav-menu {
  display: flex;
  gap: 40px;
}

.nav-item {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 18px;
  color: #e8dcc8;
  text-decoration: none;
  padding: 8px 16px;
  border-radius: 4px;
  transition: all 0.3s ease;
}

.nav-item:hover,
.nav-item.router-link-active {
  color: #fff;
  background: rgba(255, 255, 255, 0.1);
}

.nav-item.ai-nav {
  display: flex;
  align-items: center;
  gap: 4px;
}

.user-area {
  display: flex;
  align-items: center;
  gap: 16px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 10px;
  cursor: pointer;
  padding: 6px 12px;
  border-radius: 20px;
  transition: background 0.3s;
}

.user-info:hover {
  background: rgba(255, 255, 255, 0.1);
}

.username {
  color: #f5f0e6;
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 16px;
}

.register-btn {
  background: transparent;
  border: 1px solid #e8dcc8;
  color: #e8dcc8;
  font-family: 'ZCOOL XiaoWei', serif;
}

.register-btn:hover {
  background: rgba(255, 255, 255, 0.1);
  border-color: #fff;
  color: #fff;
}
</style>
