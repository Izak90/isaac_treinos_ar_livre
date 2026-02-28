<template>
  <div class="min-h-screen flex items-center justify-center bg-gray-100">
    <div class="bg-white rounded-lg shadow-lg p-8 w-full max-w-md">
      <div class="text-center mb-8">
        <h1 class="text-3xl font-bold text-blue-600">Isaac Treinos 🏋️</h1>
        <p class="text-gray-600 mt-2">Personal Training</p>
      </div>

      <form @submit.prevent="handleSubmit" class="space-y-4">
        <div>
          <label for="email" class="block text-sm font-medium text-gray-700 mb-1">
            Email
          </label>
          <input
            id="email"
            v-model="formData.email"
            type="email"
            class="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500"
            placeholder="seu@email.com"
            @blur="validateField('email')"
          />
          <p v-if="errors.email" class="text-red-500 text-sm mt-1">
            {{ errors.email }}
          </p>
        </div>

        <div>
          <label for="password" class="block text-sm font-medium text-gray-700 mb-1">
            Password
          </label>
          <input
            id="password"
            v-model="formData.password"
            type="password"
            class="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500"
            placeholder="••••••"
            @blur="validateField('password')"
          />
          <p v-if="errors.password" class="text-red-500 text-sm mt-1">
            {{ errors.password }}
          </p>
        </div>

        <button
          type="submit"
          :disabled="loading"
          class="w-full bg-blue-600 text-white py-2 rounded-lg hover:bg-blue-700 disabled:bg-gray-400 transition"
        >
          <span v-if="loading">Entrando...</span>
          <span v-else>Entrar</span>
        </button>

        <div v-if="errors.submit" class="bg-red-50 border border-red-200 text-red-700 px-4 py-3 rounded">
          {{ errors.submit }}
        </div>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/authStore'
import { useToast } from '@/composables/useToast'
import { LoginSchema } from '@/schemas'

const router = useRouter()
const authStore = useAuthStore()
const { error: toastError } = useToast()

const formData = reactive({
  email: '',
  password: ''
})

const errors = reactive({
  email: '',
  password: '',
  submit: ''
})

const loading = ref(false)

const validateField = (field) => {
  const fieldSchema = LoginSchema.pick({ [field]: true })
  const result = fieldSchema.safeParse({ [field]: formData[field] })
  errors[field] = result.success ? '' : result.error.errors[0].message
}

const handleSubmit = async () => {
  // Validate all fields
  const result = LoginSchema.safeParse(formData)
  
  if (!result.success) {
    result.error.errors.forEach(err => {
      errors[err.path[0]] = err.message
    })
    return
  }

  loading.value = true
  errors.submit = ''

  const response = await authStore.login(formData.email, formData.password)
  
  if (response.success) {
    router.push('/dashboard')
  } else {
    errors.submit = response.error
    toastError('Falha ao fazer login: ' + response.error)
  }

  loading.value = false
}
</script>

<style scoped>
</style>
