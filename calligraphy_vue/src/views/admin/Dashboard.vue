<template>
  <div class="dashboard-page">
    <h2 class="page-title">数据统计</h2>
    
    <!-- 统计卡片 -->
    <div class="stats-cards">
      <div class="stat-card">
        <div class="stat-icon user-icon">
          <el-icon><User /></el-icon>
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.userCount || 0 }}</span>
          <span class="stat-label">用户总数</span>
        </div>
      </div>
      
      <div class="stat-card">
        <div class="stat-icon work-icon">
          <el-icon><Picture /></el-icon>
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.workCount || 0 }}</span>
          <span class="stat-label">作品总数</span>
        </div>
      </div>
      
      <div class="stat-card">
        <div class="stat-icon master-icon">
          <el-icon><Avatar /></el-icon>
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.calligrapherCount || 0 }}</span>
          <span class="stat-label">书法家数量</span>
        </div>
      </div>
      
      <div class="stat-card">
        <div class="stat-icon post-icon">
          <el-icon><ChatDotRound /></el-icon>
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.postCount || 0 }}</span>
          <span class="stat-label">帖子总数</span>
        </div>
      </div>
      
      <div class="stat-card">
        <div class="stat-icon comment-icon">
          <el-icon><Comment /></el-icon>
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.commentCount || 0 }}</span>
          <span class="stat-label">评论总数</span>
        </div>
      </div>
      
      <div class="stat-card">
        <div class="stat-icon collect-icon">
          <el-icon><Star /></el-icon>
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.collectCount || 0 }}</span>
          <span class="stat-label">收藏总数</span>
        </div>
      </div>
    </div>
    
    <!-- 图表区域 -->
    <div class="charts-row">
      <div class="chart-card">
        <h3 class="chart-title">作品书体分布</h3>
        <div ref="styleChartRef" class="chart-container"></div>
      </div>
      
      <div class="chart-card">
        <h3 class="chart-title">作品朝代分布</h3>
        <div ref="dynastyChartRef" class="chart-container radar-chart"></div>
      </div>
    </div>
    
    <div class="charts-row">
      <div class="chart-card wide">
        <h3 class="chart-title">近7天数据趋势</h3>
        <div ref="trendChartRef" class="chart-container"></div>
      </div>
    </div>
    
    <!-- 排行榜 -->
    <div class="rank-row">
      <div class="rank-card">
        <h3 class="rank-title">
          <el-icon><View /></el-icon>
          热门作品排行
        </h3>
        <div class="rank-list">
          <div v-for="(item, index) in hotWorks" :key="item.id" class="rank-item">
            <span class="rank-num" :class="{ top: index < 3 }">{{ index + 1 }}</span>
            <span class="rank-name">{{ item.title }}</span>
            <span class="rank-value">{{ item.viewCount }} 浏览</span>
          </div>
        </div>
      </div>
      
      <div class="rank-card">
        <h3 class="rank-title">
          <el-icon><Star /></el-icon>
          收藏排行榜
        </h3>
        <div class="rank-list">
          <div v-for="(item, index) in collectRank" :key="item.id" class="rank-item">
            <span class="rank-num" :class="{ top: index < 3 }">{{ index + 1 }}</span>
            <span class="rank-name">{{ item.title }}</span>
            <span class="rank-value">{{ item.collectCount }} 收藏</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import * as echarts from 'echarts'
import {
  getDashboardStats,
  getWorkStyleStats,
  getWorkDynastyStats,
  getUserTrend,
  getPostTrend,
  getHotWorks,
  getCollectRank
} from '@/api/admin'

const stats = ref({})
const hotWorks = ref([])
const collectRank = ref([])

const styleChartRef = ref(null)
const dynastyChartRef = ref(null)
const trendChartRef = ref(null)

let styleChart = null
let dynastyChart = null
let trendChart = null

const chartColors = ['#c41e3a', '#8b7355', '#6b5344', '#4a3728', '#d4c4a8']

onMounted(async () => {
  await loadData()
  initCharts()
  window.addEventListener('resize', handleResize)
})

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
  styleChart?.dispose()
  dynastyChart?.dispose()
  trendChart?.dispose()
})

const loadData = async () => {
  try {
    const [statsRes, hotRes, collectRes] = await Promise.all([
      getDashboardStats(),
      getHotWorks(10),
      getCollectRank(10)
    ])
    
    if (statsRes.code === 200) stats.value = statsRes.data
    if (hotRes.code === 200) hotWorks.value = hotRes.data
    if (collectRes.code === 200) collectRank.value = collectRes.data
  } catch (e) {
    console.error('加载数据失败', e)
  }
}

const initCharts = async () => {
  // 书体分布饼图
  styleChart = echarts.init(styleChartRef.value)
  const styleRes = await getWorkStyleStats()
  if (styleRes.code === 200) {
    styleChart.setOption({
      tooltip: { trigger: 'item' },
      legend: { bottom: 10, textStyle: { fontFamily: 'ZCOOL XiaoWei' } },
      color: chartColors,
      series: [{
        type: 'pie',
        radius: ['40%', '70%'],
        avoidLabelOverlap: false,
        itemStyle: { borderRadius: 10, borderColor: '#fff', borderWidth: 2 },
        label: { show: false },
        emphasis: { label: { show: true, fontSize: 16, fontFamily: 'Ma Shan Zheng' } },
        data: styleRes.data
      }]
    })
  }
  
  // 朝代分布雷达图
  dynastyChart = echarts.init(dynastyChartRef.value)
  const dynastyRes = await getWorkDynastyStats()
  if (dynastyRes.code === 200) {
    const dynastyData = dynastyRes.data
    const maxValue = Math.max(...dynastyData.map(item => item.value), 10)
    const indicator = dynastyData.map(item => ({ name: item.name, max: maxValue }))
    const values = dynastyData.map(item => item.value)
    
    dynastyChart.setOption({
      tooltip: {
        trigger: 'item',
        formatter: (params) => {
          let result = '作品朝代分布<br/>'
          dynastyData.forEach((item, index) => {
            result += `${item.name}: ${item.value}<br/>`
          })
          return result
        }
      },
      radar: {
        indicator: indicator,
        shape: 'polygon',
        splitNumber: 4,
        axisName: {
          color: '#4a3728',
          fontFamily: 'ZCOOL XiaoWei'
        },
        splitLine: {
          lineStyle: { color: 'rgba(139, 115, 85, 0.3)' }
        },
        splitArea: {
          areaStyle: { color: ['rgba(212, 196, 168, 0.1)', 'rgba(212, 196, 168, 0.2)'] }
        },
        axisLine: {
          lineStyle: { color: 'rgba(139, 115, 85, 0.5)' }
        }
      },
      series: [{
        type: 'radar',
        data: [{
          value: values,
          name: '作品数量',
          symbol: 'circle',
          symbolSize: 6,
          lineStyle: { color: '#c41e3a', width: 2 },
          areaStyle: { color: 'rgba(196, 30, 58, 0.3)' },
          itemStyle: { color: '#c41e3a' }
        }]
      }]
    })
  }
  
  // 趋势折线图
  trendChart = echarts.init(trendChartRef.value)
  const [userTrendRes, postTrendRes] = await Promise.all([getUserTrend(), getPostTrend()])
  
  if (userTrendRes.code === 200 && postTrendRes.code === 200) {
    const dates = userTrendRes.data.map(item => item.date)
    const userCounts = userTrendRes.data.map(item => item.count)
    const postCounts = postTrendRes.data.map(item => item.count)
    
    trendChart.setOption({
      tooltip: { trigger: 'axis' },
      legend: { data: ['新增用户', '新增帖子'], textStyle: { fontFamily: 'ZCOOL XiaoWei' } },
      grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
      xAxis: { type: 'category', boundaryGap: false, data: dates },
      yAxis: { type: 'value' },
      color: ['#c41e3a', '#8b7355'],
      series: [
        { name: '新增用户', type: 'line', smooth: true, data: userCounts, areaStyle: { opacity: 0.3 } },
        { name: '新增帖子', type: 'line', smooth: true, data: postCounts, areaStyle: { opacity: 0.3 } }
      ]
    })
  }
}

const handleResize = () => {
  styleChart?.resize()
  dynastyChart?.resize()
  trendChart?.resize()
}
</script>

<style scoped>
.dashboard-page {
  padding: 0;
}

.page-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 28px;
  color: #4a3728;
  margin-bottom: 24px;
  letter-spacing: 4px;
}

.stats-cards {
  display: grid;
  grid-template-columns: repeat(6, 1fr);
  gap: 16px;
  margin-bottom: 24px;
}

.stat-card {
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  display: flex;
  align-items: center;
  gap: 16px;
  box-shadow: 0 2px 12px rgba(74, 55, 40, 0.08);
  transition: transform 0.3s, box-shadow 0.3s;
}

.stat-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(74, 55, 40, 0.15);
}

.stat-icon {
  width: 50px;
  height: 50px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
  color: #fff;
}

.user-icon { background: linear-gradient(135deg, #c41e3a, #a01830); }
.work-icon { background: linear-gradient(135deg, #8b7355, #6b5344); }
.master-icon { background: linear-gradient(135deg, #6b5344, #4a3728); }
.post-icon { background: linear-gradient(135deg, #4a3728, #3d2d1f); }
.comment-icon { background: linear-gradient(135deg, #d4c4a8, #b8a88c); }
.collect-icon { background: linear-gradient(135deg, #c41e3a, #8b7355); }

.stat-info {
  display: flex;
  flex-direction: column;
}

.stat-value {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 28px;
  color: #4a3728;
  line-height: 1;
}

.stat-label {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 13px;
  color: #8b7355;
  margin-top: 4px;
}

.charts-row {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 24px;
  margin-bottom: 24px;
}

.chart-card {
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(74, 55, 40, 0.08);
}

.chart-card.wide {
  grid-column: span 2;
}

.chart-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 18px;
  color: #4a3728;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px solid #e8dcc8;
}

.chart-container {
  height: 300px;
}

.chart-container.radar-chart {
  height: 320px;
}

.rank-row {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 24px;
}

.rank-card {
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(74, 55, 40, 0.08);
}

.rank-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 18px;
  color: #4a3728;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px solid #e8dcc8;
  display: flex;
  align-items: center;
  gap: 8px;
}

.rank-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.rank-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 8px 12px;
  background: #f5f0e6;
  border-radius: 8px;
}

.rank-num {
  width: 24px;
  height: 24px;
  background: #d4c4a8;
  color: #4a3728;
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 14px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 6px;
}

.rank-num.top {
  background: #c41e3a;
  color: #fff;
}

.rank-name {
  flex: 1;
  font-family: 'ZCOOL XiaoWei', serif;
  color: #4a3728;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.rank-value {
  font-size: 13px;
  color: #8b7355;
}

@media (max-width: 1400px) {
  .stats-cards {
    grid-template-columns: repeat(3, 1fr);
  }
}

@media (max-width: 1000px) {
  .stats-cards {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .charts-row,
  .rank-row {
    grid-template-columns: 1fr;
  }
  
  .chart-card.wide {
    grid-column: span 1;
  }
}
</style>
