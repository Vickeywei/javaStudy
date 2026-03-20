<template>
  <div class="rankings-page">
    <header class="header">
      <div class="container">
        <h1 class="logo"><router-link to="/">InterviewMaster</router-link></h1>
        <nav class="nav">
          <router-link to="/">首页</router-link>
          <router-link to="/questions">题库</router-link>
          <router-link to="/rankings">排行榜</router-link>
        </nav>
      </div>
    </header>

    <div class="container main">
      <h2>排行榜</h2>
      <el-table :data="rankings" stripe>
        <el-table-column label="排名" width="80">
          <template #default="{ $index }">
            <span class="rank">{{ $index + 1 }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="username" label="用户" />
        <el-table-column prop="totalScore" label="总积分" />
        <el-table-column prop="totalTime" label="练习时长">
          <template #default="{ row }">
            {{ Math.floor(row.totalTime / 60) }}分钟
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { getRankings } from '../api/question'

const rankings = ref<any[]>([])

onMounted(async () => {
  try {
    const res = await getRankings({ page: 1, size: 50 })
    rankings.value = res.data.records || []
  } catch (e) { }
})
</script>

<style scoped>
.container { max-width: 1000px; margin: 0 auto; padding: 0 20px; }
.header { background: #fff; box-shadow: 0 2px 8px rgba(0,0,0,0.1); padding: 15px 0; }
.header .container { display: flex; justify-content: space-between; align-items: center; }
.logo a { font-size: 24px; color: #409EFF; text-decoration: none; }
.nav a { margin-left: 20px; color: #666; text-decoration: none; }
.main { padding: 30px 20px; background: #fff; margin-top: 20px; border-radius: 8px; }
h2 { margin-bottom: 20px; }
.rank { font-weight: bold; color: #409EFF; }
</style>
