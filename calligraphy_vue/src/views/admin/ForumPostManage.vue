<template>
  <div class="manage-page">
    <div class="page-header">
      <h2 class="page-title">帖子管理</h2>
    </div>
    
    <div class="search-bar">
      <el-input v-model="searchKeyword" placeholder="搜索帖子标题" clearable style="width: 240px" @keyup.enter="handleSearch">
        <template #prefix><el-icon><Search /></el-icon></template>
      </el-input>
      <el-button type="primary" @click="handleSearch">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>
    
    <el-table :data="tableData" v-loading="loading" class="data-table">
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="title" label="标题" min-width="200" show-overflow-tooltip />
      <el-table-column prop="author.nickname" label="作者" width="120" />
      <el-table-column prop="category" label="分类" width="100" />
      <el-table-column prop="viewCount" label="浏览" width="80" />
      <el-table-column prop="likeCount" label="点赞" width="80" />
      <el-table-column prop="commentCount" label="评论" width="80" />
      <el-table-column prop="isTop" label="置顶" width="80">
        <template #default="{ row }">
          <el-switch v-model="row.isTop" :active-value="1" :inactive-value="0" @change="handleTopChange(row)" />
        </template>
      </el-table-column>
      <el-table-column prop="isHot" label="热门" width="80">
        <template #default="{ row }">
          <el-switch v-model="row.isHot" :active-value="1" :inactive-value="0" @change="handleHotChange(row)" />
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="发布时间" width="170" />
      <el-table-column label="操作" width="120" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" link @click="handleView(row)">查看</el-button>
          <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <div class="pagination-wrapper">
      <el-pagination v-model:current-page="pageNum" v-model:page-size="pageSize" :total="total" :page-sizes="[10, 20, 50]" layout="total, sizes, prev, pager, next, jumper" @size-change="loadData" @current-change="loadData" />
    </div>
    
    <el-dialog v-model="dialogVisible" title="帖子详情" width="700px" class="edit-dialog">
      <div class="post-detail">
        <h3 class="post-title">{{ currentPost.title }}</h3>
        <div class="post-meta">
          <span>作者：{{ currentPost.author?.nickname }}</span>
          <span>分类：{{ currentPost.category }}</span>
          <span>发布时间：{{ currentPost.createTime }}</span>
        </div>
        <div class="post-content" v-html="currentPost.content"></div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getPostList, getPostDetail, deletePost, togglePostTop, togglePostHot } from '@/api/admin'

const loading = ref(false)
const tableData = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const searchKeyword = ref('')

const dialogVisible = ref(false)
const currentPost = ref({})

onMounted(() => loadData())

const loadData = async () => {
  loading.value = true
  try {
    const res = await getPostList({ pageNum: pageNum.value, pageSize: pageSize.value, keyword: searchKeyword.value })
    if (res.code === 200) {
      tableData.value = res.data.list
      total.value = res.data.total
    }
  } finally {
    loading.value = false
  }
}

const handleSearch = () => { pageNum.value = 1; loadData() }
const handleReset = () => { searchKeyword.value = ''; pageNum.value = 1; loadData() }

const handleView = async (row) => {
  const res = await getPostDetail(row.id)
  if (res.code === 200) {
    currentPost.value = res.data
    dialogVisible.value = true
  }
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定要删除该帖子吗？', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' }).then(async () => {
    const res = await deletePost(row.id)
    if (res.code === 200) { ElMessage.success('删除成功'); loadData() }
  })
}

const handleTopChange = async (row) => {
  const res = await togglePostTop(row.id, row.isTop)
  if (res.code === 200) {
    ElMessage.success('操作成功')
  } else {
    row.isTop = row.isTop === 1 ? 0 : 1
  }
}

const handleHotChange = async (row) => {
  const res = await togglePostHot(row.id, row.isHot)
  if (res.code === 200) {
    ElMessage.success('操作成功')
  } else {
    row.isHot = row.isHot === 1 ? 0 : 1
  }
}
</script>

<style scoped>
.manage-page { background: #fff; border-radius: 12px; padding: 24px; box-shadow: 0 2px 12px rgba(74, 55, 40, 0.08); }
.page-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 24px; }
.page-title { font-family: 'Ma Shan Zheng', cursive; font-size: 24px; color: #4a3728; letter-spacing: 2px; }
.search-bar { display: flex; gap: 12px; margin-bottom: 20px; }
.data-table { font-family: 'ZCOOL XiaoWei', serif; }
:deep(.el-table th) { background: #f5f0e6 !important; color: #4a3728; font-weight: 600; }
.pagination-wrapper { display: flex; justify-content: center; margin-top: 20px; }
.edit-dialog :deep(.el-dialog__header) { border-bottom: 1px solid #e8dcc8; }
.edit-dialog :deep(.el-dialog__title) { font-family: 'Ma Shan Zheng', cursive; font-size: 20px; color: #4a3728; }
.post-detail { padding: 10px 0; }
.post-title { font-family: 'Ma Shan Zheng', cursive; font-size: 22px; color: #4a3728; margin-bottom: 16px; }
.post-meta { display: flex; gap: 20px; font-size: 13px; color: #8b7355; margin-bottom: 20px; padding-bottom: 16px; border-bottom: 1px solid #e8dcc8; }
.post-content { font-family: 'ZCOOL XiaoWei', serif; line-height: 1.8; color: #3d3d3d; }
</style>
