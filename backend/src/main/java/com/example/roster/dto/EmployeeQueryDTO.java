package com.example.roster.dto;

import lombok.Data;

/**
 * 员工查询DTO
 */
@Data
public class EmployeeQueryDTO {
    
    /**
     * 当前页码
     */
    private Integer pageNum = 1;
    
    /**
     * 每页数量
     */
    private Integer pageSize = 10;
    
    /**
     * 姓名（模糊查询）
     */
    private String name;
    
    /**
     * 工号（精确查询）
     */
    private String employeeNo;
    
    /**
     * 部门ID
     */
    private Long departmentId;
    
    /**
     * 职位（模糊查询）
     */
    private String position;
    
    /**
     * 状态 1-在职 2-离职
     */
    private Integer status;
    
    /**
     * 性别 1-男 2-女
     */
    private Integer gender;
}