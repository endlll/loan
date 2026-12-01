<template>
  <div style="font-size: 12px; line-height: 60px; display: flex;">
    <div style="flex: 1; font-size: 18px">
      <span :class="collapseBtnc1ass" style="cursor: pointer" @click="collapse"></span>
    </div>

    <el-dropdown style="width: 200px; cursor: pointer; text-align: right;" :hide-on-click="false">
      <img :src="users.avatar" alt=""
        style="width: 40px;height: 40px; border-radius: 50%; position: relative; top: 10px; right: 5px;">
      <span>{{ users.uname }}</span>
      <i class="el-icon-arrow-down" style="margin-left: 5px"></i>
      <el-dropdown-menu slot="dropdown" style="text-align: center;">
        <el-dropdown-item>
          <span @click="gotoperson">修改个人信息</span>
        </el-dropdown-item>
        <el-dropdown-item>
          <span @click="gotopwd">修改密码</span>
        </el-dropdown-item>
        <el-dropdown-item>
          <span @click="logout">退出</span>
        </el-dropdown-item>
      </el-dropdown-menu>
    </el-dropdown>
  </div>
</template>

<script>

export default {
  props: {
    collapseBtnc1ass: String,
    collapse: Function,
    users: Object,
  },
  data() {
    return {
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
      imgurl: 'http://localhost:9090/file/14'
    }
  },
  methods: {
    gotoperson() {
      if (this.user != {}) {
        if (this.user.uidentity == '学校')
          this.$router.push('/school/person')
        else if (this.user.uidentity == '银行')
          this.$router.push('/bank/person')
        else if (this.user.uidentity == '管理员')
          this.$router.push('/admin/person')
      }
    },
    gotopwd(){
      if (this.user != {}) {
        if (this.user.uidentity == '学校')
          this.$router.push('/school/password')
        else if (this.user.uidentity == '银行')
          this.$router.push('/bank/password')
        else if (this.user.uidentity == '管理员')
          this.$router.push('/admin/password')
      }
    },
    logout() {
      this.$router.push('/log')
      localStorage.removeItem("user")
      localStorage.removeItem("token")
      this.$message.success("退出成功！")
    },
    test() {
      this.imgurl = 'https://img.wxcha.com/m00/b4/51/585ecf1b7a43a454e48ae33c91f8c6a6.jpg'
    }
  },
}
</script>

<style></style>