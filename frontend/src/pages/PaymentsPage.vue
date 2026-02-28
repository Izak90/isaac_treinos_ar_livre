<template>
  <div class="space-y-6">
    <h1 class="text-3xl font-bold text-gray-900">Histórico de Pagamentos</h1>

    <!-- Payments Table -->
    <div class="bg-white rounded-lg shadow overflow-hidden">
      <div v-if="paymentsStore.loading" class="p-6">
        <div class="space-y-3">
          <div class="h-12 bg-gray-200 rounded animate-pulse"></div>
          <div class="h-12 bg-gray-200 rounded animate-pulse"></div>
          <div class="h-12 bg-gray-200 rounded animate-pulse"></div>
        </div>
      </div>

      <div v-else-if="paymentsStore.payments.length === 0" class="p-6 text-center">
        <p class="text-gray-600">Nenhum pagamento efetuado</p>
      </div>

      <table v-else class="w-full">
        <thead class="bg-gray-100 border-b border-gray-200">
          <tr>
            <th class="px-6 py-3 text-left text-sm font-semibold text-gray-900">Data</th>
            <th class="px-6 py-3 text-left text-sm font-semibold text-gray-900">Descrição</th>
            <th class="px-6 py-3 text-left text-sm font-semibold text-gray-900">Valor</th>
            <th class="px-6 py-3 text-left text-sm font-semibold text-gray-900">Status</th>
            <th class="px-6 py-3 text-left text-sm font-semibold text-gray-900">Método</th>
          </tr>
        </thead>
        <tbody class="divide-y divide-gray-200">
          <tr v-for="payment in paymentsStore.payments" :key="payment.id" class="hover:bg-gray-50">
            <td class="px-6 py-4 text-gray-900">{{ formatDate(payment.createdAt) }}</td>
            <td class="px-6 py-4 text-gray-600">{{ payment.description }}</td>
            <td class="px-6 py-4 font-semibold text-gray-900">€{{ payment.amount.toFixed(2) }}</td>
            <td class="px-6 py-4">
              <span
                :class="{
                  'px-3 py-1 rounded-full text-sm font-medium inline-block': true,
                  'bg-green-100 text-green-800': payment.status === 'COMPLETED',
                  'bg-yellow-100 text-yellow-800': payment.status === 'PENDING',
                  'bg-red-100 text-red-800': payment.status === 'FAILED',
                  'bg-gray-100 text-gray-800': payment.status === 'REFUNDED'
                }"
              >
                {{ getStatusLabel(payment.status) }}
              </span>
            </td>
            <td class="px-6 py-4 text-gray-600">{{ payment.paymentMethod }}</td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script setup>
import { onMounted } from 'vue'
import { usePaymentsStore } from '@/stores/paymentsStore'

const paymentsStore = usePaymentsStore()

const formatDate = (dateString) => {
  const date = new Date(dateString)
  return date.toLocaleDateString('pt-PT', { month: '2-digit', day: '2-digit', year: 'numeric' })
}

const getStatusLabel = (status) => {
  const labels = {
    'COMPLETED': '✅ Completo',
    'PENDING': '⏳ Pendente',
    'FAILED': '❌ Falhado',
    'REFUNDED': '↩️ Reembolsado'
  }
  return labels[status] || status
}

onMounted(async () => {
  await paymentsStore.fetchPaymentHistory()
})
</script>

<style scoped>
</style>
