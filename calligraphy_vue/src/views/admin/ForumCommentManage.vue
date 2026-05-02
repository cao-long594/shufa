<template>
  <div class="manage-page">
    <div class="page-header">
      <h2 class="page-title">评论管理</h2>
    </div>
    
    <el-table :data="tableData" v-loading="loading" class="data-table">
      <el-table-column prop="content" label="评论内容" min-width="300" show-overflow-tooltip />
      <el-table-column prop="postTitle" label="所属帖子" min-width="180" show-overflow-tooltip />
      <el-table-column label="评论用户" width="120">
        <template #default="{ row }">
          <div class="user-cell">
            <el-avatar :size="24" :src="row.author?.avatar || '/images/avatar.png'" />
            <span>{{ row.author?.nickname || '未知用户' }}</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="评论时间" width="170" />
      <el-table-column label="操作" width="100" fixed="right">
        <template #default="{ row }">
          <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <div class="pagination-wrapper">
      <el-pagination v-model:current-page="pageNum" v-model:page-size="pageSize" :total="total" :page-sizes="[10, 20, 50]" layout="total, sizes, prev, pager, next, jumper" @size-change="loadData" @current-change="loadData" />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getCommentList, deleteComment } from '@/api/admin'

const loading = ref(false)
const tableData = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)

onMounted(() => loadData())

const loadData = async () => {
  loading.value = true
  try {
    const res = await getCommentList({ pageNum: pageNum.value, pageSize: pageSize.value })
    if (res.code === 200) {
      tableData.value = res.data.list
      total.value = res.data.total
    }
  } finally {
    loading.value = false
  }
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定要删除该评论吗？', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' }).then(async () => {
    const res = await deleteComment(row.id)
    if (res.code === 200) { ElMessage.success('删除成功'); loadData() }
  })
}
</script>

<style scoped>
.manage-page { background: #fff; border-radius: 12px; padding: 24px; box-shadow: 0 2px 12px rgba(74, 55, 40, 0.08); }
.page-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 24px; }
.page-title { font-family: 'Ma Shan Zheng', cursive; font-size: 24px; color: #4a3728; letter-spacing: 2px; }
.data-table { font-family: 'ZCOOL XiaoWei', serif; }
:deep(.el-table th) { background: #f5f0e6 !important; color: #4a3728; font-weight: 600; }
.pagination-wrapper { display: flex; justify-content: center; margin-top: 20px; }
.user-cell { display: flex; align-items: center; gap: 8px; }
.user-cell span { overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
</style>
