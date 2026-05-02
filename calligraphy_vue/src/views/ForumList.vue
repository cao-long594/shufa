<template>
  <div class="forum-page">
    <NavHeader />
    
    <main class="main-content">
      <div class="page-header">
        <h1 class="page-title">书法论坛</h1>
        <p class="page-subtitle">交流书法心得，共享翰墨之乐</p>
      </div>
      
      <!-- 操作栏 -->
      <div class="action-bar">
        <div class="category-tabs">
          <el-radio-group v-model="currentCategory" @change="handleCategoryChange">
            <el-radio-button 
              v-for="cat in categories" 
              :key="cat.id" 
              :value="cat.value"
            >
              {{ cat.name }}
            </el-radio-button>
          </el-radio-group>
        </div>
        
        <div class="action-right">
          <el-input
            v-model="searchKeyword"
            placeholder="搜索帖子..."
            :prefix-icon="Search"
            clearable
            style="width: 240px"
            @keyup.enter="handleSearch"
            @clear="handleSearch"
          />
          <el-button type="primary" class="post-btn" @click="showPostDialog = true">
            <el-icon><EditPen /></el-icon>
            发表帖子
          </el-button>
        </div>
      </div>
      
      <!-- 帖子列表 -->
      <div class="post-list" v-loading="loading">
        <div 
          v-for="post in postList" 
          :key="post.id" 
          class="post-card"
          @click="goDetail(post.id)"
        >
          <div class="post-header">
            <div class="author-info">
              <el-avatar :size="48" :src="post.author.avatar">
                {{ post.author.nickname.charAt(0) }}
              </el-avatar>
              <div class="author-meta">
                <span class="author-name">{{ post.author.nickname }}</span>
                <span class="post-time">{{ post.createTime }}</span>
              </div>
            </div>
            <div class="post-badges">
              <el-tag v-if="post.isTop" type="danger" size="small">置顶</el-tag>
              <el-tag v-if="post.isHot" type="warning" size="small">热门</el-tag>
              <el-tag type="info" size="small">{{ post.category }}</el-tag>
            </div>
          </div>
          
          <div class="post-body">
            <h3 class="post-title">{{ post.title }}</h3>
            <p class="post-content">{{ post.content }}</p>
            <div class="post-tags">
              <el-tag 
                v-for="tag in post.tags" 
                :key="tag" 
                size="small"
                effect="plain"
              >
                #{{ tag }}
              </el-tag>
            </div>
          </div>
          
          <div class="post-footer">
            <div class="stat-item">
              <el-icon><View /></el-icon>
              <span>{{ post.viewCount }}</span>
            </div>
            <div class="stat-item">
              <el-icon><ChatDotRound /></el-icon>
              <span>{{ post.commentCount }}</span>
            </div>
            <div class="stat-item">
              <el-icon><Star /></el-icon>
              <span>{{ post.likeCount }}</span>
            </div>
          </div>
        </div>
        
        <el-empty v-if="!loading && postList.length === 0" description="暂无相关帖子">
          <el-button type="primary" @click="resetFilter">查看全部</el-button>
        </el-empty>
      </div>
    </main>
    
    <PageFooter />
    
    <!-- 发帖弹窗 -->
    <el-dialog 
      v-model="showPostDialog" 
      title="发表帖子" 
      width="600px"
      :close-on-click-modal="false"
      class="post-dialog"
    >
      <el-form :model="postForm" :rules="postRules" ref="postFormRef" label-width="80px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="postForm.title" placeholder="请输入帖子标题" maxlength="50" show-word-limit />
        </el-form-item>
        <el-form-item label="分类" prop="category">
          <el-select v-model="postForm.category" placeholder="请选择分类" style="width: 100%">
            <el-option 
              v-for="cat in categories.filter(c => c.value)" 
              :key="cat.id" 
              :label="cat.name" 
              :value="cat.value" 
            />
          </el-select>
        </el-form-item>
        <el-form-item label="内容" prop="content">
          <el-input 
            v-model="postForm.content" 
            type="textarea" 
            :rows="6" 
            placeholder="请输入帖子内容"
            maxlength="2000"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="标签">
          <el-select 
            v-model="postForm.tags" 
            multiple 
            filterable 
            allow-create 
            placeholder="添加标签（可自定义）"
            style="width: 100%"
          >
            <el-option label="入门" value="入门" />
            <el-option label="临摹" value="临摹" />
            <el-option label="心得分享" value="心得分享" />
            <el-option label="求助" value="求助" />
            <el-option label="工具" value="工具" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showPostDialog = false">取消</el-button>
        <el-button type="primary" @click="submitPost" :loading="submitting">发表</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { Search, EditPen, View, ChatDotRound, Star } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import NavHeader from '@/components/NavHeader.vue'
import PageFooter from '@/components/PageFooter.vue'
import { getForumCategories, getForumPosts, createPost } from '@/api'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const userStore = useUserStore()

const loading = ref(false)
const categories = ref([])
const postList = ref([])
const currentCategory = ref('')
const searchKeyword = ref('')

// 发帖相关
const showPostDialog = ref(false)
const submitting = ref(false)
const postFormRef = ref(null)
const postForm = reactive({
  title: '',
  category: '',
  content: '',
  tags: []
})
const postRules = {
  title: [{ required: true, message: '请输入帖子标题', trigger: 'blur' }],
  category: [{ required: true, message: '请选择分类', trigger: 'change' }],
  content: [{ required: true, message: '请输入帖子内容', trigger: 'blur' }]
}

onMounted(async () => {
  await fetchCategories()
  await fetchPosts()
})

const fetchCategories = async () => {
  const res = await getForumCategories()
  if (res.code === 200) {
    // 添加"全部"选项
    categories.value = [{ id: 0, name: '全部', value: '' }, ...res.data.map(c => ({ ...c, value: c.name }))]
  }
}

const fetchPosts = async () => {
  loading.value = true
  try {
    const res = await getForumPosts({
      category: currentCategory.value,
      keyword: searchKeyword.value
    })
    if (res.code === 200) {
      // 处理tags字段
      postList.value = res.data.map(post => ({
        ...post,
        tags: post.tags && typeof post.tags === 'string' ? post.tags.split(',') : (post.tags || [])
      }))
    }
  } finally {
    loading.value = false
  }
}

const handleCategoryChange = () => {
  fetchPosts()
}

const handleSearch = () => {
  fetchPosts()
}

const resetFilter = () => {
  currentCategory.value = ''
  searchKeyword.value = ''
  fetchPosts()
}

const goDetail = (id) => {
  router.push(`/forum/${id}`)
}

const submitPost = async () => {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录后再发帖')
    router.push('/login')
    return
  }
  
  await postFormRef.value.validate(async (valid) => {
    if (valid) {
      submitting.value = true
      try {
        // 将tags数组转为逗号分隔的字符串
        const postData = {
          ...postForm,
          tags: postForm.tags.join(',')
        }
        const res = await createPost(postData)
        if (res.code === 200) {
          ElMessage.success('发帖成功')
          showPostDialog.value = false
          // 重置表单
          postForm.title = ''
          postForm.category = ''
          postForm.content = ''
          postForm.tags = []
          // 刷新列表
          fetchPosts()
        }
      } finally {
        submitting.value = false
      }
    }
  })
}
</script>

<style scoped>
.forum-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #f5f0e6 0%, #e8dcc8 100%);
}

.main-content {
  max-width: 1200px;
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
  letter-spacing: 8px;
  margin-bottom: 16px;
}

.page-subtitle {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 18px;
  color: #8b7355;
}

.action-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
  flex-wrap: wrap;
  gap: 16px;
}

.category-tabs :deep(.el-radio-button__inner) {
  font-family: 'ZCOOL XiaoWei', serif;
  background: #faf7f2;
  border-color: #d4c4a8;
  color: #6b5344;
}

.category-tabs :deep(.el-radio-button__original-radio:checked + .el-radio-button__inner) {
  background: #4a3728;
  border-color: #4a3728;
  color: #fff;
}

.action-right {
  display: flex;
  gap: 12px;
  align-items: center;
}

.post-btn {
  font-family: 'ZCOOL XiaoWei', serif;
  background: #c41e3a;
  border-color: #c41e3a;
}

.post-btn:hover {
  background: #a01830;
  border-color: #a01830;
}

.post-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.post-card {
  background: linear-gradient(135deg, #faf7f2 0%, #f0e9dc 100%);
  border: 1px solid #d4c4a8;
  border-radius: 12px;
  padding: 24px;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 2px 12px rgba(139, 115, 85, 0.1);
}

.post-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(139, 115, 85, 0.2);
}

.post-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 16px;
}

.author-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.author-info :deep(.el-avatar) {
  background: #8b7355;
  font-family: 'Ma Shan Zheng', cursive;
}

.author-meta {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.author-name {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 16px;
  color: #4a3728;
  font-weight: 500;
}

.post-time {
  font-size: 13px;
  color: #8b7355;
}

.post-badges {
  display: flex;
  gap: 8px;
}

.post-badges :deep(.el-tag) {
  font-family: 'ZCOOL XiaoWei', serif;
}

.post-body {
  margin-bottom: 16px;
}

.post-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 24px;
  color: #4a3728;
  margin-bottom: 12px;
  line-height: 1.4;
}

.post-content {
  font-size: 15px;
  color: #666;
  line-height: 1.8;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  margin-bottom: 12px;
}

.post-tags {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}

.post-tags :deep(.el-tag) {
  font-family: 'ZCOOL XiaoWei', serif;
  background: transparent;
  border-color: #d4c4a8;
  color: #8b7355;
}

.post-footer {
  display: flex;
  gap: 24px;
  padding-top: 16px;
  border-top: 1px dashed #d4c4a8;
}

.stat-item {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 14px;
  color: #8b7355;
}

.stat-item .el-icon {
  font-size: 16px;
}

/* 发帖弹窗样式 */
:deep(.post-dialog .el-dialog__header) {
  background: linear-gradient(135deg, #4a3728 0%, #6b5344 100%);
  margin-right: 0;
  padding: 16px 20px;
}

:deep(.post-dialog .el-dialog__title) {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 24px;
  color: #f5f0e6;
  letter-spacing: 4px;
}

:deep(.post-dialog .el-dialog__headerbtn .el-dialog__close) {
  color: #f5f0e6;
}

:deep(.post-dialog .el-dialog__body) {
  background: #faf7f2;
}

:deep(.post-dialog .el-dialog__footer) {
  background: #faf7f2;
  border-top: 1px dashed #d4c4a8;
}

@media (max-width: 768px) {
  .action-bar {
    flex-direction: column;
    align-items: stretch;
  }
  
  .action-right {
    flex-direction: column;
  }
  
  .action-right .el-input {
    width: 100% !important;
  }
  
  .page-title {
    font-size: 36px;
  }
  
  .post-header {
    flex-direction: column;
    gap: 12px;
  }
}
</style>
