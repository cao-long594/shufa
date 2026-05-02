<template>
  <div class="calligraphy-card" @click="goDetail">
    <div class="card-image">
      <img :src="work.thumbnail" :alt="work.title" />
      <div class="card-overlay">
        <span class="view-detail">鉴赏详情</span>
      </div>
      <div class="style-tag">{{ work.style }}</div>
    </div>
    
    <div class="card-content">
      <h3 class="card-title">{{ work.title }}</h3>
      <div class="card-info">
        <span class="author">
          <i class="icon-author"></i>
          {{ work.author }}
        </span>
        <span class="dynasty">{{ work.dynasty }}</span>
      </div>
      <p class="card-desc">{{ work.description }}</p>
      
      <div class="card-footer">
        <div class="stats">
          <span class="stat-item">
            <el-icon><View /></el-icon>
            {{ formatNumber(work.viewCount) }}
          </span>
          <span class="stat-item">
            <el-icon><Star /></el-icon>
            {{ formatNumber(work.collectCount) }}
          </span>
        </div>
        <el-button 
          :type="isCollected ? 'danger' : 'default'"
          size="small"
          class="collect-btn"
          @click.stop="handleCollect"
        >
          {{ isCollected ? '已收藏' : '收藏' }}
        </el-button>
      </div>
    </div>
    
    <!-- 印章装饰 -->
    <div class="seal">鉴</div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { View, Star } from '@element-plus/icons-vue'
import { useCalligraphyStore } from '@/stores/calligraphy'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const props = defineProps({
  work: {
    type: Object,
    required: true
  }
})

const router = useRouter()
const calligraphyStore = useCalligraphyStore()
const userStore = useUserStore()

const isCollected = computed(() => calligraphyStore.isCollected(props.work.id))

const formatNumber = (num) => {
  if (num >= 10000) {
    return (num / 10000).toFixed(1) + '万'
  }
  return num
}

const goDetail = () => {
  router.push(`/detail/${props.work.id}`)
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
.calligraphy-card {
  position: relative;
  background: linear-gradient(135deg, #faf7f2 0%, #f0e9dc 100%);
  border: 1px solid #d4c4a8;
  border-radius: 12px;
  overflow: hidden;
  cursor: pointer;
  transition: all 0.4s ease;
  box-shadow: 0 4px 16px rgba(139, 115, 85, 0.15);
}

.calligraphy-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 12px 32px rgba(139, 115, 85, 0.25);
}

.card-image {
  position: relative;
  height: 200px;
  overflow: hidden;
}

.card-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.4s ease;
}

.calligraphy-card:hover .card-image img {
  transform: scale(1.1);
}

.card-overlay {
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

.calligraphy-card:hover .card-overlay {
  opacity: 1;
}

.view-detail {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 24px;
  color: #f5f0e6;
  letter-spacing: 4px;
  padding: 10px 24px;
  border: 2px solid #f5f0e6;
  border-radius: 6px;
}

.style-tag {
  position: absolute;
  top: 12px;
  left: 12px;
  background: #c41e3a;
  color: #fff;
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 14px;
  padding: 4px 12px;
  border-radius: 4px;
}

.card-content {
  padding: 20px;
}

.card-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 26px;
  color: #4a3728;
  margin-bottom: 10px;
}

.card-info {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 12px;
}

.author {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 15px;
  color: #6b5344;
}

.dynasty {
  font-size: 13px;
  color: #8b7355;
  background: #e8dcc8;
  padding: 2px 10px;
  border-radius: 10px;
}

.card-desc {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  margin-bottom: 16px;
}

.card-footer {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding-top: 12px;
  border-top: 1px dashed #d4c4a8;
}

.stats {
  display: flex;
  gap: 16px;
}

.stat-item {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 13px;
  color: #8b7355;
}

.collect-btn {
  font-family: 'ZCOOL XiaoWei', serif;
}

.seal {
  position: absolute;
  right: 16px;
  bottom: 60px;
  width: 40px;
  height: 40px;
  background: #c41e3a;
  color: #fff;
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 22px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 4px;
  transform: rotate(-15deg);
  opacity: 0.85;
  box-shadow: 2px 2px 6px rgba(196, 30, 58, 0.3);
}
</style>
