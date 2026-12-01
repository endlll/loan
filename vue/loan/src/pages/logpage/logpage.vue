<template>
  <div class="login_body">
    <h1 class="login_title">在校大学生助学贷款管理系统</h1>
    <div class="form_card">
      <router-view></router-view>
    </div>
  </div>
</template>

<script>
export default {

}
</script>

<style lang="less" scoped>
.login_body{
  width: 100%;
  height: 100%;
  min-width: 1000px;
  background-image: url("../../assets/login_bj.png");
  background-size: 100% 100%;
  background-position: center center;
  overflow: auto;
  background-repeat: no-repeat;
  position: fixed;
  line-height: 100%;
  padding-top: 10px;
}
.login_title{
  font-size: 70px;
  position: relative;
  top: 50px;
  left: 130px;
  margin: 0px auto 100px auto;
    // text-align: center;
    //#a05050
  color: #a05050;
}
.form_card{
  position: relative;
  top: 30px;
  left: 60%;
  width: 500px;
  border-right: 10px;
  border:1px solid  transparent;
  border-radius: 15px;
  box-shadow: 3px 3px 5px 5px  rgba(0,0,0,0.2);
}


</style>