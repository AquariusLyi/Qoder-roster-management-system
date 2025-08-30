<template>
  <div class="page-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <h3 class="page-title">员工管理</h3>
    </div>

    <!-- 搜索表单 -->
    <el-form
      ref="searchForm"
      :model="searchForm"
      class="search-form"
      :inline="true"
    >
      <el-form-item label="姓名:">
        <el-input
          v-model="searchForm.name"
          placeholder="请输入员工姓名"
          style="width: 200px;"
          clearable
        />
      </el-form-item>
      <el-form-item label="工号:">
        <el-input
          v-model="searchForm.employeeNo"
          placeholder="请输入工号"
          style="width: 200px;"
          clearable
        />
      </el-form-item>
      <el-form-item label="部门:">
        <el-select
          v-model="searchForm.departmentId"
          placeholder="请选择部门"
          style="width: 200px;"
          clearable
        >
          <el-option
            v-for="dept in departments"
            :key="dept.id"
            :label="dept.name"
            :value="dept.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="状态:">
        <el-select
          v-model="searchForm.status"
          placeholder="请选择状态"
          style="width: 120px;"
          clearable
        >
          <el-option label="在职" :value="1" />
          <el-option label="离职" :value="2" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleSearch">查询</el-button>
        <el-button @click="handleReset">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 操作按钮 -->
    <div class="table-actions">
      <el-button type="primary" @click="handleAdd">新增员工</el-button>
      <el-button 
        type="danger" 
        :disabled="selectedIds.length === 0"
        @click="handleBatchDelete"
      >
        批量删除
      </el-button>
      <el-button type="success" @click="handleImport">导入</el-button>
      <el-button type="warning" @click="handleExport">导出</el-button>
    </div>

    <!-- 员工表格 -->
    <el-table
      ref="table"
      v-loading="loading"
      :data="tableData"
      style="width: 100%"
      @selection-change="handleSelectionChange"
    >
      <el-table-column type="selection" width="55" />
      <el-table-column prop="employeeNo" label="工号" width="120" />
      <el-table-column prop="name" label="姓名" width="100" />
      <el-table-column prop="gender" label="性别" width="80">
        <template slot-scope="scope">
          <span>{{ scope.row.gender === 1 ? '男' : '女' }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="phone" label="手机号" width="140" />
      <el-table-column prop="email" label="邮箱" width="200" />
      <el-table-column prop="departmentName" label="部门" width="120" />
      <el-table-column prop="position" label="职位" width="120" />
      <el-table-column prop="entryDate" label="入职日期" width="120" />
      <el-table-column prop="status" label="状态" width="80">
        <template slot-scope="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
            {{ scope.row.status === 1 ? '在职' : '离职' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200" fixed="right">
        <template slot-scope="scope">
          <el-button
            type="text"
            size="small"
            @click="handleView(scope.row.id)"
          >
            查看
          </el-button>
          <el-button
            type="text"
            size="small"
            @click="handleEdit(scope.row.id)"
          >
            编辑
          </el-button>
          <el-button
            type="text"
            size="small"
            style="color: #f56c6c;"
            @click="handleDelete(scope.row.id)"
          >
            删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <el-pagination
      v-show="total > 0"
      :current-page="pageNum"
      :page-sizes="[10, 20, 50, 100]"
      :page-size="pageSize"
      :total="total"
      background
      layout="total, sizes, prev, pager, next, jumper"
      style="margin-top: 20px; text-align: right;"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />
  </div>
</template>

<script>
import employeeApi from '@/api/employee'
import departmentApi from '@/api/department'

export default {
  name: 'EmployeeList',
  data() {
    return {
      loading: false,
      searchForm: {
        name: '',
        employeeNo: '',
        departmentId: '',
        status: ''
      },
      tableData: [],
      selectedIds: [],
      departments: [],
      pageNum: 1,
      pageSize: 10,
      total: 0
    }
  },
  created() {
    this.loadDepartments()
    this.loadData()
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
    async loadData() {
      this.loading = true
      try {
        const params = {
          ...this.searchForm,
          pageNum: this.pageNum,
          pageSize: this.pageSize
        }
        const result = await employeeApi.getPage(params)
        this.tableData = result.list || []
        this.total = result.total || 0
      } catch (error) {
        console.error('加载员工数据失败:', error)
      } finally {
        this.loading = false
      }
    },

    // 搜索
    handleSearch() {
      this.pageNum = 1
      this.loadData()
    },

    // 重置
    handleReset() {
      this.$refs.searchForm.resetFields()
      this.searchForm = {
        name: '',
        employeeNo: '',
        departmentId: '',
        status: ''
      }
      this.pageNum = 1
      this.loadData()
    },

    // 新增员工
    handleAdd() {
      this.$router.push('/employees/add')
    },

    // 查看员工详情
    handleView(id) {
      this.$router.push(`/employees/${id}`)
    },

    // 编辑员工
    handleEdit(id) {
      this.$router.push(`/employees/edit/${id}`)
    },

    // 删除员工
    async handleDelete(id) {
      try {
        await this.$confirm('此操作将永久删除该员工, 是否继续?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        await employeeApi.delete(id)
        this.$message.success('删除成功')
        this.loadData()
      } catch (error) {
        if (error !== 'cancel') {
          console.error('删除员工失败:', error)
        }
      }
    },

    // 批量删除
    async handleBatchDelete() {
      if (this.selectedIds.length === 0) {
        this.$message.warning('请选择要删除的员工')
        return
      }

      try {
        await this.$confirm(`此操作将永久删除选中的${this.selectedIds.length}个员工, 是否继续?`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        await employeeApi.batchDelete(this.selectedIds)
        this.$message.success('批量删除成功')
        this.selectedIds = []
        this.loadData()
      } catch (error) {
        if (error !== 'cancel') {
          console.error('批量删除失败:', error)
        }
      }
    },

    // 导入
    handleImport() {
      this.$message.info('导入功能开发中...')
    },

    // 导出
    handleExport() {
      this.$message.info('导出功能开发中...')
    },

    // 选择改变
    handleSelectionChange(selection) {
      this.selectedIds = selection.map(item => item.id)
    },

    // 分页大小改变
    handleSizeChange(val) {
      this.pageSize = val
      this.pageNum = 1
      this.loadData()
    },

    // 当前页改变
    handleCurrentChange(val) {
      this.pageNum = val
      this.loadData()
    }
  }
}
</script>