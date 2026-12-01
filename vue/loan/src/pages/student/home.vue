<template>
  <div class="wrapper">
    <Header :users="user" @refreshUser="getUser()"></Header>
    <div class="student_content">
      <div class="student_content_box">
        <router-view></router-view>
      </div>
    </div>
   
    
  </div>
</template>

<script>
import Header from '../../components/studentHeader.vue'
export default {
  components:{
    Header
  },
  data(){
    return{
      user:{},
    }
  },
  methods:{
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
    this.getUser()
  }
}
</script>

<style scoped>
.wrapper{
   width: 90%;
  /* padding-top: 10px; */
  /* 设置背景渐变色 */
  /* background-image: linear-gradient(to bottom right,#FC466B,#3F5EFB); */
}
.student_content{
  width: 100%;
  height: 90%;
  background-image: url('../../assets/student_back_img.jpg'); 
  background-size: 100% 100%;
  background-position: center center;
  overflow: auto;
  background-repeat: no-repeat;
  position: fixed;
  /* line-height: 100%; */
}
.student_content_box{
  width: 1450px;
  margin: 15px auto;
  
  
}
</style>