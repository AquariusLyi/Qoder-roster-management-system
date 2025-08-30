import request from '@/utils/request'

/**
 * 部门API接口
 */
export default {
  // 查询部门列表
  getList(params) {
    return request({
      url: '/departments',
      method: 'get',
      params
    })
  },

  // 获取部门树形结构
  getTree() {
    return request({
      url: '/departments/tree',
      method: 'get'
    })
  },

  // 根据ID查询部门详情
  getById(id) {
    return request({
      url: `/departments/${id}`,
      method: 'get'
    })
  },

  // 新增部门
  create(data) {
    return request({
      url: '/departments',
      method: 'post',
      data
    })
  },

  // 更新部门信息
  update(id, data) {
    return request({
      url: `/departments/${id}`,
      method: 'put',
      data
    })
  },

  // 删除部门
  delete(id) {
    return request({
      url: `/departments/${id}`,
      method: 'delete'
    })
  }
}