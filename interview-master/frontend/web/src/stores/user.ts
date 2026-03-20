import { defineStore } from 'pinia'
import { ref } from 'vue'
import { getCurrentUser } from '../api/auth'

export const useUserStore = defineStore('user', () => {
  const user = ref<any>(null)
  const token = ref(localStorage.getItem('token') || '')

  const fetchUser = async () => {
    if (!token.value) return
    try {
      const res = await getCurrentUser()
      user.value = res.data
    } catch (e) {
      logout()
    }
  }

  const login = (newToken: string) => {
    token.value = newToken
    localStorage.setItem('token', newToken)
    fetchUser()
  }

  const logout = () => {
    token.value = ''
    user.value = null
    localStorage.removeItem('token')
  }

  return { user, token, fetchUser, login, logout }
})
