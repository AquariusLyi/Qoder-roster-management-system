package com.example.roster.service.impl;

import com.example.roster.entity.Department;
import com.example.roster.dto.DepartmentQueryDTO;
import com.example.roster.mapper.DepartmentMapper;
import com.example.roster.mapper.EmployeeMapper;
import com.example.roster.service.DepartmentService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 部门服务实现类
 */
@Slf4j
@Service
public class DepartmentServiceImpl implements DepartmentService {
    
    @Autowired
    private DepartmentMapper departmentMapper;
    
    @Autowired
    private EmployeeMapper employeeMapper;
    
    @Override
    public Department getById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("部门ID不能为空");
        }
        Department department = departmentMapper.selectById(id);
        if (department == null) {
            throw new RuntimeException("部门信息不存在");
        }
        return department;
    }
    
    @Override
    public List<Department> getList(DepartmentQueryDTO queryDTO) {
        return departmentMapper.selectByQuery(queryDTO);
    }
    
    @Override
    public List<Department> getTree() {
        List<Department> allDepartments = departmentMapper.selectAll();
        return buildTree(allDepartments, 0L);
    }
    
    /**
     * 构建部门树形结构
     */
    private List<Department> buildTree(List<Department> allDepartments, Long parentId) {
        List<Department> children = allDepartments.stream()
                .filter(dept -> {
                    Long deptParentId = dept.getParentId();
                    if (parentId == null || parentId == 0L) {
                        return deptParentId == null || deptParentId == 0L;
                    }
                    return parentId.equals(deptParentId);
                })
                .collect(Collectors.toList());
        
        for (Department child : children) {
            List<Department> subChildren = buildTree(allDepartments, child.getId());
            child.setChildren(subChildren);
        }
        
        return children;
    }
    
    @Override
    @Transactional
    public void save(Department department) {
        // 验证部门名称是否重复
        if (StringUtils.isNotBlank(department.getName())) {
            Long count = departmentMapper.countByName(department.getName(), null);
            if (count > 0) {
                throw new RuntimeException("部门名称已存在");
            }
        }
        
        // 设置默认值
        if (department.getParentId() == null) {
            department.setParentId(0L);
        }
        if (department.getSort() == null) {
            department.setSort(0);
        }
        
        int result = departmentMapper.insert(department);
        if (result <= 0) {
            throw new RuntimeException("新增部门失败");
        }
    }
    
    @Override
    @Transactional
    public void update(Department department) {
        if (department.getId() == null) {
            throw new IllegalArgumentException("部门ID不能为空");
        }
        
        // 验证部门是否存在
        Department existing = departmentMapper.selectById(department.getId());
        if (existing == null) {
            throw new RuntimeException("部门信息不存在");
        }
        
        // 验证部门名称是否重复
        if (StringUtils.isNotBlank(department.getName()) && 
            !department.getName().equals(existing.getName())) {
            Long count = departmentMapper.countByName(department.getName(), department.getId());
            if (count > 0) {
                throw new RuntimeException("部门名称已存在");
            }
        }
        
        // 验证父级部门不能是自己或子部门
        if (department.getParentId() != null && department.getParentId().equals(department.getId())) {
            throw new RuntimeException("上级部门不能是自己");
        }
        
        int result = departmentMapper.updateById(department);
        if (result <= 0) {
            throw new RuntimeException("更新部门信息失败");
        }
    }
    
    @Override
    @Transactional
    public void deleteById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("部门ID不能为空");
        }
        
        Department department = departmentMapper.selectById(id);
        if (department == null) {
            throw new RuntimeException("部门信息不存在");
        }
        
        // 检查是否有子部门
        List<Department> children = departmentMapper.selectByParentId(id);
        if (!children.isEmpty()) {
            throw new RuntimeException("存在子部门，无法删除");
        }
        
        // 检查是否有员工
        Long employeeCount = employeeMapper.countByDepartmentId(id);
        if (employeeCount > 0) {
            throw new RuntimeException("部门下存在员工，无法删除");
        }
        
        int result = departmentMapper.deleteById(id);
        if (result <= 0) {
            throw new RuntimeException("删除部门失败");
        }
    }
}