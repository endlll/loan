<template>
  <div>
    <el-menu :default-openeds="['1', '3']" 
    :default-active="activeIndex"
          class="menuStytle"
          background-color="rgb(48, 65, 86)" text-color="#fff" active-text-color="skyblue" :collapse-transition="false"
          :collapse="isCollapse"
          router>
          <div style="height: 60px; line-height: 60px; text-align: center;">
            <img src="../assets/header_icon.png" alt=""
              style="width: 30px; position: relative; top: 5px; margin-right: 5px;">
            <b style="color: #fff;" v-show="logoTextShow">学校管理系统</b>
          </div>
          <el-submenu index="1">
            <template slot="title">
              <i class="el-icon-message"></i>
              <span slot="title">学生管理</span>
            </template>
              <el-menu-item index="/school/forms">学生申请概览</el-menu-item>
              <!-- <el-menu-item index="/school/data">学生申请数据</el-menu-item> -->
          </el-submenu>
          <el-submenu index="2">
            <template slot="title"><i class="el-icon-menu"></i>
              <span slot="title">个人信息管理</span>
            </template>
              <el-menu-item index="/school/person">个人信息修改</el-menu-item>
              <el-menu-item index="/school/password">修改密码</el-menu-item>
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