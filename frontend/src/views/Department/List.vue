<template>
  <div class="page-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <h3 class="page-title">部门管理</h3>
    </div>

    <!-- 操作按钮 -->
    <div class="table-actions">
      <el-button type="primary" @click="handleAdd">新增部门</el-button>
    </div>

    <!-- 部门表格 -->
    <el-table
      v-loading="loading"
      :data="tableData"
      style="width: 100%"
      row-key="id"
      border
      default-expand-all
      :tree-props="{children: 'children', hasChildren: 'hasChildren'}"
    >
      <el-table-column prop="name" label="部门名称" width="200" />
      <el-table-column prop="parentName" label="上级部门" width="200" />
      <el-table-column prop="sort" label="排序" width="100" />
      <el-table-column prop="createTime" label="创建时间" width="180" />
      <el-table-column label="操作" width="200">
        <template slot-scope="scope">
          <el-button
            type="text"
            size="small"
            @click="handleEdit(scope.row)"
          >
            编辑
          </el-button>
          <el-button
            type="text"
            size="small"
            @click="handleAddChild(scope.row)"
          >
            添加子部门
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

    <!-- 部门表单对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="500px"
      @close="handleDialogClose"
    >
      <el-form
        ref="form"
        :model="form"
        :rules="rules"
        label-width="120px"
      >
        <el-form-item label="部门名称:" prop="name">
          <el-input v-model="form.name" placeholder="请输入部门名称" />
        </el-form-item>
        <el-form-item label="上级部门:" prop="parentId">
          <el-cascader
            v-model="form.parentId"
            :options="departmentOptions"
            :props="cascaderProps"
            placeholder="请选择上级部门"
            clearable
            style="width: 100%;"
          />
        </el-form-item>
        <el-form-item label="排序:" prop="sort">
          <el-input-number
            v-model="form.sort"
            :min="0"
            style="width: 100%;"
          />
        </el-form-item>
      </el-form>
      
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="saving" @click="handleSubmit">
          确定
        </el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import departmentApi from '@/api/department'

export default {
  name: 'DepartmentList',
  data() {
    return {
      loading: false,
      saving: false,
      tableData: [],
      dialogVisible: false,
      dialogTitle: '',
      isEdit: false,
      form: {
        id: null,
        name: '',
        parentId: null,
        sort: 0
      },
      departmentOptions: [],
      cascaderProps: {
        value: 'id',
        label: 'name',
        children: 'children',
        checkStrictly: true,
        emitPath: false
      },
      rules: {
        name: [
          { required: true, message: '请输入部门名称', trigger: 'blur' },
          { max: 50, message: '部门名称长度不能超过50个字符', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    // 加载数据
    async loadData() {
      this.loading = true
      try {
        const [treeData, listData] = await Promise.all([
          departmentApi.getTree(),
          departmentApi.getList({})
        ])
        this.tableData = treeData
        this.departmentOptions = this.buildCascaderOptions(treeData)
      } catch (error) {
        console.error('加载部门数据失败:', error)
      } finally {
        this.loading = false
      }
    },

    // 构建级联选择器选项
    buildCascaderOptions(departments) {
      return departments.map(dept => ({
        id: dept.id,
        name: dept.name,
        children: dept.children && dept.children.length > 0 
          ? this.buildCascaderOptions(dept.children) 
          : undefined
      }))
    },

    // 新增部门
    handleAdd() {
      this.dialogTitle = '新增部门'
      this.isEdit = false
      this.resetForm()
      this.dialogVisible = true
    },

    // 添加子部门
    handleAddChild(row) {
      this.dialogTitle = '新增子部门'
      this.isEdit = false
      this.resetForm()
      this.form.parentId = row.id
      this.dialogVisible = true
    },

    // 编辑部门
    handleEdit(row) {
      this.dialogTitle = '编辑部门'
      this.isEdit = true
      this.form = {
        id: row.id,
        name: row.name,
        parentId: row.parentId || null,
        sort: row.sort || 0
      }
      this.dialogVisible = true
    },

    // 删除部门
    async handleDelete(id) {
      try {
        await this.$confirm('此操作将永久删除该部门, 是否继续?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        await departmentApi.delete(id)
        this.$message.success('删除成功')
        this.loadData()
      } catch (error) {
        if (error !== 'cancel') {
          console.error('删除部门失败:', error)
        }
      }
    },

    // 提交表单
    async handleSubmit() {
      try {
        await this.$refs.form.validate()
        
        this.saving = true
        
        if (this.isEdit) {
          await departmentApi.update(this.form.id, this.form)
          this.$message.success('更新部门成功')
        } else {
          await departmentApi.create(this.form)
          this.$message.success('新增部门成功')
        }
        
        this.dialogVisible = false
        this.loadData()
      } catch (error) {
        if (error !== false) {
          console.error('保存部门失败:', error)
        }
      } finally {
        this.saving = false
      }
    },

    // 重置表单
    resetForm() {
      this.form = {
        id: null,
        name: '',
        parentId: null,
        sort: 0
      }
      if (this.$refs.form) {
        this.$refs.form.resetFields()
      }
    },

    // 对话框关闭
    handleDialogClose() {
      this.resetForm()
    }
  }
}
</script>