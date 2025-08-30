package com.example.roster.service;

import com.example.roster.entity.Employee;
import com.example.roster.dto.EmployeeQueryDTO;
import com.example.roster.common.PageInfo;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

/**
 * 员工服务接口
 */
public interface EmployeeService {
    
    /**
     * 根据ID查询员工信息
     */
    Employee getById(Long id);
    
    /**
     * 分页查询员工列表
     */
    PageInfo<Employee> getPage(EmployeeQueryDTO queryDTO);
    
    /**
     * 新增员工
     */
    void save(Employee employee);
    
    /**
     * 更新员工信息
     */
    void update(Employee employee);
    
    /**
     * 删除员工
     */
    void deleteById(Long id);
    
    /**
     * 批量删除员工
     */
    void deleteByIds(List<Long> ids);
    
    /**
     * 上传头像
     */
    String uploadAvatar(MultipartFile file);
    
    /**
     * Excel导入员工信息
     */
    void importFromExcel(MultipartFile file);
    
    /**
     * Excel导出员工信息
     */
    void exportToExcel(EmployeeQueryDTO queryDTO);
}