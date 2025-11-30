import { createRouter, createWebHistory } from 'vue-router'
import { getToken } from '@/utils/auth'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login/Login.vue'),
    meta: { requiresAuth: false, title: '登录' }
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/Login/Register.vue'),
    meta: { requiresAuth: false, title: '注册' }
  },
  {
    path: '/',
    name: 'Layout',
    component: () => import('@/components/Layout/Index.vue'),
    redirect: '/home',
    children: [
      {
        path: '/home',
        name: 'Home',
        component: () => import('@/views/Home/Home.vue'),
        meta: { title: '首页' }
      },
      {
        path: '/club/list',
        name: 'ClubList',
        component: () => import('@/views/Club/ClubList.vue'),
        meta: { title: '社团列表' }
      },
      {
        path: '/club/:id',
        name: 'ClubDetail',
        component: () => import('@/views/Club/ClubDetail.vue'),
        meta: { title: '社团详情' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const token = getToken()
  
  // 设置页面标题
  document.title = to.meta.title ? `${to.meta.title} - 社团管理系统` : '社团管理系统'
  
  // 如果需要认证但未登录，跳转到登录页
  if (to.meta.requiresAuth !== false && !token) {
    next('/login')
  } else if (to.path === '/login' && token) {
    // 已登录用户访问登录页，跳转到首页
    next('/home')
  } else {
    next()
  }
})

export default router
