<template>
  <div class="profile-page">
    <h2 class="page-title">个人中心</h2>
    
    <div class="profile-content">
      <!-- 基本信息卡片 -->
      <div class="profile-card">
        <h3 class="card-title">基本信息</h3>
        <el-form ref="profileFormRef" :model="profileForm" :rules="profileRules" label-width="100px">
          <el-form-item label="头像">
            <div class="avatar-section">
              <el-avatar :size="80" :src="profileForm.avatar || '/images/avatar.png'" />
              <el-upload
                class="avatar-uploader"
                :show-file-list="false"
                :http-request="handleAvatarUpload"
                accept="image/*"
              >
                <el-button type="primary" link>更换头像</el-button>
              </el-upload>
            </div>
          </el-form-item>
          <el-form-item label="用户名">
            <el-input v-model="profileForm.username" disabled>
              <template #prefix>
                <el-icon><User /></el-icon>
              </template>
            </el-input>
          </el-form-item>
          <el-form-item label="昵称" prop="nickname">
            <el-input v-model="profileForm.nickname" placeholder="请输入昵称">
              <template #prefix>
                <el-icon><UserFilled /></el-icon>
              </template>
            </el-input>
          </el-form-item>
          <el-form-item label="邮箱" prop="email">
            <el-input v-model="profileForm.email" placeholder="请输入邮箱">
              <template #prefix>
                <el-icon><Message /></el-icon>
              </template>
            </el-input>
          </el-form-item>
          <el-form-item label="手机号" prop="phone">
            <el-input v-model="profileForm.phone" placeholder="请输入手机号">
              <template #prefix>
                <el-icon><Phone /></el-icon>
              </template>
            </el-input>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" :loading="profileLoading" @click="handleUpdateProfile">
              保存修改
            </el-button>
          </el-form-item>
        </el-form>
      </div>

      <!-- 修改密码卡片 -->
      <div class="profile-card">
        <h3 class="card-title">修改密码</h3>
        <el-form ref="passwordFormRef" :model="passwordForm" :rules="passwordRules" label-width="100px">
          <el-form-item label="原密码" prop="oldPassword">
            <el-input v-model="passwordForm.oldPassword" type="password" show-password placeholder="请输入原密码">
              <template #prefix>
                <el-icon><Lock /></el-icon>
              </template>
            </el-input>
          </el-form-item>
          <el-form-item label="新密码" prop="newPassword">
            <el-input v-model="passwordForm.newPassword" type="password" show-password placeholder="请输入新密码（至少6位）">
              <template #prefix>
                <el-icon><Key /></el-icon>
              </template>
            </el-input>
          </el-form-item>
          <el-form-item label="确认密码" prop="confirmPassword">
            <el-input v-model="passwordForm.confirmPassword" type="password" show-password placeholder="请再次输入新密码">
              <template #prefix>
                <el-icon><Key /></el-icon>
              </template>
            </el-input>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" :loading="passwordLoading" @click="handleUpdatePassword">
              修改密码
            </el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { User, UserFilled, Message, Phone, Lock, Key } from '@element-plus/icons-vue'
import { useAdminStore } from '@/stores/admin'
import { getAdminInfo, updateAdminProfile, updateAdminPassword, uploadFile } from '@/api/admin'

const adminStore = useAdminStore()

const profileFormRef = ref(null)
const passwordFormRef = ref(null)
const profileLoading = ref(false)
const passwordLoading = ref(false)

const profileForm = reactive({
  username: '',
  nickname: '',
  avatar: '',
  email: '',
  phone: ''
})

const passwordForm = reactive({
  oldPassword: '',
  newPassword: '',
  confirmPassword: ''
})

const profileRules = {
  nickname: [{ required: true, message: '请输入昵称', trigger: 'blur' }],
  email: [{ type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }],
  phone: [{ pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }]
}

const validateConfirmPassword = (rule, value, callback) => {
  if (value !== passwordForm.newPassword) {
    callback(new Error('两次输入的密码不一致'))
  } else {
    callback()
  }
}

const passwordRules = {
  oldPassword: [{ required: true, message: '请输入原密码', trigger: 'blur' }],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, message: '密码长度不能少于6位', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请再次输入新密码', trigger: 'blur' },
    { validator: validateConfirmPassword, trigger: 'blur' }
  ]
}

onMounted(async () => {
  await loadAdminInfo()
})

const loadAdminInfo = async () => {
  try {
    const res = await getAdminInfo()
    if (res.code === 200) {
      Object.assign(profileForm, {
        username: res.data.username,
        nickname: res.data.nickname,
        avatar: res.data.avatar,
        email: res.data.email,
        phone: res.data.phone
      })
    }
  } catch (e) {
    console.error('获取管理员信息失败', e)
  }
}

const handleAvatarUpload = async ({ file }) => {
  try {
    const res = await uploadFile(file, 'avatar')
    if (res.code === 200) {
      profileForm.avatar = res.data
      // 立即更新store中的头像，使导航栏同步显示
      const currentInfo = { ...adminStore.adminInfo, avatar: res.data }
      adminStore.setAdminInfo(currentInfo)
      ElMessage.success('头像上传成功')
    }
  } catch (e) {
    ElMessage.error('头像上传失败')
  }
}

const handleUpdateProfile = async () => {
  if (!profileFormRef.value) return
  await profileFormRef.value.validate(async (valid) => {
    if (valid) {
      profileLoading.value = true
      try {
        const res = await updateAdminProfile({
          nickname: profileForm.nickname,
          avatar: profileForm.avatar,
          email: profileForm.email,
          phone: profileForm.phone
        })
        if (res.code === 200) {
          ElMessage.success('个人信息更新成功')
          // 更新store中的管理员信息
          adminStore.setAdminInfo(res.data)
        } else {
          ElMessage.error(res.message || '更新失败')
        }
      } finally {
        profileLoading.value = false
      }
    }
  })
}

const handleUpdatePassword = async () => {
  if (!passwordFormRef.value) return
  await passwordFormRef.value.validate(async (valid) => {
    if (valid) {
      passwordLoading.value = true
      try {
        const res = await updateAdminPassword({
          oldPassword: passwordForm.oldPassword,
          newPassword: passwordForm.newPassword
        })
        if (res.code === 200) {
          ElMessage.success('密码修改成功')
          // 清空表单
          passwordForm.oldPassword = ''
          passwordForm.newPassword = ''
          passwordForm.confirmPassword = ''
        } else {
          ElMessage.error(res.message || '密码修改失败')
        }
      } finally {
        passwordLoading.value = false
      }
    }
  })
}
</script>

<style scoped>
.profile-page {
  padding: 0;
}

.page-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 28px;
  color: #4a3728;
  margin-bottom: 24px;
  letter-spacing: 4px;
}

.profile-content {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 24px;
}

.profile-card {
  background: #fff;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 2px 12px rgba(74, 55, 40, 0.08);
}

.card-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 20px;
  color: #4a3728;
  margin-bottom: 24px;
  padding-bottom: 12px;
  border-bottom: 1px solid #e8dcc8;
}

.avatar-section {
  display: flex;
  align-items: center;
  gap: 16px;
}

.avatar-uploader {
  display: inline-block;
}

:deep(.el-form-item__label) {
  font-family: 'ZCOOL XiaoWei', serif;
  color: #4a3728;
}

:deep(.el-input__wrapper) {
  border-radius: 8px;
}

:deep(.el-button--primary) {
  background: linear-gradient(135deg, #8b7355, #6b5344);
  border: none;
  font-family: 'ZCOOL XiaoWei', serif;
}

:deep(.el-button--primary:hover) {
  background: linear-gradient(135deg, #6b5344, #4a3728);
}

@media (max-width: 1000px) {
  .profile-content {
    grid-template-columns: 1fr;
  }
}
</style>
