<template>
  <div>
    <el-card style="width: 600px;">
      <div slot="header" class="clearfix" style=" font-size: 18px;">
        <span>基本信息管理</span>
      </div>
      <el-form :model="userForm" :rules="rules" label-width="80px" size="small ">
        <div style="text-align: center; margin: 10px 0;">
          <el-upload class="avatar-uploader" action="http://localhost:9090/file/upload/avatar" :show-file-list="false" :data="fileData"
          :on-success="handleAvatarSuccess">
          <img v-if="userForm.avatar" :src="userForm.avatar" class="avatar">
          <i v-else class="el-icon-plus avatar-uploader-icon"></i>
        </el-upload>
        </div>
        <el-form-item label="姓名">
          <label slot="label"><b>姓&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;名:</b></label>
          <el-input v-model="userForm.uname"></el-input>
        </el-form-item>
        <el-form-item label="账号">
          <label slot="label"><b>账&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;号:</b></label>
          <el-input v-model="userForm.uaccount" :disabled="true"></el-input>
        </el-form-item>
        <el-form-item label="身份">
          <label slot="label"><b>身&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;份:</b></label>
          <el-input v-model="userForm.uidentity" :disabled="true"></el-input>
        </el-form-item>
        <el-form-item label="性别">
          <label slot="label"><b>性&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;别:</b></label>
          <el-select v-model="userForm.usex" placeholder="请选择性别" style="width: 380px;">
            <el-option v-for="item in sexs" :key="item.value" :label="item.label" :value="item.value">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="联系电话" prop="utel">
          <label slot="label"><b>联系电话:</b></label>
          <el-input v-model="userForm.utel"></el-input>
        </el-form-item>
        <el-form-item label="学校">
          <label slot="label"><b>学&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;校:</b></label>
          <el-input v-model="userForm.uschool"></el-input>
        </el-form-item>
        <el-form-item label="工号">
          <label slot="label"><b>工&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;号:</b></label>
          <el-input v-model="userForm.ustuid"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submit">保 存</el-button>
        </el-form-item>
      </el-form>

    </el-card>

  </div>
</template>

<script>
export default {
  data() {
    return {
      sexs: [//性别选择
        {
          value: '男',
          label: '男'
        },
        {
          value: '女',
          label: '女'
        }
      ],
      userForm: {},//用户信息表单
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
      fileData: {
        uId: JSON.parse(localStorage.getItem("user")).uid
      },
      rules:{
        utel: [
          { min: 11, max: 11, message: '长度应为11个字符', trigger: 'blur' }
        ],
      },
    }
  },
  created() {
    this.load()
  },
  methods: {
    submit() {
      this.$http.put('users', this.userForm).then(res => {
        if (res.code === '200') {
          this.$message({
            type: 'success',
            message: '编辑成功!'
          });
          this.load()
          this.$emit('refreshUser')
        } else {
          this.$message({
            type: 'error',
            message: '编辑失败!'
          });
        }
      })
    },
    async load(){
      let res = await this.$http.get('users/uaccount/'+this.user.uaccount)
      if(res.code === '200'){
        this.userForm = res.data
      }
      this.user.uname = this.userForm.uname
      localStorage.setItem("user",JSON.stringify(this.user))
    },
    handleAvatarSuccess(res){
      this.userForm.avatar = res
    }
  }
}
</script>

<style scoped>
.avatar-uploader .el-upload {
    border: 1px dashed #d9d9d9;
    border-radius: 6px;
    cursor: pointer;
    position: relative;
    overflow: hidden;
  }
  .avatar-uploader .el-upload:hover {
    border-color: #409EFF;
  }
  .avatar-uploader-icon {
    font-size: 28px;
    color: #8c939d;
    width: 178px;
    height: 178px;
    line-height: 178px;
    text-align: center;
  }
  .avatar {
    width: 178px;
    height: 178px;
    display: block;
  }
</style>