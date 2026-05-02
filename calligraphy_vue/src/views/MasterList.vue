<template>
  <div class="master-list-page">
    <NavHeader />
    
    <main class="main-content">
      <div class="page-header">
        <h1 class="page-title">书法名家</h1>
        <p class="page-subtitle">探寻历代书法大师的艺术人生</p>
      </div>
      
      <div class="master-grid" v-loading="loading">
        <div 
          v-for="master in masterList" 
          :key="master.id" 
          class="master-card"
          @click="goDetail(master.id)"
        >
          <div class="card-header">
            <div class="avatar-wrapper">
              <el-avatar :size="100" :src="master.avatar">
                {{ master.name.charAt(0) }}
              </el-avatar>
              <div class="title-badge">{{ master.title }}</div>
            </div>
          </div>
          
          <div class="card-body">
            <h3 class="master-name">{{ master.name }}</h3>
            <div class="master-meta">
              <span class="dynasty">{{ master.dynasty }}</span>
              <span class="years">{{ master.birthYear }} - {{ master.deathYear }}</span>
            </div>
            
            <div class="style-tags">
              <el-tag 
                v-for="style in master.styles" 
                :key="style"
                size="small"
                type="info"
              >
                {{ style }}
              </el-tag>
            </div>
            
            <p class="master-intro">{{ master.introduction }}</p>
            
            <div class="master-quote">
              <el-icon><ChatDotRound /></el-icon>
              <span>"{{ master.quote }}"</span>
            </div>
          </div>
          
          <div class="card-footer">
            <el-button type="primary" text>
              查看详情 <el-icon><ArrowRight /></el-icon>
            </el-button>
          </div>
        </div>
      </div>
    </main>
    
    <PageFooter />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ChatDotRound, ArrowRight } from '@element-plus/icons-vue'
import NavHeader from '@/components/NavHeader.vue'
import PageFooter from '@/components/PageFooter.vue'
import { getCalligrapherList } from '@/api'

const router = useRouter()
const loading = ref(false)
const masterList = ref([])

onMounted(async () => {
  loading.value = true
  try {
    const res = await getCalligrapherList()
    if (res.code === 200) {
      // 处理styles字段，后端返回的是逗号分隔的字符串
      masterList.value = res.data.map(item => ({
        ...item,
        styles: item.styles && typeof item.styles === 'string' ? item.styles.split(',') : (item.styles || [])
      }))
    }
  } finally {
    loading.value = false
  }
})

const goDetail = (id) => {
  router.push(`/master/${id}`)
}
</script>

<style scoped>
.master-list-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #f5f0e6 0%, #e8dcc8 100%);
}

.main-content {
  max-width: 1400px;
  margin: 0 auto;
  padding: 100px 20px 40px;
}

.page-header {
  text-align: center;
  margin-bottom: 50px;
}

.page-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 48px;
  color: #4a3728;
  letter-spacing: 8px;
  margin-bottom: 16px;
}

.page-subtitle {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 18px;
  color: #8b7355;
}

.master-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 30px;
}

.master-card {
  background: linear-gradient(135deg, #faf7f2 0%, #f0e9dc 100%);
  border: 1px solid #d4c4a8;
  border-radius: 16px;
  overflow: hidden;
  cursor: pointer;
  transition: all 0.4s ease;
  box-shadow: 0 4px 16px rgba(139, 115, 85, 0.15);
}

.master-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 12px 32px rgba(139, 115, 85, 0.25);
}

.card-header {
  background: linear-gradient(135deg, #4a3728 0%, #6b5344 100%);
  padding: 30px;
  text-align: center;
}

.avatar-wrapper {
  position: relative;
  display: inline-block;
}

.avatar-wrapper :deep(.el-avatar) {
  border: 4px solid #f5f0e6;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.3);
  background: #8b7355;
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 48px;
}

.title-badge {
  position: absolute;
  bottom: -10px;
  left: 50%;
  transform: translateX(-50%);
  background: #c41e3a;
  color: #fff;
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 12px;
  padding: 4px 12px;
  border-radius: 12px;
  white-space: nowrap;
}

.card-body {
  padding: 24px;
}

.master-name {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 32px;
  color: #4a3728;
  text-align: center;
  margin-bottom: 12px;
}

.master-meta {
  display: flex;
  justify-content: center;
  gap: 16px;
  margin-bottom: 16px;
  font-size: 14px;
  color: #8b7355;
}

.dynasty {
  background: #e8dcc8;
  padding: 2px 12px;
  border-radius: 10px;
}

.style-tags {
  display: flex;
  justify-content: center;
  gap: 8px;
  margin-bottom: 16px;
}

.style-tags :deep(.el-tag) {
  font-family: 'ZCOOL XiaoWei', serif;
  background: #f5f0e6;
  border-color: #d4c4a8;
  color: #6b5344;
}

.master-intro {
  font-size: 14px;
  color: #666;
  line-height: 1.8;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
  margin-bottom: 16px;
}

.master-quote {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 12px;
  background: #f5f0e6;
  border-radius: 8px;
  border-left: 3px solid #c41e3a;
}

.master-quote .el-icon {
  color: #c41e3a;
  font-size: 18px;
}

.master-quote span {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 14px;
  color: #6b5344;
  font-style: italic;
}

.card-footer {
  padding: 16px 24px;
  border-top: 1px dashed #d4c4a8;
  text-align: center;
}

.card-footer :deep(.el-button) {
  font-family: 'ZCOOL XiaoWei', serif;
  color: #8b7355;
}

.card-footer :deep(.el-button:hover) {
  color: #c41e3a;
}

@media (max-width: 1200px) {
  .master-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .master-grid {
    grid-template-columns: 1fr;
  }
  
  .page-title {
    font-size: 36px;
  }
}
</style>
