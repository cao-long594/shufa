<template>
  <footer class="page-footer">
    <div class="footer-content">
      <div class="footer-brand">
        <div class="brand-logo">
          <span class="logo-icon">墨</span>
          <span class="logo-text">墨韵书法鉴赏</span>
        </div>
        <p class="brand-desc">传承千年书法艺术，品鉴翰墨之美</p>
      </div>
      
      <div class="footer-links">
        <div class="link-group">
          <h4 class="group-title">快速导航</h4>
          <router-link to="/home">首页</router-link>
          <router-link to="/list">书法作品</router-link>
          <router-link to="/profile">个人中心</router-link>
        </div>
        
        <div class="link-group">
          <h4 class="group-title">书体分类</h4>
          <a href="javascript:;">行书</a>
          <a href="javascript:;">楷书</a>
          <a href="javascript:;">草书</a>
          <a href="javascript:;">隶书</a>
        </div>
        
        <div class="link-group">
          <h4 class="group-title">联系我们</h4>
          <p>邮箱：contact@moyu.com</p>
          <p>电话：400-888-8888</p>
        </div>
      </div>
    </div>
    
    <div class="footer-bottom">
      <p class="copyright">© 2025 墨韵书法鉴赏 - 弘扬中华传统文化</p>
    </div>
  </footer>
</template>

<script setup>
</script>

<style scoped>
.page-footer {
  background: linear-gradient(135deg, #4a3728 0%, #6b5344 100%);
  color: #e8dcc8;
  margin-top: 60px;
}

.footer-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 50px 40px;
  display: flex;
  justify-content: space-between;
  flex-wrap: wrap;
  gap: 40px;
}

.footer-brand {
  max-width: 300px;
}

.brand-logo {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 16px;
}

.logo-icon {
  width: 50px;
  height: 50px;
  background: #c41e3a;
  color: #fff;
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 30px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 6px;
}

.logo-text {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 28px;
  color: #f5f0e6;
  letter-spacing: 4px;
}

.brand-desc {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 15px;
  line-height: 1.8;
  opacity: 0.85;
}

.footer-links {
  display: flex;
  gap: 60px;
}

.link-group {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.group-title {
  font-family: 'Ma Shan Zheng', cursive;
  font-size: 20px;
  color: #f5f0e6;
  margin-bottom: 8px;
}

.link-group a,
.link-group p {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 14px;
  color: #d4c4a8;
  text-decoration: none;
  transition: color 0.3s;
}

.link-group a:hover {
  color: #fff;
}

.footer-bottom {
  border-top: 1px solid rgba(212, 196, 168, 0.2);
  padding: 20px;
  text-align: center;
}

.copyright {
  font-family: 'ZCOOL XiaoWei', serif;
  font-size: 14px;
  opacity: 0.7;
}

@media (max-width: 768px) {
  .footer-content {
    flex-direction: column;
    align-items: center;
    text-align: center;
  }
  
  .footer-links {
    flex-direction: column;
    gap: 30px;
  }
}
</style>
