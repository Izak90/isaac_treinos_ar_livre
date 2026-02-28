import { createRouter, createWebHistory } from 'vue-router'
import { useAuthStore } from '@/stores/authStore'

const routes = [
  {
    path: '/',
    redirect: () => {
      const authStore = useAuthStore()
      return authStore.isAuthenticated ? '/dashboard' : '/login'
    }
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/pages/LoginPage.vue'),
    meta: { requiresAuth: false, layout: 'public' }
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: () => import('@/pages/DashboardPage.vue'),
    meta: { requiresAuth: true, layout: 'app' }
  },
  {
    path: '/classes',
    name: 'Classes',
    component: () => import('@/pages/ClassesListPage.vue'),
    meta: { requiresAuth: true, layout: 'app' }
  },
  {
    path: '/subscriptions',
    name: 'MySubscriptions',
    component: () => import('@/pages/MySubscriptionsPage.vue'),
    meta: { requiresAuth: true, layout: 'app' }
  },
  {
    path: '/payments',
    name: 'Payments',
    component: () => import('@/pages/PaymentsPage.vue'),
    meta: { requiresAuth: true, layout: 'app' }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// Navigation guard
router.beforeEach((to, from, next) => {
  const authStore = useAuthStore()
  const requiresAuth = to.meta.requiresAuth
  const isAuthenticated = authStore.isAuthenticated

  if (requiresAuth && !isAuthenticated) {
    next('/login')
  } else if (to.path === '/login' && isAuthenticated) {
    next('/dashboard')
  } else {
    next()
  }
})

export default router
