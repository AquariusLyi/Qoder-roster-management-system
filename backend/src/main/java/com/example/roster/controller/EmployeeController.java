package com.example.roster.controller;

import com.example.roster.entity.Employee;
import com.example.roster.dto.EmployeeQueryDTO;
import com.example.roster.common.PageInfo;
import com.example.roster.common.Result;
import com.example.roster.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 员工控制器
 */
@Slf4j
@RestController
@RequestMapping("/employees")
@Validated
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;
    
    /**
     * 分页查询员工列表
     */
    @GetMapping
    public Result<PageInfo<Employee>> getPage(EmployeeQueryDTO queryDTO) {
        try {
            PageInfo<Employee> pageInfo = employeeService.getPage(queryDTO);
            return Result.success(pageInfo);
        } catch (Exception e) {
            log.error("查询员工列表失败", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 根据ID查询员工详情
     */
    @GetMapping("/{id}")
    public Result<Employee> getById(@PathVariable @NotNull Long id) {
        try {
            Employee employee = employeeService.getById(id);
            return Result.success(employee);
        } catch (Exception e) {
            log.error("查询员工详情失败", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 新增员工
     */
    @PostMapping
    public Result<String> save(@RequestBody @Valid Employee employee) {
        try {
            employeeService.save(employee);
            return Result.success("新增员工成功");
        } catch (Exception e) {
            log.error("新增员工失败", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 更新员工信息
     */
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable @NotNull Long id, 
                              @RequestBody @Valid Employee employee) {
        try {
            employee.setId(id);
            employeeService.update(employee);
            return Result.success("更新员工信息成功");
        } catch (Exception e) {
            log.error("更新员工信息失败", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 删除员工
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteById(@PathVariable @NotNull Long id) {
        try {
            employeeService.deleteById(id);
            return Result.success("删除员工成功");
        } catch (Exception e) {
            log.error("删除员工失败", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 批量删除员工
     */
    @DeleteMapping
    public Result<String> deleteByIds(@RequestBody List<Long> ids) {
        try {
            employeeService.deleteByIds(ids);
            return Result.success("批量删除员工成功");
        } catch (Exception e) {
            log.error("批量删除员工失败", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 上传头像
     */
    @PostMapping("/upload/avatar")
    public Result<String> uploadAvatar(@RequestParam("file") MultipartFile file) {
        try {
            String avatarUrl = employeeService.uploadAvatar(file);
            return Result.success("上传头像成功", avatarUrl);
        } catch (Exception e) {
            log.error("上传头像失败", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * Excel导入员工信息
     */
    @PostMapping("/import")
    public Result<String> importFromExcel(@RequestParam("file") MultipartFile file) {
        try {
            employeeService.importFromExcel(file);
            return Result.success("导入员工信息成功");
        } catch (Exception e) {
            log.error("导入员工信息失败", e);
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * Excel导出员工信息
     */
    @GetMapping("/export")
    public Result<String> exportToExcel(EmployeeQueryDTO queryDTO) {
        try {
            employeeService.exportToExcel(queryDTO);
            return Result.success("导出员工信息成功");
        } catch (Exception e) {
            log.error("导出员工信息失败", e);
            return Result.error(e.getMessage());
        }
    }
}