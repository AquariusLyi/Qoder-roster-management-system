package com.example.roster.dto;

import lombok.Data;

/**
 * 部门查询DTO
 */
@Data
public class DepartmentQueryDTO {
    
    /**
     * 部门名称（模糊查询）
     */
    private String name;
    
    /**
     * 上级部门ID
     */
    private Long parentId;
}