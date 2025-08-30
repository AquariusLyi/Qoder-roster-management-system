import request from '@/utils/request'

/**
 * 员工API接口
 */
export default {
  // 分页查询员工列表
  getPage(params) {
    return request({
      url: '/employees',
      method: 'get',
      params
    })
  },

  // 根据ID查询员工详情
  getById(id) {
    return request({
      url: `/employees/${id}`,
      method: 'get'
    })
  },

  // 新增员工
  create(data) {
    return request({
      url: '/employees',
      method: 'post',
      data
    })
  },

  // 更新员工信息
  update(id, data) {
    return request({
      url: `/employees/${id}`,
      method: 'put',
      data
    })
  },

  // 删除员工
  delete(id) {
    return request({
      url: `/employees/${id}`,
      method: 'delete'
    })
  },

  // 批量删除员工
  batchDelete(ids) {
    return request({
      url: '/employees',
      method: 'delete',
      data: ids
    })
  },

  // 上传头像
  uploadAvatar(formData) {
    return request({
      url: '/employees/upload/avatar',
      method: 'post',
      data: formData,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },

  // Excel导入
  importExcel(formData) {
    return request({
      url: '/employees/import',
      method: 'post',
      data: formData,
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
  },

  // Excel导出
  exportExcel(params) {
    return request({
      url: '/employees/export',
      method: 'get',
      params,
      responseType: 'blob'
    })
  }
}