package com.example.roster.service.impl;

import com.example.roster.entity.Employee;
import com.example.roster.dto.EmployeeQueryDTO;
import com.example.roster.common.PageInfo;
import com.example.roster.common.Constants;
import com.example.roster.mapper.EmployeeMapper;
import com.example.roster.service.EmployeeService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

/**
 * 员工服务实现类
 */
@Slf4j
@Service
public class EmployeeServiceImpl implements EmployeeService {
    
    @Autowired
    private EmployeeMapper employeeMapper;
    
    @Override
    public Employee getById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("员工ID不能为空");
        }
        Employee employee = employeeMapper.selectById(id);
        if (employee == null) {
            throw new RuntimeException("员工信息不存在");
        }
        return employee;
    }
    
    @Override
    public PageInfo<Employee> getPage(EmployeeQueryDTO queryDTO) {
        if (queryDTO.getPageNum() == null || queryDTO.getPageNum() < 1) {
            queryDTO.setPageNum(1);
        }
        if (queryDTO.getPageSize() == null || queryDTO.getPageSize() < 1) {
            queryDTO.setPageSize(10);
        }
        
        // 开启分页
        PageHelper.startPage(queryDTO.getPageNum(), queryDTO.getPageSize());
        List<Employee> list = employeeMapper.selectPage(queryDTO);
        Page<Employee> page = (Page<Employee>) list;
        
        return new PageInfo<>(queryDTO.getPageNum(), queryDTO.getPageSize(), 
                             page.getTotal(), list);
    }
    
    @Override
    @Transactional
    public void save(Employee employee) {
        // 验证工号是否已存在
        if (StringUtils.isNotBlank(employee.getEmployeeNo())) {
            Employee existing = employeeMapper.selectByEmployeeNo(employee.getEmployeeNo());
            if (existing != null) {
                throw new RuntimeException("工号已存在");
            }
        }
        
        // 设置默认值
        if (employee.getStatus() == null) {
            employee.setStatus(Constants.EmployeeStatus.ACTIVE);
        }
        
        int result = employeeMapper.insert(employee);
        if (result <= 0) {
            throw new RuntimeException("新增员工失败");
        }
    }
    
    @Override
    @Transactional
    public void update(Employee employee) {
        if (employee.getId() == null) {
            throw new IllegalArgumentException("员工ID不能为空");
        }
        
        // 验证员工是否存在
        Employee existing = employeeMapper.selectById(employee.getId());
        if (existing == null) {
            throw new RuntimeException("员工信息不存在");
        }
        
        // 验证工号是否重复
        if (StringUtils.isNotBlank(employee.getEmployeeNo()) && 
            !employee.getEmployeeNo().equals(existing.getEmployeeNo())) {
            Employee duplicated = employeeMapper.selectByEmployeeNo(employee.getEmployeeNo());
            if (duplicated != null) {
                throw new RuntimeException("工号已存在");
            }
        }
        
        int result = employeeMapper.updateById(employee);
        if (result <= 0) {
            throw new RuntimeException("更新员工信息失败");
        }
    }
    
    @Override
    @Transactional
    public void deleteById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("员工ID不能为空");
        }
        
        Employee employee = employeeMapper.selectById(id);
        if (employee == null) {
            throw new RuntimeException("员工信息不存在");
        }
        
        int result = employeeMapper.deleteById(id);
        if (result <= 0) {
            throw new RuntimeException("删除员工失败");
        }
    }
    
    @Override
    @Transactional
    public void deleteByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("员工ID列表不能为空");
        }
        
        int result = employeeMapper.deleteByIds(ids);
        if (result != ids.size()) {
            throw new RuntimeException("批量删除员工失败");
        }
    }
    
    @Override
    public String uploadAvatar(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("上传文件不能为空");
        }
        
        // 验证文件类型
        String originalFilename = file.getOriginalFilename();
        if (StringUtils.isBlank(originalFilename)) {
            throw new IllegalArgumentException("文件名不能为空");
        }
        
        String extension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1).toLowerCase();
        boolean isValidType = false;
        for (String allowedType : Constants.Upload.ALLOWED_IMAGE_TYPES) {
            if (allowedType.equals(extension)) {
                isValidType = true;
                break;
            }
        }
        if (!isValidType) {
            throw new RuntimeException("不支持的文件类型");
        }
        
        // 验证文件大小
        if (file.getSize() > Constants.Upload.MAX_FILE_SIZE) {
            throw new RuntimeException("文件大小超过限制");
        }
        
        try {
            // 创建上传目录
            Path uploadDir = Paths.get(Constants.Upload.AVATAR_DIR);
            if (!Files.exists(uploadDir)) {
                Files.createDirectories(uploadDir);
            }
            
            // 生成新文件名
            String newFilename = UUID.randomUUID().toString() + "." + extension;
            Path filePath = uploadDir.resolve(newFilename);
            
            // 保存文件
            Files.copy(file.getInputStream(), filePath);
            
            // 返回访问路径
            return "/uploads/avatar/" + newFilename;
            
        } catch (IOException e) {
            log.error("文件上传失败", e);
            throw new RuntimeException("文件上传失败");
        }
    }
    
    @Override
    @Transactional
    public void importFromExcel(MultipartFile file) {
        // TODO: 实现Excel导入功能
        throw new RuntimeException("Excel导入功能暂未实现");
    }
    
    @Override
    public void exportToExcel(EmployeeQueryDTO queryDTO) {
        // TODO: 实现Excel导出功能
        throw new RuntimeException("Excel导出功能暂未实现");
    }
}