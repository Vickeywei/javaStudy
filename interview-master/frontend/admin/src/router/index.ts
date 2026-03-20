import { createRouter, createWebHistory } from 'vue-router'
import type { RouteRecordRaw } from 'vue-router'

const routes: RouteRecordRaw[] = [
  { path: '/login', name: 'Login', component: () => import('../views/Login.vue') },
  { 
    path: '/', 
    component: () => import('../views/Layout.vue'),
    children: [
      { path: '', name: 'Dashboard', component: () => import('../views/Dashboard/index.vue') },
      { path: 'users', name: 'UserList', component: () => import('../views/User/List.vue') },
      { path: 'questions', name: 'QuestionList', component: () => import('../views/Question/List.vue') },
      { path: 'questions/create', name: 'QuestionCreate', component: () => import('../views/Question/Create.vue') },
      { path: 'questions/review', name: 'QuestionReview', component: () => import('../views/Question/Review.vue') },
      { path: 'ads/positions', name: 'AdPositions', component: () => import('../views/Ad/Position.vue') },
      { path: 'ads/list', name: 'AdList', component: () => import('../views/Ad/AdList.vue') },
      { path: 'ads/report', name: 'AdReport', component: () => import('../views/Ad/Report.vue') },
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
