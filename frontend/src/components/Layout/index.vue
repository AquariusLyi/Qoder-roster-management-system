<template>
  <div class="layout-container">
    <!-- 头部 -->
    <el-header class="layout-header" height="60px">
      <div style="display: flex; align-items: center; height: 100%; padding: 0 20px;">
        <h2 style="color: #1890ff; margin: 0;">花名册管理系统</h2>
        <div style="flex: 1;"></div>
        <el-menu
          :default-active="activeIndex"
          class="header-menu"
          mode="horizontal"
          @select="handleSelect"
          background-color="transparent"
          text-color="#000"
          active-text-color="#1890ff"
        >
          <el-menu-item index="/employees">员工管理</el-menu-item>
          <el-menu-item index="/departments">部门管理</el-menu-item>
        </el-menu>
      </div>
    </el-header>

    <!-- 主体内容 -->
    <el-main class="layout-content">
      <router-view />
    </el-main>
  </div>
</template>

<script>
export default {
  name: 'Layout',
  data() {
    return {
      activeIndex: this.$route.path
    }
  },
  watch: {
    $route(to) {
      this.activeIndex = to.path
    }
  },
  methods: {
    handleSelect(key) {
      if (key !== this.$route.path) {
        this.$router.push(key)
      }
    }
  }
}
</script>

<style scoped>
.layout-header {
  background: #fff;
  box-shadow: 0 1px 4px rgba(0,21,41,.08);
  border-bottom: 1px solid #e8e8e8;
}

.header-menu {
  border-bottom: none;
}

.layout-content {
  background: #f0f2f5;
  padding: 20px;
}
</style>