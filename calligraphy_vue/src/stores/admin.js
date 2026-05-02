import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { adminLogin as loginApi, getAdminInfo as getInfoApi } from '@/api/admin'

export const useAdminStore = defineStore('admin', () => {
  const token = ref(localStorage.getItem('adminToken') || '')
  const adminInfo = ref(JSON.parse(localStorage.getItem('adminInfo') || 'null'))

  const isLoggedIn = computed(() => !!token.value)

  const login = async (username, password) => {
    const res = await loginApi(username, password)
    if (res.code === 200) {
      token.value = res.data.token
      adminInfo.value = res.data.adminInfo
      localStorage.setItem('adminToken', res.data.token)
      localStorage.setItem('adminInfo', JSON.stringify(res.data.adminInfo))
    }
    return res
  }

  const logout = () => {
    token.value = ''
    adminInfo.value = null
    localStorage.removeItem('adminToken')
    localStorage.removeItem('adminInfo')
  }

  const fetchAdminInfo = async () => {
    if (!token.value) return
    try {
      const res = await getInfoApi()
      if (res.code === 200) {
        adminInfo.value = res.data
        localStorage.setItem('adminInfo', JSON.stringify(res.data))
      }
    } catch (e) {
      logout()
    }
  }

  const setAdminInfo = (info) => {
    adminInfo.value = info
    localStorage.setItem('adminInfo', JSON.stringify(info))
  }

  return {
    token,
    adminInfo,
    isLoggedIn,
    login,
    logout,
    fetchAdminInfo,
    setAdminInfo
  }
})
