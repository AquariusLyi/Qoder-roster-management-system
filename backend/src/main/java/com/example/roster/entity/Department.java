package com.example.roster.entity;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import javax.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 部门实体类
 */
@Data
public class Department {
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 部门名称
     */
    @NotBlank(message = "部门名称不能为空")
    @Size(max = 50, message = "部门名称长度不能超过50个字符")
    private String name;
    
    /**
     * 上级部门ID
     */
    private Long parentId;
    
    /**
     * 上级部门名称（查询时使用）
     */
    private String parentName;
    
    /**
     * 排序
     */
    private Integer sort;
    
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
    
    /**
     * 子部门列表（树形结构时使用）
     */
    private List<Department> children;
}