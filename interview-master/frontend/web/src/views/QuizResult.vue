<template>
  <div class="result-page">
    <header class="header">
      <div class="container">
        <h1 class="logo"><router-link to="/">InterviewMaster</router-link></h1>
      </div>
    </header>

    <div class="container main">
      <div class="result-card">
        <div class="result-icon" :class="isCorrect ? 'success' : 'error'">
          {{ isCorrect ? '✓' : '✗' }}
        </div>
        <h2>{{ isCorrect ? '回答正确' : '回答错误' }}</h2>
        <p class="score">得分：{{ record?.score || 0 }} 分</p>

        <div class="answer-section" v-if="question">
          <h3>题目：{{ question.title }}</h3>
          <div class="content">{{ question.content }}</div>
          
          <div class="correct-answer">
            <h4>正确答案：</h4>
            <p>{{ question.answer }}</p>
          </div>
        </div>

        <div class="actions">
          <el-button type="primary" @click="router.push('/questions')">下一题</el-button>
          <el-button @click="router.push('/')">返回首页</el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getQuestionDetail, getRecords } from '../api/question'

const route = useRoute()
const router = useRouter()
const question = ref<any>(null)
const record = ref<any>(null)
const isCorrect = computed(() => record.value?.isCorrect === 1)

onMounted(async () => {
  try {
    const qRes = await getQuestionDetail(Number(route.params.id))
    question.value = qRes.data
    const rRes = await getRecords({ page: 1, size: 1 })
    record.value = rRes.data.records?.[0]
  } catch (e) { }
})
</script>

<style scoped>
.container { max-width: 1200px; margin: 0 auto; padding: 0 20px; }
.header { background: #fff; box-shadow: 0 2px 8px rgba(0,0,0,0.1); padding: 15px 0; }
.logo a { font-size: 24px; color: #409EFF; text-decoration: none; }
.main { padding: 50px 20px; display: flex; justify-content: center; }
.result-card { background: #fff; border-radius: 12px; padding: 40px; width: 600px; text-align: center; box-shadow: 0 4px 20px rgba(0,0,0,0.1); }
.result-icon { width: 80px; height: 80px; border-radius: 50%; font-size: 40px; display: flex; align-items: center; justify-content: center; margin: 0 auto 20px; }
.result-icon.success { background: #e8f5e9; color: #4caf50; }
.result-icon.error { background: #ffebee; color: #f44336; }
.result-card h2 { margin: 0 0 10px; }
.score { color: #666; font-size: 18px; margin-bottom: 30px; }
.answer-section { text-align: left; margin: 30px 0; padding: 20px; background: #f9fafb; border-radius: 8px; }
.answer-section h3 { margin: 0 0 15px; font-size: 16px; }
.content { white-space: pre-wrap; margin-bottom: 20px; color: #666; }
.correct-answer { padding-top: 15px; border-top: 1px dashed #ddd; }
.correct-answer h4 { margin: 0 0 10px; color: #4caf50; }
.correct-answer p { margin: 0; color: #333; }
.actions { display: flex; gap: 15px; justify-content: center; }
</style>
