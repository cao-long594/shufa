import { defineStore } from 'pinia'
import { ref } from 'vue'
import { getCalligraphyList, getCalligraphyDetail, toggleCollect, getCollectList, checkCollect } from '@/api'

export const useCalligraphyStore = defineStore('calligraphy', () => {
  const workList = ref([])
  const currentWork = ref(null)
  const collectList = ref([])
  const loading = ref(false)

  const fetchWorkList = async (params = {}) => {
    loading.value = true
    try {
      const res = await getCalligraphyList(params)
      if (res.code === 200) {
        workList.value = res.data
      }
    } finally {
      loading.value = false
    }
  }

  const fetchWorkDetail = async (id) => {
    loading.value = true
    try {
      const res = await getCalligraphyDetail(id)
      if (res.code === 200) {
        currentWork.value = res.data
      }
      return res
    } finally {
      loading.value = false
    }
  }

  const toggleCollectWork = async (workId, isCollect) => {
    const res = await toggleCollect(workId, isCollect)
    if (res.code === 200) {
      // 重新获取收藏列表
      await fetchCollectList()
    }
    return res
  }

  const fetchCollectList = async () => {
    const token = localStorage.getItem('token')
    if (!token) {
      collectList.value = []
      return
    }
    try {
      const res = await getCollectList()
      if (res.code === 200) {
        collectList.value = res.data
      }
    } catch (e) {
      collectList.value = []
    }
  }

  const isCollected = (workId) => {
    return collectList.value.some(c => c.id === workId)
  }

  const checkWorkCollected = async (workId) => {
    const token = localStorage.getItem('token')
    if (!token) return false
    try {
      const res = await checkCollect(workId)
      return res.code === 200 && res.data.isCollected
    } catch (e) {
      return false
    }
  }

  return {
    workList,
    currentWork,
    collectList,
    loading,
    fetchWorkList,
    fetchWorkDetail,
    toggleCollectWork,
    fetchCollectList,
    isCollected,
    checkWorkCollected
  }
})
