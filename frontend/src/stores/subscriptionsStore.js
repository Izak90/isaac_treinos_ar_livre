import { ref } from 'vue'
import api from '@/api/client'

export const useSubscriptionsStore = () => {
  const subscriptions = ref([])
  const loading = ref(false)
  const error = ref(null)

  const fetchMySubscriptions = async () => {
    loading.value = true
    error.value = null
    try {
      const response = await api.get('/subscriptions')
      subscriptions.value = response.data.data || []
    } catch (err) {
      error.value = err.response?.data?.error || 'Failed to load subscriptions'
    } finally {
      loading.value = false
    }
  }

  const subscribe = async (classId, paymentMethodId = null) => {
    loading.value = true
    error.value = null
    try {
      const response = await api.post('/subscriptions', {
        classId,
        paymentMethodId
      })
      
      if (response.data.success) {
        return { success: true, subscriptionId: response.data.subscriptionId }
      }
      return { success: false, error: response.data.error }
    } catch (err) {
      error.value = err.response?.data?.error || 'Failed to subscribe'
      return { success: false, error: error.value }
    } finally {
      loading.value = false
    }
  }

  const unsubscribe = async (subscriptionId) => {
    loading.value = true
    error.value = null
    try {
      const response = await api.delete(`/subscriptions/${subscriptionId}`)
      
      if (response.data.success) {
        subscriptions.value = subscriptions.value.filter(s => s.id !== subscriptionId)
        return { success: true }
      }
      return { success: false, error: response.data.error }
    } catch (err) {
      error.value = err.response?.data?.error || 'Failed to cancel subscription'
      return { success: false, error: error.value }
    } finally {
      loading.value = false
    }
  }

  return {
    subscriptions,
    loading,
    error,
    fetchMySubscriptions,
    subscribe,
    unsubscribe
  }
}
