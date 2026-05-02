<template>
  <div class="manage-page">
    <div class="page-header">
      <h2 class="page-title">作品管理</h2>
      <el-button type="primary" class="add-btn" @click="handleAdd">
        <el-icon><Plus /></el-icon>添加作品
      </el-button>
    </div>
    
    <div class="search-bar">
      <el-input v-model="searchKeyword" placeholder="搜索作品名称/作者" clearable style="width: 200px" @keyup.enter="handleSearch">
        <template #prefix><el-icon><Search /></el-icon></template>
      </el-input>
      <el-select v-model="searchDynasty" placeholder="选择朝代" clearable style="width: 140px">
        <el-option v-for="d in dynastyOptions" :key="d" :label="d" :value="d" />
      </el-select>
      <el-button type="primary" @click="handleSearch">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>
    
    <el-table :data="tableData" v-loading="loading" class="data-table">
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="thumbnail" label="缩略图" width="100">
        <template #default="{ row }">
          <img :src="row.thumbnail || row.image" class="thumb-img" @click="handlePreview(row.image)" />
        </template>
      </el-table-column>
      <el-table-column prop="title" label="作品名称" min-width="150" />
      <el-table-column prop="author" label="作者" width="100" />
      <el-table-column prop="dynasty" label="朝代" width="80" />
      <el-table-column prop="style" label="书体" width="80" />
      <el-table-column prop="viewCount" label="浏览量" width="90" />
      <el-table-column prop="collectCount" label="收藏数" width="90" />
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
    <el-dialog v-model="previewVisible" title="图片预览" width="600px" class="preview-dialog">
      <div class="preview-content">
        <img :src="previewUrl" class="preview-image" />
      </div>
    </el-dialog>
    
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑作品' : '添加作品'" width="600px" class="edit-dialog">
      <el-form ref="formRef" :model="formData" :rules="rules" label-width="90px">
        <el-form-item label="作品名称" prop="title">
          <el-input v-model="formData.title" placeholder="请输入作品名称" />
        </el-form-item>
        <el-form-item label="作者" prop="author">
          <el-input v-model="formData.author" placeholder="请输入作者" />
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
            <el-form-item label="书体" prop="style">
              <el-select v-model="formData.style" placeholder="请选择书体" style="width: 100%">
                <el-option v-for="s in styleOptions" :key="s" :label="s" :value="s" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="创作年份">
          <el-input v-model="formData.createYear" placeholder="请输入创作年份" />
        </el-form-item>
        <el-form-item label="作品图片" prop="image">
          <el-upload class="image-uploader" :show-file-list="false" :http-request="handleUpload" accept="image/*">
            <img v-if="formData.image" :src="formData.image" class="uploaded-image" />
            <el-icon v-else class="upload-icon"><Plus /></el-icon>
          </el-upload>
        </el-form-item>
        <el-form-item label="作品描述">
          <el-input v-model="formData.description" type="textarea" :rows="4" placeholder="请输入作品描述" />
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
import { getWorkList, addWork, updateWork, deleteWork, uploadFile } from '@/api/admin'

const loading = ref(false)
const submitLoading = ref(false)
const tableData = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const searchKeyword = ref('')
const searchDynasty = ref('')

const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref(null)

const previewVisible = ref(false)
const previewUrl = ref('')

const dynastyOptions = ['东晋', '唐代', '北宋', '南宋', '元代', '明代', '清代', '近现代']
const styleOptions = ['楷书', '行书', '草书', '隶书', '篆书']

const formData = reactive({
  id: null, title: '', author: '', dynasty: '', style: '', createYear: '', image: '', thumbnail: '', description: '', calligrapherId: null
})

const rules = {
  title: [{ required: true, message: '请输入作品名称', trigger: 'blur' }],
  author: [{ required: true, message: '请输入作者', trigger: 'blur' }],
  dynasty: [{ required: true, message: '请选择朝代', trigger: 'change' }],
  style: [{ required: true, message: '请选择书体', trigger: 'change' }],
  image: [{ required: true, message: '请上传作品图片', trigger: 'change' }]
}

onMounted(() => loadData())

const loadData = async () => {
  loading.value = true
  try {
    const res = await getWorkList({ pageNum: pageNum.value, pageSize: pageSize.value, keyword: searchKeyword.value, dynasty: searchDynasty.value })
    if (res.code === 200) {
      tableData.value = res.data.list
      total.value = res.data.total
    }
  } finally {
    loading.value = false
  }
}

const handleSearch = () => { pageNum.value = 1; loadData() }
const handleReset = () => { searchKeyword.value = ''; searchDynasty.value = ''; pageNum.value = 1; loadData() }

const handlePreview = (url) => {
  previewUrl.value = url
  previewVisible.value = true
}

const handleAdd = () => {
  isEdit.value = false
  Object.assign(formData, { id: null, title: '', author: '', dynasty: '', style: '', createYear: '', image: '', thumbnail: '', description: '', calligrapherId: null })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  Object.assign(formData, { ...row })
  dialogVisible.value = true
}

const handleUpload = async ({ file }) => {
  try {
    const res = await uploadFile(file, 'work')
    if (res.code === 200) {
      // 后端返回的 data 直接是 url 字符串
      formData.image = res.data
      formData.thumbnail = res.data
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
        const res = isEdit.value ? await updateWork(formData) : await addWork(formData)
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
  ElMessageBox.confirm('确定要删除该作品吗？', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' }).then(async () => {
    const res = await deleteWork(row.id)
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
.thumb-img { width: 60px; height: 60px; object-fit: cover; border-radius: 4px; cursor: pointer; transition: transform 0.3s; }
.thumb-img:hover { transform: scale(1.1); }
.preview-dialog :deep(.el-dialog__header) { border-bottom: 1px solid #e8dcc8; }
.preview-dialog :deep(.el-dialog__title) { font-family: 'Ma Shan Zheng', cursive; font-size: 20px; color: #4a3728; }
.preview-content { display: flex; justify-content: center; align-items: center; padding: 20px 0; }
.preview-image { max-width: 100%; max-height: 500px; object-fit: contain; border-radius: 8px; }
.edit-dialog :deep(.el-dialog__header) { border-bottom: 1px solid #e8dcc8; }
.edit-dialog :deep(.el-dialog__title) { font-family: 'Ma Shan Zheng', cursive; font-size: 20px; color: #4a3728; }
.image-uploader { width: 150px; height: 150px; border: 1px dashed #d4c4a8; border-radius: 8px; display: flex; align-items: center; justify-content: center; cursor: pointer; overflow: hidden; }
.image-uploader:hover { border-color: #8b7355; }
.uploaded-image { width: 100%; height: 100%; object-fit: cover; }
.upload-icon { font-size: 32px; color: #8b7355; }
</style>
