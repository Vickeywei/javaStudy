import router from '@/router'
import { useUserStore } from '@/stores/user'

router.beforeEach((to, from, next) => {
  const userStore = useUserStore()
  
  if (to.path === '/login') {
    next()
    return
  }
  
  if (!userStore.isLoggedIn() && to.path !== '/login') {
    next('/login')
    return
  }
  
  next()
})
