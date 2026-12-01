<template>
  <div>
    <el-card style="">
      <div slot="header" class="clearfix" style=" font-size: 18px;">
        <span>修改密码</span>
      </div>
      <el-form label-width="150px" :model="passwordForm" class="infobox" :rules="rules" ref="pwdform">
        <el-form-item label="原密码" prop="oldPassword">
          <label slot="label"><b style="font-size: 25px;">原&nbsp;密&nbsp;码:</b></label>
          <el-input v-model="passwordForm.oldPassword" show-password style="width: 400px;" placeholder="请输入原密码"></el-input>
        </el-form-item>
        <el-form-item label="新密码" prop="newPassword">
          <label slot="label"><b style="font-size: 25px;">新&nbsp;密&nbsp;码:</b></label>
          <el-input v-model="passwordForm.newPassword" show-password style="width: 400px;" placeholder="请输入新密码"></el-input>
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmNewPassword">
          <label slot="label"><b style="font-size: 25px;">确认密码:</b></label>
          <el-input v-model="passwordForm.confirmNewPassword" show-password style="width: 400px;" placeholder="请再次输入新密码"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submit" style="width: 400px;">保存</el-button>
        </el-form-item>
      </el-form>

    </el-card>

  </div>
</template>

<script>
export default {
  data() {
    return {
      passwordForm: {
        oldPassword: '',
        newPassword: '',
        confirmNewPassword: ''
      },
      rules: {
        oldPassword: [
          { required: true, message: '请输入原密码', trigger: 'blur' },
        ],
        newPassword: [
          { required: true, message: '请输入新密码', trigger: 'blur' },
        ],
        confirmNewPassword: [
          { required: true, message: '请再次输入新密码', trigger: 'blur' },
        ],
      },
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
    }
  },
  methods: {
    async submit() {
      if (this.passwordForm.newPassword != this.passwordForm.confirmNewPassword) {
        this.$message.error('两次输入的秘密不一致')
      } else {
        let res = await this.$http.get('users/uaccount/' + this.user.uaccount)
        if (this.passwordForm.oldPassword == res.data.upassword) {
          let userDto = {
            uid: this.user.uid,
            upassword: this.passwordForm.newPassword
          }
          let res1 = await this.$http.put('users/updatepwd', userDto)
          if (res1.code == '200') {
            this.$message.success('密码修改成功，请重新登陆！')
            this.$router.push('/log')
            localStorage.removeItem("user")
            localStorage.removeItem("token")
          }

        } else {
          this.$message.error('原密码错误！')
        }
      }
    }
  }
}
</script>

<style scoped>
.infobox {
  padding: 0 300px;
  
}
</style>