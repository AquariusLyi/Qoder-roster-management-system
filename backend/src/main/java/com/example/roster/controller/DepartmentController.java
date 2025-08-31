package com.example.roster.controller;

import com.example.roster.entity.Department;
import com.example.roster.dto.DepartmentQueryDTO;
import com.example.roster.common.Result;
import com.example.roster.service.DepartmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 部门控制器
 */
@Slf4j
@RestController
@RequestMapping("/departments")
@Validated
public class DepartmentController {
    
    @Autowired
    private DepartmentService departmentService;
    
    /**
     * 查询部门列表
     */
    @GetMapping
    public Result<List<Department>> getList(DepartmentQueryDTO queryDTO) {
        try {
            List<Department> list = departmentService.getList(queryDTO);
            return Result.success(list);
        } catch (Exception e) {
            log.error("查询部门列表失败", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 获取部门树形结构
     */
    @GetMapping("/tree")
    public Result<List<Department>> getTree() {
        try {
            List<Department> tree = departmentService.getTree();
            return Result.success(tree);
        } catch (Exception e) {
            log.error("获取部门树形结构失败", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 根据ID查询部门详情
     */
    @GetMapping("/{id}")
    public Result<Department> getById(@PathVariable @NotNull Long id) {
        try {
            Department department = departmentService.getById(id);
            return Result.success(department);
        } catch (Exception e) {
            log.error("查询部门详情失败", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 新增部门
     */
    @PostMapping
    public Result<String> save(@RequestBody @Valid Department department) {
        try {
            departmentService.save(department);
            return Result.success("新增部门成功");
        } catch (Exception e) {
            log.error("新增部门失败", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 更新部门信息
     */
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable @NotNull Long id, 
                              @RequestBody @Valid Department department) {
        try {
            department.setId(id);
            departmentService.update(department);
            return Result.success("更新部门信息成功");
        } catch (Exception e) {
            log.error("更新部门信息失败", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 删除部门
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteById(@PathVariable @NotNull Long id) {
        try {
            departmentService.deleteById(id);
            return Result.success("删除部门成功");
        } catch (Exception e) {
            log.error("删除部门失败", e);
            return Result.error(e.getMessage());
        }
    }
}