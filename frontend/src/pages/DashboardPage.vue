<template>
  <div class="space-y-8">
    <!-- Welcome Section -->
    <div class="bg-white rounded-lg shadow p-6">
      <div v-if="loading" class="animate-pulse">
        <div class="h-8 bg-gray-200 rounded w-1/3 mb-4"></div>
        <div class="h-4 bg-gray-200 rounded w-1/2"></div>
      </div>
      <div v-else>
        <h1 class="text-3xl font-bold text-gray-900">
          Bem-vindo, {{ authStore.user?.name }}!
        </h1>
        <p class="text-gray-600 mt-2">{{ authStore.user?.email }}</p>
      </div>
    </div>

    <!-- Statistics Cards -->
    <div class="grid grid-cols-1 md:grid-cols-3 gap-4">
      <div class="bg-white rounded-lg shadow p-6">
        <p class="text-gray-600 text-sm">Inscrições</p>
        <p v-if="!loading" class="text-4xl font-bold text-blue-600 mt-2">
          {{ subscriptionsStore.subscriptions.length }}
        </p>
        <div v-else class="h-10 bg-gray-200 rounded mt-2"></div>
      </div>

      <div class="bg-white rounded-lg shadow p-6">
        <p class="text-gray-600 text-sm">Classes Disponíveis</p>
        <p v-if="!loading" class="text-4xl font-bold text-green-600 mt-2">
          {{ classesStore.totalCount }}
        </p>
        <div v-else class="h-10 bg-gray-200 rounded mt-2"></div>
      </div>

      <div class="bg-white rounded-lg shadow p-6">
        <p class="text-gray-600 text-sm">Total Gasto</p>
        <p v-if="!loading" class="text-4xl font-bold text-purple-600 mt-2">
          €{{ totalSpent.toFixed(2) }}
        </p>
        <div v-else class="h-10 bg-gray-200 rounded mt-2"></div>
      </div>
    </div>

    <!-- Próximas Aulas -->
    <div class="bg-white rounded-lg shadow p-6">
      <h2 class="text-2xl font-bold text-gray-900 mb-4">Próximas Aulas</h2>
      
      <div v-if="loading" class="space-y-3">
        <div class="h-12 bg-gray-200 rounded"></div>
        <div class="h-12 bg-gray-200 rounded"></div>
        <div class="h-12 bg-gray-200 rounded"></div>
      </div>

      <div v-else-if="subscriptionsStore.subscriptions.length === 0" class="text-center py-8">
        <p class="text-gray-600">Nenhuma inscrição ativa</p>
        <router-link to="/classes" class="text-blue-600 hover:underline mt-2 block">
          Procurar classes
        </router-link>
      </div>

      <div v-else class="space-y-3">
        <div
          v-for="sub in subscriptionsStore.subscriptions.slice(0, 3)"
          :key="sub.id"
          class="border border-gray-200 rounded-lg p-4 hover:bg-gray-50"
        >
          <div class="flex justify-between items-start">
            <div>
              <h3 class="font-semibold text-gray-900">{{ sub.className }}</h3>
              <p class="text-gray-600 text-sm">{{ sub.instructorName }}</p>
              <p class="text-gray-500 text-sm mt-1">{{ formatDate(sub.startDate) }}</p>
            </div>
            <span class="px-3 py-1 bg-green-100 text-green-800 rounded-full text-sm font-medium">
              {{ sub.status }}
            </span>
          </div>
        </div>
      </div>
    </div>

    <!-- Quick Actions -->
    <div class="grid grid-cols-2 md:grid-cols-4 gap-4">
      <router-link to="/classes" class="bg-blue-600 text-white rounded-lg p-4 text-center hover:bg-blue-700 transition">
        <div class="text-2xl mb-2">📚</div>
        <div class="text-sm font-medium">Classes</div>
      </router-link>
      <router-link to="/subscriptions" class="bg-green-600 text-white rounded-lg p-4 text-center hover:bg-green-700 transition">
        <div class="text-2xl mb-2">✅</div>
        <div class="text-sm font-medium">My Subs</div>
      </router-link>
      <router-link to="/payments" class="bg-purple-600 text-white rounded-lg p-4 text-center hover:bg-purple-700 transition">
        <div class="text-2xl mb-2">💳</div>
        <div class="text-sm font-medium">Payments</div>
      </router-link>
      <button class="bg-gray-600 text-white rounded-lg p-4 text-center hover:bg-gray-700 transition">
        <div class="text-2xl mb-2">⚙️</div>
        <div class="text-sm font-medium">Settings</div>
      </button>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useAuthStore } from '@/stores/authStore'
import { useClassesStore } from '@/stores/classesStore'
import { useSubscriptionsStore } from '@/stores/subscriptionsStore'
import { usePaymentsStore } from '@/stores/paymentsStore'

const authStore = useAuthStore()
const classesStore = useClassesStore()
const subscriptionsStore = useSubscriptionsStore()
const paymentsStore = usePaymentsStore()

const loading = ref(true)

const totalSpent = computed(() => {
  return paymentsStore.payments
    .filter(p => p.status === 'COMPLETED')
    .reduce((sum, p) => sum + p.amount, 0)
})

const formatDate = (dateString) => {
  const date = new Date(dateString)
  return date.toLocaleDateString('pt-PT', { weekday: 'short', month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit' })
}

onMounted(async () => {
  loading.value = true
  await Promise.all([
    subscriptionsStore.fetchMySubscriptions(),
    classesStore.fetchClasses(),
    paymentsStore.fetchPaymentHistory()
  ])
  loading.value = false
})
</script>

<style scoped>
</style>
