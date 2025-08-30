import Vue from 'vue'
import Vuex from 'vuex'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    // 全局状态
    loading: false,
    // 部门列表缓存
    departments: []
  },
  getters: {
    isLoading: state => state.loading,
    departmentOptions: state => state.departments.map(dept => ({
      label: dept.name,
      value: dept.id
    }))
  },
  mutations: {
    SET_LOADING(state, loading) {
      state.loading = loading
    },
    SET_DEPARTMENTS(state, departments) {
      state.departments = departments
    }
  },
  actions: {
    setLoading({ commit }, loading) {
      commit('SET_LOADING', loading)
    },
    setDepartments({ commit }, departments) {
      commit('SET_DEPARTMENTS', departments)
    }
  }
})