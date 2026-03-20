import { createRouter, createWebHistory } from 'vue-router'
import type { RouteRecordRaw } from 'vue-router'

const routes: RouteRecordRaw[] = [
  { path: '/', name: 'Home', component: () => import('../views/Home.vue') },
  { path: '/login', name: 'Login', component: () => import('../views/Login.vue') },
  { path: '/register', name: 'Register', component: () => import('../views/Register.vue') },
  { path: '/questions', name: 'QuizList', component: () => import('../views/QuizList.vue') },
  { path: '/question/:id', name: 'QuizDetail', component: () => import('../views/QuizDetail.vue') },
  { path: '/result/:id', name: 'QuizResult', component: () => import('../views/QuizResult.vue') },
  { path: '/rankings', name: 'Rankings', component: () => import('../views/Rankings.vue') },
  { path: '/user', name: 'UserCenter', component: () => import('../views/UserCenter.vue'), meta: { requiresAuth: true } },
  { path: '/favorites', name: 'MyFavorites', component: () => import('../views/MyFavorites.vue'), meta: { requiresAuth: true } },
  { path: '/records', name: 'MyRecords', component: () => import('../views/MyRecords.vue'), meta: { requiresAuth: true } },
  { path: '/submit', name: 'SubmitQuestion', component: () => import('../views/SubmitQuestion.vue'), meta: { requiresAuth: true } },
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.meta.requiresAuth && !token) {
    next('/login')
  } else {
    next()
  }
})

export default router
