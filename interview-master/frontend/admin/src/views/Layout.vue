<template>
  <div class="layout">
    <aside class="sidebar">
      <div class="logo">InterviewMaster</div>
      <el-menu :default-active="activeIndex" router>
        <el-menu-item index="/">
          <span>工作台</span>
        </el-menu-item>
        <el-sub-menu index="user">
          <template #title><span>用户管理</span></template>
          <el-menu-item index="/users">用户列表</el-menu-item>
        </el-sub-menu>
        <el-sub-menu index="question">
          <template #title><span>题目管理</span></template>
          <el-menu-item index="/questions">题目列表</el-menu-item>
          <el-menu-item index="/questions/create">新建题目</el-menu-item>
          <el-menu-item index="/questions/review">审核题目</el-menu-item>
        </el-sub-menu>
        <el-sub-menu index="ad">
          <template #title><span>广告管理</span></template>
          <el-menu-item index="/ads/positions">广告位</el-menu-item>
          <el-menu-item index="/ads/list">广告列表</el-menu-item>
          <el-menu-item index="/ads/report">数据报表</el-menu-item>
        </el-sub-menu>
      </el-menu>
    </aside>

    <div class="main">
      <header class="header">
        <div class="breadcrumb">面试题库管理系统</div>
        <div class="user-info">
          <span>管理员</span>
          <el-button size="small" @click="handleLogout">退出</el-button>
        </div>
      </header>

      <div class="content">
        <router-view />
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()
const activeIndex = computed(() => route.path)

const handleLogout = () => {
  localStorage.removeItem('admin_token')
  router.push('/login')
}
</script>

<style scoped>
.layout { display: flex; min-height: 100vh; }
.sidebar { width: 200px; background: #304156; flex-shrink: 0; }
.sidebar .logo { padding: 20px; color: #fff; font-size: 18px; font-weight: bold; text-align: center; border-bottom: 1px solid #3d4a5c; }
.sidebar :deep(.el-menu) { background: #304156; border: none; }
.sidebar :deep(.el-menu-item), .sidebar :deep(.el-sub-menu__title) { color: #bfcbd9; }
.sidebar :deep(.el-menu-item:hover) { background: #263445; color: #fff; }
.sidebar :deep(.el-sub-menu .el-menu-item) { padding-left: 50px !important; }
.main { flex: 1; display: flex; flex-direction: column; }
.header { height: 60px; background: #fff; border-bottom: 1px solid #e6e6e6; display: flex; justify-content: space-between; align-items: center; padding: 0 20px; }
.breadcrumb { font-size: 14px; color: #666; }
.user-info { display: flex; gap: 15px; align-items: center; }
.content { flex: 1; padding: 20px; background: #f5f7fa; overflow-y: auto; }
</style>
