<template>
  <div class="ai-assistant-page">
    <NavHeader />
    
    <div class="page-container">
      <div class="chat-container">
        <!-- 头部 -->
        <div class="chat-header">
          <div class="header-icon">
            <el-icon :size="32"><ChatDotRound /></el-icon>
          </div>
          <div class="header-info">
            <h2>墨韵 · 书法智能助手</h2>
            <p>您的专属书法鉴赏顾问，为您解答书法艺术的一切疑问</p>
          </div>
        </div>

        <!-- 消息列表 -->
        <div class="chat-messages" ref="messagesContainer">
          <!-- 欢迎消息 -->
          <div class="message assistant" v-if="messages.length === 0">
            <div class="avatar">
              <el-icon :size="24"><Brush /></el-icon>
            </div>
            <div class="content">
              <div class="bubble">
                <p>您好！我是墨韵，您的书法智能助手。</p>
                <p>我可以为您：</p>
                <ul>
                  <li>解答书法作品的艺术特点和鉴赏要点</li>
                  <li>介绍历代书法名家的生平与成就</li>
                  <li>讲解不同书体的特色与演变</li>
                  <li>提供书法学习的建议与指导</li>
                </ul>
                <p>请问有什么可以帮助您的？</p>
              </div>
            </div>
          </div>

          <!-- 对话消息 -->
          <div 
            v-for="(msg, index) in messages" 
            :key="index"
            :class="['message', msg.role]"
          >
            <div class="avatar" v-if="msg.role === 'assistant'">
              <el-icon :size="24"><Brush /></el-icon>
            </div>
            <el-avatar v-else :size="40" :src="userAvatar">
              <el-icon :size="20"><User /></el-icon>
            </el-avatar>
            <div class="content">
              <div class="bubble" v-html="formatMessage(msg.content)"></div>
            </div>
          </div>

          <!-- 加载中 -->
          <div class="message assistant" v-if="loading">
            <div class="avatar">
              <el-icon :size="24"><Brush /></el-icon>
            </div>
            <div class="content">
              <div class="bubble loading">
                <span class="dot"></span>
                <span class="dot"></span>
                <span class="dot"></span>
              </div>
            </div>
          </div>
        </div>

        <!-- 快捷问题 -->
        <div class="quick-questions" v-if="messages.length === 0">
          <span class="label">试试问我：</span>
          <el-tag 
            v-for="q in quickQuestions" 
            :key="q"
            @click="sendQuickQuestion(q)"
            class="quick-tag"
          >
            {{ q }}
          </el-tag>
        </div>

        <!-- 输入区域 -->
        <div class="chat-input">
          <el-input
            v-model="inputMessage"
            type="textarea"
            :rows="2"
            placeholder="请输入您的问题，如：王羲之的书法有什么特点？"
            @keydown.enter.exact.prevent="sendMessage"
            :disabled="loading"
          />
          <el-button 
            type="primary" 
            @click="sendMessage"
            :loading="loading"
            :disabled="!inputMessage.trim()"
          >
            <el-icon><Promotion /></el-icon>
            发送
          </el-button>
        </div>
      </div>
    </div>

    <PageFooter />
  </div>
</template>

<script setup>
import { ref, nextTick, computed } from 'vue'
import { ChatDotRound, Brush, User, Promotion } from '@element-plus/icons-vue'
import NavHeader from '@/components/NavHeader.vue'
import PageFooter from '@/components/PageFooter.vue'
import { aiChat } from '@/api/index.js'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'

const userStore = useUserStore()
const messages = ref([])
const inputMessage = ref('')
const loading = ref(false)
const messagesContainer = ref(null)

// 获取用户头像
const userAvatar = computed(() => {
  return userStore.userInfo?.avatar || ''
})

const quickQuestions = [
  '王羲之的书法有什么特点？',
  '楷书和行书有什么区别？',
  '初学者应该从哪种书体开始？',
  '《兰亭序》为什么被称为天下第一行书？'
]

// 发送消息
const sendMessage = async () => {
  const message = inputMessage.value.trim()
  if (!message || loading.value) return

  // 添加用户消息
  messages.value.push({ role: 'user', content: message })
  inputMessage.value = ''
  loading.value = true
  
  await scrollToBottom()

  try {
    const res = await aiChat(message)
    if (res.code === 200) {
      messages.value.push({ role: 'assistant', content: res.data })
    } else {
      ElMessage.error(res.message || 'AI服务暂时不可用')
      messages.value.push({ 
        role: 'assistant', 
        content: '抱歉，我暂时无法回答您的问题，请稍后再试。' 
      })
    }
  } catch (error) {
    ElMessage.error('网络错误，请稍后再试')
    messages.value.push({ 
      role: 'assistant', 
      content: '抱歉，网络出现问题，请稍后再试。' 
    })
  } finally {
    loading.value = false
    await scrollToBottom()
  }
}

// 发送快捷问题
const sendQuickQuestion = async (question) => {
  if (!question || loading.value) return
  
  // 直接发送问题，不依赖 inputMessage 的响应式更新
  messages.value.push({ role: 'user', content: question })
  loading.value = true
  
  await scrollToBottom()

  try {
    const res = await aiChat(question)
    if (res.code === 200) {
      messages.value.push({ role: 'assistant', content: res.data })
    } else {
      ElMessage.error(res.message || 'AI服务暂时不可用')
      messages.value.push({ 
        role: 'assistant', 
        content: '抱歉，我暂时无法回答您的问题，请稍后再试。' 
      })
    }
  } catch (error) {
    ElMessage.error('网络错误，请稍后再试')
    messages.value.push({ 
      role: 'assistant', 
      content: '抱歉，网络出现问题，请稍后再试。' 
    })
  } finally {
    loading.value = false
    await scrollToBottom()
  }
}

// 滚动到底部
const scrollToBottom = async () => {
  await nextTick()
  if (messagesContainer.value) {
    messagesContainer.value.scrollTop = messagesContainer.value.scrollHeight
  }
}

// 格式化消息（支持换行）
const formatMessage = (content) => {
  return content.replace(/\n/g, '<br>')
}
</script>


<style scoped>
.ai-assistant-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #f5f0e6 0%, #e8dcc8 100%);
}

.page-container {
  max-width: 900px;
  margin: 0 auto;
  padding: 100px 20px 60px;
}

.chat-container {
  background: #fff;
  border-radius: 16px;
  box-shadow: 0 4px 20px rgba(74, 55, 40, 0.1);
  overflow: hidden;
}

.chat-header {
  background: linear-gradient(135deg, #4a3728 0%, #6b5344 100%);
  color: #fff;
  padding: 24px 30px;
  display: flex;
  align-items: center;
  gap: 16px;
}

.header-icon {
  width: 56px;
  height: 56px;
  background: rgba(255, 255, 255, 0.15);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
}

.header-info h2 {
  margin: 0 0 6px;
  font-size: 22px;
  font-family: 'Ma Shan Zheng', cursive;
}

.header-info p {
  margin: 0;
  font-size: 14px;
  opacity: 0.85;
}

.chat-messages {
  height: 450px;
  overflow-y: auto;
  padding: 24px;
  background: #faf8f5;
}

.message {
  display: flex;
  gap: 12px;
  margin-bottom: 20px;
}

.message.user {
  flex-direction: row-reverse;
}

.message .avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.message.assistant .avatar {
  background: linear-gradient(135deg, #4a3728 0%, #6b5344 100%);
  color: #fff;
}

.message.user :deep(.el-avatar) {
  flex-shrink: 0;
}

.message .content {
  max-width: 70%;
}

.message .bubble {
  padding: 14px 18px;
  border-radius: 16px;
  line-height: 1.7;
  font-size: 15px;
}

.message.assistant .bubble {
  background: #fff;
  color: #4a3728;
  border-bottom-left-radius: 4px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.message.user .bubble {
  background: linear-gradient(135deg, #4a3728 0%, #6b5344 100%);
  color: #fff;
  border-bottom-right-radius: 4px;
}

.message .bubble ul {
  margin: 10px 0;
  padding-left: 20px;
}

.message .bubble li {
  margin: 6px 0;
}

/* 加载动画 */
.bubble.loading {
  display: flex;
  gap: 6px;
  padding: 18px 24px;
}

.bubble.loading .dot {
  width: 8px;
  height: 8px;
  background: #8b7355;
  border-radius: 50%;
  animation: bounce 1.4s infinite ease-in-out both;
}

.bubble.loading .dot:nth-child(1) { animation-delay: -0.32s; }
.bubble.loading .dot:nth-child(2) { animation-delay: -0.16s; }

@keyframes bounce {
  0%, 80%, 100% { transform: scale(0); }
  40% { transform: scale(1); }
}

.quick-questions {
  padding: 0 24px 16px;
  background: #faf8f5;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  align-items: center;
}

.quick-questions .label {
  color: #8b7355;
  font-size: 14px;
}

.quick-tag {
  cursor: pointer;
  background: #fff;
  border-color: #d4c4a8;
  color: #6b5344;
  transition: all 0.3s;
}

.quick-tag:hover {
  background: #4a3728;
  border-color: #4a3728;
  color: #fff;
}

.chat-input {
  padding: 20px 24px;
  background: #fff;
  border-top: 1px solid #e8dcc8;
  display: flex;
  gap: 12px;
  align-items: flex-end;
}

.chat-input :deep(.el-textarea__inner) {
  border-radius: 12px;
  border-color: #d4c4a8;
  resize: none;
  font-size: 15px;
}

.chat-input :deep(.el-textarea__inner:focus) {
  border-color: #4a3728;
}

.chat-input .el-button {
  height: 52px;
  padding: 0 24px;
  border-radius: 12px;
  background: linear-gradient(135deg, #4a3728 0%, #6b5344 100%);
  border: none;
  font-size: 15px;
}

.chat-input .el-button:hover {
  background: linear-gradient(135deg, #5a4738 0%, #7b6354 100%);
}

/* 滚动条样式 */
.chat-messages::-webkit-scrollbar {
  width: 6px;
}

.chat-messages::-webkit-scrollbar-track {
  background: transparent;
}

.chat-messages::-webkit-scrollbar-thumb {
  background: #d4c4a8;
  border-radius: 3px;
}

.chat-messages::-webkit-scrollbar-thumb:hover {
  background: #8b7355;
}
</style>
