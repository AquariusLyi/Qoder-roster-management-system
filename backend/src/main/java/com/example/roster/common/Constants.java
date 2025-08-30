package com.example.roster.common;

/**
 * 常量类
 */
public class Constants {
    
    /**
     * 员工状态
     */
    public static class EmployeeStatus {
        public static final Integer ACTIVE = 1;  // 在职
        public static final Integer INACTIVE = 2; // 离职
    }
    
    /**
     * 性别
     */
    public static class Gender {
        public static final Integer MALE = 1;   // 男
        public static final Integer FEMALE = 2; // 女
    }
    
    /**
     * 文件上传相关
     */
    public static class Upload {
        public static final String UPLOAD_DIR = "uploads/";
        public static final String AVATAR_DIR = "uploads/avatar/";
        public static final long MAX_FILE_SIZE = 10 * 1024 * 1024; // 10MB
        public static final String[] ALLOWED_IMAGE_TYPES = {"jpg", "jpeg", "png", "gif"};
        public static final String[] ALLOWED_EXCEL_TYPES = {"xls", "xlsx"};
    }
    
    /**
     * 响应消息
     */
    public static class Message {
        public static final String SUCCESS = "操作成功";
        public static final String ERROR = "操作失败";
        public static final String NOT_FOUND = "数据不存在";
        public static final String PARAM_ERROR = "参数错误";
        public static final String FILE_UPLOAD_ERROR = "文件上传失败";
        public static final String FILE_TYPE_ERROR = "文件类型不支持";
    }
}