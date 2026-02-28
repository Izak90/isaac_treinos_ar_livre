<template>
  <div id="app" class="min-h-screen bg-gray-50">
    <!-- Header/Navigation -->
    <header class="bg-white shadow">
      <nav class="max-w-7xl mx-auto px-4 py-4 flex items-center justify-between">
        <div class="flex items-center space-x-8">
          <router-link to="/dashboard" class="flex items-center space-x-2">
            <span class="text-2xl font-bold text-blue-600">Isaac Treinos 🏋️</span>
          </router-link>
          
          <div v-if="authStore.isAuthenticated" class="hidden md:flex space-x-4">
            <router-link 
              to="/dashboard" 
              class="px-3 py-2 rounded hover:bg-gray-100"
              :class="{ 'bg-blue-100 text-blue-700': $route.path === '/dashboard' }"
            >
              Dashboard
            </router-link>
            <router-link 
              to="/classes" 
              class="px-3 py-2 rounded hover:bg-gray-100"
              :class="{ 'bg-blue-100 text-blue-700': $route.path === '/classes' }"
            >
              Classes
            </router-link>
            <router-link 
              to="/subscriptions" 
              class="px-3 py-2 rounded hover:bg-gray-100"
              :class="{ 'bg-blue-100 text-blue-700': $route.path === '/subscriptions' }"
            >
              My Subscriptions
            </router-link>
            <router-link 
              to="/payments" 
              class="px-3 py-2 rounded hover:bg-gray-100"
              :class="{ 'bg-blue-100 text-blue-700': $route.path === '/payments' }"
            >
              Payments
            </router-link>
          </div>
        </div>
        
        <div v-if="authStore.isAuthenticated" class="flex items-center space-x-4">
          <span class="text-gray-700">{{ authStore.user?.name }}</span>
          <button 
            @click="handleLogout"
            class="px-4 py-2 bg-red-600 text-white rounded hover:bg-red-700"
          >
            Logout
          </button>
        </div>
      </nav>
    </header>

    <!-- Main Content -->
    <main class="max-w-7xl mx-auto px-4 py-8">
      <router-view />
    </main>

    <!-- Toast Container -->
    <ToastContainer />
  </div>
</template>

<script setup>
import { onMounted } from 'vue'
import { useAuthStore } from '@/stores/authStore'
import { useRouter } from 'vue-router'
import ToastContainer from '@/components/ToastContainer.vue'

const authStore = useAuthStore()
const router = useRouter()

const handleLogout = () => {
  authStore.logout()
  router.push('/login')
}

// Load user on app mount if authenticated
onMounted(async () => {
  if (authStore.isAuthenticated) {
    await authStore.refreshUser()
  }
})
</script>

<style scoped>
</style>
