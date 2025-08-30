<template>
  <div class="page-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <h3 class="page-title">员工详情</h3>
      <div style="float: right;">
        <el-button @click="$router.back()">返回</el-button>
        <el-button type="primary" @click="handleEdit">编辑</el-button>
      </div>
    </div>

    <!-- 员工详情 -->
    <div v-loading="loading">
      <el-row :gutter="20" v-if="employee">
        <!-- 基本信息 -->
        <el-col :span="16">
          <el-card title="基本信息" style="margin-bottom: 20px;">
            <div slot="header">
              <span>基本信息</span>
            </div>
            <el-descriptions :column="2" border>
              <el-descriptions-item label="工号">
                {{ employee.employeeNo }}
              </el-descriptions-item>
              <el-descriptions-item label="姓名">
                {{ employee.name }}
              </el-descriptions-item>
              <el-descriptions-item label="性别">
                {{ employee.gender === 1 ? '男' : '女' }}
              </el-descriptions-item>
              <el-descriptions-item label="出生日期">
                {{ employee.birthday || '未填写' }}
              </el-descriptions-item>
              <el-descriptions-item label="手机号码">
                {{ employee.phone || '未填写' }}
              </el-descriptions-item>
              <el-descriptions-item label="邮箱">
                {{ employee.email || '未填写' }}
              </el-descriptions-item>
              <el-descriptions-item label="部门">
                {{ employee.departmentName || '未分配' }}
              </el-descriptions-item>
              <el-descriptions-item label="职位">
                {{ employee.position || '未填写' }}
              </el-descriptions-item>
              <el-descriptions-item label="入职日期">
                {{ employee.entryDate || '未填写' }}
              </el-descriptions-item>
              <el-descriptions-item label="状态">
                <el-tag :type="employee.status === 1 ? 'success' : 'danger'">
                  {{ employee.status === 1 ? '在职' : '离职' }}
                </el-tag>
              </el-descriptions-item>
              <el-descriptions-item label="创建时间" :span="2">
                {{ employee.createTime }}
              </el-descriptions-item>
              <el-descriptions-item label="更新时间" :span="2">
                {{ employee.updateTime }}
              </el-descriptions-item>
            </el-descriptions>
          </el-card>

          <!-- 备注信息 -->
          <el-card v-if="employee.remark">
            <div slot="header">
              <span>备注信息</span>
            </div>
            <p>{{ employee.remark }}</p>
          </el-card>
        </el-col>

        <!-- 头像 -->
        <el-col :span="8">
          <el-card>
            <div slot="header">
              <span>头像</span>
            </div>
            <div class="text-center">
              <img 
                v-if="employee.avatar" 
                :src="employee.avatar" 
                class="employee-avatar"
                alt="员工头像"
              >
              <div v-else class="no-avatar">
                <i class="el-icon-user" style="font-size: 60px; color: #ccc;"></i>
                <p style="color: #999; margin-top: 10px;">未上传头像</p>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
import employeeApi from '@/api/employee'

export default {
  name: 'EmployeeDetail',
  data() {
    return {
      loading: false,
      employee: null
    }
  },
  created() {
    this.loadEmployee()
  },
  methods: {
    // 加载员工数据
    async loadEmployee() {
      this.loading = true
      try {
        const id = this.$route.params.id
        this.employee = await employeeApi.getById(id)
      } catch (error) {
        console.error('加载员工数据失败:', error)
        this.$message.error('加载员工数据失败')
      } finally {
        this.loading = false
      }
    },

    // 编辑员工
    handleEdit() {
      this.$router.push(`/employees/edit/${this.employee.id}`)
    }
  }
}
</script>

<style scoped>
.employee-avatar {
  width: 200px;
  height: 200px;
  border-radius: 10px;
  object-fit: cover;
}

.no-avatar {
  width: 200px;
  height: 200px;
  border: 2px dashed #ddd;
  border-radius: 10px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  margin: 0 auto;
}

.text-center {
  text-align: center;
}
</style>