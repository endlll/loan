<template>
  <div class="loginform">
    <h1 style="text-align: center; color: skyblue;">注&nbsp;册</h1>
    <el-form :model="loginform" :rules="rules" ref="loginform" label-width="100px">
      <el-form-item label="用户名" prop="uaccount">
        <el-input v-model="loginform.uaccount" placeholder="请输入用户名" style="width:350px" prefix-icon="el-icon-user"></el-input>
      </el-form-item>
      <el-form-item label="姓名" prop="uname">
        <el-input v-model="loginform.uname" placeholder="请输入姓名" style="width:350px" prefix-icon="el-icon-user"></el-input>
      </el-form-item>
      <el-form-item label="密  码" prop="upassword">
        <el-input v-model="loginform.upassword" placeholder="请输入密码" style="width:350px" prefix-icon="el-icon-lock" show-password></el-input>
      </el-form-item>
      <el-form-item label="确认密码" prop="confirmpassword">
        <el-input v-model="loginform.confirmpassword" placeholder="请再次输入密码" style="width:350px" prefix-icon="el-icon-lock" show-password></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="submitForm()"
          style="width:350px">注&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;册</el-button>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="login()"
          style="width:350px">前往登录</el-button>
      </el-form-item>

    </el-form>
  </div>
</template>

<script>
export default {
  data() {
    return {
      loginform: {
        uaccount: '',
        upassword: '',
        confirmpassword:'',
        uidentity:'学生',
        uname:''
      },
      rules: {
        uaccount: [
          { required: true, message: '请输入用户名', trigger: 'blur' },
          { min: 3, max: 10, message: '长度在 3 到 10 个字符', trigger: 'blur' }
        ],
        uname: [
          { required: true, message: '请输入姓名', trigger: 'blur' },
          // { min: 3, max: 5, message: '长度在 3 到 5 个字符', trigger: 'blur' }
        ],
        upassword: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 3, max: 10, message: '长度在 3 到 10 个字符', trigger: 'blur' }
        ],
        confirmpassword: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 3, max: 10, message: '长度在 3 到 10 个字符', trigger: 'blur' }
        ],
      }
    }
  },
  methods: {
    submitForm() {
      this.$refs.loginform.validate((valid) => {
        if (valid) {
          if(this.loginform.upassword != this.loginform.confirmpassword){
            this.$message.error("两次输入的密码不一致！");
            return false
          }
          this.$http.post('/users/register',this.loginform).then(res=>{
            if (res.code === '200') {
                localStorage.setItem("user",JSON.stringify(res.data))//存储用户信息到浏览器
                this.$router.push('/')
                this.$message.success("注册成功！")
              } else {
                this.$message.error(res.msg)
              }
          })
        } else {
          this.$message.error("用户名或密码为空！")
            return false;
        }
      });
    },
    login(){
      this.$router.push('/log')
    }
  }
}
</script>

<style lang="less" scoped>
/deep/ .loginform {
  position: relative;
  margin-right: 100px;
  border: 1px solid transparent;
}
</style>