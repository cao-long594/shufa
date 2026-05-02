<template>
  <div class="user-profile">
    <div class="profile-header">
      <div class="avatar-section">
        <div class="avatar-upload" @click="triggerUpload">
          <el-avatar :src="avatarUrl || userInfo?.avatar" :size="100" />
          <div class="avatar-overlay">
            <el-icon><Camera /></el-icon>
            <span>点击上传</span>
          </div>
        </div>
        <input 
          ref="fileInputRef"
          type="file" 
          accept="image/*" 
          class="hidden-input"
          @change="handleAvatarChange"
        />
      </div>
      <div class="user-basic">
        <h2 class="nickname">{{ userInfo?.nickname }}</h2>
        <p class="signature">{{ userInfo?.signature || '这个人很懒，什么都没写' }}</p>
      </div>
    </div>
    
    <el-divider>
      <span class="divider-text">个人信息</span>
    </el-divider>
    
    <el-form 
      ref="formRef"
      :model="formData" 
      :rules="rules"
      label-width="100px"
      class="profile-form"
    >
      <el-form-item label="昵称" prop="nickname">
        <el-input v-model="formData.nickname" placeholder="请输入昵称">
          <template #prefix>
            <el-icon><User /></el-icon>
          </template>
        </el-input>
      </el-form-item>
      
      <el-form-item label="邮箱" prop="email">
        <el-input v-model="formData.email" placeholder="请输入邮箱">
          <template #prefix>
            <el-icon><Message /></el-icon>
          </template>
        </el-input>
      </el-form-item>
      
      <el-form-item label="手机号" prop="phone">
        <el-input v-model="formData.phone" placeholder="请输入手机号">
          <template #prefix>
            <el-icon><Phone /></el-icon>
          </template>
        </el-input>
      </el-form-item>
      
      <el-form-item label="个性签名" prop="signature">
        <el-input 
          v-model="formData.signature" 
          type="textarea" 
          :rows="3"
          placeholder="写点什么介绍自己吧..."
        />
      </el-form-item>
      
      <el-form-item>
        <el-button type="primary" class="save-btn" @click="handleSave">
          保存修改
        </el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref, reactive, watch, computed } from 'vue'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'
import { storeToRefs } from 'pinia'
import { uploadFile } from '@/api'

const userStore = useUserStore()
const { userInfo } = storeToRefs(userStore)

const formRef = ref(null)
const fileInputRef = ref(null)
const avatarUrl = ref('')

const formData = reactive({
  nickname: '',
  email: '',
  phone: '',
  signature: '',
  avatar: ''
})

const rules = {
  nickname: [
    { required: true, message: '请输入昵称', trigger: 'blur' },
    { min: 2, max: 20, message: '昵称长度在2-20个字符', trigger: 'blur' }
  ],
  email: [
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ],
  phone: [
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ]
}

// 初始化表单数据
watch(() => userStore.userInfo, (info) => {
  if (info) {
    formData.nickname = info.nickname || ''
    formData.email = info.email || ''
    formData.phone = info.phone || ''
    formData.signature = info.signature || ''
  }
}, { immediate: true })

// 触发文件上传
const triggerUpload = () => {
  fileInputRef.value?.click()
}

// 处理头像上传
const handleAvatarChange = async (e) => {
  const file = e.target.files?.[0]
  if (!file) return
  
  // 验证文件类型
  if (!file.type.startsWith('image/')) {
    ElMessage.error('请上传图片文件')
    return
  }
  
  // 验证文件大小（限制2MB）
  if (file.size > 2 * 1024 * 1024) {
    ElMessage.error('图片大小不能超过2MB')
    return
  }
  
  try {
    // 上传到服务器
    const uploadRes = await uploadFile(file, 'avatar')
    if (uploadRes.code === 200) {
      const newAvatar = uploadRes.data
      avatarUrl.value = newAvatar
      formData.avatar = newAvatar
      
      // 更新用户信息
      const res = await userStore.updateUserInfo({ avatar: newAvatar })
      if (res.code === 200) {
        ElMessage.success('头像更新成功')
        avatarUrl.value = ''
      }
    } else {
      ElMessage.error(uploadRes.message || '上传失败')
    }
  } catch (err) {
    ElMessage.error('上传失败，请重试')
  }
  
  // 清空 input，允许重复选择同一文件
  e.target.value = ''
}

const handleSave = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      // 只提交有值的字段
      const updateData = { ...formData }
      if (!updateData.avatar) {
        delete updateData.avatar
      }
      
      const res = await userStore.updateUserInfo(updateData)
      if (res.code === 200) {
        ElMessage.success('保存成功')
        // 保存成功后清空本地预览，使用 store 中的头像
        avatarUrl.value = ''
      }
    }
  })
}
</script>

<style scoped>
.user-profile {
  background: linear-gradient(135deg, #faf7f2 0%, #f0e9dc 100%);
  border: 1px solid #d4c4a8;
  border-radius: 16px;
  padding: 40px;
  box-shadow: 0 8px 32px rgba(139, 115, 85, 0.15);
}

.profile-header {
  display: flex;
  align-items: center;
  gap: 30px;
  margin-bottom: 20px;
}

.avatar-section {
  text-align: center;
}

.avatar-section :deep(.el-avatar) {
  border: 4px solid #8b7355;
  box-shadow: 0 4px 16px rgba(139, 115, 85, 0.3);
}

.avatar-upload {
  position: relative;
  cursor: pointer;
  display: inline-block;
}

.avatar-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  border-radius: 50%;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  opacity: 0;
  transition: opacity 0.3s;
  color: #fff;
}

.avatar-overlay .el-icon {
  font-size: 24px;
  margin-bottom: 4px;
}

.avatar-overlay span {
  font-size: 12px;
}

.avatar-upload:hover .avatar-overlay {
  opacity: 1;
}

.hidden-input {
  display: none;
}

.nickname {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 32px;
  color: #4a3728;
  margin-bottom: 8px;
}

.signature {
  font-size: 15px;
  color: #8b7355;
  font-style: italic;
}

:deep(.el-divider__text) {
  background: transparent;
}

.divider-text {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 18px;
  color: #6b5344;
  padding: 0 20px;
  background: linear-gradient(135deg, #faf7f2 0%, #f0e9dc 100%);
}

.profile-form {
  max-width: 500px;
  margin: 0 auto;
}

.profile-form :deep(.el-form-item__label) {
  font-family: 'ZCOOL XiaoWei', serif;
  color: #4a3728;
}

.profile-form :deep(.el-input__wrapper),
.profile-form :deep(.el-textarea__inner) {
  border: 1px solid #d4c4a8;
  border-radius: 8px;
  font-family: 'ZCOOL XiaoWei', serif;
}

.profile-form :deep(.el-input__wrapper:focus-within),
.profile-form :deep(.el-textarea__inner:focus) {
  border-color: #8b7355;
  box-shadow: 0 0 0 2px rgba(139, 115, 85, 0.2);
}

.save-btn {
  width: 100%;
  background: linear-gradient(135deg, #8b7355 0%, #6b5344 100%);
  border: none;
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 16px;
  padding: 12px;
  border-radius: 8px;
}

.save-btn:hover {
  background: linear-gradient(135deg, #6b5344 0%, #4a3728 100%);
}
</style>
