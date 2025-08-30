import Vue from 'vue'
import VueRouter from 'vue-router'
import Layout from '@/components/Layout/index.vue'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    component: Layout,
    redirect: '/employees',
    children: [
      {
        path: '/employees',
        name: 'EmployeeList',
        component: () => import('@/views/Employee/List.vue'),
        meta: { title: '员工管理' }
      },
      {
        path: '/employees/add',
        name: 'EmployeeAdd',
        component: () => import('@/views/Employee/Form.vue'),
        meta: { title: '新增员工' }
      },
      {
        path: '/employees/edit/:id',
        name: 'EmployeeEdit',
        component: () => import('@/views/Employee/Form.vue'),
        meta: { title: '编辑员工' }
      },
      {
        path: '/employees/:id',
        name: 'EmployeeDetail',
        component: () => import('@/views/Employee/Detail.vue'),
        meta: { title: '员工详情' }
      },
      {
        path: '/departments',
        name: 'DepartmentList',
        component: () => import('@/views/Department/List.vue'),
        meta: { title: '部门管理' }
      }
    ]
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

export default router