<template>
  <div class="manage-page">
    <div class="page-header">
      <h2 class="page-title">书法家管理</h2>
      <el-button type="primary" class="add-btn" @click="handleAdd">
        <el-icon><Plus /></el-icon>添加书法家
      </el-button>
    </div>
    
    <div class="search-bar">
      <el-input v-model="searchKeyword" placeholder="搜索书法家姓名" clearable style="width: 240px" @keyup.enter="handleSearch">
        <template #prefix><el-icon><Search /></el-icon></template>
      </el-input>
      <el-button type="primary" @click="handleSearch">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>
    
    <el-table :data="tableData" v-loading="loading" class="data-table">
      <el-table-column prop="avatar" label="头像" width="80">
        <template #default="{ row }">
          <el-avatar :size="50" :src="row.avatar || '/images/avatar.png'" />
        </template>
      </el-table-column>
      <el-table-column prop="name" label="姓名" width="120" />
      <el-table-column prop="dynasty" label="朝代" width="100" />
      <el-table-column prop="birthYear" label="生卒年" width="150" />
      <el-table-column prop="styles" label="擅长书体" width="120" />
      <el-table-column prop="introduction" label="简介" min-width="200" />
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
    
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑书法家' : '添加书法家'" width="600px" class="edit-dialog">
      <el-form ref="formRef" :model="formData" :rules="rules" label-width="90px">
        <el-form-item label="姓名" prop="name">
          <el-input v-model="formData.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="朝代" prop="dynasty">
              <el-select v-model="formData.dynasty" placeholder="请选择朝代" style="width: 100%">
                <el-option v-for="d in dynastyOptions" :key="d" :label="d" :value="d" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="擅长书体">
              <el-input v-model="formData.styles" placeholder="如：行书、楷书" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="生卒年">
          <el-input v-model="formData.birthYear" placeholder="如：303年-361年" />
        </el-form-item>
        <el-form-item label="头像">
          <el-upload class="avatar-uploader" :show-file-list="false" :http-request="handleUpload" accept="image/*">
            <el-avatar v-if="formData.avatar" :size="80" :src="formData.avatar" />
            <el-icon v-else class="upload-icon"><Plus /></el-icon>
          </el-upload>
        </el-form-item>
        <el-form-item label="简介">
          <el-input v-model="formData.introduction" type="textarea" :rows="4" placeholder="请输入书法家简介" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
    
    <!-- 详情弹窗 -->
    <el-dialog v-model="detailVisible" title="书法家详情" width="900px" class="detail-dialog">
      <div v-if="currentDetail" class="detail-content">
        <div class="detail-header">
          <el-avatar :size="100" :src="currentDetail.avatar || '/images/avatar.png'" />
          <div class="detail-info">
            <h2 class="detail-name">{{ currentDetail.name }}</h2>
            <div class="detail-meta">
              <span><strong>朝代：</strong>{{ currentDetail.dynasty }}</span>
              <span><strong>生卒年：</strong>{{ currentDetail.birthYear || '未知' }}</span>
              <span><strong>擅长书体：</strong>{{ currentDetail.styles || '未知' }}</span>
            </div>
          </div>
        </div>
        <div class="detail-section">
          <h3 class="section-title">简介</h3>
          <p class="section-content">{{ currentDetail.introduction || '暂无简介' }}</p>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getCalligrapherList, addCalligrapher, updateCalligrapher, deleteCalligrapher, uploadFile } from '@/api/admin'

const loading = ref(false)
const submitLoading = ref(false)
const tableData = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const searchKeyword = ref('')

const dialogVisible = ref(false)
const detailVisible = ref(false)
const isEdit = ref(false)
const formRef = ref(null)
const currentDetail = ref(null)

const dynastyOptions = ['东晋', '唐代', '北宋', '南宋', '元代', '明代', '清代', '近现代']

const formData = reactive({
  id: null, name: '', dynasty: '', styles: '', birthYear: '', avatar: '', introduction: ''
})

const rules = {
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  dynasty: [{ required: true, message: '请选择朝代', trigger: 'change' }]
}

onMounted(() => loadData())

const loadData = async () => {
  loading.value = true
  try {
    const res = await getCalligrapherList({ pageNum: pageNum.value, pageSize: pageSize.value, keyword: searchKeyword.value })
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

const handleAdd = () => {
  isEdit.value = false
  Object.assign(formData, { id: null, name: '', dynasty: '', styles: '', birthYear: '', avatar: '', introduction: '' })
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

const handleUpload = async ({ file }) => {
  try {
    const res = await uploadFile(file, 'avatar')
    if (res.code === 200) {
      // 后端返回的 data 直接是 url 字符串
      formData.avatar = res.data
      ElMessage.success('上传成功')
    }
  } catch (e) {
    ElMessage.error('上传失败')
  }
}

const handleSubmit = async () => {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (valid) {
      submitLoading.value = true
      try {
        const res = isEdit.value ? await updateCalligrapher(formData) : await addCalligrapher(formData)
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
  ElMessageBox.confirm('确定要删除该书法家吗？', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' }).then(async () => {
    const res = await deleteCalligrapher(row.id)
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
.search-bar { display: flex; gap: 12px; margin-bottom: 20px; }
.data-table { font-family: 'ZCOOL XiaoWei', serif; }
:deep(.el-table th) { background: #f5f0e6 !important; color: #4a3728; font-weight: 600; }
.pagination-wrapper { display: flex; justify-content: center; margin-top: 20px; }
.edit-dialog :deep(.el-dialog__header) { border-bottom: 1px solid #e8dcc8; }
.edit-dialog :deep(.el-dialog__title) { font-family: 'Ma Shan Zheng', cursive; font-size: 20px; color: #4a3728; }
.avatar-uploader { width: 80px; height: 80px; border: 1px dashed #d4c4a8; border-radius: 50%; display: flex; align-items: center; justify-content: center; cursor: pointer; overflow: hidden; }
.avatar-uploader:hover { border-color: #8b7355; }
.upload-icon { font-size: 24px; color: #8b7355; }

.detail-dialog :deep(.el-dialog__header) { border-bottom: 1px solid #e8dcc8; }
.detail-dialog :deep(.el-dialog__title) { font-family: 'Ma Shan Zheng', cursive; font-size: 20px; color: #4a3728; }
.detail-dialog :deep(.el-dialog__body) { max-height: 500px; overflow-y: auto; }
.detail-content { font-family: 'ZCOOL XiaoWei', serif; }
.detail-header { display: flex; gap: 24px; align-items: center; padding-bottom: 20px; border-bottom: 1px solid #e8dcc8; margin-bottom: 20px; }
.detail-info { flex: 1; }
.detail-name { font-family: 'Ma Shan Zheng', cursive; font-size: 28px; color: #4a3728; margin-bottom: 12px; }
.detail-meta { display: flex; flex-direction: column; gap: 8px; color: #6b5344; }
.detail-meta span { font-size: 15px; }
.detail-section { margin-bottom: 20px; }
.section-title { font-family: 'Ma Shan Zheng', cursive; font-size: 18px; color: #4a3728; margin-bottom: 12px; padding-left: 12px; border-left: 3px solid #c41e3a; }
.section-content { line-height: 1.8; color: #4a3728; text-indent: 2em; white-space: pre-wrap; }
</style>
