<template>
  <div class="quiz-list-page">
    <header class="header">
      <div class="container">
        <h1 class="logo"><router-link to="/">InterviewMaster</router-link></h1>
        <nav class="nav">
          <router-link to="/">首页</router-link>
          <router-link to="/questions">题库</router-link>
          <router-link to="/rankings">排行榜</router-link>
          <router-link v-if="userStore.token" to="/user">个人中心</router-link>
          <router-link v-else to="/login">登录</router-link>
        </nav>
      </div>
    </header>

    <div class="container main">
      <aside class="sidebar">
        <h4>筛选条件</h4>
        <el-select v-model="filters.type" placeholder="题目类型" clearable @change="loadQuestions">
          <el-option label="选择题" :value="1" />
          <el-option label="编程题" :value="2" />
          <el-option label="简答题" :value="3" />
        </el-select>
        <el-select v-model="filters.difficulty" placeholder="难度" clearable @change="loadQuestions">
          <el-option label="简单" :value="1" />
          <el-option label="中等" :value="2" />
          <el-option label="困难" :value="3" />
        </el-select>
      </aside>

      <main class="content">
        <div class="toolbar">
          <h3>题目列表</h3>
          <el-button type="primary" @click="handleRandom">每日一题</el-button>
        </div>

        <div class="question-list">
          <div v-for="q in questions" :key="q.id" class="question-item" @click="goQuestion(q.id)">
            <div class="question-title">{{ q.id }}. {{ q.title }}</div>
            <div class="question-meta">
              <el-tag :type="getDifficultyType(q.difficulty)" size="small">{{ getDifficultyText(q.difficulty) }}</el-tag>
              <el-tag :type="getTypeTag(q.type)" size="small">{{ getTypeText(q.type) }}</el-tag>
              <span class="stat">{{ q.viewCount }}浏览 · {{ q.submitCount }}提交 · {{ q.correctCount }}正确</span>
            </div>
          </div>
        </div>

        <el-pagination v-if="total > 0" :current-page="page" :page-size="size" :total="total"
          layout="total, prev, pager, next" @current-change="loadQuestions" />
      </main>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { getQuestions, getRandomQuestion } from '../api/question'

const router = useRouter()
const userStore = useUserStore()
const page = ref(1)
const size = ref(10)
const total = ref(0)
const questions = ref<any[]>([])
const filters = reactive({ type: null as number | null, difficulty: null as number | null })

onMounted(() => { loadQuestions() })

const loadQuestions = async () => {
  try {
    const res = await getQuestions({ page: page.value, size: size.value, ...filters })
    questions.value = res.data.records || []
    total.value = res.data.total || 0
  } catch (e) { }
}

const goQuestion = (id: number) => router.push(`/question/${id}`)

const handleRandom = async () => {
  try {
    const res = await getRandomQuestion()
    if (res.data) router.push(`/question/${res.data.id}`)
  } catch (e) { }
}

const getDifficultyType = (difficulty: number) => {
  const map: any = { 1: 'success', 2: 'warning', 3: 'danger' }
  return map[difficulty] || 'info'
}
const getDifficultyText = (difficulty: number) => {
  const map: any = { 1: '简单', 2: '中等', 3: '困难' }
  return map[difficulty] || '未知'
}
const getTypeTag = (type: number) => type === 1 ? 'info' : type === 2 ? '' : 'warning'
const getTypeText = (type: number) => {
  const map: any = { 1: '选择题', 2: '编程题', 3: '简答题' }
  return map[type] || '未知'
}
</script>

<style scoped>
.container { max-width: 1200px; margin: 0 auto; padding: 0 20px; }
.header { background: #fff; box-shadow: 0 2px 8px rgba(0,0,0,0.1); padding: 15px 0; }
.header .container { display: flex; justify-content: space-between; align-items: center; }
.logo a { font-size: 24px; color: #409EFF; text-decoration: none; }
.nav a { margin-left: 20px; color: #666; text-decoration: none; }
.main { display: flex; gap: 30px; padding: 30px 20px; }
.sidebar { width: 200px; flex-shrink: 0; }
.sidebar h4 { margin-bottom: 15px; color: #333; }
.sidebar .el-select { width: 100%; margin-bottom: 15px; }
.content { flex: 1; }
.toolbar { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
.toolbar h3 { margin: 0; }
.question-list { background: #fff; border-radius: 8px; overflow: hidden; }
.question-item { padding: 20px; border-bottom: 1px solid #eee; cursor: pointer; transition: background 0.2s; }
.question-item:hover { background: #f9fafb; }
.question-item:last-child { border-bottom: none; }
.question-title { font-size: 16px; margin-bottom: 10px; color: #333; }
.question-meta { display: flex; gap: 10px; align-items: center; }
.stat { color: #999; font-size: 12px; margin-left: auto; }
.el-pagination { margin-top: 20px; justify-content: center; }
</style>
