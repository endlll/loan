<template>
  <div>
    <div>
      <!-- 保存提示框 -->
      <el-dialog title="提示" :visible.sync="saveDialogVisible" width="30%" center>
        <span>确定要更新您的电子签名吗？</span>
        <span slot="footer" class="dialog-footer">
          <el-button @click="saveDialogVisible = false">取 消</el-button>
          <el-button type="primary" @click="save">确 定</el-button>
        </span>
      </el-dialog>

      <!-- 主页面 -->
      <el-card class="box-card">
        <div slot="header" class="clearfix">
          <span>您的签名</span>
          <el-button style="float: right; padding: 3px 0; font-size: 18px;" type="text" @click="showupdate"
            v-if="user.sign != null">更新签名</el-button>
        </div>

        <!-- 更新签名时 -->
        <div v-if="isupdate">
          <div style="text-align: center;">
            <el-row>
              <el-col :span="11">
                <el-row>
                  <span class="text item">原签名</span>
                </el-row>
                <el-row>
                  <img :src="user.sign" class="show-img">
                </el-row>
              </el-col>
              <el-col :span="2" style="position:relative; top: 50px;">
                <h1>===></h1>
              </el-col>
              <el-col :span="11">
                <el-row>
                  <span class="text item">新签名</span>
                </el-row>
                <el-row>
                  <img :src="resultImg" class="show-img">
                </el-row>
              </el-col>
            </el-row>
            <div style="text-align: center;">
              <el-button type="primary" style="margin-right: 100px;" @click="cancel">取 消</el-button>
              <el-button type="primary" @click="saveDialogVisible = true">保 存</el-button>
            </div>
          </div>
        </div>

        <!-- 只显示原签名 -->
        <div v-else>
          <div v-if="user.sign == null">
            <el-empty :image-size="200">
            <el-button type="primary" @click="esignshow = true">创建签名</el-button>
          </el-empty>
          </div>
          <div style="text-align: center;" v-else>
            <img :src="user.sign" class="show-img">
          </div>

          
        </div>
      </el-card>

      <!-- 画板 -->
      <el-card class="qianming-container" body-style="padding:0px" v-if="esignshow">
        <div slot="header" class="clearfix">
          <span>请在下方书写电子签名</span>
          <el-button style="float: right; padding: 3px 0; font-size: 18px;" type="text"
            @click="esignshow = false">关闭画板</el-button>
        </div>
        <vue-esign ref="esign" :isCrop="isCrop" :width="600" :height="300" :lineWidth="lineWidth" :lineColor="lineColor"
          :bgColor.sync="bgColor"></vue-esign>
        <div class="contro-container">
          <el-button type="danger" @click="handleReset">清空画板</el-button>
          <el-button type="primary" @click="handleGenerate">生成图片</el-button>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
      lineWidth: 6,
      lineColor: '#000000',
      bgColor: '',
      resultImg: '',
      isCrop: false,
      esignshow: false,//签名画板
      isupdate: false,//是否显示更新签名画面
      saveDialogVisible: false,//保存提示框
    }
  },
  methods: {
    //清空画板..
    handleReset() {
      this.$refs.esign.reset();
      this.resultImg = ''
    },
    //生成签名图片..
    handleGenerate() {
      this.$refs.esign.generate().then(res => {
        this.resultImg = res
        this.isupdate = true
        console.log(res);
      })
    },
    async load() {
      let res = await this.$http.get('/users/uaccount/' + this.user.uaccount)
      this.user = res.data
    },
    //显示更新页面
    showupdate() {
      this.esignshow = true
      this.isupdate = true
    },
    //取消更新操作
    cancel() {
      this.esignshow = false
      this.isupdate = false
      this.handleReset()
    },
    //保存新签名
    async save() {
      this.user.sign = this.resultImg
      let res = await this.$http.put('users', this.user)
      this.saveDialogVisible = false
      this.esignshow = false
      this.isupdate = false
      this.handleReset()
    }
  },
  created() {
    this.load()
  }
}
</script>

<style lang="less" scoped>
button {
  height: 40px;
}

.show-img {
  width: 400px;
  height: 200px;
  border: 1px solid #b6c1cc;
}

.show-info {
  width: 400px;
  height: 200px;
  font-size: 24px;
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
}

.contro-container {
  width: 600px;
  height: 50px;
  display: flex;
  flex-direction: row;
  align-items: center;
  justify-content: space-around;
  background-color: #D3D3D3;
  position: absolute;
  bottom: 25px;
}

.qianming-container {
  width: 600px;
  height: 400px;
  margin: 5px auto;
  padding-bottom: 5px;
  // position: relative;
}

.text {
  font-size: 18px;
  text-align: center;
}

.item {
  margin-bottom: 18px;
}

.clearfix:before,
.clearfix:after {
  display: table;
  content: "";
}

.clearfix:after {
  clear: both
}

.clearfix {
  text-align: center;
  font-size: 20px;
}

.box-card {
  width: 95%;
  margin-left: 2.5%;
  margin-top: 20px;
}
</style>