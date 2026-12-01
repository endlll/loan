<template>
  <div>
    <div>
      <el-row :gutter="20">
        <el-col :span="5">
          <div class="grid-content bg-purple" style="display: flex;">
            <div>
              <img src="../assets/header_icon.png" alt="" class="header_icon">
            </div>
            <div style="flex: 1;line-height: 64px;padding-left: 25px;font-size: 25px;"><b>大学生贷款管理系统</b></div>
          </div>
        </el-col>
        <el-col :span="15">
          <div class="grid-content bg-purple">
            <el-menu :default-active="activeIndex" mode="horizontal" router>
              <el-menu-item index="/student/process" style="font-size: 25px;">注意事项</el-menu-item>
              <el-menu-item index="/student/application" style="font-size: 25px;">贷款申请</el-menu-item>
              <el-menu-item index="/student/myapply" style="font-size: 25px;">我的申请</el-menu-item>
              <el-menu-item index="/student/contract" style="font-size: 25px;">我的合同</el-menu-item>
            </el-menu>
          </div>
        </el-col>
        <el-col :span="4">
          <div style="text-align: right;">
              <el-dropdown class="dropdown_menue">
                <img :src="users.avatar" alt="" style="width: 50px;height: 50px; border-radius: 50%; position: relative; top: 10px; right: 5px;">
                <span class="el-dropdown-link" style="font-size: 20px;">
                  {{ users.uname }}<i class="el-icon-arrow-down el-icon--right"></i>
                </span>
                <el-dropdown-menu slot="dropdown" style="text-align: center;">
                  <el-dropdown-item><span @click="editUserInfo">修改个人信息</span></el-dropdown-item>
                  <el-dropdown-item><span @click="pwdDialogVisible = true">修改密码</span></el-dropdown-item>
                  <el-dropdown-item><span @click="logout">退出</span></el-dropdown-item>
                </el-dropdown-menu>
              </el-dropdown>
          </div>
        </el-col>
      </el-row>
    </div>



    <!-- 修改密码对话框 -->
    <el-dialog title="修改密码" :visible.sync="pwdDialogVisible" width="30%" :before-close="handleClose" center="">
      <el-form :model="passwordForm" :rules="rules" ref="passwordForm">
        <el-form-item prop="oldPassword">
          <el-row class="passwordFormItem">
            <el-col :span="1">
              <el-divider direction="vertical"></el-divider>
            </el-col>
            <el-col :span="5">
              <span>请输入原密码：</span>
            </el-col>
            <el-col :span="14">
              <el-input v-model="passwordForm.oldPassword"></el-input>
            </el-col>
          </el-row>
        </el-form-item>
        <el-form-item prop="newPassword">
          <el-row class="passwordFormItem">
            <el-col :span="1">
              <el-divider direction="vertical"></el-divider>
            </el-col>
            <el-col :span="5">
              <span>请输入新密码：</span>
            </el-col>
            <el-col :span="14">
              <el-input v-model="passwordForm.newPassword"></el-input>
            </el-col>
          </el-row>
        </el-form-item>
        <el-form-item prop="confirmNewPassword">
          <el-row>
            <el-col :span="1">
              <el-divider direction="vertical"></el-divider>
            </el-col>
            <el-col :span="5">
              <span>再次输入新密码：</span>
            </el-col>
            <el-col :span="14">
              <el-input v-model="passwordForm.confirmNewPassword"></el-input>
            </el-col>
          </el-row>
        </el-form-item>
      </el-form>


      <span slot="footer" class="dialog-footer">
        <el-button @click="pwdDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="commitpwd">保 存</el-button>
      </span>
    </el-dialog>

    <!-- 修改个人信息 -->
    <el-dialog title="修改个人信息" :visible.sync="userInfoDialogVisible" width="30%" center="">
      <el-form :model="userForm" :rules="rules" label-width="80px" size="small" >
        <div style="text-align: center; margin: 10px 0;">
          <el-upload class="avatar-uploader" action="http://localhost:9090/file/upload/avatar" :show-file-list="false"
            :data="fileData" :on-success="handleAvatarSuccess">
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
          <el-select v-model="userForm.usex" placeholder="请选择性别" style="width: 100%;">
            <el-option v-for="item in sexs" :key="item.value" :label="item.label" :value="item.value">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="联系电话" prop="utel">
          <label slot="label"><b>电&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;话:</b></label>
          <el-input v-model="userForm.utel"></el-input>
        </el-form-item>
        <el-form-item label="学校">
          <label slot="label"><b>学&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;校:</b></label>
          <el-input v-model="userForm.uschool"></el-input>
        </el-form-item>
        <el-form-item label="学院">
          <label slot="label"><b>学&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;院:</b></label>
          <el-input v-model="userForm.udepartment"></el-input>
        </el-form-item>
        <el-form-item label="专业">
          <label slot="label"><b>专&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;业:</b></label>
          <el-input v-model="userForm.umajor"></el-input>
        </el-form-item>
        <el-form-item label="学号">
          <label slot="label"><b>学&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;号:</b></label>
          <el-input v-model="userForm.ustuid"></el-input>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="userInfoDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="commitUserInfo">保 存</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
export default {
  props:{
    users:Object
  },
  data() {
    return {
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
      circleUrl: "https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png",//默认头像
      pwdDialogVisible: false,//修改密码对话框
      userInfoDialogVisible: false,//修改个人信息对话框
      passwordForm: {
        oldPassword: '',
        newPassword: '',
        confirmNewPassword: ''
      },
      userForm: {},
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
      rules: {
        oldPassword: [
          { required: true, message: '请输入旧密码', trigger: 'blur' },
          // { min: 3, max: 5, message: '长度在 3 到 5 个字符', trigger: 'blur' }
        ],
        newPassword: [
          { required: true, message: '请输入新密码', trigger: 'blur' },
          // { min: 3, max: 5, message: '长度在 3 到 5 个字符', trigger: 'blur' }
        ],
        confirmNewPassword: [
          { required: true, message: '请再次输入新密码', trigger: 'blur' },
          // { min: 3, max: 5, message: '长度在 3 到 5 个字符', trigger: 'blur' }
        ],
        utel: [
          { min: 11, max: 11, message: '长度应为11个字符', trigger: 'blur' }
        ],
      },
      fileData: {
        uId: JSON.parse(localStorage.getItem("user")).uid
      },
    }
  },
  methods: {
    async load() {
      let res = await this.$http.get('users/uaccount/' + this.user.uaccount)
      if (res.code == '200') {
        this.userForm = res.data
      }

      this.name = this.user.uname
    },
    logout() {
      this.$router.push('/log')
      localStorage.removeItem("user")
      localStorage.removeItem("token")
      this.$message.success("退出成功！")
    },
    handleClose() {
      this.passwordForm = {}
      this.pwdDialogVisible = false
    },
    handleUserClose() {
      this.userInfoDialogVisible = false
    },
    async commitpwd() {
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
    },
    editUserInfo() {
      this.load()
      this.userInfoDialogVisible = true
    },
    async commitUserInfo() {
      console.log(this.userForm);
      let res = await this.$http.put('users', this.userForm)
      if (res.code == '200') {
        this.$message.success('保存成功！')
      }
      this.user.uname = this.userForm.uname
      localStorage.setItem("user", JSON.stringify(this.user))
      this.load()
      this.$emit('refreshUser')
      this.userInfoDialogVisible = false
      // window.location.reload();
    },
    handleAvatarSuccess(res) {
      this.userForm.avatar = res
      // this.userForm.avatar = ''
    }
  },
  created() {
    // this.$store.commit('setselect', {
    //   amount: this.$route.path
    // })
    this.load()
  },
  computed: {
    activeIndex() {
      return this.$route.path
    }
  },
}
</script>

<style lang="less" scoped>
.header_icon {
  position: relative;
  left: 20%;
  border-radius: 50%;
  width: 50px;
  height: 50px;
  margin: 15px 15px 0px 0;
}

.dropdown_menue {
  position: relative;
  left: 20%;
  // top: 20%;
  // margin-top: 20px;
  line-height: 80px;
}

.useravatar {
  margin: 15px 15px 0 0;
  // line-height: 68px;
  flex: 1;
  line-height: 64px;

}

.passwordFormItem {
  margin-bottom: 5px;
  padding: 5px;
  // vertical-align: middle;
}

.avatar-uploader .el-upload{
  border: 2px dashed #46746f;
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