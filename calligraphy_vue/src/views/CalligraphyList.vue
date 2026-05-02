<template>
  <div class="list-page">
    <NavHeader />
    
    <main class="main-content">
      <div class="page-header">
        <h1 class="page-title">书法作品</h1>
        <p class="page-subtitle">品鉴历代名家真迹，感受翰墨之美</p>
      </div>
      
      <!-- 搜索筛选 -->
      <SearchFilter 
        @search="handleSearch" 
        @filter="handleFilter"
      />
      
      <!-- 作品列表 -->
      <div class="works-container" v-loading="loading">
        <div v-if="workList.length > 0" class="works-grid">
          <CalligraphyCard 
            v-for="work in workList" 
            :key="work.id" 
            :work="work"
          />
        </div>
        
        <el-empty v-else description="暂无相关作品">
          <el-button type="primary" @click="resetFilter">
            重置筛选
          </el-button>
        </el-empty>
      </div>
      
      <!-- 分页组件 -->
      <div class="pagination-wrapper" v-if="total > 0">
        <el-pagination
          v-model:current-page="pageNum"
          v-model:page-size="pageSize"
          :total="total"
          :page-sizes="[8, 12, 16]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handlePageChange"
        />
      </div>
    </main>
    
    <PageFooter />
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import NavHeader from '@/components/NavHeader.vue'
import SearchFilter from '@/components/SearchFilter.vue'
import CalligraphyCard from '@/components/CalligraphyCard.vue'
import PageFooter from '@/components/PageFooter.vue'
import { getCalligraphyPage } from '@/api'

const loading = ref(false)
const workList = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(8)

const currentFilter = ref({
  keyword: '',
  style: '',
  dynasty: ''
})

onMounted(() => {
  loadData()
})

const loadData = async () => {
  loading.value = true
  try {
    const res = await getCalligraphyPage({
      pageNum: pageNum.value,
      pageSize: pageSize.value,
      keyword: currentFilter.value.keyword,
      style: currentFilter.value.style,
      dynasty: currentFilter.value.dynasty
    })
    if (res.code === 200) {
      workList.value = res.data.list
      total.value = res.data.total
    }
  } finally {
    loading.value = false
  }
}

const handleSearch = (keyword) => {
  currentFilter.value.keyword = keyword
  pageNum.value = 1
  loadData()
}

const handleFilter = (filter) => {
  currentFilter.value.style = filter.style
  currentFilter.value.dynasty = filter.dynasty
  pageNum.value = 1
  loadData()
}

const handleSizeChange = () => {
  pageNum.value = 1
  loadData()
}

const handlePageChange = () => {
  loadData()
}

const resetFilter = () => {
  currentFilter.value = { keyword: '', style: '', dynasty: '' }
  pageNum.value = 1
  loadData()
}
</script>

<style scoped>
.list-page {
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

.works-container {
  min-height: 400px;
}

.works-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 24px;
}

.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: 40px;
  padding: 20px 0;
}

:deep(.el-pagination) {
  font-family: 'ZCOOL XiaoWei', serif;
}

:deep(.el-pagination .el-select .el-input) {
  width: 110px;
}

:deep(.el-pagination button:hover),
:deep(.el-pagination .el-pager li:hover) {
  color: #8b7355;
}

:deep(.el-pagination .el-pager li.is-active) {
  background: linear-gradient(135deg, #8b7355, #6b5344);
  color: #fff;
  border-radius: 4px;
}

@media (max-width: 1200px) {
  .works-grid {
    grid-template-columns: repeat(3, 1fr);
  }
}

@media (max-width: 900px) {
  .works-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 600px) {
  .works-grid {
    grid-template-columns: 1fr;
  }
}
</style>
