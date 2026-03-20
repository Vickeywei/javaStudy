<template>
  <div class="home">
    <header class="header">
      <div class="container">
        <h1 class="logo">InterviewMaster</h1>
        <nav class="nav">
          <router-link to="/">首页</router-link>
          <router-link to="/questions">题库</router-link>
          <router-link to="/rankings">排行榜</router-link>
          <template v-if="userStore.token">
            <router-link to="/user">个人中心</router-link>
            <a @click="handleLogout">退出</a>
          </template>
          <router-link v-else to="/login">登录</router-link>
        </nav>
      </div>
    </header>

    <section class="hero">
      <div class="container">
        <h2>开启你的面试刷题之旅</h2>
        <p>覆盖 Java、Python、Go 等多种语言，近千道真实面试题</p>
        <div class="hero-btns">
          <router-link to="/questions" class="btn btn-primary">开始刷题</router-link>
          <router-link to="/register" class="btn btn-secondary">立即注册</router-link>
        </div>
      </div>
    </section>

    <section class="categories container">
      <h3>选择分类</h3>
      <div class="category-grid">
        <div class="category-card" @click="goCategory('Java')">
          <span class="icon">☕</span>
          <span>Java</span>
        </div>
        <div class="category-card" @click="goCategory('Python')">
          <span class="icon">🐍</span>
          <span>Python</span>
        </div>
        <div class="category-card" @click="goCategory('Go')">
          <span class="icon">🐹</span>
          <span>Go</span>
        </div>
        <div class="category-card" @click="goCategory('JavaScript')">
          <span class="icon">📜</span>
          <span>JavaScript</span>
        </div>
        <div class="category-card" @click="goCategory('算法')">
          <span class="icon">🧮</span>
          <span>算法</span>
        </div>
        <div class="category-card" @click="goCategory('系统设计')">
          <span class="icon">🏗️</span>
          <span>系统设计</span>
        </div>
      </div>
    </section>

    <section class="featured container">
      <h3>热门题目</h3>
      <div class="question-list">
        <div v-for="q in questions" :key="q.id" class="question-card" @click="goQuestion(q.id)">
          <div class="question-title">{{ q.title }}</div>
          <div class="question-meta">
            <el-tag :type="getDifficultyType(q.difficulty)" size="small">{{ getDifficultyText(q.difficulty) }}</el-tag>
            <el-tag :type="getTypeTag(q.type)" size="small">{{ getTypeText(q.type) }}</el-tag>
            <span class="stat">{{ q.submitCount }}人已做</span>
          </div>
        </div>
      </div>
    </section>

    <footer class="footer">
      <div class="container">
        <p>&copy; 2026 InterviewMaster. All rights reserved.</p>
      </div>
    </footer>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { getQuestions } from '../api/question'
import { ElMessage } from 'element-plus'

const router = useRouter()
const userStore = useUserStore()
const questions = ref<any[]>([])

onMounted(async () => {
  try {
    const res = await getQuestions({ page: 1, size: 6 })
    questions.value = res.data.records || []
  } catch (e) { }
})

const goCategory = (name: string) => {
  router.push({ path: '/questions', query: { category: name } })
}

const goQuestion = (id: number) => {
  router.push(`/question/${id}`)
}

const handleLogout = () => {
  userStore.logout()
  ElMessage.success('已退出登录')
}

const getDifficultyType = (difficulty: number) => {
  const map: any = { 1: 'success', 2: 'warning', 3: 'danger' }
  return map[difficulty] || 'info'
}

const getDifficultyText = (difficulty: number) => {
  const map: any = { 1: '简单', 2: '中等', 3: '困难' }
  return map[difficulty] || '未知'
}

const getTypeTag = (type: number) => {
  return type === 1 ? 'info' : type === 2 ? '' : 'warning'
}

const getTypeText = (type: number) => {
  const map: any = { 1: '选择题', 2: '编程题', 3: '简答题' }
  return map[type] || '未知'
}
</script>

<style scoped>
.container { max-width: 1200px; margin: 0 auto; padding: 0 20px; }
.header { background: #fff; box-shadow: 0 2px 8px rgba(0,0,0,0.1); padding: 15px 0; }
.header .container { display: flex; justify-content: space-between; align-items: center; }
.logo { font-size: 24px; color: #409EFF; margin: 0; }
.nav a { margin-left: 20px; color: #666; text-decoration: none; }
.nav a:hover { color: #409EFF; cursor: pointer; }
.hero { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: #fff; padding: 80px 0; text-align: center; }
.hero h2 { font-size: 42px; margin-bottom: 15px; }
.hero p { font-size: 18px; margin-bottom: 30px; opacity: 0.9; }
.hero-btns { display: flex; gap: 15px; justify-content: center; }
.btn { padding: 12px 30px; border-radius: 6px; text-decoration: none; font-weight: 500; }
.btn-primary { background: #fff; color: #667eea; }
.btn-secondary { background: transparent; border: 2px solid #fff; color: #fff; }
.categories { padding: 60px 0; }
.categories h3 { text-align: center; margin-bottom: 30px; font-size: 28px; }
.category-grid { display: grid; grid-template-columns: repeat(6, 1fr); gap: 20px; }
.category-card { background: #fff; padding: 30px; text-align: center; border-radius: 12px; cursor: pointer; transition: all 0.3s; box-shadow: 0 2px 12px rgba(0,0,0,0.08); }
.category-card:hover { transform: translateY(-5px); box-shadow: 0 8px 25px rgba(0,0,0,0.15); }
.category-card .icon { font-size: 36px; display: block; margin-bottom: 10px; }
.featured { padding-bottom: 60px; }
.featured h3 { text-align: center; margin-bottom: 30px; font-size: 28px; }
.question-list { display: grid; grid-template-columns: repeat(2, 1fr); gap: 20px; }
.question-card { background: #fff; padding: 20px; border-radius: 10px; cursor: pointer; transition: all 0.3s; }
.question-card:hover { box-shadow: 0 4px 15px rgba(0,0,0,0.1); }
.question-title { font-size: 16px; margin-bottom: 10px; color: #333; }
.question-meta { display: flex; gap: 10px; align-items: center; }
.stat { color: #999; font-size: 12px; margin-left: auto; }
.footer { background: #333; color: #fff; padding: 30px 0; text-align: center; }
</style>
