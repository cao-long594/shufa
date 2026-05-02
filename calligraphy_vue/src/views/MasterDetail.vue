<template>
  <div class="master-detail-page">
    <NavHeader />
    
    <main class="main-content" v-loading="loading">
      <template v-if="master">
        <!-- 书法家信息头部 -->
        <div class="master-header">
          <div class="header-bg"></div>
          <div class="header-content">
            <div class="avatar-section">
              <el-avatar :size="150" :src="master.avatar">
                {{ master.name.charAt(0) }}
              </el-avatar>
              <div class="title-badge">{{ master.title }}</div>
            </div>
            
            <div class="info-section">
              <h1 class="master-name">{{ master.name }}</h1>
              <div class="master-meta">
                <span class="meta-item">
                  <el-icon><Calendar /></el-icon>
                  {{ master.dynasty }}
                </span>
                <span class="meta-item">
                  <el-icon><Clock /></el-icon>
                  {{ master.birthYear }} - {{ master.deathYear }}
                </span>
              </div>
              <div class="style-tags">
                <span class="tag-label">擅长书体：</span>
                <el-tag 
                  v-for="style in master.styles" 
                  :key="style"
                  type="warning"
                >
                  {{ style }}
                </el-tag>
              </div>
            </div>
          </div>
        </div>
        
        <!-- 详细内容 -->
        <div class="detail-container">
          <div class="detail-main">
            <!-- 生平简介 -->
            <div class="info-card">
              <h2 class="card-title">
                <el-icon><Document /></el-icon>
                生平简介
              </h2>
              <p class="intro-text">{{ master.introduction }}</p>
            </div>
            
            <!-- 艺术成就 -->
            <div class="info-card">
              <h2 class="card-title">
                <el-icon><Trophy /></el-icon>
                艺术成就
              </h2>
              <ul class="achievement-list">
                <li v-for="(item, index) in master.achievements" :key="index">
                  <el-icon><Check /></el-icon>
                  {{ item }}
                </li>
              </ul>
            </div>
            
            <!-- 代表作品 -->
            <div class="info-card works-card">
              <h2 class="card-title">
                <el-icon><Picture /></el-icon>
                代表作品
                <span class="works-count">共 {{ master.works?.length || 0 }} 件</span>
              </h2>
              
              <div v-if="master.works && master.works.length > 0" class="works-grid">
                <div 
                  v-for="work in master.works" 
                  :key="work.id" 
                  class="work-item"
                  @click="goWorkDetail(work.id)"
                >
                  <div class="work-image">
                    <img :src="work.thumbnail" :alt="work.title" />
                    <div class="work-overlay">
                      <span>查看详情</span>
                    </div>
                  </div>
                  <div class="work-info">
                    <h4 class="work-title">{{ work.title }}</h4>
                    <div class="work-meta">
                      <span class="style">{{ work.style }}</span>
                      <span class="time">{{ work.createTime }}</span>
                    </div>
                  </div>
                </div>
              </div>
              
              <el-empty v-else description="暂无收录作品" />
            </div>
          </div>
          
          <!-- 侧边栏 -->
          <div class="detail-sidebar">
            <!-- 名言 -->
            <div class="sidebar-card quote-card">
              <div class="quote-icon">❝</div>
              <p class="quote-text">{{ master.quote }}</p>
              <div class="quote-author">—— {{ master.name }}</div>
            </div>
            
            <!-- 其他书法家 -->
            <div class="sidebar-card">
              <h3 class="sidebar-title">其他书法家</h3>
              <div class="other-masters">
                <div 
                  v-for="item in otherMasters" 
                  :key="item.id" 
                  class="other-master-item"
                  @click="goMasterDetail(item.id)"
                >
                  <el-avatar :size="40" :src="item.avatar">
                    {{ item.name.charAt(0) }}
                  </el-avatar>
                  <div class="other-info">
                    <span class="other-name">{{ item.name }}</span>
                    <span class="other-dynasty">{{ item.dynasty }}</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        
        <!-- 返回按钮 -->
        <div class="back-section">
          <el-button @click="$router.push('/masters')">
            <el-icon><ArrowLeft /></el-icon>
            返回书法家列表
          </el-button>
        </div>
      </template>
    </main>
    
    <PageFooter />
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { Calendar, Clock, Document, Trophy, Check, Picture, ArrowLeft } from '@element-plus/icons-vue'
import NavHeader from '@/components/NavHeader.vue'
import PageFooter from '@/components/PageFooter.vue'
import { getCalligrapherDetail, getCalligrapherList } from '@/api'

const route = useRoute()
const router = useRouter()
const loading = ref(false)
const master = ref(null)
const otherMasters = ref([])

const fetchData = async (id) => {
  loading.value = true
  try {
    const res = await getCalligrapherDetail(id)
    if (res.code === 200) {
      const data = res.data
      // 处理styles字段，后端返回的是数组或逗号分隔的字符串
      if (data.styles && typeof data.styles === 'string') {
        data.styles = data.styles.split(',')
      }
      // 处理achievements字段，后端返回的是JSON字符串
      if (data.achievements && typeof data.achievements === 'string') {
        try {
          data.achievements = JSON.parse(data.achievements)
        } catch (e) {
          data.achievements = []
        }
      }
      master.value = data
    }
    
    // 获取其他书法家
    const listRes = await getCalligrapherList()
    if (listRes.code === 200) {
      otherMasters.value = listRes.data
        .filter(item => item.id !== Number(id))
        .slice(0, 4)
    }
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchData(route.params.id)
})

watch(() => route.params.id, (newId) => {
  if (newId) {
    fetchData(newId)
  }
})

const goWorkDetail = (id) => {
  router.push(`/detail/${id}`)
}

const goMasterDetail = (id) => {
  router.push(`/master/${id}`)
}
</script>

<style scoped>
.master-detail-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #f5f0e6 0%, #e8dcc8 100%);
}

.main-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 100px 20px 40px;
}

/* 头部样式 */
.master-header {
  position: relative;
  margin-bottom: 40px;
  border-radius: 20px;
  overflow: hidden;
}

.header-bg {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: linear-gradient(135deg, #4a3728 0%, #6b5344 100%);
}

.header-content {
  position: relative;
  display: flex;
  align-items: center;
  gap: 40px;
  padding: 50px;
}

.avatar-section {
  position: relative;
  flex-shrink: 0;
}

.avatar-section :deep(.el-avatar) {
  border: 5px solid #f5f0e6;
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.3);
  background: #8b7355;
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 72px;
}

.title-badge {
  position: absolute;
  bottom: -8px;
  left: 50%;
  transform: translateX(-50%);
  background: #c41e3a;
  color: #fff;
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 14px;
  padding: 6px 16px;
  border-radius: 16px;
  white-space: nowrap;
  box-shadow: 0 4px 12px rgba(196, 30, 58, 0.4);
}

.info-section {
  flex: 1;
}

.master-name {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 56px;
  color: #f5f0e6;
  letter-spacing: 8px;
  margin-bottom: 16px;
}

.master-meta {
  display: flex;
  gap: 24px;
  margin-bottom: 20px;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 16px;
  color: #d4c4a8;
}

.style-tags {
  display: flex;
  align-items: center;
  gap: 12px;
}

.tag-label {
  font-size: 14px;
  color: #d4c4a8;
}

.style-tags :deep(.el-tag) {
  font-family: 'ZCOOL XiaoWei', serif;
}

/* 详情内容 */
.detail-container {
  display: grid;
  grid-template-columns: 1fr 320px;
  gap: 30px;
}

.info-card {
  background: linear-gradient(135deg, #faf7f2 0%, #f0e9dc 100%);
  border: 1px solid #d4c4a8;
  border-radius: 16px;
  padding: 30px;
  margin-bottom: 24px;
  box-shadow: 0 4px 16px rgba(139, 115, 85, 0.1);
}

.card-title {
  display: flex;
  align-items: center;
  gap: 10px;
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 28px;
  color: #4a3728;
  margin-bottom: 20px;
  padding-bottom: 16px;
  border-bottom: 2px dashed #d4c4a8;
}

.card-title .el-icon {
  color: #c41e3a;
}

.works-count {
  margin-left: auto;
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 14px;
  color: #8b7355;
}

.intro-text {
  font-size: 16px;
  color: #666;
  line-height: 2;
  text-indent: 2em;
}

.achievement-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.achievement-list li {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 0;
  font-size: 15px;
  color: #4a3728;
  border-bottom: 1px dashed #e8dcc8;
}

.achievement-list li:last-child {
  border-bottom: none;
}

.achievement-list .el-icon {
  color: #c41e3a;
  font-size: 18px;
}

/* 作品列表 */
.works-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.work-item {
  background: #fff;
  border: 1px solid #e8dcc8;
  border-radius: 12px;
  overflow: hidden;
  cursor: pointer;
  transition: all 0.3s ease;
}

.work-item:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(139, 115, 85, 0.2);
}

.work-image {
  position: relative;
  height: 160px;
  overflow: hidden;
}

.work-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.work-item:hover .work-image img {
  transform: scale(1.1);
}

.work-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(74, 55, 40, 0.7);
  display: flex;
  align-items: center;
  justify-content: center;
  opacity: 0;
  transition: opacity 0.3s ease;
}

.work-item:hover .work-overlay {
  opacity: 1;
}

.work-overlay span {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 16px;
  color: #f5f0e6;
  padding: 8px 20px;
  border: 1px solid #f5f0e6;
  border-radius: 20px;
}

.work-info {
  padding: 16px;
}

.work-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 20px;
  color: #4a3728;
  margin-bottom: 8px;
}

.work-meta {
  display: flex;
  justify-content: space-between;
  font-size: 13px;
  color: #8b7355;
}

.work-meta .style {
  background: #f5f0e6;
  padding: 2px 8px;
  border-radius: 4px;
}

/* 侧边栏 */
.sidebar-card {
  background: linear-gradient(135deg, #faf7f2 0%, #f0e9dc 100%);
  border: 1px solid #d4c4a8;
  border-radius: 16px;
  padding: 24px;
  margin-bottom: 24px;
}

.quote-card {
  background: linear-gradient(135deg, #4a3728 0%, #6b5344 100%);
  text-align: center;
}

.quote-icon {
  font-size: 48px;
  color: #c41e3a;
  line-height: 1;
  margin-bottom: 16px;
}

.quote-text {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 24px;
  color: #f5f0e6;
  line-height: 1.6;
  margin-bottom: 16px;
}

.quote-author {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 14px;
  color: #d4c4a8;
}

.sidebar-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 22px;
  color: #4a3728;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px dashed #d4c4a8;
}

.other-masters {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.other-master-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 10px;
  background: #fff;
  border-radius: 10px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.other-master-item:hover {
  background: #f5f0e6;
  transform: translateX(4px);
}

.other-master-item :deep(.el-avatar) {
  background: #8b7355;
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 20px;
}

.other-info {
  display: flex;
  flex-direction: column;
}

.other-name {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 15px;
  color: #4a3728;
}

.other-dynasty {
  font-size: 12px;
  color: #8b7355;
}

/* 返回按钮 */
.back-section {
  margin-top: 40px;
  text-align: center;
}

.back-section :deep(.el-button) {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 16px;
  padding: 12px 32px;
}

@media (max-width: 900px) {
  .detail-container {
    grid-template-columns: 1fr;
  }
  
  .header-content {
    flex-direction: column;
    text-align: center;
    padding: 30px;
  }
  
  .master-name {
    font-size: 40px;
  }
  
  .master-meta {
    justify-content: center;
  }
  
  .style-tags {
    justify-content: center;
    flex-wrap: wrap;
  }
  
  .works-grid {
    grid-template-columns: 1fr;
  }
}
</style>
