<template>
  <div class="history-page">
    <NavHeader />
    
    <main class="main-content">
      <div class="page-header">
        <h1 class="page-title">书法历史</h1>
        <p class="page-subtitle">纵览千年翰墨，品味书法演变</p>
      </div>
      
      <!-- 时间轴 -->
      <div class="timeline" v-loading="loading">
        <div 
          v-for="(item, index) in historyList" 
          :key="item.id" 
          class="timeline-item"
          :class="{ 'left': index % 2 === 0, 'right': index % 2 === 1 }"
        >
          <div class="timeline-dot"></div>
          <div class="timeline-card">
            <div class="card-header">
              <h2 class="dynasty-name">{{ item.dynasty }}</h2>
              <span class="period">{{ item.period }}</span>
            </div>
            <div class="card-body">
              <div class="scripts">
                <span class="label">代表字体：</span>
                <el-tag 
                  v-for="script in item.scripts" 
                  :key="script" 
                  size="small"
                >
                  {{ script }}
                </el-tag>
              </div>
              <p class="features">{{ item.features }}</p>
              <div class="representatives">
                <span class="label">代表人物：</span>
                <span class="names">{{ item.representatives.join('、') }}</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>
    
    <PageFooter />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import NavHeader from '@/components/NavHeader.vue'
import PageFooter from '@/components/PageFooter.vue'
import { getCalligraphyHistory } from '@/api'

const loading = ref(false)
const historyList = ref([])

onMounted(async () => {
  loading.value = true
  try {
    const res = await getCalligraphyHistory()
    if (res.code === 200) {
      // 处理scripts和representatives字段，后端返回的是逗号分隔的字符串
      historyList.value = res.data.map(item => ({
        ...item,
        scripts: item.scripts && typeof item.scripts === 'string' ? item.scripts.split(',') : (item.scripts || []),
        representatives: item.representatives && typeof item.representatives === 'string' ? item.representatives.split(',') : (item.representatives || [])
      }))
    }
  } finally {
    loading.value = false
  }
})
</script>

<style scoped>
.history-page {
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

/* 时间轴 */
.timeline {
  position: relative;
  padding: 20px 0;
}

.timeline::before {
  content: '';
  position: absolute;
  left: 50%;
  top: 0;
  bottom: 0;
  width: 4px;
  background: linear-gradient(to bottom, #c41e3a, #4a3728);
  transform: translateX(-50%);
  border-radius: 2px;
}

.timeline-item {
  position: relative;
  width: 50%;
  padding: 20px 40px;
  box-sizing: border-box;
}

.timeline-item.left {
  left: 0;
  padding-right: 60px;
}

.timeline-item.right {
  left: 50%;
  padding-left: 60px;
}

.timeline-dot {
  position: absolute;
  width: 20px;
  height: 20px;
  background: #c41e3a;
  border: 4px solid #f5f0e6;
  border-radius: 50%;
  top: 30px;
  box-shadow: 0 2px 8px rgba(196, 30, 58, 0.4);
}

.timeline-item.left .timeline-dot {
  right: -10px;
}

.timeline-item.right .timeline-dot {
  left: -10px;
}

.timeline-card {
  background: linear-gradient(135deg, #faf7f2 0%, #f0e9dc 100%);
  border: 1px solid #d4c4a8;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 16px rgba(139, 115, 85, 0.15);
  transition: all 0.3s ease;
}

.timeline-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(139, 115, 85, 0.25);
}

.card-header {
  background: linear-gradient(135deg, #4a3728 0%, #6b5344 100%);
  padding: 16px 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.dynasty-name {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 28px;
  color: #f5f0e6;
  margin: 0;
}

.period {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 14px;
  color: #d4c4a8;
}

.card-body {
  padding: 20px;
}

.scripts {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 16px;
}

.label {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 14px;
  color: #8b7355;
}

.scripts :deep(.el-tag) {
  font-family: 'ZCOOL XiaoWei', serif;
  background: #f5f0e6;
  border-color: #d4c4a8;
  color: #4a3728;
}

.features {
  font-size: 14px;
  color: #4a3728;
  line-height: 1.8;
  margin-bottom: 16px;
  text-align: justify;
}

.representatives {
  display: flex;
  align-items: center;
  gap: 8px;
  padding-top: 12px;
  border-top: 1px dashed #d4c4a8;
}

.names {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 14px;
  color: #c41e3a;
}

@media (max-width: 768px) {
  .timeline::before {
    left: 20px;
  }
  
  .timeline-item {
    width: 100%;
    left: 0 !important;
    padding-left: 50px !important;
    padding-right: 20px !important;
  }
  
  .timeline-dot {
    left: 10px !important;
    right: auto !important;
  }
  
  .page-title {
    font-size: 36px;
  }
  
  .card-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 8px;
  }
}
</style>
