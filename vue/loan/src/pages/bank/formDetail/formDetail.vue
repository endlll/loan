<template>
  <div>
    <div class="content_box">
      <div>
        <el-card style="background: #fcfdfa; padding: 20px;">
          <el-descriptions class="margin-top" title="基本信息" :column="3" border>
            <el-descriptions-item>
              <template slot="label">
                姓名
              </template>
              {{ ruleForm.tname }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                性别
              </template>
              {{ ruleForm.tsex }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                出生日期
              </template>
              {{ ruleForm.tbirthday }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                所在院系
              </template>
              {{ ruleForm.tdepartment }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                专业
              </template>
              {{ ruleForm.tmajor }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                班级
              </template>
              {{ ruleForm.tclass }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                学历
              </template>
              {{ ruleForm.tdegree }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                学制
              </template>
              {{ ruleForm.tsystem }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                民族
              </template>
              {{ ruleForm.tnationality }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                籍贯
              </template>
              {{ ruleForm.torign }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                政治面貌
              </template>
              {{ ruleForm.tpoliticalstatus }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                身份证号
              </template>
              {{ ruleForm.tidcard }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                家庭地址
              </template>
              {{ ruleForm.taddress }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                邮编
              </template>
              {{ ruleForm.tzip }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                联系电话
              </template>
              {{ ruleForm.ttel }}
            </el-descriptions-item>
          </el-descriptions>
          <!-- 家庭成员 -->
          <el-descriptions v-for="(item, index) in familyMember" :key="item.fid" :column="3" border
            style="margin-top: 15px;">
            <template slot="title">
              家庭成员{{ index + 1 }}
            </template>
            <el-descriptions-item>
              <template slot="label">
                姓名
              </template>
              {{ item.fname }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                称谓
              </template>
              {{ item.fappellation }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                年龄
              </template>
              {{ item.fage }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                联系电话
              </template>
              {{ item.ftel }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                工作单位
              </template>
              {{ item.fworkplace }}
            </el-descriptions-item>
          </el-descriptions>

          <el-descriptions :column="3" border title="申请信息" style="margin-top: 15px;">
            <el-descriptions-item>
              <template slot="label">
                人均年收入
              </template>
              {{ ruleForm.tyearincome }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                人均月收入
              </template>
              {{ ruleForm.tmonthincome }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                困难生等级
              </template>
              {{ ruleForm.tdifficultlevel }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                申请日期
              </template>
              {{ ruleForm.tapplicationdate }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                期限
              </template>
              {{ ruleForm.tdeadline }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                申请金额
              </template>
              {{ ruleForm.tapplicationamount }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                金额大写
              </template>
              {{ ruleForm.tamountcapital }}
            </el-descriptions-item>
            <el-descriptions-item>
              <template slot="label">
                贷款到期日
              </template>
              {{ ruleForm.tmaturitydate }}
            </el-descriptions-item>
          </el-descriptions>
          <el-descriptions border>
            <el-descriptions-item>
              <template slot="label">
                申请理由
              </template>
              {{ ruleForm.treason }}
            </el-descriptions-item>
          </el-descriptions>

          <div style="margin: 20px; float: right;" v-if="buttonShow">
            <el-button type="primary" @click="agreevisible = true">同意申请</el-button>
            <el-button type="warning" @click="rejectvisible = true">驳回申请</el-button>
          </div>
          <div style="margin: 20px; text-align: center;" v-if="!buttonShow">
            <el-card>
              <div>
                {{ auditContent }}
              </div>
            </el-card>
          </div>
        </el-card>
      </div>

      <!-- 确认提示框 -->
      <div>
        <el-dialog title="提示" :visible.sync="agreevisible" width="30%" center>
          <span>确定同意该申请吗</span>
          <span slot="footer" class="dialog-footer">
            <el-button @click="agreevisible = false">取 消</el-button>
            <el-button type="primary" @click="agree">确 定</el-button>
          </span>
        </el-dialog>

        <el-dialog title="提示" :visible.sync="rejectvisible" width="30%" center>
          <span>确定驳回该申请吗</span>
          <span slot="footer" class="dialog-footer">
            <el-button @click="rejectvisible = false">取 消</el-button>
            <el-button type="primary" @click="reject">确 定</el-button>
          </span>
        </el-dialog>
      </div>

    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      user:localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
      student:{},
      ruleForm: {},
      familyMember: [],
      agreevisible: false,
      rejectvisible: false,
      buttonShow:true,//审核按钮
      auditContent:'22',//操作后的提示内容
    }
  },
  methods: {
    async load() {
      let res1 = await this.$http.get('/forms/' + this.$route.query.uid)
      let res2 = await this.$http.get('/families/' + this.$route.query.uid)
      let res3 = await this.$http.get('/users/uaccount/'+this.user.uaccount)
      let res4 = await this.$http.get('/users/'+this.$route.query.uid)
      if(res1.data.tbankopinion == 1){
        this.buttonShow = !this.buttonShow
        this.auditContent = '您已通过该申请！'
      }else if(res1.data.tbankopinion == 2){
        this.buttonShow = !this.buttonShow
        this.auditContent = '您已驳回该申请！'
      }
      this.ruleForm = res1.data
      this.familyMember = res2.data
      this.user = res3.data
      this.student = res4.data
    },
    async agree() {
      let date = + new Date().getTime()
      let date1 = new Date(date)
      let time = date1.getFullYear() + '-' + (date1.getMonth()+1) + '-' + date1.getDate()
      let res = await this.$http.put('/forms',{
          tid:this.ruleForm.tid,
          topinion:"1",
          name:this.user.uname,
          identity:this.user.uidentity,
          date:time
      })
      if(res.code == '200'){
        this.$message.success('操作成功！')
        this.student.uisapply = 1
      }
      console.log(this.user);
      await this.$http.put('users',this.student)
      this.agreevisible = false
      this.load()
    },
    async reject() {
      let date = + new Date().getTime()
      let date1 = new Date(date)
      let time = date1.getFullYear() + '-' + (date1.getMonth()+1) + '-' + date1.getDate()
      let res = await this.$http.put('/forms',{
          tid:this.ruleForm.tid,
          topinion:"2",
          name:this.user.uname,
          identity:this.user.uidentity,
          date:time
      })
      if(res.code == '200'){
        this.$message.success('操作成功！')
      }
      this.rejectvisible = false
      this.load()
    }
  },
  created() {
    this.load()
  }
}
</script>

<style></style>