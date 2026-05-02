<template>
  <div class="app-container">
    <router-view />
  </div>
</template>

<script setup>
import { onMounted } from 'vue'
import { useCalligraphyStore } from '@/stores/calligraphy'
import { useUserStore } from '@/stores/user'

const calligraphyStore = useCalligraphyStore()
const userStore = useUserStore()

onMounted(() => {
  // 如果用户已登录，初始化收藏列表
  if (userStore.isLoggedIn) {
    calligraphyStore.fetchCollectList()
  }
})
</script>

<style scoped>
.app-container {
  min-height: 100vh;
  background: linear-gradient(135deg, #f5f0e6 0%, #e8dcc8 100%);
}
</style>
