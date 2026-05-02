<template>
  <div class="manage-page">
    <div class="page-header">
      <h2 class="page-title">书法历史管理</h2>
      <el-button type="primary" class="add-btn" @click="handleAdd">
        <el-icon><Plus /></el-icon>添加历史
      </el-button>
    </div>
    
    <el-table :data="tableData" v-loading="loading" class="data-table">
      <el-table-column prop="dynasty" label="朝代" width="100" />
      <el-table-column prop="period" label="时期" width="180" />
      <el-table-column prop="scripts" label="主要书体" width="150" />
      <el-table-column prop="features" label="特点描述" min-width="200" />
      <el-table-column prop="representatives" label="代表人物" width="150" />
      <el-table-column prop="createTime" label="创建时间" width="170" />
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="{ row }">
          <el-button type="info" link @click="handleViewDetail(row)">详情</el-button>
          <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
          <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <div class="pagination-wrapper">
      <el-pagination v-model:current-page="pageNum" v-model:page-size="pageSize" :total="total" :page-sizes="[10, 20, 50]" layout="total, sizes, prev, pager, next, jumper" @size-change="loadData" @current-change="loadData" />
    </div>
    
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑历史' : '添加历史'" width="600px" class="edit-dialog">
      <el-form ref="formRef" :model="formData" :rules="rules" label-width="90px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="朝代" prop="dynasty">
              <el-input v-model="formData.dynasty" placeholder="如：先秦、唐代" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="时期">
              <el-input v-model="formData.period" placeholder="如：约前1600年-前221年" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="主要书体">
          <el-input v-model="formData.scripts" placeholder="如：甲骨文,金文,大篆" />
        </el-form-item>
        <el-form-item label="代表人物">
          <el-input v-model="formData.representatives" placeholder="如：王羲之,颜真卿" />
        </el-form-item>
        <el-form-item label="特点描述">
          <el-input v-model="formData.features" type="textarea" :rows="4" placeholder="请输入该朝代书法特点描述" />
        </el-form-item>
        <el-form-item label="排序">
          <el-input-number v-model="formData.sort" :min="0" :max="999" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
    
    <!-- 详情弹窗 -->
    <el-dialog v-model="detailVisible" title="书法历史详情" width="900px" class="detail-dialog">
      <div v-if="currentDetail" class="detail-content">
        <div class="detail-header">
          <h2 class="detail-dynasty">{{ currentDetail.dynasty }}</h2>
          <div class="detail-meta">
            <span><strong>时期：</strong>{{ currentDetail.period || '未知' }}</span>
            <span><strong>主要书体：</strong>{{ currentDetail.scripts || '未知' }}</span>
            <span><strong>代表人物：</strong>{{ currentDetail.representatives || '未知' }}</span>
          </div>
        </div>
        <div class="detail-section">
          <h3 class="section-title">特点描述</h3>
          <p class="section-content">{{ currentDetail.features || '暂无描述' }}</p>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getHistoryList, addHistory, updateHistory, deleteHistory } from '@/api/admin'

const loading = ref(false)
const submitLoading = ref(false)
const tableData = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)

const dialogVisible = ref(false)
const detailVisible = ref(false)
const isEdit = ref(false)
const formRef = ref(null)
const currentDetail = ref(null)

const formData = reactive({
  id: null, dynasty: '', period: '', scripts: '', features: '', representatives: '', sort: 0
})

const rules = {
  dynasty: [{ required: true, message: '请输入朝代', trigger: 'blur' }]
}

onMounted(() => loadData())

const loadData = async () => {
  loading.value = true
  try {
    const res = await getHistoryList({ pageNum: pageNum.value, pageSize: pageSize.value })
    if (res.code === 200) {
      tableData.value = res.data.list
      total.value = res.data.total
    }
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  isEdit.value = false
  Object.assign(formData, { id: null, dynasty: '', period: '', scripts: '', features: '', representatives: '', sort: 0 })
  dialogVisible.value = true
}

const handleViewDetail = (row) => {
  currentDetail.value = row
  detailVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  Object.assign(formData, { ...row })
  dialogVisible.value = true
}

const handleSubmit = async () => {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (valid) {
      submitLoading.value = true
      try {
        const res = isEdit.value ? await updateHistory(formData) : await addHistory(formData)
        if (res.code === 200) {
          ElMessage.success(isEdit.value ? '更新成功' : '添加成功')
          dialogVisible.value = false
          loadData()
        } else {
          ElMessage.error(res.message)
        }
      } finally {
        submitLoading.value = false
      }
    }
  })
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定要删除该历史记录吗？', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' }).then(async () => {
    const res = await deleteHistory(row.id)
    if (res.code === 200) { ElMessage.success('删除成功'); loadData() }
  })
}
</script>

<style scoped>
.manage-page { background: #fff; border-radius: 12px; padding: 24px; box-shadow: 0 2px 12px rgba(74, 55, 40, 0.08); }
.page-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 24px; }
.page-title { font-family: 'Ma Shan Zheng', cursive; font-size: 24px; color: #4a3728; letter-spacing: 2px; }
.add-btn { background: linear-gradient(135deg, #8b7355, #6b5344); border: none; font-family: 'ZCOOL XiaoWei', serif; }
.add-btn:hover { background: linear-gradient(135deg, #6b5344, #4a3728); }
.data-table { font-family: 'ZCOOL XiaoWei', serif; }
:deep(.el-table th) { background: #f5f0e6 !important; color: #4a3728; font-weight: 600; }
.pagination-wrapper { display: flex; justify-content: center; margin-top: 20px; }
.edit-dialog :deep(.el-dialog__header) { border-bottom: 1px solid #e8dcc8; }
.edit-dialog :deep(.el-dialog__title) { font-family: 'Ma Shan Zheng', cursive; font-size: 20px; color: #4a3728; }

.detail-dialog :deep(.el-dialog__header) { border-bottom: 1px solid #e8dcc8; }
.detail-dialog :deep(.el-dialog__title) { font-family: 'Ma Shan Zheng', cursive; font-size: 20px; color: #4a3728; }
.detail-dialog :deep(.el-dialog__body) { max-height: 500px; overflow-y: auto; }
.detail-content { font-family: 'ZCOOL XiaoWei', serif; }
.detail-header { padding-bottom: 20px; border-bottom: 1px solid #e8dcc8; margin-bottom: 20px; }
.detail-dynasty { font-family: 'Ma Shan Zheng', cursive; font-size: 32px; color: #4a3728; margin-bottom: 16px; text-align: center; }
.detail-meta { display: grid; grid-template-columns: repeat(3, 1fr); gap: 12px; color: #6b5344; }
.detail-meta span { font-size: 15px; }
.detail-section { margin-bottom: 20px; }
.section-title { font-family: 'Ma Shan Zheng', cursive; font-size: 18px; color: #4a3728; margin-bottom: 12px; padding-left: 12px; border-left: 3px solid #c41e3a; }
.section-content { line-height: 1.8; color: #4a3728; text-indent: 2em; white-space: pre-wrap; }
</style>
