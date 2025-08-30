# 数据库说明

## 数据库配置

- **数据库名称**: roster_db
- **字符集**: utf8mb4
- **排序规则**: utf8mb4_unicode_ci

## 表结构说明

### 1. 部门信息表 (department)

| 字段名 | 类型 | 说明 | 约束 |
|--------|------|------|------|
| id | bigint | 主键ID | 主键，自增 |
| name | varchar(50) | 部门名称 | 非空 |
| parent_id | bigint | 上级部门ID | 默认0 |
| sort | int | 排序 | 默认0 |
| create_time | datetime | 创建时间 | 非空，默认当前时间 |
| update_time | datetime | 更新时间 | 非空，自动更新 |

### 2. 员工信息表 (employee)

| 字段名 | 类型 | 说明 | 约束 |
|--------|------|------|------|
| id | bigint | 主键ID | 主键，自增 |
| employee_no | varchar(20) | 工号 | 非空，唯一 |
| name | varchar(50) | 姓名 | 非空 |
| gender | tinyint | 性别 | 非空，1-男 2-女 |
| birthday | date | 出生日期 | 可空 |
| phone | varchar(20) | 手机号码 | 可空 |
| email | varchar(100) | 邮箱 | 可空 |
| department_id | bigint | 部门ID | 可空，外键 |
| position | varchar(50) | 职位 | 可空 |
| entry_date | date | 入职日期 | 可空 |
| status | tinyint | 状态 | 非空，默认1，1-在职 2-离职 |
| avatar | varchar(255) | 头像URL | 可空 |
| remark | text | 备注 | 可空 |
| create_time | datetime | 创建时间 | 非空，默认当前时间 |
| update_time | datetime | 更新时间 | 非空，自动更新 |

## 索引说明

- `idx_parent_id`: 部门表父级ID索引
- `uk_employee_no`: 员工工号唯一索引
- `idx_department_id`: 员工部门ID索引
- `idx_name`: 员工姓名索引
- `idx_employee_status`: 员工状态索引
- `idx_employee_gender`: 员工性别索引
- `idx_employee_entry_date`: 员工入职日期索引

## 外键约束

- `fk_employee_department`: 员工表的department_id字段关联部门表的id字段

## 初始化数据

### 部门数据
- 总经理办公室
- 人力资源部
- 财务部
- 技术部
  - 前端开发组
  - 后端开发组
  - 测试组
  - 运维组
- 市场部
- 销售部

### 员工数据
- 10个示例员工数据，覆盖各个部门

## 使用说明

1. **初始化数据库**
   ```bash
   mysql -u root -p < init.sql
   ```

2. **连接配置**
   - 主机: localhost
   - 端口: 3306
   - 数据库: roster_db
   - 用户名: root
   - 密码: 123456 (请根据实际情况修改)

3. **备份数据库**
   ```bash
   mysqldump -u root -p roster_db > roster_db_backup.sql
   ```

4. **恢复数据库**
   ```bash
   mysql -u root -p roster_db < roster_db_backup.sql
   ```

## 注意事项

1. 请确保MySQL版本在5.7+或MariaDB 10.2+
2. 生产环境请修改默认密码
3. 建议定期备份数据库
4. 根据实际需求调整表结构和索引