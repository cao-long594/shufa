<template>
  <div class="register-page">
    <div class="register-container">
      <div class="register-left">
        <div class="brand-section">
          <div class="brand-logo">
            <span class="logo-icon">墨</span>
          </div>
          <h1 class="brand-title">墨韵书法鉴赏</h1>
          <p class="brand-slogan">加入我们，共赏翰墨之美</p>
        </div>
      </div>
      
      <div class="register-right">
        <div class="register-form-wrapper">
          <h2 class="form-title">创建账号</h2>
          <p class="form-subtitle">注册成为会员，收藏您喜爱的书法作品</p>
          
          <el-form 
            ref="formRef"
            :model="formData" 
            :rules="rules"
            class="register-form"
          >
            <el-form-item prop="username">
              <el-input 
                v-model="formData.username" 
                placeholder="请输入用户名"
                size="large"
              >
                <template #prefix>
                  <el-icon><User /></el-icon>
                </template>
              </el-input>
            </el-form-item>
            
            <el-form-item prop="nickname">
              <el-input 
                v-model="formData.nickname" 
                placeholder="请输入昵称"
                size="large"
              >
                <template #prefix>
                  <el-icon><UserFilled /></el-icon>
                </template>
              </el-input>
            </el-form-item>
            
            <el-form-item prop="email">
              <el-input 
                v-model="formData.email" 
                placeholder="请输入邮箱"
                size="large"
              >
                <template #prefix>
                  <el-icon><Message /></el-icon>
                </template>
              </el-input>
            </el-form-item>
            
            <el-form-item prop="password">
              <el-input 
                v-model="formData.password" 
                type="password"
                placeholder="请输入密码"
                size="large"
                show-password
              >
                <template #prefix>
                  <el-icon><Lock /></el-icon>
                </template>
              </el-input>
            </el-form-item>
            
            <el-form-item prop="confirmPassword">
              <el-input 
                v-model="formData.confirmPassword" 
                type="password"
                placeholder="请确认密码"
                size="large"
                show-password
              >
                <template #prefix>
                  <el-icon><Lock /></el-icon>
                </template>
              </el-input>
            </el-form-item>
            
            <el-form-item>
              <el-button 
                type="primary" 
                class="register-btn"
                :loading="loading"
                @click="handleRegister"
              >
                注册
              </el-button>
            </el-form-item>
          </el-form>
          
          <div class="form-footer">
            <span>已有账号？</span>
            <router-link to="/login" class="login-link">立即登录</router-link>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const router = useRouter()
const userStore = useUserStore()

const formRef = ref(null)
const loading = ref(false)

const formData = reactive({
  username: '',
  nickname: '',
  email: '',
  password: '',
  confirmPassword: ''
})

const validateConfirmPassword = (rule, value, callback) => {
  if (value !== formData.password) {
    callback(new Error('两次输入的密码不一致'))
  } else {
    callback()
  }
}

const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '用户名长度在3-20个字符', trigger: 'blur' }
  ],
  nickname: [
    { required: true, message: '请输入昵称', trigger: 'blur' },
    { min: 2, max: 20, message: '昵称长度在2-20个字符', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度在6-20个字符', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认密码', trigger: 'blur' },
    { validator: validateConfirmPassword, trigger: 'blur' }
  ]
}

const handleRegister = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        const { confirmPassword, ...userData } = formData
        const res = await userStore.register(userData)
        if (res.code === 200) {
          ElMessage.success('注册成功，请登录')
          router.push('/login')
        } else {
          ElMessage.error(res.message)
        }
      } finally {
        loading.value = false
      }
    }
  })
}
</script>

<style scoped>
.register-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #f5f0e6 0%, #e8dcc8 100%);
  padding: 20px;
}

.register-container {
  display: flex;
  width: 900px;
  min-height: 600px;
  background: #fff;
  border-radius: 20px;
  overflow: hidden;
  box-shadow: 0 20px 60px rgba(74, 55, 40, 0.2);
}

.register-left {
  flex: 1;
  background: linear-gradient(135deg, #4a3728 0%, #6b5344 100%);
  padding: 60px 40px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
}

.brand-section {
  text-align: center;
}

.brand-logo {
  margin-bottom: 24px;
}

.logo-icon {
  display: inline-flex;
  width: 80px;
  height: 80px;
  background: #c41e3a;
  color: #fff;
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 48px;
  align-items: center;
  justify-content: center;
  border-radius: 12px;
  box-shadow: 4px 4px 16px rgba(0, 0, 0, 0.3);
}

.brand-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 36px;
  color: #f5f0e6;
  letter-spacing: 6px;
  margin-bottom: 16px;
}

.brand-slogan {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 16px;
  color: #d4c4a8;
  letter-spacing: 2px;
}

.register-right {
  flex: 1;
  padding: 50px;
  display: flex;
  align-items: center;
}

.register-form-wrapper {
  width: 100%;
}

.form-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 32px;
  color: #4a3728;
  margin-bottom: 8px;
}

.form-subtitle {
  font-size: 14px;
  color: #8b7355;
  margin-bottom: 30px;
}

.register-form :deep(.el-input__wrapper) {
  border: 1px solid #d4c4a8;
  border-radius: 10px;
  padding: 4px 12px;
  font-family: 'ZCOOL XiaoWei', serif;
}

.register-form :deep(.el-input__wrapper:focus-within) {
  border-color: #8b7355;
  box-shadow: 0 0 0 2px rgba(139, 115, 85, 0.2);
}

.register-btn {
  width: 100%;
  height: 48px;
  background: linear-gradient(135deg, #8b7355 0%, #6b5344 100%);
  border: none;
  border-radius: 10px;
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 18px;
  letter-spacing: 4px;
}

.register-btn:hover {
  background: linear-gradient(135deg, #6b5344 0%, #4a3728 100%);
}

.form-footer {
  text-align: center;
  margin-top: 20px;
  font-size: 14px;
  color: #8b7355;
}

.login-link {
  color: #c41e3a;
  text-decoration: none;
  margin-left: 8px;
  font-weight: 500;
}

.login-link:hover {
  text-decoration: underline;
}

@media (max-width: 768px) {
  .register-container {
    flex-direction: column;
    width: 100%;
    max-width: 400px;
  }
  
  .register-left {
    padding: 40px 20px;
  }
  
  .register-right {
    padding: 40px 30px;
  }
}
</style>
