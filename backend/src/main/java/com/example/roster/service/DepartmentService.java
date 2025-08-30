package com.example.roster.service;

import com.example.roster.entity.Department;
import com.example.roster.dto.DepartmentQueryDTO;
import java.util.List;

/**
 * 部门服务接口
 */
public interface DepartmentService {
    
    /**
     * 根据ID查询部门信息
     */
    Department getById(Long id);
    
    /**
     * 根据条件查询部门列表
     */
    List<Department> getList(DepartmentQueryDTO queryDTO);
    
    /**
     * 获取部门树形结构
     */
    List<Department> getTree();
    
    /**
     * 新增部门
     */
    void save(Department department);
    
    /**
     * 更新部门信息
     */
    void update(Department department);
    
    /**
     * 删除部门
     */
    void deleteById(Long id);
}