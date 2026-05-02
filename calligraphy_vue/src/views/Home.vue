<template>
  <div class="home-page">
    <NavHeader />
    
    <main class="main-content">
      <!-- 轮播图 -->
      <BannerCarousel />
      
      <!-- 特色介绍 -->
      <section class="features-section">
        <h2 class="section-title">
          <span class="title-decoration">❖</span>
          翰墨风华
          <span class="title-decoration">❖</span>
        </h2>
        <div class="features-grid">
          <div class="feature-item">
            <div class="feature-icon">行</div>
            <h3>行书</h3>
            <p>行云流水，气韵生动</p>
          </div>
          <div class="feature-item">
            <div class="feature-icon">楷</div>
            <h3>楷书</h3>
            <p>端庄典雅，法度森严</p>
          </div>
          <div class="feature-item">
            <div class="feature-icon">草</div>
            <h3>草书</h3>
            <p>龙飞凤舞，意境深远</p>
          </div>
          <div class="feature-item">
            <div class="feature-icon">篆</div>
            <h3>篆书</h3>
            <p>古朴典雅，源远流长</p>
          </div>
          <div class="feature-item">
            <div class="feature-icon">隶</div>
            <h3>隶书</h3>
            <p>蚂头雁尾，古拙浑厚</p>
          </div>
        </div>
      </section>
      
      <!-- 精选作品 -->
      <section class="works-section">
        <div class="section-header">
          <h2 class="section-title">
            <span class="title-decoration">❖</span>
            精选作品
            <span class="title-decoration">❖</span>
          </h2>
          <router-link to="/list" class="view-all">
            查看全部 →
          </router-link>
        </div>
        
        <div class="works-grid" v-loading="loading">
          <CalligraphyCard 
            v-for="work in featuredWorks" 
            :key="work.id" 
            :work="work"
          />
        </div>
      </section>
      
      <!-- 关于书法 -->
      <section class="about-section">
        <div class="about-content">
          <h2 class="about-title">书法之道</h2>
          <p class="about-text">
            书法是中华民族独特的艺术瑰宝，承载着数千年的文化底蕴。
            从甲骨文到楷书，从王羲之到颜真卿，每一笔每一划都凝聚着先人的智慧与情感。
            在这里，我们邀您共同品鉴历代名家真迹，感受翰墨之美，传承文化之魂。
          </p>
          <el-button class="explore-btn" @click="$router.push('/list')">
            开始鉴赏
          </el-button>
        </div>
        <div class="about-decoration">
          <div class="seal-large">墨</div>
        </div>
      </section>
    </main>
    
    <PageFooter />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import NavHeader from '@/components/NavHeader.vue'
import BannerCarousel from '@/components/BannerCarousel.vue'
import CalligraphyCard from '@/components/CalligraphyCard.vue'
import PageFooter from '@/components/PageFooter.vue'
import { useCalligraphyStore } from '@/stores/calligraphy'
import { storeToRefs } from 'pinia'

const calligraphyStore = useCalligraphyStore()
const { loading } = storeToRefs(calligraphyStore)

const featuredWorks = ref([])

onMounted(async () => {
  await calligraphyStore.fetchWorkList()
  // 取前4个作为精选
  featuredWorks.value = calligraphyStore.workList.slice(0, 4)
})
</script>

<style scoped>
.home-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #f5f0e6 0%, #e8dcc8 100%);
}

.main-content {
  max-width: 1400px;
  margin: 0 auto;
  padding: 0 20px;
}

.section-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 36px;
  color: #4a3728;
  text-align: center;
  margin-bottom: 40px;
  letter-spacing: 8px;
}

.title-decoration {
  color: #c41e3a;
  margin: 0 16px;
}

/* 特色介绍 */
.features-section {
  padding: 60px 0;
}

.features-grid {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 20px;}

.feature-item {
  background: linear-gradient(135deg, #faf7f2 0%, #f0e9dc 100%);
  border: 1px solid #d4c4a8;
  border-radius: 16px;
  padding: 30px 16px;
  text-align: center;
  transition: all 0.4s ease;}

.feature-item:hover {
  transform: translateY(-8px);
  box-shadow: 0 12px 32px rgba(139, 115, 85, 0.2);
}

.feature-icon {
  width: 60px;
  height: 60px;
  margin: 0 auto 16px;
  background: linear-gradient(135deg, #8b7355 0%, #6b5344 100%);
  color: #f5f0e6;
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 32px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 50%;}

.feature-item h3 {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 22px;
  color: #4a3728;
  margin-bottom: 8px;}

.feature-item p {
  font-size: 14px;
  color: #8b7355;
}

/* 精选作品 */
.works-section {
  padding: 60px 0;
}

.section-header {
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  margin-bottom: 40px;
}

.view-all {
  position: absolute;
  right: 0;
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 16px;
  color: #8b7355;
  text-decoration: none;
  transition: color 0.3s;
}

.view-all:hover {
  color: #c41e3a;
}

.works-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 24px;
}

/* 关于书法 */
.about-section {
  padding: 80px 60px;
  margin: 40px 0;
  background: linear-gradient(135deg, #4a3728 0%, #6b5344 100%);
  border-radius: 20px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  position: relative;
  overflow: hidden;
}

.about-content {
  max-width: 600px;
  z-index: 1;
}

.about-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 42px;
  color: #f5f0e6;
  margin-bottom: 24px;
  letter-spacing: 6px;
}

.about-text {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 17px;
  color: #d4c4a8;
  line-height: 2;
  margin-bottom: 32px;
}

.explore-btn {
  background: #c41e3a;
  border: none;
  color: #fff;
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 18px;
  padding: 14px 40px;
  border-radius: 8px;
  letter-spacing: 4px;
}

.explore-btn:hover {
  background: #a01830;
}

.about-decoration {
  position: relative;
  z-index: 1;
}

.seal-large {
  width: 150px;
  height: 150px;
  background: #c41e3a;
  color: #fff;
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 80px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 12px;
  transform: rotate(-10deg);
  box-shadow: 4px 4px 20px rgba(0, 0, 0, 0.3);
}

@media (max-width: 1200px) {
  .features-grid,
  .works-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .features-grid,
  .works-grid {
    grid-template-columns: 1fr;
  }
  
  .about-section {
    flex-direction: column;
    text-align: center;
    padding: 50px 30px;
  }
  
  .about-decoration {
    margin-top: 30px;
  }
}
</style>
