<template>
  <div class="banner-carousel">
    <el-carousel :interval="5000" height="420px" indicator-position="outside">
      <el-carousel-item v-for="item in banners" :key="item.id">
        <div class="banner-item" :style="{ backgroundImage: `url(${item.image})` }" @click="handleBannerClick(item)">
          <div class="banner-overlay">
            <div class="banner-content">
              <h2 class="banner-title">{{ item.title }}</h2>
              <p class="banner-desc">{{ item.description }}</p>
              <el-button class="explore-btn" @click.stop="handleBannerClick(item)">
                {{ item.link ? '立即查看' : '探索更多' }}
              </el-button>
            </div>
          </div>
        </div>
      </el-carousel-item>
    </el-carousel>
    
    <!-- 装饰边框 -->
    <div class="corner-decoration top-left"></div>
    <div class="corner-decoration top-right"></div>
    <div class="corner-decoration bottom-left"></div>
    <div class="corner-decoration bottom-right"></div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getBanners } from '@/api'

const router = useRouter()
const banners = ref([])

onMounted(async () => {
  const res = await getBanners()
  if (res.code === 200) {
    banners.value = res.data
  }
})

const handleBannerClick = (item) => {
  if (item.link) {
    // 判断是外部链接还是内部链接
    if (item.link.startsWith('http://') || item.link.startsWith('https://')) {
      window.open(item.link, '_blank')
    } else {
      router.push(item.link)
    }
  } else {
    router.push('/list')
  }
}
</script>

<style scoped>
.banner-carousel {
  position: relative;
  margin: 90px 40px 40px;
  border: 3px solid #8b7355;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 8px 32px rgba(74, 55, 40, 0.2);
}

.banner-item {
  width: 100%;
  height: 100%;
  background-size: cover;
  background-position: center;
  cursor: pointer;
}

.banner-overlay {
  width: 100%;
  height: 100%;
  background: linear-gradient(
    135deg,
    rgba(74, 55, 40, 0.85) 0%,
    rgba(107, 83, 68, 0.7) 50%,
    rgba(74, 55, 40, 0.85) 100%
  );
  display: flex;
  align-items: center;
  justify-content: center;
}

.banner-content {
  text-align: center;
  color: #f5f0e6;
}

.banner-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 52px;
  margin-bottom: 16px;
  letter-spacing: 8px;
  text-shadow: 3px 3px 6px rgba(0, 0, 0, 0.4);
}

.banner-desc {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 22px;
  margin-bottom: 32px;
  letter-spacing: 4px;
  opacity: 0.9;
}

.explore-btn {
  background: linear-gradient(135deg, #c41e3a 0%, #a01830 100%);
  border: none;
  color: #fff;
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 18px;
  padding: 14px 40px;
  border-radius: 6px;
  letter-spacing: 4px;
  transition: all 0.3s ease;
}

.explore-btn:hover {
  transform: translateY(-3px);
  box-shadow: 0 6px 20px rgba(196, 30, 58, 0.4);
}

.corner-decoration {
  position: absolute;
  width: 30px;
  height: 30px;
  border: 3px solid #c41e3a;
  z-index: 10;
}

.top-left {
  top: 10px;
  left: 10px;
  border-right: none;
  border-bottom: none;
}

.top-right {
  top: 10px;
  right: 10px;
  border-left: none;
  border-bottom: none;
}

.bottom-left {
  bottom: 10px;
  left: 10px;
  border-right: none;
  border-top: none;
}

.bottom-right {
  bottom: 10px;
  right: 10px;
  border-left: none;
  border-top: none;
}

:deep(.el-carousel__indicators--outside) {
  margin-top: -30px;
}

:deep(.el-carousel__indicator--horizontal .el-carousel__button) {
  width: 30px;
  height: 4px;
  background: #8b7355;
  border-radius: 2px;
}

:deep(.el-carousel__indicator--horizontal.is-active .el-carousel__button) {
  background: #c41e3a;
}
</style>
