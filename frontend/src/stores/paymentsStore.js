import { ref } from 'vue'
import api from '@/api/client'

export const usePaymentsStore = () => {
  const payments = ref([])
  const loading = ref(false)
  const error = ref(null)

  const fetchPaymentHistory = async () => {
    loading.value = true
    error.value = null
    try {
      const response = await api.get('/payments')
      payments.value = response.data.data || []
    } catch (err) {
      error.value = err.response?.data?.error || 'Failed to load payments'
    } finally {
      loading.value = false
    }
  }

  const processPayment = async (classId, amount, paymentMethodId) => {
    loading.value = true
    error.value = null
    try {
      const response = await api.post('/payments', {
        classId,
        amount,
        paymentMethodId
      })
      
      if (response.data.success) {
        return { success: true, paymentId: response.data.paymentId }
      }
      return { success: false, error: response.data.error }
    } catch (err) {
      error.value = err.response?.data?.error || 'Failed to process payment'
      return { success: false, error: error.value }
    } finally {
      loading.value = false
    }
  }

  return {
    payments,
    loading,
    error,
    fetchPaymentHistory,
    processPayment
  }
}
