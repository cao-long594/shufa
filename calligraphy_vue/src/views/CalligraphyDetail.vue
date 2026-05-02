<template>
  <div class="detail-page">
    <NavHeader />
    
    <main class="main-content">
      <!-- 面包屑导航 -->
      <el-breadcrumb separator="/" class="breadcrumb">
        <el-breadcrumb-item :to="{ path: '/home' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item :to="{ path: '/list' }">书法作品</el-breadcrumb-item>
        <el-breadcrumb-item>{{ currentWork?.title }}</el-breadcrumb-item>
      </el-breadcrumb>
      
      <!-- 作品详情 -->
      <WorkDetail v-if="currentWork" :work="currentWork" />
      
      <!-- 相关推荐 -->
      <section class="recommend-section" v-if="recommendWorks.length > 0">
        <h2 class="section-title">
          <span class="title-decoration">❖</span>
          相关推荐
          <span class="title-decoration">❖</span>
        </h2>
        <div class="recommend-grid">
          <CalligraphyCard 
            v-for="work in recommendWorks" 
            :key="work.id" 
            :work="work"
          />
        </div>
      </section>
    </main>
    
    <PageFooter />
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRoute } from 'vue-router'
import NavHeader from '@/components/NavHeader.vue'
import WorkDetail from '@/components/WorkDetail.vue'
import CalligraphyCard from '@/components/CalligraphyCard.vue'
import PageFooter from '@/components/PageFooter.vue'
import { useCalligraphyStore } from '@/stores/calligraphy'
import { storeToRefs } from 'pinia'

const route = useRoute()
const calligraphyStore = useCalligraphyStore()
const { currentWork } = storeToRefs(calligraphyStore)

const recommendWorks = ref([])

const loadDetail = async (id) => {
  await calligraphyStore.fetchWorkDetail(id)
  
  // 获取相关推荐（同书体的其他作品）
  await calligraphyStore.fetchWorkList({ style: currentWork.value?.style })
  recommendWorks.value = calligraphyStore.workList
    .filter(w => w.id !== Number(id))
    .slice(0, 4)
}

onMounted(() => {
  loadDetail(route.params.id)
})

watch(() => route.params.id, (newId) => {
  if (newId) {
    loadDetail(newId)
    window.scrollTo(0, 0)
  }
})
</script>

<style scoped>
.detail-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #f5f0e6 0%, #e8dcc8 100%);
}

.main-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 100px 20px 40px;
}

.breadcrumb {
  margin-bottom: 30px;
}

:deep(.el-breadcrumb__inner) {
  font-family: 'ZCOOL XiaoWei', serif;
  color: #8b7355;
}

:deep(.el-breadcrumb__inner.is-link:hover) {
  color: #4a3728;
}

.recommend-section {
  margin-top: 60px;
}

.section-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 32px;
  color: #4a3728;
  text-align: center;
  margin-bottom: 40px;
  letter-spacing: 6px;
}

.title-decoration {
  color: #c41e3a;
  margin: 0 12px;
}

.recommend-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 24px;
}

@media (max-width: 1200px) {
  .recommend-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 600px) {
  .recommend-grid {
    grid-template-columns: 1fr;
  }
}
</style>
