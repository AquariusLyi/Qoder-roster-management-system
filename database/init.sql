-- 花名册管理系统数据库初始化脚本

-- 创建数据库
CREATE DATABASE IF NOT EXISTS `roster_db_qoder` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE `roster_db_qoder`;

-- 部门信息表
DROP TABLE IF EXISTS `department`;
CREATE TABLE `department` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(50) NOT NULL COMMENT '部门名称',
  `parent_id` bigint DEFAULT 0 COMMENT '上级部门ID',
  `sort` int DEFAULT 0 COMMENT '排序',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='部门信息表';

-- 员工信息表
DROP TABLE IF EXISTS `employee`;
CREATE TABLE `employee` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `employee_no` varchar(20) NOT NULL COMMENT '工号',
  `name` varchar(50) NOT NULL COMMENT '姓名',
  `gender` tinyint NOT NULL COMMENT '性别 1-男 2-女',
  `birthday` date COMMENT '出生日期',
  `phone` varchar(20) COMMENT '手机号码',
  `email` varchar(100) COMMENT '邮箱',
  `department_id` bigint COMMENT '部门ID',
  `position` varchar(50) COMMENT '职位',
  `entry_date` date COMMENT '入职日期',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态 1-在职 2-离职',
  `avatar` varchar(255) COMMENT '头像URL',
  `remark` text COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_employee_no` (`employee_no`),
  KEY `idx_department_id` (`department_id`),
  KEY `idx_name` (`name`),
  CONSTRAINT `fk_employee_department` FOREIGN KEY (`department_id`) REFERENCES `department` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='员工信息表';

-- 插入初始部门数据
INSERT INTO `department` (`id`, `name`, `parent_id`, `sort`) VALUES
(1, '总经理办公室', 0, 1),
(2, '人力资源部', 0, 2),
(3, '财务部', 0, 3),
(4, '技术部', 0, 4),
(5, '市场部', 0, 5),
(6, '销售部', 0, 6),
(7, '前端开发组', 4, 1),
(8, '后端开发组', 4, 2),
(9, '测试组', 4, 3),
(10, '运维组', 4, 4);

-- 插入初始员工数据
INSERT INTO `employee` (`employee_no`, `name`, `gender`, `birthday`, `phone`, `email`, `department_id`, `position`, `entry_date`, `status`) VALUES
('E001', '张三', 1, '1990-01-15', '13800138001', 'zhangsan@example.com', 1, '总经理', '2020-01-01', 1),
('E002', '李四', 2, '1985-03-20', '13800138002', 'lisi@example.com', 2, '人事经理', '2020-02-01', 1),
('E003', '王五', 1, '1992-05-10', '13800138003', 'wangwu@example.com', 3, '财务经理', '2020-03-01', 1),
('E004', '赵六', 1, '1988-07-08', '13800138004', 'zhaoliu@example.com', 4, '技术总监', '2020-04-01', 1),
('E005', '钱七', 2, '1991-09-12', '13800138005', 'qianqi@example.com', 5, '市场经理', '2020-05-01', 1),
('E006', '孙八', 1, '1993-11-25', '13800138006', 'sunba@example.com', 6, '销售经理', '2020-06-01', 1),
('E007', '周九', 1, '1994-02-28', '13800138007', 'zhoujiu@example.com', 7, '前端工程师', '2021-01-01', 1),
('E008', '吴十', 2, '1989-04-14', '13800138008', 'wushi@example.com', 8, '后端工程师', '2021-02-01', 1),
('E009', '郑一', 2, '1995-06-18', '13800138009', 'zhengyi@example.com', 9, '测试工程师', '2021-03-01', 1),
('E010', '王二', 1, '1987-08-22', '13800138010', 'wanger@example.com', 10, '运维工程师', '2021-04-01', 1);

-- 创建索引
CREATE INDEX idx_employee_status ON employee(status);
CREATE INDEX idx_employee_gender ON employee(gender);
CREATE INDEX idx_employee_entry_date ON employee(entry_date);

-- 显示表结构
SHOW CREATE TABLE department;
SHOW CREATE TABLE employee;

-- 查询统计信息
SELECT '部门总数' as item, COUNT(*) as count FROM department
UNION ALL
SELECT '员工总数' as item, COUNT(*) as count FROM employee
UNION ALL
SELECT '在职员工' as item, COUNT(*) as count FROM employee WHERE status = 1
UNION ALL
SELECT '离职员工' as item, COUNT(*) as count FROM employee WHERE status = 2;