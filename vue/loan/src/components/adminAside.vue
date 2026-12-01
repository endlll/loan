<template>
  <div>
    <el-menu :default-openeds="['1','2','3','4']" 
    :default-active="activeIndex"
          class="menuStytle"
          background-color="rgb(48, 65, 86)" text-color="#fff" active-text-color="skyblue" :collapse-transition="false"
          :collapse="isCollapse"
          router>
          <div style="height: 60px; line-height: 60px; text-align: center;">
            <img src="../assets/header_icon.png" alt=""
              style="width: 30px; position: relative; top: 5px; margin-right: 5px;">
            <b style="color: #fff;" v-show="logoTextShow">系统管理</b>
          </div>
          <el-submenu index="1">
            <template slot="title">
              <i class="el-icon-message"></i>
              <span slot="title">系统管理</span>
            </template>
              <el-menu-item index="/admin/users">用户管理</el-menu-item>
              <el-menu-item index="/admin/application">申请表管理</el-menu-item>
              <el-menu-item index="/admin/contract">合同管理</el-menu-item>
          </el-submenu>
          <el-submenu index="2">
            <template slot="title"><i class="el-icon-menu"></i>
              <span slot="title">数据可视化</span>
            </template>
              <el-menu-item index="/admin/data">数据展示</el-menu-item>
          </el-submenu>
          <el-submenu index="3">
            <template slot="title"><i class="el-icon-menu"></i>
              <span slot="title">注意事项管理</span>
            </template>
              <el-menu-item index="/admin/warning">安全预警</el-menu-item>
              <el-menu-item index="/admin/process">贷款流程</el-menu-item>
              <el-menu-item index="/admin/condition">申请条件</el-menu-item>
              <el-menu-item index="/admin/attachment">附件说明</el-menu-item>
              <el-menu-item index="/admin/others">其他注意事项</el-menu-item>
          </el-submenu>
          <el-submenu index="4">
            <template slot="title"><i class="el-icon-menu"></i>
              <span slot="title">个人信息管理</span>
            </template>
              <el-menu-item index="/admin/person">基本信息管理</el-menu-item>
              <el-menu-item index="/admin/password">修改密码</el-menu-item>
          </el-submenu>
        </el-menu>
  </div>
</template>

<script>
export default {
  props:{
    isCollapse:Boolean,
    logoTextShow:Boolean,
  },
  computed: {
    activeIndex() {
      return this.$route.path
    }
  },
}
</script>

<style scoped>
 .menuStytle{
  min-height: 100%; 
  overflow: hidden;
}
</style>