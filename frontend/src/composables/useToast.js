import { ref } from 'vue'

const toasts = ref([])

export const useToast = () => {
  const showToast = (message, type = 'info', duration = 3000) => {
    const id = Date.now()
    const toast = { id, message, type }
    
    toasts.value.push(toast)
    
    setTimeout(() => {
      toasts.value = toasts.value.filter(t => t.id !== id)
    }, duration)
    
    return id
  }

  const success = (message, duration = 3000) => showToast(message, 'success', duration)
  const error = (message, duration = 4000) => showToast(message, 'error', duration)
  const info = (message, duration = 3000) => showToast(message, 'info', duration)
  const warning = (message, duration = 3000) => showToast(message, 'warning', duration)

  return { showToast, success, error, info, warning, toasts }
}
