<template>
  <div class="admin-login-page">
    <div class="login-container">
      <div class="login-left">
        <div class="brand-section">
          <div class="brand-logo">
            <span class="logo-icon">管</span>
          </div>
          <h1 class="brand-title">墨韵书法管理系统</h1>
          <p class="brand-slogan">后台管理 · 数据统计 · 内容维护</p>
        </div>
        <div class="decoration">
          <div class="brush-stroke"></div>
        </div>
      </div>
      
      <div class="login-right">
        <div class="login-form-wrapper">
          <h2 class="form-title">管理员登录</h2>
          <p class="form-subtitle">请使用管理员账号登录后台系统</p>
          
          <el-form 
            ref="formRef"
            :model="formData" 
            :rules="rules"
            class="login-form"
          >
            <el-form-item prop="username">
              <el-input 
                v-model="formData.username" 
                placeholder="请输入管理员账号"
                size="large"
              >
                <template #prefix>
                  <el-icon><User /></el-icon>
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
                @keyup.enter="handleLogin"
              >
                <template #prefix>
                  <el-icon><Lock /></el-icon>
                </template>
              </el-input>
            </el-form-item>
            
            <el-form-item>
              <el-button 
                type="primary" 
                class="login-btn"
                :loading="loading"
                @click="handleLogin"
              >
                登录
              </el-button>
            </el-form-item>
          </el-form>
          
          <div class="form-footer">
            <span>前往用户端？</span>
            <router-link to="/login" class="switch-link">用户登录</router-link>
          </div>
          
          <div class="demo-account">
            <p>演示账号: admin / 123456</p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { useAdminStore } from '@/stores/admin'
import { ElMessage } from 'element-plus'

const router = useRouter()
const adminStore = useAdminStore()

const formRef = ref(null)
const loading = ref(false)

const formData = reactive({
  username: '',
  password: ''
})

const rules = {
  username: [
    { required: true, message: '请输入管理员账号', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' }
  ]
}

const handleLogin = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        const res = await adminStore.login(formData.username, formData.password)
        if (res.code === 200) {
          ElMessage.success('登录成功')
          router.push('/admin/dashboard')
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
.admin-login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #f5f0e6 0%, #e8dcc8 100%);
  padding: 20px;
}

.login-container {
  display: flex;
  width: 900px;
  min-height: 550px;
  background: #fff;
  border-radius: 20px;
  overflow: hidden;
  box-shadow: 0 20px 60px rgba(74, 55, 40, 0.2);
}

.login-left {
  flex: 1;
  background: linear-gradient(135deg, #6b5344 0%, #4a3728 100%);
  padding: 60px 40px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  position: relative;
  overflow: hidden;
}

.brand-section {
  text-align: center;
  z-index: 1;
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
  font-size: 32px;
  color: #f5f0e6;
  letter-spacing: 4px;
  margin-bottom: 16px;
}

.brand-slogan {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 14px;
  color: #d4c4a8;
  letter-spacing: 2px;
}

.decoration {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  height: 100px;
  opacity: 0.1;
}

.brush-stroke {
  width: 100%;
  height: 100%;
  background: linear-gradient(90deg, transparent, #fff, transparent);
}

.login-right {
  flex: 1;
  padding: 60px 50px;
  display: flex;
  align-items: center;
}

.login-form-wrapper {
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
  margin-bottom: 40px;
}

.login-form :deep(.el-input__wrapper) {
  border: 1px solid #d4c4a8;
  border-radius: 10px;
  padding: 4px 12px;
  font-family: 'ZCOOL XiaoWei', serif;
}

.login-form :deep(.el-input__wrapper:focus-within) {
  border-color: #8b7355;
  box-shadow: 0 0 0 2px rgba(139, 115, 85, 0.2);
}

.login-btn {
  width: 100%;
  height: 48px;
  background: linear-gradient(135deg, #6b5344 0%, #4a3728 100%);
  border: none;
  border-radius: 10px;
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 18px;
  letter-spacing: 4px;
}

.login-btn:hover {
  background: linear-gradient(135deg, #4a3728 0%, #3d2d1f 100%);
}

.form-footer {
  text-align: center;
  margin-top: 24px;
  font-size: 14px;
  color: #8b7355;
}

.switch-link {
  color: #c41e3a;
  text-decoration: none;
  margin-left: 8px;
  font-weight: 500;
}

.switch-link:hover {
  text-decoration: underline;
}

.demo-account {
  margin-top: 30px;
  padding: 12px;
  background: #f5f0e6;
  border-radius: 8px;
  text-align: center;
}

.demo-account p {
  font-size: 13px;
  color: #8b7355;
}

@media (max-width: 768px) {
  .login-container {
    flex-direction: column;
    width: 100%;
    max-width: 400px;
  }
  
  .login-left {
    padding: 40px 20px;
  }
  
  .login-right {
    padding: 40px 30px;
  }
}
</style>
