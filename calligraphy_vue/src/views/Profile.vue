<template>
  <div class="profile-page">
    <NavHeader />
    
    <main class="main-content">
      <div class="page-header">
        <h1 class="page-title">个人中心</h1>
        <p class="page-subtitle">管理您的账户信息和收藏作品</p>
      </div>
      
      <div class="profile-container">
        <el-tabs v-model="activeTab" class="profile-tabs">
          <el-tab-pane label="个人信息" name="info">
            <UserProfile />
          </el-tab-pane>
          
          <el-tab-pane label="我的收藏" name="collect">
            <CollectList />
          </el-tab-pane>
        </el-tabs>
      </div>
    </main>
    
    <PageFooter />
  </div>
</template>

<script setup>
import { ref } from 'vue'
import NavHeader from '@/components/NavHeader.vue'
import UserProfile from '@/components/UserProfile.vue'
import CollectList from '@/components/CollectList.vue'
import PageFooter from '@/components/PageFooter.vue'

const activeTab = ref('info')
</script>

<style scoped>
.profile-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #f5f0e6 0%, #e8dcc8 100%);
}

.main-content {
  max-width: 1000px;
  margin: 0 auto;
  padding: 100px 20px 40px;
}

.page-header {
  text-align: center;
  margin-bottom: 40px;
}

.page-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 48px;
  color: #4a3728;
  margin-bottom: 12px;
  letter-spacing: 8px;
}

.page-subtitle {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 18px;
  color: #8b7355;
}

.profile-container {
  background: transparent;
}

.profile-tabs :deep(.el-tabs__header) {
  margin-bottom: 30px;
}

.profile-tabs :deep(.el-tabs__nav-wrap::after) {
  background: #d4c4a8;
}

.profile-tabs :deep(.el-tabs__item) {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 18px;
  color: #8b7355;
  padding: 0 30px;
}

.profile-tabs :deep(.el-tabs__item.is-active) {
  color: #4a3728;
}

.profile-tabs :deep(.el-tabs__active-bar) {
  background: #c41e3a;
}
</style>
