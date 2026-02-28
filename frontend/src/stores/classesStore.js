import { ref } from 'vue'
import api from '@/api/client'

export const useClassesStore = () => {
  const classes = ref([])
  const selectedClass = ref(null)
  const loading = ref(false)
  const error = ref(null)
  const filters = ref({
    search: '',
    instructorId: '',
    dayOfWeek: '',
    minPrice: '',
    maxPrice: '',
    page: 1
  })
  const totalCount = ref(0)
  const pageSize = ref(10)

  const fetchClasses = async () => {
    loading.value = true
    error.value = null
    try {
      const params = {
        page: filters.value.page,
        pageSize: pageSize.value,
        ...(filters.value.search && { search: filters.value.search }),
        ...(filters.value.instructorId && { instructorId: filters.value.instructorId }),
        ...(filters.value.dayOfWeek && { dayOfWeek: filters.value.dayOfWeek }),
        ...(filters.value.minPrice && { minPrice: filters.value.minPrice }),
        ...(filters.value.maxPrice && { maxPrice: filters.value.maxPrice })
      }
      
      const response = await api.get('/classes', { params })
      classes.value = response.data.data || []
      totalCount.value = response.data.totalCount || 0
    } catch (err) {
      error.value = err.response?.data?.error || 'Failed to load classes'
    } finally {
      loading.value = false
    }
  }

  const getClassDetails = async (id) => {
    loading.value = true
    error.value = null
    try {
      const response = await api.get(`/classes/${id}`)
      selectedClass.value = response.data
      return response.data
    } catch (err) {
      error.value = err.response?.data?.error || 'Failed to load class'
    } finally {
      loading.value = false
    }
  }

  return {
    classes,
    selectedClass,
    loading,
    error,
    filters,
    totalCount,
    pageSize,
    fetchClasses,
    getClassDetails
  }
}
