import { ref, computed } from 'vue'
import api from '@/api/client'

export const useAuthStore = () => {
  const user = ref(null)
  const token = ref(localStorage.getItem('isaac-token') || '')
  const loading = ref(false)
  const error = ref(null)

  const isAuthenticated = computed(() => !!token.value)

  const login = async (email, password) => {
    loading.value = true
    error.value = null
    try {
      const response = await api.post('/auth/login', { email, password })
      const { token: newToken, user: userData } = response.data
      
      token.value = newToken
      user.value = userData
      
      localStorage.setItem('isaac-token', newToken)
      localStorage.setItem('isaac-user', JSON.stringify(userData))
      
      return { success: true }
    } catch (err) {
      error.value = err.response?.data?.error || 'Login failed'
      return { success: false, error: error.value }
    } finally {
      loading.value = false
    }
  }

  const logout = () => {
    user.value = null
    token.value = ''
    localStorage.removeItem('isaac-token')
    localStorage.removeItem('isaac-user')
  }

  const refreshUser = async () => {
    if (!token.value) return
    
    loading.value = true
    try {
      const response = await api.get('/auth/me')
      user.value = response.data
      localStorage.setItem('isaac-user', JSON.stringify(response.data))
    } catch (err) {
      error.value = err.response?.data?.error || 'Failed to load user'
    } finally {
      loading.value = false
    }
  }

  // Load user from localStorage on init
  const storedUser = localStorage.getItem('isaac-user')
  if (storedUser && token.value) {
    try {
      user.value = JSON.parse(storedUser)
    } catch (e) {
      console.error('Failed to parse stored user')
    }
  }

  return {
    user,
    token,
    isAuthenticated,
    loading,
    error,
    login,
    logout,
    refreshUser
  }
}
