package com.example.roster.mapper;

import com.example.roster.entity.Employee;
import com.example.roster.dto.EmployeeQueryDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 员工Mapper接口
 */
@Mapper
public interface EmployeeMapper {
    
    /**
     * 根据ID查询员工信息
     */
    Employee selectById(@Param("id") Long id);
    
    /**
     * 根据工号查询员工信息
     */
    Employee selectByEmployeeNo(@Param("employeeNo") String employeeNo);
    
    /**
     * 分页查询员工列表
     */
    List<Employee> selectPage(EmployeeQueryDTO queryDTO);
    
    /**
     * 查询员工总数
     */
    Long countByQuery(EmployeeQueryDTO queryDTO);
    
    /**
     * 新增员工
     */
    int insert(Employee employee);
    
    /**
     * 更新员工信息
     */
    int updateById(Employee employee);
    
    /**
     * 删除员工
     */
    int deleteById(@Param("id") Long id);
    
    /**
     * 批量删除员工
     */
    int deleteByIds(@Param("ids") List<Long> ids);
    
    /**
     * 根据部门ID查询员工数量
     */
    Long countByDepartmentId(@Param("departmentId") Long departmentId);
}