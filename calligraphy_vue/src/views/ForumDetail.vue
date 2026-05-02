<template>
  <div class="forum-detail-page">
    <NavHeader />
    
    <main class="main-content" v-loading="loading">
      <!-- 返回按钮 -->
      <div class="back-bar">
        <el-button text @click="router.back()">
          <el-icon><ArrowLeft /></el-icon>
          返回论坛
        </el-button>
      </div>
      
      <!-- 帖子详情 -->
      <div class="post-detail" v-if="post">
        <div class="post-header">
          <div class="header-top">
            <div class="post-badges">
              <el-tag v-if="post.isTop" type="danger" size="small">置顶</el-tag>
              <el-tag v-if="post.isHot" type="warning" size="small">热门</el-tag>
              <el-tag type="info" size="small">{{ post.category }}</el-tag>
            </div>
          </div>
          <h1 class="post-title">{{ post.title }}</h1>
          <div class="author-info">
            <el-avatar :size="56" :src="post.author.avatar">
              {{ post.author.nickname.charAt(0) }}
            </el-avatar>
            <div class="author-meta">
              <span class="author-name">{{ post.author.nickname }}</span>
              <span class="post-time">发布于 {{ post.createTime }}</span>
            </div>
          </div>
        </div>
        
        <div class="post-body">
          <div class="post-content">{{ post.content }}</div>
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
        
        <div class="post-actions">
          <div class="stats">
            <div class="stat-item">
              <el-icon><View /></el-icon>
              <span>{{ post.viewCount }} 浏览</span>
            </div>
            <div class="stat-item">
              <el-icon><ChatDotRound /></el-icon>
              <span>{{ comments.length }} 评论</span>
            </div>
          </div>
          <el-button 
            :type="isLiked ? 'primary' : 'default'" 
            @click="handleLike"
            :loading="liking"
          >
            <el-icon><Star /></el-icon>
            {{ isLiked ? '已点赞' : '点赞' }} ({{ post.likeCount }})
          </el-button>
        </div>
      </div>
      
      <!-- 评论区 -->
      <div class="comment-section" v-if="post">
        <div class="section-header">
          <h2 class="section-title">
            <el-icon><ChatDotRound /></el-icon>
            评论区 ({{ comments.length }})
          </h2>
        </div>
        
        <!-- 发表评论 -->
        <div class="comment-form">
          <el-avatar :size="48" :src="userStore.userInfo?.avatar || '/images/avatar.png'">
            {{ userStore.userInfo?.nickname?.charAt(0) || '游' }}
          </el-avatar>
          <div class="form-content">
            <el-input
              v-model="commentContent"
              type="textarea"
              :rows="3"
              placeholder="写下你的评论..."
              maxlength="500"
              show-word-limit
            />
            <el-button 
              type="primary" 
              class="submit-btn"
              @click="submitComment"
              :loading="submitting"
              :disabled="!commentContent.trim()"
            >
              发表评论
            </el-button>
          </div>
        </div>
        
        <!-- 评论列表 -->
        <div class="comment-list">
          <div 
            v-for="comment in comments" 
            :key="comment.id" 
            class="comment-item"
          >
            <el-avatar :size="44" :src="comment.author.avatar">
              {{ comment.author.nickname.charAt(0) }}
            </el-avatar>
            <div class="comment-content">
              <div class="comment-header">
                <span class="commenter-name">{{ comment.author.nickname }}</span>
                <span class="comment-time">{{ comment.createTime }}</span>
                <el-button
                  v-if="userStore.userInfo?.id === comment.userId"
                  type="danger"
                  text
                  size="small"
                  class="delete-btn"
                  @click="handleDeleteComment(comment)"
                >
                  <el-icon><Delete /></el-icon>
                  删除
                </el-button>
              </div>
              <p class="comment-text">{{ comment.content }}</p>
            </div>
          </div>
          
          <el-empty v-if="comments.length === 0" description="暂无评论，快来抢沙发吧~" />
        </div>
      </div>
    </main>
    
    <PageFooter />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ArrowLeft, View, ChatDotRound, Star, Delete } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import NavHeader from '@/components/NavHeader.vue'
import PageFooter from '@/components/PageFooter.vue'
import { getForumPostDetail, getPostComments, addComment, likePost, deleteComment } from '@/api'
import { useUserStore } from '@/stores/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const loading = ref(false)
const post = ref(null)
const comments = ref([])
const commentContent = ref('')
const submitting = ref(false)
const isLiked = ref(false)
const liking = ref(false)

onMounted(async () => {
  await fetchPostDetail()
  await fetchComments()
  // 检查用户是否已点赞过该帖子
  checkLikeStatus()
})

// 检查点赞状态
const checkLikeStatus = () => {
  const likedPosts = JSON.parse(localStorage.getItem('likedPosts') || '[]')
  isLiked.value = likedPosts.includes(Number(route.params.id))
}

// 保存点赞状态到localStorage
const saveLikeStatus = (postId, liked) => {
  const likedPosts = JSON.parse(localStorage.getItem('likedPosts') || '[]')
  if (liked) {
    if (!likedPosts.includes(postId)) {
      likedPosts.push(postId)
    }
  } else {
    const index = likedPosts.indexOf(postId)
    if (index > -1) {
      likedPosts.splice(index, 1)
    }
  }
  localStorage.setItem('likedPosts', JSON.stringify(likedPosts))
}

const fetchPostDetail = async () => {
  loading.value = true
  try {
    const res = await getForumPostDetail(route.params.id)
    if (res.code === 200) {
      const data = res.data
      // 处理tags字段，后端返回的是逗号分隔的字符串
      if (data.tags && typeof data.tags === 'string') {
        data.tags = data.tags.split(',')
      }
      post.value = data
    } else {
      ElMessage.error(res.message)
      router.push('/forum')
    }
  } finally {
    loading.value = false
  }
}

const fetchComments = async () => {
  const res = await getPostComments(route.params.id)
  if (res.code === 200) {
    comments.value = res.data
  }
}

const submitComment = async () => {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录后再评论')
    router.push('/login')
    return
  }
  
  if (!commentContent.value.trim()) {
    ElMessage.warning('请输入评论内容')
    return
  }
  
  submitting.value = true
  try {
    const res = await addComment(route.params.id, commentContent.value)
    if (res.code === 200) {
      ElMessage.success('评论成功')
      commentContent.value = ''
      // 刷新评论列表
      await fetchComments()
      // 更新帖子评论数
      if (post.value) {
        post.value.commentCount++
      }
    }
  } finally {
    submitting.value = false
  }
}

const handleLike = async () => {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录后再点赞')
    router.push('/login')
    return
  }
  
  liking.value = true
  try {
    const newLikeStatus = !isLiked.value
    const res = await likePost(route.params.id, newLikeStatus)
    if (res.code === 200) {
      isLiked.value = res.data.isLiked
      post.value.likeCount = res.data.likeCount
      // 保存点赞状态到localStorage
      saveLikeStatus(Number(route.params.id), res.data.isLiked)
      ElMessage.success(res.message)
    }
  } finally {
    liking.value = false
  }
}

const handleDeleteComment = async (comment) => {
  try {
    await ElMessageBox.confirm('确定要删除这条评论吗？', '删除确认', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    const res = await deleteComment(comment.id)
    if (res.code === 200) {
      ElMessage.success('删除成功')
      // 刷新评论列表
      await fetchComments()
      // 更新帖子评论数
      if (post.value) {
        post.value.commentCount = Math.max(0, post.value.commentCount - 1)
      }
    } else {
      ElMessage.error(res.message || '删除失败')
    }
  } catch (error) {
    // 用户取消删除，不做处理
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}
</script>

<style scoped>
.forum-detail-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #f5f0e6 0%, #e8dcc8 100%);
}

.main-content {
  max-width: 900px;
  margin: 0 auto;
  padding: 100px 20px 40px;
}

.back-bar {
  margin-bottom: 20px;
}

.back-bar :deep(.el-button) {
  font-family: 'ZCOOL XiaoWei', serif;
  color: #8b7355;
}

.back-bar :deep(.el-button:hover) {
  color: #4a3728;
}

/* 帖子详情 */
.post-detail {
  background: linear-gradient(135deg, #faf7f2 0%, #f0e9dc 100%);
  border: 1px solid #d4c4a8;
  border-radius: 16px;
  overflow: hidden;
  box-shadow: 0 4px 20px rgba(139, 115, 85, 0.15);
}

.post-header {
  background: linear-gradient(135deg, #4a3728 0%, #6b5344 100%);
  padding: 30px;
}

.header-top {
  margin-bottom: 16px;
}

.post-badges {
  display: flex;
  gap: 8px;
}

.post-badges :deep(.el-tag) {
  font-family: 'ZCOOL XiaoWei', serif;
}

.post-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 32px;
  color: #f5f0e6;
  line-height: 1.4;
  margin-bottom: 20px;
}

.author-info {
  display: flex;
  align-items: center;
  gap: 16px;
}

.author-info :deep(.el-avatar) {
  border: 3px solid #f5f0e6;
  background: #8b7355;
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 24px;
}

.author-meta {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.author-name {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 18px;
  color: #f5f0e6;
  font-weight: 500;
}

.post-time {
  font-size: 14px;
  color: #d4c4a8;
}

.post-body {
  padding: 30px;
}

.post-content {
  font-size: 16px;
  color: #4a3728;
  line-height: 2;
  white-space: pre-wrap;
  margin-bottom: 24px;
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

.post-actions {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px 30px;
  border-top: 1px dashed #d4c4a8;
  background: #f5f0e6;
}

.stats {
  display: flex;
  gap: 24px;
}

.stat-item {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 14px;
  color: #8b7355;
}

.stat-item .el-icon {
  font-size: 18px;
}

/* 评论区 */
.comment-section {
  margin-top: 30px;
  background: linear-gradient(135deg, #faf7f2 0%, #f0e9dc 100%);
  border: 1px solid #d4c4a8;
  border-radius: 16px;
  padding: 30px;
  box-shadow: 0 4px 20px rgba(139, 115, 85, 0.15);
}

.section-header {
  margin-bottom: 24px;
}

.section-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 28px;
  color: #4a3728;
  display: flex;
  align-items: center;
  gap: 10px;
}

.section-title .el-icon {
  color: #c41e3a;
}

.comment-form {
  display: flex;
  gap: 16px;
  margin-bottom: 30px;
  padding-bottom: 24px;
  border-bottom: 1px dashed #d4c4a8;
}

.comment-form :deep(.el-avatar) {
  flex-shrink: 0;
  background: #8b7355;
  font-family: 'Ma Shan Zheng', cursive;
}

.form-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.submit-btn {
  align-self: flex-end;
  font-family: 'ZCOOL XiaoWei', serif;
  background: #c41e3a;
  border-color: #c41e3a;
}

.submit-btn:hover:not(:disabled) {
  background: #a01830;
  border-color: #a01830;
}

.comment-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.comment-item {
  display: flex;
  gap: 16px;
  padding: 20px;
  background: #f5f0e6;
  border-radius: 12px;
}

.comment-item :deep(.el-avatar) {
  flex-shrink: 0;
  background: #8b7355;
  font-family: 'Ma Shan Zheng', cursive;
}

.comment-content {
  flex: 1;
}

.comment-header {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 8px;
}

.commenter-name {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 15px;
  color: #4a3728;
  font-weight: 500;
}

.comment-time {
  font-size: 13px;
  color: #8b7355;
}

.delete-btn {
  margin-left: auto;
  font-family: 'ZCOOL XiaoWei', serif;
}

.delete-btn:hover {
  color: #c41e3a;
}

.comment-text {
  font-size: 15px;
  color: #4a3728;
  line-height: 1.8;
}

@media (max-width: 768px) {
  .post-title {
    font-size: 24px;
  }
  
  .post-header {
    padding: 20px;
  }
  
  .post-body {
    padding: 20px;
  }
  
  .post-actions {
    flex-direction: column;
    gap: 16px;
    align-items: flex-start;
  }
  
  .comment-form {
    flex-direction: column;
    align-items: center;
  }
  
  .form-content {
    width: 100%;
  }
}
</style>
