import axios from 'axios'

// 创建axios实例
const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

// 请求拦截器 - 添加token
request.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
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
request.interceptors.response.use(
  response => {
    return response.data
  },
  error => {
    if (error.response) {
      if (error.response.status === 401) {
        // token过期，清除登录状态
        localStorage.removeItem('token')
        localStorage.removeItem('userInfo')
        window.location.href = '/login'
      }
      return Promise.reject(error.response.data)
    }
    return Promise.reject(error)
  }
)

// ========== 轮播图 ==========
export const getBanners = () => {
  return request.get('/banner/list')
}

// ========== 书法作品 ==========
export const getCalligraphyList = (params = {}) => {
  return request.get('/work/list', { params })
}

export const getCalligraphyPage = (params = {}) => {
  return request.get('/work/page', { params })
}

export const getCalligraphyDetail = (id) => {
  return request.get(`/work/detail/${id}`)
}

// ========== 用户相关 ==========
export const login = (username, password) => {
  return request.post('/user/login', { username, password })
}

export const register = (userData) => {
  return request.post('/user/register', userData)
}

export const getUserInfo = () => {
  return request.get('/user/info')
}

export const updateUserInfo = (userInfo) => {
  return request.put('/user/update', userInfo)
}

// ========== 收藏相关 ==========
export const toggleCollect = (workId, isCollect) => {
  return request.post('/collect/toggle', { workId, isCollect })
}

export const getCollectList = () => {
  return request.get('/collect/list')
}

export const checkCollect = (workId) => {
  return request.get(`/collect/check/${workId}`)
}

// ========== 书法家 ==========
export const getCalligrapherList = () => {
  return request.get('/calligrapher/list')
}

export const getCalligrapherDetail = (id) => {
  return request.get(`/calligrapher/detail/${id}`)
}

// ========== 论坛相关 ==========
export const getForumCategories = () => {
  return request.get('/forum/category/list')
}

export const getForumPosts = (params = {}) => {
  return request.get('/forum/post/list', { params })
}

export const getForumPostDetail = (id) => {
  return request.get(`/forum/post/detail/${id}`)
}

export const getPostComments = (postId) => {
  return request.get(`/forum/comment/list/${postId}`)
}

export const addComment = (postId, content) => {
  return request.post('/forum/comment/add', { postId, content })
}

export const deleteComment = (commentId) => {
  return request.delete(`/forum/comment/delete/${commentId}`)
}

export const createPost = (postData) => {
  return request.post('/forum/post/create', postData)
}

export const likePost = (postId, isLike) => {
  return request.post('/forum/post/like', { postId, isLike })
}

// ========== 书法历史 ==========
export const getCalligraphyHistory = () => {
  return request.get('/history/list')
}

// ========== 文件上传 ==========
export const uploadFile = (file, type = 'common') => {
  const formData = new FormData()
  formData.append('file', file)
  formData.append('type', type)
  return request.post('/file/upload', formData, {
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// ========== AI助手 ==========
export const aiChat = (message) => {
  return request.post('/ai/chat', { message }, {
    timeout: 60000  // AI回复需要更长时间，设置60秒超时
  })
}

export default request
