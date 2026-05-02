import axios from 'axios'

// 创建管理员端axios实例
const adminRequest = axios.create({
  baseURL: '/api/admin',
  timeout: 10000
})

// 请求拦截器 - 添加token
adminRequest.interceptors.request.use(
  config => {
    const token = localStorage.getItem('adminToken')
    if (token) {
      config.headers['Authorization'] = `Bearer ${token}`
    }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// 响应拦截器
adminRequest.interceptors.response.use(
  response => {
    return response.data
  },
  error => {
    if (error.response) {
      if (error.response.status === 401) {
        localStorage.removeItem('adminToken')
        localStorage.removeItem('adminInfo')
        window.location.href = '/admin/login'
      }
      return Promise.reject(error.response.data)
    }
    return Promise.reject(error)
  }
)

// ========== 管理员登录 ==========
export const adminLogin = (username, password) => {
  return adminRequest.post('/login', { username, password })
}

export const getAdminInfo = () => {
  return adminRequest.get('/info')
}

// ========== 数据统计 ==========
export const getDashboardStats = () => {
  return adminRequest.get('/statistics/dashboard')
}

export const getWorkStyleStats = () => {
  return adminRequest.get('/statistics/work/style')
}

export const getWorkDynastyStats = () => {
  return adminRequest.get('/statistics/work/dynasty')
}

export const getHotWorks = (limit = 10) => {
  return adminRequest.get('/statistics/work/hot', { params: { limit } })
}

export const getUserTrend = () => {
  return adminRequest.get('/statistics/user/trend')
}

export const getPostTrend = () => {
  return adminRequest.get('/statistics/post/trend')
}

export const getCollectRank = (limit = 10) => {
  return adminRequest.get('/statistics/collect/rank', { params: { limit } })
}

// ========== 用户管理 ==========
export const getUserList = (params) => {
  return adminRequest.get('/user/list', { params })
}

export const getUserDetail = (id) => {
  return adminRequest.get(`/user/detail/${id}`)
}

export const addUser = (data) => {
  return adminRequest.post('/user/add', data)
}

export const updateUser = (data) => {
  return adminRequest.put('/user/update', data)
}

export const deleteUser = (id) => {
  return adminRequest.delete(`/user/delete/${id}`)
}

export const updateUserStatus = (id, status) => {
  return adminRequest.put(`/user/status/${id}`, null, { params: { status } })
}

// ========== 作品管理 ==========
export const getWorkList = (params) => {
  // 支持 keyword 和 dynasty 筛选
  return adminRequest.get('/work/list', { params })
}

export const getWorkDetail = (id) => {
  return adminRequest.get(`/work/detail/${id}`)
}

export const addWork = (data) => {
  return adminRequest.post('/work/add', data)
}

export const updateWork = (data) => {
  return adminRequest.put('/work/update', data)
}

export const deleteWork = (id) => {
  return adminRequest.delete(`/work/delete/${id}`)
}

// ========== 书法家管理 ==========
export const getCalligrapherList = (params) => {
  return adminRequest.get('/calligrapher/list', { params })
}

export const getCalligrapherDetail = (id) => {
  return adminRequest.get(`/calligrapher/detail/${id}`)
}

export const addCalligrapher = (data) => {
  return adminRequest.post('/calligrapher/add', data)
}

export const updateCalligrapher = (data) => {
  return adminRequest.put('/calligrapher/update', data)
}

export const deleteCalligrapher = (id) => {
  return adminRequest.delete(`/calligrapher/delete/${id}`)
}

// ========== 轮播图管理 ==========
export const getBannerList = (params) => {
  return adminRequest.get('/banner/list', { params })
}

export const getBannerDetail = (id) => {
  return adminRequest.get(`/banner/detail/${id}`)
}

export const addBanner = (data) => {
  return adminRequest.post('/banner/add', data)
}

export const updateBanner = (data) => {
  return adminRequest.put('/banner/update', data)
}

export const deleteBanner = (id) => {
  return adminRequest.delete(`/banner/delete/${id}`)
}

export const updateBannerStatus = (id, status) => {
  return adminRequest.put(`/banner/status/${id}`, null, { params: { status } })
}

// ========== 论坛管理 ==========
export const getForumCategoryList = () => {
  return adminRequest.get('/forum/category/list')
}

export const addForumCategory = (data) => {
  return adminRequest.post('/forum/category/add', data)
}

export const updateForumCategory = (data) => {
  return adminRequest.put('/forum/category/update', data)
}

export const deleteForumCategory = (id) => {
  return adminRequest.delete(`/forum/category/delete/${id}`)
}

export const getPostList = (params) => {
  return adminRequest.get('/forum/post/list', { params })
}

export const getPostDetail = (id) => {
  return adminRequest.get(`/forum/post/detail/${id}`)
}

export const updatePost = (data) => {
  return adminRequest.put('/forum/post/update', data)
}

export const deletePost = (id) => {
  return adminRequest.delete(`/forum/post/delete/${id}`)
}

export const togglePostTop = (id, isTop) => {
  return adminRequest.put(`/forum/post/top/${id}`, null, { params: { isTop } })
}

export const togglePostHot = (id, isHot) => {
  return adminRequest.put(`/forum/post/hot/${id}`, null, { params: { isHot } })
}

export const getCommentList = (params) => {
  return adminRequest.get('/forum/comment/list', { params })
}

export const deleteComment = (id) => {
  return adminRequest.delete(`/forum/comment/delete/${id}`)
}

// ========== 书法历史管理 ==========
export const getHistoryList = (params) => {
  return adminRequest.get('/history/list', { params })
}

export const getHistoryDetail = (id) => {
  return adminRequest.get(`/history/detail/${id}`)
}

export const addHistory = (data) => {
  return adminRequest.post('/history/add', data)
}

export const updateHistory = (data) => {
  return adminRequest.put('/history/update', data)
}

export const deleteHistory = (id) => {
  return adminRequest.delete(`/history/delete/${id}`)
}

// ========== 管理员个人中心 ==========
export const updateAdminProfile = (data) => {
  return adminRequest.put('/profile', data)
}

export const updateAdminPassword = (data) => {
  return adminRequest.put('/password', data)
}

// ========== 文件上传 ==========
export const uploadFile = (file, type = 'common') => {
  const formData = new FormData()
  formData.append('file', file)
  formData.append('type', type)
  return axios.post('/api/file/upload', formData, {
    headers: {
      'Content-Type': 'multipart/form-data',
      'Authorization': `Bearer ${localStorage.getItem('adminToken')}`
    }
  }).then(res => res.data)
}

export default adminRequest
