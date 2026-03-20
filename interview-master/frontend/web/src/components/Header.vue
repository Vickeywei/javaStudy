<template>
  <el-header class="header">
    <div class="container header-content">
      <div class="logo">
        <router-link to="/">
          <span class="logo-text">Interview Master</span>
        </router-link>
      </div>

      <el-menu
        :default-active="activeIndex"
        class="header-menu"
        mode="horizontal"
        :ellipsis="false"
      >
        <el-menu-item index="home" @click="$router.push('/')">首页</el-menu-item>
        <el-menu-item index="quizList" @click="$router.push('/quiz-list')">题库</el-menu-item>
        <el-menu-item index="rankings" @click="$router.push('/rankings')">排行榜</el-menu-item>
      </el-menu>

      <div class="header-right">
        <template v-if="userStore.isLoggedIn">
          <el-dropdown @command="handleCommand">
            <span class="user-info">
              <el-avatar :size="32" :src="userStore.userInfo?.avatar">
                {{ userStore.userInfo?.username?.charAt(0).toUpperCase() }}
              </el-avatar>
              <span class="username">{{ userStore.userInfo?.username }}</span>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="userCenter">个人中心</el-dropdown-item>
                <el-dropdown-item command="myFavorites">我的收藏</el-dropdown-item>
                <el-dropdown-item command="myRecords">答题记录</el-dropdown-item>
                <el-dropdown-item command="submitQuestion">提交题目</el-dropdown-item>
                <el-dropdown-item divided command="logout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </template>
        <template v-else>
          <el-button @click="$router.push('/login')">登录</el-button>
          <el-button type="primary" @click="$router.push('/register')">注册</el-button>
        </template>
      </div>
    </div>
  </el-header>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const activeIndex = computed(() => route.name as string)

const handleCommand = (command: string) => {
  switch (command) {
    case 'userCenter':
      router.push('/user-center')
      break
    case 'myFavorites':
      router.push('/my-favorites')
      break
    case 'myRecords':
      router.push('/my-records')
      break
    case 'submitQuestion':
      router.push('/submit-question')
      break
    case 'logout':
      userStore.logout()
      ElMessage.success('已退出登录')
      router.push('/')
      break
  }
}
</script>

<style scoped>
.header {
  background: white;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  position: sticky;
  top: 0;
  z-index: 1000;
}

.header-content {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 100%;
}

.logo-text {
  font-size: 20px;
  font-weight: bold;
  color: var(--primary-color);
}

.header-menu {
  flex: 1;
  margin: 0 20px;
  border: none;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 10px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
}

.username {
  color: var(--text-primary);
}
</style>
