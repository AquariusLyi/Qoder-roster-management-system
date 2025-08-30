<template>
  <div class="page-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <h3 class="page-title">{{ isEdit ? '编辑员工' : '新增员工' }}</h3>
    </div>

    <!-- 员工表单 -->
    <el-form
      ref="form"
      :model="form"
      :rules="rules"
      label-width="120px"
      style="max-width: 800px;"
    >
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="工号:" prop="employeeNo">
            <el-input v-model="form.employeeNo" placeholder="请输入工号" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="姓名:" prop="name">
            <el-input v-model="form.name" placeholder="请输入姓名" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="性别:" prop="gender">
            <el-radio-group v-model="form.gender">
              <el-radio :label="1">男</el-radio>
              <el-radio :label="2">女</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="出生日期:" prop="birthday">
            <el-date-picker
              v-model="form.birthday"
              type="date"
              placeholder="选择日期"
              value-format="yyyy-MM-dd"
              style="width: 100%;"
            />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="手机号码:" prop="phone">
            <el-input v-model="form.phone" placeholder="请输入手机号码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="邮箱:" prop="email">
            <el-input v-model="form.email" placeholder="请输入邮箱" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="部门:" prop="departmentId">
            <el-select
              v-model="form.departmentId"
              placeholder="请选择部门"
              style="width: 100%;"
            >
              <el-option
                v-for="dept in departments"
                :key="dept.id"
                :label="dept.name"
                :value="dept.id"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="职位:" prop="position">
            <el-input v-model="form.position" placeholder="请输入职位" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="入职日期:" prop="entryDate">
            <el-date-picker
              v-model="form.entryDate"
              type="date"
              placeholder="选择日期"
              value-format="yyyy-MM-dd"
              style="width: 100%;"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="状态:" prop="status">
            <el-radio-group v-model="form.status">
              <el-radio :label="1">在职</el-radio>
              <el-radio :label="2">离职</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
      </el-row>

      <el-form-item label="头像:">
        <el-upload
          class="avatar-uploader"
          action="#"
          :show-file-list="false"
          :before-upload="beforeAvatarUpload"
          :http-request="uploadAvatar"
        >
          <img v-if="form.avatar" :src="form.avatar" class="avatar">
          <i v-else class="el-icon-plus avatar-uploader-icon"></i>
        </el-upload>
      </el-form-item>

      <el-form-item label="备注:">
        <el-input
          v-model="form.remark"
          type="textarea"
          :rows="3"
          placeholder="请输入备注"
        />
      </el-form-item>

      <!-- 表单操作按钮 -->
      <el-form-item class="form-actions">
        <el-button type="primary" :loading="saving" @click="handleSubmit">
          {{ isEdit ? '更新' : '保存' }}
        </el-button>
        <el-button @click="handleCancel">取消</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
import employeeApi from '@/api/employee'
import departmentApi from '@/api/department'

export default {
  name: 'EmployeeForm',
  data() {
    return {
      saving: false,
      isEdit: false,
      form: {
        employeeNo: '',
        name: '',
        gender: 1,
        birthday: '',
        phone: '',
        email: '',
        departmentId: '',
        position: '',
        entryDate: '',
        status: 1,
        avatar: '',
        remark: ''
      },
      departments: [],
      rules: {
        employeeNo: [
          { required: true, message: '请输入工号', trigger: 'blur' },
          { max: 20, message: '工号长度不能超过20个字符', trigger: 'blur' }
        ],
        name: [
          { required: true, message: '请输入姓名', trigger: 'blur' },
          { max: 50, message: '姓名长度不能超过50个字符', trigger: 'blur' }
        ],
        gender: [
          { required: true, message: '请选择性别', trigger: 'change' }
        ],
        phone: [
          { pattern: /^1[3-9]\d{9}$/, message: '手机号码格式不正确', trigger: 'blur' }
        ],
        email: [
          { type: 'email', message: '邮箱格式不正确', trigger: 'blur' }
        ],
        status: [
          { required: true, message: '请选择状态', trigger: 'change' }
        ]
      }
    }
  },
  created() {
    this.isEdit = !!this.$route.params.id
    this.loadDepartments()
    if (this.isEdit) {
      this.loadEmployee()
    }
  },
  methods: {
    // 加载部门数据
    async loadDepartments() {
      try {
        this.departments = await departmentApi.getList({})
      } catch (error) {
        console.error('加载部门数据失败:', error)
      }
    },

    // 加载员工数据
    async loadEmployee() {
      try {
        const id = this.$route.params.id
        const employee = await employeeApi.getById(id)
        this.form = { ...employee }
      } catch (error) {
        console.error('加载员工数据失败:', error)
        this.$message.error('加载员工数据失败')
      }
    },

    // 头像上传前验证
    beforeAvatarUpload(file) {
      const isImage = file.type.indexOf('image/') === 0
      const isLt2M = file.size / 1024 / 1024 < 2

      if (!isImage) {
        this.$message.error('上传头像图片只能是图片格式!')
        return false
      }
      if (!isLt2M) {
        this.$message.error('上传头像图片大小不能超过 2MB!')
        return false
      }
      return true
    },

    // 上传头像
    async uploadAvatar(params) {
      try {
        const formData = new FormData()
        formData.append('file', params.file)
        const avatarUrl = await employeeApi.uploadAvatar(formData)
        this.form.avatar = avatarUrl
        this.$message.success('头像上传成功')
      } catch (error) {
        console.error('头像上传失败:', error)
        this.$message.error('头像上传失败')
      }
    },

    // 提交表单
    async handleSubmit() {
      try {
        await this.$refs.form.validate()
        
        this.saving = true
        
        if (this.isEdit) {
          await employeeApi.update(this.$route.params.id, this.form)
          this.$message.success('更新员工信息成功')
        } else {
          await employeeApi.create(this.form)
          this.$message.success('新增员工成功')
        }
        
        this.$router.push('/employees')
      } catch (error) {
        if (error !== false) {
          console.error('保存员工失败:', error)
        }
      } finally {
        this.saving = false
      }
    },

    // 取消
    handleCancel() {
      this.$router.back()
    }
  }
}
</script>

<style scoped>
.avatar-uploader .el-upload {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}

.avatar-uploader .el-upload:hover {
  border-color: #409EFF;
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 120px;
  height: 120px;
  line-height: 120px;
  text-align: center;
}

.avatar {
  width: 120px;
  height: 120px;
  display: block;
}
</style>