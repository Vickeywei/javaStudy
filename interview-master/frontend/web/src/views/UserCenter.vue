<template>
  <div class="user-center-page">
    <header class="header">
      <div class="container">
        <h1 class="logo"><router-link to="/">InterviewMaster</router-link></h1>
        <nav class="nav">
          <router-link to="/">首页</router-link>
          <router-link to="/questions">题库</router-link>
          <a @click="handleLogout">退出</a>
        </nav>
      </div>
    </header>

    <div class="container main">
      <aside class="sidebar">
        <div class="user-info">
          <div class="avatar">👤</div>
          <div class="name">{{ user?.username || '用户' }}</div>
        </div>
        <el-menu :default-active="activeMenu" @select="handleMenuSelect">
          <el-menu-item index="stats">我的统计</el-menu-item>
          <el-menu-item index="favorites">我的收藏</el-menu-item>
          <el-menu-item index="records">答题记录</el-menu-item>
          <el-menu-item index="submit">提交题目</el-menu-item>
        </el-menu>
      </aside>

      <main class="content">
        <div v-if="activeMenu === 'stats'" class="stats">
          <h3>我的统计</h3>
          <div class="stat-cards">
            <div class="stat-card">
              <div class="value">{{ stats.totalQuestions || 0 }}</div>
              <div class="label">总答题数</div>
            </div>
            <div class="stat-card">
              <div class="value">{{ stats.correctCount || 0 }}</div>
              <div class="label">正确数</div>
            </div>
            <div class="stat-card">
              <div class="value">{{ user?.totalScore || 0 }}</div>
              <div class="label">总积分</div>
            </div>
          </div>
        </div>

        <div v-else-if="activeMenu === 'favorites'" class="favorites">
          <h3>我的收藏</h3>
          <div v-for="q in favorites" :key="q.id" class="question-item" @click="router.push(`/question/${q.id}`)">
            {{ q.title }}
          </div>
        </div>

        <div v-else-if="activeMenu === 'records'" class="records">
          <h3>答题记录</h3>
          <el-table :data="records">
            <el-table-column prop="questionId" label="题目ID" />
            <el-table-column prop="isCorrect" label="结果">
              <template #default="{ row }">
                <el-tag :type="row.isCorrect === 1 ? 'success' : 'danger'">
                  {{ row.isCorrect === 1 ? '正确' : '错误' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="score" label="得分" />
            <el-table-column prop="createdAt" label="时间" />
          </el-table>
        </div>

        <div v-else-if="activeMenu === 'submit'" class="submit">
          <h3>提交题目</h3>
          <el-form :model="form" label-width="80px">
            <el-form-item label="标题">
              <el-input v-model="form.title" />
            </el-form-item>
            <el-form-item label="内容">
              <el-input v-model="form.content" type="textarea" rows="6" />
            </el-form-item>
            <el-form-item label="答案">
              <el-input v-model="form.answer" type="textarea" rows="4" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="handleSubmit">提交</el-button>
            </el-form-item>
          </el-form>
        </div>
      </main>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useUserStore } from '../stores/user'
import { getStatistics, getFavorites, getRecords, submitQuestion } from '../api/question'

const router = useRouter()
const userStore = useUserStore()
const activeMenu = ref('stats')
const stats = ref<any>({})
const favorites = ref<any[]>([])
const records = ref<any[]>([])
const form = reactive({ title: '', content: '', answer: '' })

onMounted(async () => {
  try {
    const sRes = await getStatistics()
    stats.value = sRes.data || {}
    const fRes = await getFavorites()
    favorites.value = fRes.data || []
    const rRes = await getRecords({ page: 1, size: 10 })
    records.value = rRes.data?.records || []
  } catch (e) { }
})

const handleMenuSelect = (index: string) => { activeMenu.value = index }

const handleSubmit = async () => {
  try {
    await submitQuestion(form)
    ElMessage.success('提交成功，等待审核')
    form.title = ''
    form.content = ''
    form.answer = ''
  } catch (e) { }
}

const handleLogout = () => {
  userStore.logout()
  router.push('/')
}
</script>

<style scoped>
.container { max-width: 1200px; margin: 0 auto; padding: 0 20px; }
.header { background: #fff; box-shadow: 0 2px 8px rgba(0,0,0,0.1); padding: 15px 0; }
.header .container { display: flex; justify-content: space-between; align-items: center; }
.logo a { font-size: 24px; color: #409EFF; text-decoration: none; }
.nav a { margin-left: 20px; color: #666; text-decoration: none; cursor: pointer; }
.main { display: flex; gap: 30px; padding: 30px 20px; }
.sidebar { width: 200px; }
.user-info { text-align: center; padding: 20px; background: #fff; border-radius: 8px; margin-bottom: 20px; }
.avatar { font-size: 48px; }
.name { margin-top: 10px; font-weight: bold; }
.content { flex: 1; background: #fff; border-radius: 8px; padding: 30px; }
h3 { margin-bottom: 20px; }
.stat-cards { display: flex; gap: 20px; }
.stat-card { flex: 1; padding: 30px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); border-radius: 12px; text-align: center; color: #fff; }
.stat-card .value { font-size: 36px; font-weight: bold; }
.stat-card .label { margin-top: 10px; opacity: 0.9; }
.question-item { padding: 15px; border-bottom: 1px solid #eee; cursor: pointer; }
.question-item:hover { color: #409EFF; }
</style>
