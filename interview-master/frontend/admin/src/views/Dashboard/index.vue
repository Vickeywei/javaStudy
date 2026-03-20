<template>
  <div class="dashboard">
    <h2>工作台</h2>
    
    <el-row :gutter="20" class="stats">
      <el-col :span="6">
        <div class="stat-card blue">
          <div class="value">{{ summary.totalUsers || 0 }}</div>
          <div class="label">总用户数</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card green">
          <div class="value">{{ summary.totalQuestions || 0 }}</div>
          <div class="label">总题目数</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card orange">
          <div class="value">{{ summary.pendingQuestions || 0 }}</div>
          <div class="label">待审核题目</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card red">
          <div class="value">{{ summary.pendingSubmissions || 0 }}</div>
          <div class="label">待审核投稿</div>
        </div>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="16">
        <div class="card">
          <h3>快捷操作</h3>
          <div class="quick-actions">
            <el-button type="primary" @click="$router.push('/questions/create')">新建题目</el-button>
            <el-button type="success" @click="$router.push('/questions/review')">审核题目</el-button>
            <el-button type="warning" @click="$router.push('/ads/positions')">广告位管理</el-button>
            <el-button type="info" @click="$router.push('/users')">用户列表</el-button>
          </div>
        </div>
      </el-col>
      <el-col :span="8">
        <div class="card">
          <h3>系统信息</h3>
          <div class="sys-info">
            <p>系统版本：v1.0.0</p>
            <p>数据库：MySQL 8.0</p>
            <p>运行环境：Spring Boot 3.2</p>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { getSummary } from '../../api/dashboard'

const summary = ref<any>({})

onMounted(async () => {
  try {
    const res = await getSummary()
    summary.value = res.data || {}
  } catch (e) { }
})
</script>

<style scoped>
.dashboard { padding: 20px; }
.dashboard h2 { margin-bottom: 20px; }
.stats { margin-bottom: 20px; }
.stat-card { padding: 25px; border-radius: 8px; color: #fff; text-align: center; }
.stat-card.blue { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); }
.stat-card.green { background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%); }
.stat-card.orange { background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%); }
.stat-card.red { background: linear-gradient(135deg, #ff9a9e 0%, #fecfef 100%); }
.stat-card .value { font-size: 36px; font-weight: bold; }
.stat-card .label { margin-top: 10px; font-size: 14px; opacity: 0.9; }
.card { background: #fff; padding: 20px; border-radius: 8px; min-height: 200px; }
.card h3 { margin: 0 0 20px; font-size: 16px; }
.quick-actions { display: flex; flex-wrap: wrap; gap: 10px; }
.sys-info p { margin: 10px 0; color: #666; font-size: 14px; }
</style>
