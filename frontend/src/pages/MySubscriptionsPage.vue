<template>
  <div class="space-y-6">
    <h1 class="text-3xl font-bold text-gray-900">Minhas Inscrições</h1>

    <!-- Subscriptions Table -->
    <div class="bg-white rounded-lg shadow overflow-hidden">
      <div v-if="subscriptionsStore.loading" class="p-6">
        <div class="space-y-3">
          <div class="h-12 bg-gray-200 rounded animate-pulse"></div>
          <div class="h-12 bg-gray-200 rounded animate-pulse"></div>
          <div class="h-12 bg-gray-200 rounded animate-pulse"></div>
        </div>
      </div>

      <div v-else-if="subscriptionsStore.subscriptions.length === 0" class="p-6 text-center">
        <p class="text-gray-600">Nenhuma inscrição ativa</p>
        <router-link to="/classes" class="text-blue-600 hover:underline mt-2 block">
          Procurar classes
        </router-link>
      </div>

      <table v-else class="w-full">
        <thead class="bg-gray-100 border-b border-gray-200">
          <tr>
            <th class="px-6 py-3 text-left text-sm font-semibold text-gray-900">Aula</th>
            <th class="px-6 py-3 text-left text-sm font-semibold text-gray-900">Instrutor</th>
            <th class="px-6 py-3 text-left text-sm font-semibold text-gray-900">Data</th>
            <th class="px-6 py-3 text-left text-sm font-semibold text-gray-900">Status</th>
            <th class="px-6 py-3 text-left text-sm font-semibold text-gray-900">Ação</th>
          </tr>
        </thead>
        <tbody class="divide-y divide-gray-200">
          <tr v-for="sub in subscriptionsStore.subscriptions" :key="sub.id" class="hover:bg-gray-50">
            <td class="px-6 py-4 text-gray-900 font-medium">{{ sub.className }}</td>
            <td class="px-6 py-4 text-gray-600">{{ sub.instructorName }}</td>
            <td class="px-6 py-4 text-gray-600">{{ formatDate(sub.startDate) }}</td>
            <td class="px-6 py-4">
              <span
                :class="{
                  'px-3 py-1 rounded-full text-sm font-medium': true,
                  'bg-green-100 text-green-800': sub.status === 'ACTIVE',
                  'bg-gray-100 text-gray-800': sub.status === 'COMPLETED',
                  'bg-red-100 text-red-800': sub.status === 'CANCELLED'
                }"
              >
                {{ sub.status }}
              </span>
            </td>
            <td class="px-6 py-4">
              <button
                v-if="sub.status === 'ACTIVE'"
                @click="startCancel(sub)"
                class="text-red-600 hover:text-red-800 font-medium"
              >
                Cancelar
              </button>
              <span v-else class="text-gray-500">-</span>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Cancel Confirmation Modal -->
    <div v-if="showCancelModal" class="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
      <div class="bg-white rounded-lg shadow-xl p-8 max-w-md w-full">
        <h2 class="text-2xl font-bold text-gray-900 mb-4">Cancelar Inscrição?</h2>
        
        <div v-if="selectedSub" class="space-y-3 mb-6">
          <div>
            <p class="text-sm text-gray-600">Aula</p>
            <p class="font-semibold text-gray-900">{{ selectedSub.className }}</p>
          </div>
          <div>
            <p class="text-sm text-gray-600">Data</p>
            <p class="font-semibold text-gray-900">{{ formatDateLong(selectedSub.startDate) }}</p>
          </div>
          <div class="border-t border-yellow-200 bg-yellow-50 p-3 rounded">
            <p class="text-sm text-yellow-800">
              ⚠️ Cancelamento menos de 24h antes pode ter penalidade.
            </p>
          </div>
        </div>

        <div class="flex space-x-4">
          <button
            @click="showCancelModal = false"
            class="flex-1 px-4 py-2 border border-gray-300 rounded-lg hover:bg-gray-50 transition"
          >
            Manter
          </button>
          <button
            @click="confirmCancel"
            :disabled="cancelling"
            class="flex-1 px-4 py-2 bg-red-600 text-white rounded-lg hover:bg-red-700 disabled:opacity-50 transition"
          >
            <span v-if="cancelling">Cancelando...</span>
            <span v-else>Cancelar de Verdade</span>
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useSubscriptionsStore } from '@/stores/subscriptionsStore'
import { useToast } from '@/composables/useToast'

const subscriptionsStore = useSubscriptionsStore()
const { success, error } = useToast()
const toast = { success, error }
const showCancelModal = ref(false)
const selectedSub = ref(null)
const cancelling = ref(false)

const formatDate = (dateString) => {
  const date = new Date(dateString)
  return date.toLocaleDateString('pt-PT', { month: 'short', day: 'numeric' })
}

const formatDateLong = (dateString) => {
  const date = new Date(dateString)
  return date.toLocaleDateString('pt-PT', { weekday: 'long', month: 'long', day: 'numeric', hour: '2-digit', minute: '2-digit' })
}

const startCancel = (sub) => {
  selectedSub.value = sub
  showCancelModal.value = true
}

const confirmCancel = async () => {
  if (!selectedSub.value) return
  
  cancelling.value = true
  const response = await subscriptionsStore.unsubscribe(selectedSub.value.id)
  
  if (response.success) {
    showCancelModal.value = false
    toast.success('Inscrição cancelada com sucesso!')
  } else {
    toast.error('Erro: ' + response.error)
  }
  
  cancelling.value = false
}

onMounted(async () => {
  await subscriptionsStore.fetchMySubscriptions()
})
</script>

<style scoped>
</style>
