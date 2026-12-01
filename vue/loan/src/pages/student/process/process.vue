<template>
  <div>
    <el-card class="box-card">
      <el-row>
        <el-col :span="12">
          <el-row>
            <el-card class="content_card" style="background-color: #fd4e49; color: #fcfdfa;">
              <div slot="header" style="text-align: center;">
                <span><b>安全预警</b></span>
              </div>
              <div v-for="item in warning" :key="item.wid">
                {{ item.content }}
                <el-divider></el-divider>
              </div>
            </el-card>
          </el-row>
          <el-row>
            <el-card class="content_card" style="background-color:#3cc;color: #fcfdfa;">
              <div slot="header" style="text-align: center;">
                <span><b>贷款流程</b></span>
              </div>
              <div v-for="item in process" :key="item.pid">
                <div>
                 {{ item.id }}  {{ item.content }}
                 <el-divider></el-divider>
                </div>
              </div>
            </el-card>
          </el-row>
        </el-col>
        <!-- <el-col :span="8">
          <el-row>
            <div style="margin-top: 80px;">
              <el-card class="content_card" style="background-color: rgb(255, 165, 0); color: #fcfdfa;">
                <div slot="header" style="text-align: center;">
                  <span><b>申请条件</b></span>
                </div>
                <div>
                  <div v-for="item in condition" :key="item.cid">
                    {{ item.content }}
                    <el-divider></el-divider>
                  </div>
                </div>
              </el-card>
            </div>
          </el-row>
        </el-col> -->
        <el-col :span="12">
          <el-row>
            <el-card class="content_card" style="background-color: #8cc0aa; color: #fcfdfa;">
              <div slot="header" style="text-align: center;">
                <span><b>附件说明</b></span>
              </div>
              <div>
                <div v-for="item in attachment" :key="item.aid">
                    {{ item.content }}
                    <el-divider></el-divider>
                  </div>
              </div>
            </el-card>
          </el-row>
          <el-row>
            <el-card class="content_card" style="background-color: #a0a5ab; color: #fcfdfa;">
              <div slot="header" style="text-align: center;">
                <span><b>其他注意事项</b></span>
              </div>
              <div>
                <div v-for="item in others" :key="item.oid">
                  <div> {{ item.content }} </div>
                  <el-divider></el-divider>
                </div>
              </div>
            </el-card>
          </el-row>
        </el-col>
      </el-row>
    </el-card>
  </div>
</template>

<script>
export default {
  data() {
    return {
      warning:[],
      process:[],
      condition:[],
      attachment:[],
      others:[],
    }
  },
  methods:{
    async load(){
      let res1 = await this.$http.get('/warning')
      let res2 = await this.$http.get('/process')
      let res3 = await this.$http.get('/condition')
      let res4 = await this.$http.get('/attachment')
      let res5 = await this.$http.get('/others')
      this.warning = res1.data
      this.process = res2.data
      this.condition = res3.data
      this.attachment = res4.data
      this.others = res5.data
    }
  },
  created(){
    this.load()
  }
}
</script>

<style lang="less" scoped>
.box-card {
  height: 100%;
  border-radius: 15px;
  margin: 15px;
  // width: 1450px;
  // text-align: center;
}

.content_card {
  border-radius: 15px;
  margin: 15px;
  font-size: 17px;
  letter-spacing: 1px;
  line-height: 22px;
}
</style>