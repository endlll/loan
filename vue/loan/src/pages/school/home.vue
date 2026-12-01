<template>
  <div>
    <el-container style="height: 98vh; background-color: rgb(238, 241, 246);">
      <el-aside :width="asideWidth + 'px'"
        style="background-color:rgb(48, 65, 86); box-shadow: 2px 0 6px rgb(0, 21, 41); height: 100%;">
        <schoolAside :isCollapse="isCollapse" :logoTextShow="logoTextShow"></schoolAside>
      </el-aside>

      <el-container style="background-color: #fff;">
        <el-header style="border-bottom: 1px solid #ccc;">
          <adminHeader :collapse="collapse" :collapseBtnc1ass="collapseBtnc1ass" :users="user"></adminHeader>
        </el-header>

        <el-main>
          <router-view @refreshUser="getUser()"></router-view>  
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script>
import adminHeader from '../../components/adminHeader.vue'
import schoolAside from '../../components/schoolAside.vue'

export default {
  data() {
    return {
      asideWidth: 200,//侧边栏宽度
      collapseBtnc1ass: 'el-icon-s-fold',//侧边栏伸展收缩按钮图标
      isCollapse: false,//是否水平折叠收起菜单
      logoTextShow: true,//侧边栏文字显示
      token:localStorage.getItem("token") ? JSON.parse(localStorage.getItem("token")) : '',
      user:{},
    }
  },
  methods: {
    collapse() {//点击收缩按钮触发
      this.isCollapse = !this.isCollapse
      if (this.isCollapse) {
        this.asideWidth = 65
        this.collapseBtnc1ass = 'el-icon-s-unfold'
        this.logoTextShow = !this.logoTextShow
      }
      else {
        this.asideWidth = 200
        this.collapseBtnc1ass = 'el-icon-s-fold'
        this.logoTextShow = !this.logoTextShow
      }
    },
    getUser(){
      let uaccount = localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")).uaccount : ""
      if(uaccount){
        this.$http.get('/users/uaccount/'+uaccount).then(res=>{
          this.user = res.data
        })
      }
    }
  },
  created(){
    if(this.token == ''){
      this.$message.error("未登录，请先登录！")
      this.$router.push('/log')
    }else{
      this.getUser()
    }
  },
  components:{
    // adminAside,
    adminHeader,
    schoolAside
  }
}
</script>

<style scoped>
.el-header {
  line-height: 60px;
}

* {
  box-sizing: border-box;
}
.el-aside::-webkit-scrollbar {
     display: none;
}
</style>