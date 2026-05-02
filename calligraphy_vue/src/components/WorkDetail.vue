<template>
  <div class="work-detail" v-if="work">
    <div class="detail-header">
      <div class="title-section">
        <h1 class="work-title">{{ work.title }}</h1>
        <div class="work-meta">
          <span class="meta-item">
            <span class="label">作者：</span>
            <span class="value">{{ work.author }}</span>
          </span>
          <span class="meta-item">
            <span class="label">朝代：</span>
            <span class="value">{{ work.dynasty }}</span>
          </span>
          <span class="meta-item">
            <span class="label">书体：</span>
            <span class="value style-tag">{{ work.style }}</span>
          </span>
          <span class="meta-item">
            <span class="label">创作时间：</span>
            <span class="value">{{ work.createYear }}</span>
          </span>
        </div>
      </div>
      
      <div class="action-buttons">
        <el-button 
          :type="isCollected ? 'danger' : 'primary'"
          size="large"
          @click="handleCollect"
        >
          <el-icon><Star /></el-icon>
          {{ isCollected ? '已收藏' : '收藏作品' }}
        </el-button>
      </div>
    </div>
    
    <div class="detail-body">
      <div class="image-section">
        <div class="image-frame">
          <img :src="work.image" :alt="work.title" @click="showPreview = true" />
          <div class="frame-corner top-left"></div>
          <div class="frame-corner top-right"></div>
          <div class="frame-corner bottom-left"></div>
          <div class="frame-corner bottom-right"></div>
        </div>
        <p class="image-tip">点击图片查看大图</p>
      </div>
      
      <div class="info-section">
        <div class="info-card">
          <h3 class="info-title">作品简介</h3>
          <p class="info-content">{{ work.description }}</p>
        </div>
        
        <div class="stats-card">
          <div class="stat-item">
            <span class="stat-value">{{ formatNumber(work.viewCount) }}</span>
            <span class="stat-label">浏览量</span>
          </div>
          <div class="stat-item">
            <span class="stat-value">{{ formatNumber(work.collectCount) }}</span>
            <span class="stat-label">收藏数</span>
          </div>
        </div>
        
        <div class="author-card">
          <h3 class="info-title">关于作者</h3>
          <p class="author-intro">
            {{ work.author }}，{{ work.dynasty }}著名书法家，其书法作品流传千古，影响深远。
          </p>
        </div>
      </div>
    </div>
    
    <!-- 图片预览 -->
    <el-dialog 
      v-model="showPreview" 
      width="60%" 
      :show-close="true"
      top="5vh"
      class="preview-dialog"
    >
      <img :src="work.image" :alt="work.title" class="preview-image" />
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { Star } from '@element-plus/icons-vue'
import { useCalligraphyStore } from '@/stores/calligraphy'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const props = defineProps({
  work: {
    type: Object,
    default: null
  }
})

const router = useRouter()
const calligraphyStore = useCalligraphyStore()
const userStore = useUserStore()
const showPreview = ref(false)

const isCollected = computed(() => props.work ? calligraphyStore.isCollected(props.work.id) : false)

const formatNumber = (num) => {
  if (num >= 10000) {
    return (num / 10000).toFixed(1) + '万'
  }
  return num
}

const handleCollect = async () => {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  const res = await calligraphyStore.toggleCollectWork(props.work.id, !isCollected.value)
  if (res.code === 200) {
    ElMessage.success(res.message)
  }
}
</script>

<style scoped>
.work-detail {
  background: linear-gradient(135deg, #faf7f2 0%, #f0e9dc 100%);
  border: 1px solid #d4c4a8;
  border-radius: 16px;
  padding: 40px;
  box-shadow: 0 8px 32px rgba(139, 115, 85, 0.15);
}

.detail-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 40px;
  padding-bottom: 24px;
  border-bottom: 2px dashed #d4c4a8;
}

.work-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 48px;
  color: #4a3728;
  margin-bottom: 16px;
  letter-spacing: 6px;
}

.work-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 24px;
}

.meta-item {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 16px;
}

.meta-item .label {
  color: #8b7355;
}

.meta-item .value {
  color: #4a3728;
  font-weight: 500;
}

.style-tag {
  background: #c41e3a;
  color: #fff !important;
  padding: 2px 12px;
  border-radius: 4px;
}

.action-buttons :deep(.el-button) {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 16px;
}

.detail-body {
  display: grid;
  grid-template-columns: 1fr 400px;
  gap: 40px;
}

.image-section {
  text-align: center;
}

.image-frame {
  position: relative;
  display: inline-block;
  padding: 20px;
  background: #fff;
  border: 3px solid #8b7355;
  border-radius: 8px;
  box-shadow: 0 8px 24px rgba(74, 55, 40, 0.2);
}

.image-frame img {
  max-width: 100%;
  max-height: 500px;
  cursor: zoom-in;
  border-radius: 4px;
}

.frame-corner {
  position: absolute;
  width: 20px;
  height: 20px;
  border: 3px solid #c41e3a;
}

.frame-corner.top-left {
  top: 8px;
  left: 8px;
  border-right: none;
  border-bottom: none;
}

.frame-corner.top-right {
  top: 8px;
  right: 8px;
  border-left: none;
  border-bottom: none;
}

.frame-corner.bottom-left {
  bottom: 8px;
  left: 8px;
  border-right: none;
  border-top: none;
}

.frame-corner.bottom-right {
  bottom: 8px;
  right: 8px;
  border-left: none;
  border-top: none;
}

.image-tip {
  margin-top: 12px;
  font-size: 14px;
  color: #8b7355;
}

.info-section {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.info-card,
.stats-card,
.author-card {
  background: #fff;
  border: 1px solid #d4c4a8;
  border-radius: 12px;
  padding: 24px;
}

.info-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 24px;
  color: #4a3728;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px dashed #d4c4a8;
}

.info-content,
.author-intro {
  font-size: 15px;
  color: #666;
  line-height: 1.8;
}

.stats-card {
  display: flex;
  justify-content: space-around;
}

.stat-item {
  text-align: center;
}

.stat-value {
  display: block;
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 36px;
  color: #c41e3a;
}

.stat-label {
  font-size: 14px;
  color: #8b7355;
}

.preview-image {
  width: 100%;
  max-height: 70vh;
  object-fit: contain;
}

:deep(.preview-dialog .el-dialog__body) {
  padding: 10px;
  display: flex;
  justify-content: center;
  align-items: center;
}

@media (max-width: 900px) {
  .detail-body {
    grid-template-columns: 1fr;
  }
}
</style>
