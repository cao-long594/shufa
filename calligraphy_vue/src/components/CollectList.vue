<template>
  <div class="collect-list">
    <div class="list-header">
      <h2 class="list-title">我的收藏</h2>
      <span class="collect-count">共 {{ collectList.length }} 件作品</span>
    </div>
    
    <div v-if="collectList.length > 0" class="collect-grid">
      <div 
        v-for="work in collectList" 
        :key="work.id" 
        class="collect-item"
        @click="goDetail(work.id)"
      >
        <div class="item-image">
          <img :src="work.thumbnail" :alt="work.title" />
        </div>
        <div class="item-info">
          <h4 class="item-title">{{ work.title }}</h4>
          <p class="item-author">{{ work.author }} · {{ work.dynasty }}</p>
        </div>
        <el-button 
          type="danger" 
          size="small" 
          circle
          class="remove-btn"
          @click.stop="handleRemove(work.id)"
        >
          <el-icon><Delete /></el-icon>
        </el-button>
      </div>
    </div>
    
    <el-empty v-else description="暂无收藏作品">
      <el-button type="primary" @click="$router.push('/list')">
        去发现好作品
      </el-button>
    </el-empty>
  </div>
</template>

<script setup>
import { onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { Delete } from '@element-plus/icons-vue'
import { useCalligraphyStore } from '@/stores/calligraphy'
import { ElMessage, ElMessageBox } from 'element-plus'
import { storeToRefs } from 'pinia'

const router = useRouter()
const calligraphyStore = useCalligraphyStore()
const { collectList } = storeToRefs(calligraphyStore)

onMounted(() => {
  calligraphyStore.fetchCollectList()
})

const goDetail = (id) => {
  router.push(`/detail/${id}`)
}

const handleRemove = async (workId) => {
  try {
    await ElMessageBox.confirm('确定要取消收藏该作品吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    const res = await calligraphyStore.toggleCollectWork(workId, false)
    if (res.code === 200) {
      ElMessage.success('已取消收藏')
    }
  } catch {
    // 用户取消操作
  }
}
</script>

<style scoped>
.collect-list {
  background: linear-gradient(135deg, #faf7f2 0%, #f0e9dc 100%);
  border: 1px solid #d4c4a8;
  border-radius: 16px;
  padding: 30px;
  box-shadow: 0 8px 32px rgba(139, 115, 85, 0.15);
}

.list-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 2px dashed #d4c4a8;
}

.list-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 28px;
  color: #4a3728;
}

.collect-count {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 15px;
  color: #8b7355;
}

.collect-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
}

.collect-item {
  position: relative;
  display: flex;
  align-items: center;
  gap: 16px;
  background: #fff;
  border: 1px solid #d4c4a8;
  border-radius: 12px;
  padding: 16px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.collect-item:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(139, 115, 85, 0.2);
}

.item-image {
  width: 80px;
  height: 80px;
  border-radius: 8px;
  overflow: hidden;
  flex-shrink: 0;
}

.item-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.item-info {
  flex: 1;
  min-width: 0;
}

.item-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 20px;
  color: #4a3728;
  margin-bottom: 6px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.item-author {
  font-size: 14px;
  color: #8b7355;
}

.remove-btn {
  position: absolute;
  top: 10px;
  right: 10px;
  opacity: 0;
  transition: opacity 0.3s;
}

.collect-item:hover .remove-btn {
  opacity: 1;
}

:deep(.el-empty__description p) {
  font-family: 'ZCOOL XiaoWei', serif;
  color: #8b7355;
}

:deep(.el-empty .el-button) {
  font-family: 'ZCOOL XiaoWei', serif;
}
</style>
