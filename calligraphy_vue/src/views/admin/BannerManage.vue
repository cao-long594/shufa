<template>
  <div class="manage-page">
    <div class="page-header">
      <h2 class="page-title">轮播图管理</h2>
      <el-button type="primary" class="add-btn" @click="handleAdd">
        <el-icon><Plus /></el-icon>添加轮播图
      </el-button>
    </div>
    
    <el-table :data="tableData" v-loading="loading" class="data-table">
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="image" label="图片" width="200">
        <template #default="{ row }">
          <img :src="row.image" class="banner-thumb" @click="handlePreview(row.image)" />
        </template>
      </el-table-column>
      <el-table-column prop="title" label="标题" min-width="150" />
      <el-table-column prop="link" label="链接" show-overflow-tooltip />
      <el-table-column prop="sort" label="排序" width="80" />
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-switch v-model="row.status" :active-value="1" :inactive-value="0" @change="handleStatusChange(row)" />
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="创建时间" width="170" />
      <el-table-column label="操作" width="150" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
          <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <div class="pagination-wrapper">
      <el-pagination v-model:current-page="pageNum" v-model:page-size="pageSize" :total="total" :page-sizes="[10, 20, 50]" layout="total, sizes, prev, pager, next, jumper" @size-change="loadData" @current-change="loadData" />
    </div>
    
    <!-- 图片预览弹窗 -->
    <el-dialog v-model="previewVisible" title="图片预览" width="700px" class="preview-dialog">
      <div class="preview-content">
        <img :src="previewUrl" class="preview-image" />
      </div>
    </el-dialog>
    
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑轮播图' : '添加轮播图'" width="550px" class="edit-dialog">
      <el-form ref="formRef" :model="formData" :rules="rules" label-width="80px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="formData.title" placeholder="请输入标题" />
        </el-form-item>
        <el-form-item label="图片" prop="image">
          <el-upload class="banner-uploader" :show-file-list="false" :http-request="handleUpload" accept="image/*">
            <img v-if="formData.image" :src="formData.image" class="uploaded-image" />
            <div v-else class="upload-placeholder">
              <el-icon class="upload-icon"><Plus /></el-icon>
              <span>上传图片</span>
            </div>
          </el-upload>
        </el-form-item>
        <el-form-item label="链接">
          <el-input v-model="formData.link" placeholder="请输入跳转链接" />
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
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getBannerList, addBanner, updateBanner, deleteBanner, updateBannerStatus, uploadFile } from '@/api/admin'

const loading = ref(false)
const submitLoading = ref(false)
const tableData = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)

const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref(null)

const previewVisible = ref(false)
const previewUrl = ref('')

const formData = reactive({ id: null, title: '', image: '', link: '', sort: 0 })

const rules = {
  title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
  image: [{ required: true, message: '请上传图片', trigger: 'change' }]
}

onMounted(() => loadData())

const loadData = async () => {
  loading.value = true
  try {
    const res = await getBannerList({ pageNum: pageNum.value, pageSize: pageSize.value })
    if (res.code === 200) {
      tableData.value = res.data.list
      total.value = res.data.total
    }
  } finally {
    loading.value = false
  }
}

const handlePreview = (url) => {
  previewUrl.value = url
  previewVisible.value = true
}

const handleAdd = () => {
  isEdit.value = false
  Object.assign(formData, { id: null, title: '', image: '', link: '', sort: 0 })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  Object.assign(formData, { ...row })
  dialogVisible.value = true
}

const handleUpload = async ({ file }) => {
  try {
    const res = await uploadFile(file, 'banner')
    if (res.code === 200) {
      // 后端返回的 data 直接是 url 字符串
      formData.image = res.data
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
        const res = isEdit.value ? await updateBanner(formData) : await addBanner(formData)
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
  ElMessageBox.confirm('确定要删除该轮播图吗？', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' }).then(async () => {
    const res = await deleteBanner(row.id)
    if (res.code === 200) { ElMessage.success('删除成功'); loadData() }
  })
}

const handleStatusChange = async (row) => {
  const res = await updateBannerStatus(row.id, row.status)
  if (res.code === 200) {
    ElMessage.success('状态更新成功')
  } else {
    row.status = row.status === 1 ? 0 : 1
  }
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
.banner-thumb { width: 160px; height: 80px; object-fit: cover; border-radius: 4px; cursor: pointer; transition: transform 0.3s; }
.banner-thumb:hover { transform: scale(1.05); }
.preview-dialog :deep(.el-dialog__header) { border-bottom: 1px solid #e8dcc8; }
.preview-dialog :deep(.el-dialog__title) { font-family: 'Ma Shan Zheng', cursive; font-size: 20px; color: #4a3728; }
.preview-content { display: flex; justify-content: center; align-items: center; padding: 20px 0; }
.preview-image { max-width: 100%; max-height: 400px; object-fit: contain; border-radius: 8px; }
.edit-dialog :deep(.el-dialog__header) { border-bottom: 1px solid #e8dcc8; }
.edit-dialog :deep(.el-dialog__title) { font-family: 'Ma Shan Zheng', cursive; font-size: 20px; color: #4a3728; }
.banner-uploader { width: 320px; height: 160px; border: 1px dashed #d4c4a8; border-radius: 8px; display: flex; align-items: center; justify-content: center; cursor: pointer; overflow: hidden; }
.banner-uploader:hover { border-color: #8b7355; }
.uploaded-image { width: 100%; height: 100%; object-fit: cover; }
.upload-placeholder { display: flex; flex-direction: column; align-items: center; gap: 8px; color: #8b7355; }
.upload-icon { font-size: 32px; }
</style>
