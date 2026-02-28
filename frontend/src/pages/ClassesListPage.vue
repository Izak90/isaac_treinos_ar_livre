<template>
  <div class="space-y-6">
    <!-- Filters -->
    <div class="bg-white rounded-lg shadow p-6">
      <h2 class="text-xl font-bold text-gray-900 mb-4">Procurar Classes</h2>
      
      <div class="grid grid-cols-1 md:grid-cols-5 gap-4">
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">Procurar</label>
          <input
            v-model="classesStore.filters.search"
            type="text"
            placeholder="Nome, descrição..."
            class="w-full px-3 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500"
          />
        </div>

        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">Instrutor</label>
          <select
            v-model="classesStore.filters.instructorId"
            class="w-full px-3 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500"
          >
            <option value="">Todos</option>
            <option value="1">Maria Santos</option>
            <option value="2">João Costa</option>
            <option value="3">Ana Silva</option>
          </select>
        </div>

        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">Dia</label>
          <select
            v-model="classesStore.filters.dayOfWeek"
            class="w-full px-3 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500"
          >
            <option value="">Todos</option>
            <option value="MONDAY">Segunda</option>
            <option value="TUESDAY">Terça</option>
            <option value="WEDNESDAY">Quarta</option>
            <option value="THURSDAY">Quinta</option>
            <option value="FRIDAY">Sexta</option>
            <option value="SATURDAY">Sábado</option>
            <option value="SUNDAY">Domingo</option>
          </select>
        </div>

        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">Preço Mín</label>
          <input
            v-model="classesStore.filters.minPrice"
            type="number"
            placeholder="€"
            class="w-full px-3 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500"
          />
        </div>

        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">Preço Máx</label>
          <input
            v-model="classesStore.filters.maxPrice"
            type="number"
            placeholder="€"
            class="w-full px-3 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500"
          />
        </div>
      </div>

      <button
        @click="handleFilter"
        class="mt-4 bg-blue-600 text-white px-6 py-2 rounded-lg hover:bg-blue-700 transition"
      >
        Filtrar
      </button>
    </div>

    <!-- Classes List -->
    <div class="space-y-4">
      <div v-if="classesStore.loading" class="space-y-4">
        <div class="bg-white rounded-lg shadow p-6 h-32 animate-pulse bg-gray-200"></div>
        <div class="bg-white rounded-lg shadow p-6 h-32 animate-pulse bg-gray-200"></div>
        <div class="bg-white rounded-lg shadow p-6 h-32 animate-pulse bg-gray-200"></div>
      </div>

      <div v-else-if="classesStore.classes.length === 0" class="text-center py-12 bg-white rounded-lg shadow">
        <p class="text-gray-600">Nenhuma classe encontrada</p>
      </div>

      <div v-else>
        <div
          v-for="cls in classesStore.classes"
          :key="cls.id"
          class="bg-white rounded-lg shadow p-6 hover:shadow-lg transition"
        >
          <div class="flex flex-col md:flex-row md:items-start md:justify-between">
            <div class="flex-grow">
              <h3 class="text-xl font-bold text-gray-900">{{ cls.name }}</h3>
              <p class="text-gray-600 mt-1">{{ cls.description }}</p>
              
              <div class="mt-4 space-y-2 text-sm text-gray-600">
                <p><strong>Instrutor:</strong> {{ cls.instructorName }}</p>
                <p><strong>Horário:</strong>
                  <span v-for="(sch, idx) in cls.schedule" :key="idx">
                    {{ sch.dayOfWeek }} {{ sch.startTime }}-{{ sch.endTime }}
                    <span v-if="idx < cls.schedule.length - 1">, </span>
                  </span>
                </p>
                <p><strong>Vagas:</strong> {{ cls.availableSlots }} / {{ cls.capacity }}</p>
              </div>
            </div>

            <div class="mt-4 md:mt-0 md:text-right flex flex-col items-end space-y-4">
              <div>
                <p class="text-3xl font-bold text-blue-600">€{{ cls.price }}</p>
              </div>
              
              <button
                v-if="cls.availableSlots > 0"
                @click="handleSubscribe(cls)"
                class="w-full md:w-auto px-6 py-2 bg-green-600 text-white rounded-lg hover:bg-green-700 transition"
              >
                Inscrever-me
              </button>
              <button
                v-else
                disabled
                class="w-full md:w-auto px-6 py-2 bg-gray-300 text-gray-600 rounded-lg cursor-not-allowed"
              >
                Sem Vagas
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Pagination -->
    <div v-if="classesStore.classes.length > 0" class="flex justify-center items-center space-x-4 mt-8">
      <button
        @click="previousPage"
        :disabled="classesStore.filters.page === 1"
        class="px-4 py-2 border border-gray-300 rounded-lg disabled:opacity-50"
      >
        « Anterior
      </button>
      <span class="text-gray-700">
        Página {{ classesStore.filters.page }} de {{ Math.ceil(classesStore.totalCount / classesStore.pageSize) }}
      </span>
      <button
        @click="nextPage"
        :disabled="classesStore.filters.page >= Math.ceil(classesStore.totalCount / classesStore.pageSize)"
        class="px-4 py-2 border border-gray-300 rounded-lg disabled:opacity-50"
      >
        Próximo »
      </button>
    </div>

    <!-- Confirmation Modal -->
    <div v-if="showModal" class="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
      <div class="bg-white rounded-lg shadow-xl p-8 max-w-md w-full">
        <h2 class="text-2xl font-bold text-gray-900 mb-4">Confirmar Inscrição</h2>
        
        <div v-if="selectedClass" class="space-y-3 mb-6">
          <div>
            <p class="text-sm text-gray-600">Aula</p>
            <p class="font-semibold text-gray-900">{{ selectedClass.name }}</p>
          </div>
          <div>
            <p class="text-sm text-gray-600">Instrutor</p>
            <p class="font-semibold text-gray-900">{{ selectedClass.instructorName }}</p>
          </div>
          <div>
            <p class="text-sm text-gray-600">Preço</p>
            <p class="font-semibold text-blue-600 text-xl">€{{ selectedClass.price }}</p>
          </div>
          <div class="border-t border-gray-200 pt-3">
            <p class="text-xs text-gray-600">
              Cancelamento sem penalidade até 24h antes da aula.
            </p>
          </div>
        </div>

        <div class="flex space-x-4">
          <button
            @click="showModal = false"
            class="flex-1 px-4 py-2 border border-gray-300 rounded-lg hover:bg-gray-50 transition"
          >
            Cancelar
          </button>
          <button
            @click="confirmSubscribe"
            :disabled="subscribing"
            class="flex-1 px-4 py-2 bg-green-600 text-white rounded-lg hover:bg-green-700 disabled:opacity-50 transition"
          >
            <span v-if="subscribing">Inscrevendo...</span>
            <span v-else>Confirmar</span>
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useClassesStore } from '@/stores/classesStore'
import { useToast } from '@/composables/useToast'

const classesStore = useClassesStore()
const { success, error } = useToast()
const toast = { success, error }
const showModal = ref(false)
const selectedClass = ref(null)
const subscribing = ref(false)

const handleFilter = async () => {
  classesStore.filters.page = 1
  await classesStore.fetchClasses()
}

const handleSubscribe = (cls) => {
  selectedClass.value = cls
  showModal.value = true
}

const confirmSubscribe = async () => {
  if (!selectedClass.value) return
  
  subscribing.value = true
  const response = await classesStore.subscribe(selectedClass.value.id)
  
  if (response.success) {
    showModal.value = false
    toast.success('Inscrição com sucesso!')
    await classesStore.fetchClasses()
  } else {
    toast.error('Erro: ' + response.error)
  }
  
  subscribing.value = false
}

const previousPage = async () => {
  if (classesStore.filters.page > 1) {
    classesStore.filters.page--
    await classesStore.fetchClasses()
  }
}

const nextPage = async () => {
  const maxPage = Math.ceil(classesStore.totalCount / classesStore.pageSize)
  if (classesStore.filters.page < maxPage) {
    classesStore.filters.page++
    await classesStore.fetchClasses()
  }
}

onMounted(async () => {
  await classesStore.fetchClasses()
})
</script>

<style scoped>
</style>
