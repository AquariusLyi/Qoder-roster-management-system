# GitHub 上传说明

## 方式一：通过命令行上传

1. **在GitHub上创建新仓库**
   - 登录GitHub账号
   - 点击右上角的"+"号，选择"New repository"
   - 仓库名称建议：`roster-management-system`
   - 描述：`花名册管理系统 - 基于Spring Boot + Vue.js的前后端分离项目`
   - 选择Public（公开）或Private（私有）
   - 不要勾选"Initialize this repository with a README"（因为本地已有README）
   - 点击"Create repository"

2. **添加远程仓库并推送**
   ```bash
   # 在项目根目录下执行以下命令
   cd /Users/liyi/Desktop/Code2025/QoderMcp01/roster-system
   
   # 添加远程仓库（替换YOUR_USERNAME为你的GitHub用户名）
   git remote add origin https://github.com/YOUR_USERNAME/roster-management-system.git
   
   # 推送到GitHub
   git branch -M main
   git push -u origin main
   ```

## 方式二：通过GitHub Desktop上传

1. 打开GitHub Desktop应用
2. 选择"Add an Existing Repository from your Hard Drive"
3. 选择项目目录：`/Users/liyi/Desktop/Code2025/QoderMcp01/roster-system`
4. 点击"Publish repository"
5. 设置仓库名称和描述
6. 选择是否公开
7. 点击"Publish Repository"

## 方式三：通过拖拽上传（适用于小项目）

1. 在GitHub上创建新仓库
2. 将项目文件夹压缩成zip
3. 在GitHub仓库页面选择"uploading an existing file"
4. 拖拽zip文件上传

## 仓库信息建议

- **仓库名称**: `roster-management-system`
- **描述**: `花名册管理系统 - 基于Spring Boot + Vue.js的前后端分离项目`
- **标签**: `java`, `spring-boot`, `vue`, `mysql`, `element-ui`, `mybatis`

## 注意事项

1. 确保`.gitignore`文件已正确配置，避免上传不必要的文件
2. 如果使用SSH方式，需要先配置SSH密钥
3. 如果遇到权限问题，可能需要使用Personal Access Token代替密码

## 本地Git状态

当前项目已完成：
- Git仓库初始化 ✅
- 所有文件已添加到暂存区 ✅
- 初始提交已完成 ✅
- 准备推送到远程仓库 🚀

执行上述命令即可将项目上传到GitHub！