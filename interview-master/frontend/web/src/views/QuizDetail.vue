<template>
  <div class="quiz-detail-page">
    <header class="header">
      <div class="container">
        <h1 class="logo"><router-link to="/">InterviewMaster</router-link></h1>
        <nav class="nav">
          <router-link to="/">首页</router-link>
          <router-link to="/questions">题库</router-link>
        </nav>
      </div>
    </header>

    <div class="container main" v-if="question">
      <main class="content">
        <div class="question-header">
          <h2>{{ question.id }}. {{ question.title }}</h2>
          <div class="meta">
            <el-tag :type="getDifficultyType(question.difficulty)">{{ getDifficultyText(question.difficulty) }}</el-tag>
            <el-tag>{{ getTypeText(question.type) }}</el-tag>
            <span>{{ question.submitCount }}人已做</span>
          </div>
        </div>

        <div class="question-content">
          <pre>{{ question.content }}</pre>
        </div>

        <div v-if="question.type === 1 && question.options" class="options">
          <h4>请选择正确答案：</h4>
          <el-radio-group v-model="answer">
            <el-radio v-for="opt in question.options" :key="opt.id" :value="opt.optionKey">
              {{ opt.optionKey }}. {{ opt.optionContent }}
            </el-radio>
          </el-radio-group>
        </div>

        <div v-if="question.type === 2" class="code-editor">
          <h4>请编写代码：</h4>
          <el-select v-model="codeLang" placeholder="选择语言" style="margin-bottom:10px">
            <el-option label="Java" value="java" />
            <el-option label="Python" value="python" />
            <el-option label="JavaScript" value="javascript" />
          </el-select>
          <textarea v-model="code" class="code-area" :placeholder="question.codeTemplate || '在此编写代码...'" rows="15"></textarea>
        </div>

        <div class="actions">
          <el-button type="primary" size="large" @click="handleSubmit" :loading="loading">提交答案</el-button>
          <el-button size="large" @click="handleFavorite" :icon="Star">收藏</el-button>
        </div>
      </main>

      <aside class="sidebar">
        <div class="ad-placeholder">广告位</div>
      </aside>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Star } from '@element-plus/icons-vue'
import { getQuestionDetail, submitAnswer, addFavorite } from '../api/question'

const route = useRoute()
const router = useRouter()
const question = ref<any>(null)
const answer = ref('')
const code = ref('')
const codeLang = ref('java')
const loading = ref(false)

onMounted(async () => {
  try {
    const res = await getQuestionDetail(Number(route.params.id))
    question.value = res.data
  } catch (e) {
    ElMessage.error('加载失败')
  }
})

const handleSubmit = async () => {
  loading.value = true
  try {
    const res = await submitAnswer({
      questionId: question.value.id,
      answer: answer.value,
      code: code.value
    })
    ElMessage.success(res.data.isCorrect === 1 ? '回答正确！' : '回答错误')
    router.push(`/result/${question.value.id}`)
  } catch (e: any) {
    ElMessage.error(e.response?.data?.message || '提交失败')
  } finally {
    loading.value = false
  }
}

const handleFavorite = async () => {
  try {
    await addFavorite(question.value.id)
    ElMessage.success('收藏成功')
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
.content { flex: 1; background: #fff; border-radius: 8px; padding: 30px; }
.sidebar { width: 200px; }
.ad-placeholder { background: #e8e8e8; height: 300px; display: flex; align-items: center; justify-content: center; border-radius: 8px; color: #999; }
.question-header { border-bottom: 1px solid #eee; padding-bottom: 20px; margin-bottom: 20px; }
.question-header h2 { margin: 0 0 15px; }
.meta { display: flex; gap: 10px; align-items: center; }
.question-content pre { white-space: pre-wrap; line-height: 1.8; color: #333; }
.options { margin: 30px 0; }
.options h4 { margin-bottom: 15px; }
.el-radio { display: block; margin-bottom: 15px; }
.code-editor { margin: 30px 0; }
.code-editor h4 { margin-bottom: 15px; }
.code-area { width: 100%; font-family: 'Monaco', 'Menlo', monospace; font-size: 14px; padding: 15px; border: 1px solid #dcdfe6; border-radius: 4px; resize: vertical; }
.actions { margin-top: 30px; display: flex; gap: 15px; }
</style>
