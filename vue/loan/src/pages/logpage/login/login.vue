<template>
  <div class="loginform">
    <h1 style="text-align: center; color: skyblue;">登&nbsp;录</h1>
    <el-form :model="loginform" :rules="rules" ref="loginform" label-width="100px" >
      <el-form-item label="用户名" prop="uaccount">
        <el-input v-model="loginform.uaccount" placeholder="请输入用户名" style="width:350px" prefix-icon="el-icon-user"></el-input>
      </el-form-item>
      <el-form-item label="密  码" prop="upassword">
        <el-input v-model="loginform.upassword" placeholder="请输入密码" style="width:350px" prefix-icon="el-icon-lock" show-password></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="submitForm('ruleForm')" style="width:350px">登&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;录</el-button>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="register()" style="width:350px">前往注册</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
export default {
  data() {
    return {
      loginform: {},
      rules: {
        uaccount: [
          { required: true, message: '请输入用户名', trigger: 'blur' },
          // { min: 3, max: 5, message: '长度在 3 到 5 个字符', trigger: 'blur' }
        ],
        upassword: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          // { min: 3, max: 5, message: '长度在 3 到 5 个字符', trigger: 'blur' }
        ],
      }
    }
  },
  methods:{
    submitForm(loginform){
      this.$refs.loginform.validate((valid) => {
          if (valid) {
            this.$http.post('/users/login',this.loginform).then(res=>{
              if (res.code === '200') {
                localStorage.setItem("user",JSON.stringify(res.data))//存储用户信息到浏览器
                localStorage.setItem("token",JSON.stringify(res.data.token))
                if(res.data.uidentity == '学生'){
                  this.$router.push('/student')
                }else if(res.data.uidentity == '学校'){
                  this.$router.push('/school')
                }else if(res.data.uidentity == '银行'){
                  this.$router.push('/bank')
                }else{
                  this.$router.push('/admin')
                }
                this.$message.success("登录成功！")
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
    register(){
      this.$router.push('/log/register')
    }
  },
  created(){
    localStorage.removeItem("user")
    localStorage.removeItem("token")
  }
}
</script>

<style lang="less" scoped>
  /deep/ .loginform{
    position: relative;
    margin-right: 100px;
    border:1px solid  transparent;
  }
</style>