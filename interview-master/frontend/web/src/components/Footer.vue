<template>
  <el-footer class="footer">
    <div class="container">
      <div class="footer-content">
        <div class="footer-left">
          <div class="footer-logo">Interview Master</div>
          <div class="footer-desc">专业的面试题库学习平台</div>
        </div>
        <div class="footer-links">
          <div class="link-group">
            <div class="link-title">快速链接</div>
            <router-link to="/">首页</router-link>
            <router-link to="/quiz-list">题库</router-link>
            <router-link to="/rankings">排行榜</router-link>
          </div>
          <div class="link-group">
            <div class="link-title">关于项目</div>
            <a href="#">关于我们</a>
            <a href="#">联系方式</a>
            <a href="#">意见反馈</a>
          </div>
        </div>
      </div>
      <div class="footer-bottom">
        <p>&copy; 2024 Interview Master. All rights reserved.</p>
      </div>
    </div>
  </el-footer>
</template>

<style scoped>
.footer {
  background: #2c3e50;
  color: #ecf0f1;
  padding: 40px 0 20px;
  margin-top: 60px;
}

.footer-content {
  display: flex;
  justify-content: space-between;
  padding-bottom: 30px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.footer-logo {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 10px;
  color: var(--primary-color);
}

.footer-desc {
  color: #95a5a6;
  font-size: 14px;
}

.footer-links {
  display: flex;
  gap: 80px;
}

.link-group {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.link-title {
  font-weight: bold;
  margin-bottom: 5px;
  color: white;
}

.link-group a {
  color: #bdc3c7;
  font-size: 14px;
  transition: color 0.3s;
}

.link-group a:hover {
  color: var(--primary-color);
}

.footer-bottom {
  text-align: center;
  padding-top: 20px;
  color: #7f8c8d;
  font-size: 14px;
}

@media (max-width: 768px) {
  .footer-content {
    flex-direction: column;
    gap: 30px;
  }

  .footer-links {
    gap: 40px;
  }
}
</style>
