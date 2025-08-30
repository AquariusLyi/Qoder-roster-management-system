package com.example.roster.mapper;

import com.example.roster.entity.Department;
import com.example.roster.dto.DepartmentQueryDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 部门Mapper接口
 */
@Mapper
public interface DepartmentMapper {
    
    /**
     * 根据ID查询部门信息
     */
    Department selectById(@Param("id") Long id);
    
    /**
     * 根据条件查询部门列表
     */
    List<Department> selectByQuery(DepartmentQueryDTO queryDTO);
    
    /**
     * 查询所有部门
     */
    List<Department> selectAll();
    
    /**
     * 根据父级ID查询子部门
     */
    List<Department> selectByParentId(@Param("parentId") Long parentId);
    
    /**
     * 新增部门
     */
    int insert(Department department);
    
    /**
     * 更新部门信息
     */
    int updateById(Department department);
    
    /**
     * 删除部门
     */
    int deleteById(@Param("id") Long id);
    
    /**
     * 根据名称查询部门数量（用于重名检查）
     */
    Long countByName(@Param("name") String name, @Param("excludeId") Long excludeId);
}