<template>
  <div>
    <!-- 合同内容 -->
    <div class="content">
      <el-empty description="无内容" v-if="formData == {}"></el-empty>
      <el-card v-else>
        <div slot="header" class="clearfix">
          <span><b>国家助学贷款合同</b></span>
        </div>
        <div>
          <el-form :model="formData" :rules="rules" style="padding: 10px;" ref="formData">
            <el-form-item>
              <div class="innerContent">
                <!-- 助学借字()第号
                <br> -->
                借款人(甲方)(学生家长或法定监护人)
                <br>
                贷款人(乙方)(经办银行)
                <br>
                为维护各方利益，明确责任，恪守信用，根据国家有关法律法规和国家助学贷款政策规定，经甲、乙双方协商—致，订立本合同。
              </div>
            </el-form-item>
            <el-form-item>
              <div>
                <b style="font-size: 20px;">第一条 贷款金额</b>
                <div class="innerContent">
                  贷款金额人民币 <b style="text-decoration: underline;">&emsp;{{ applyform.tamountcapital }}&emsp;</b> (大写)元整，
                  人民币 <b style="text-decoration: underline;">&emsp;{{ applyform.tapplicationamount }}&emsp;</b> (小写)元整。
                </div>
              </div>
            </el-form-item>
            <el-form-item>
              <div>
                <b style="font-size: 20px;">第二条 贷款用途</b>
                <div class="innerContent">
                  本合同项下的贷款只用于学生在校期间，为完成学业所需的基本费用，主要包括学费和住宿费。
                </div>

              </div>
            </el-form-item>
            <el-form-item>
              <div>
                <b style="font-size: 20px;">第三条 贷款期限</b>
                <div class="innerContent">
                  自 <b style="text-decoration: underline;"> &emsp;{{ applyform.tapplicationdate }}&emsp;</b>
                  至 <b style="text-decoration: underline;"> &emsp;{{ applyform.tmaturitydate }}&emsp;</b> 止。
                  如有变动，以借款凭证记载为准。借款凭证为本合同的组成部分，与本合同具有同等法律效力。
                </div>

              </div>
            </el-form-item>
            <el-form-item>
              <b style="font-size: 20px;">第四条 贷款的发放与款项划付</b>
              <div class="innerContent">
                本合同项下的贷款款项自乙方在本借款合同上签字之日起，15个工作日内发放，并将款项向甲方指定的账户划付。
              </div>
            </el-form-item>
            <el-row v-if="student.uisapply != 3">
              <el-col :span="8">
                <el-form-item prop="name">
                  <div class="innerContent">
                    甲方指定的账户户名:<div style="text-decoration: underline; display: inline-block;">
                  &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;
                </div>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item prop="account">
                  <div class="innerContent">
                    账号:
                    <div style="text-decoration: underline; display: inline-block;">
                  &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;
                </div>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item prop="bank">
                  <div class="innerContent">
                    开户行:
                    <div style="text-decoration: underline; display: inline-block;">
                  &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;
                </div>
                  </div>
                </el-form-item>
              </el-col>
            </el-row>
            <el-form-item v-else>
              <div class="innerContent">
                甲方指定的账户户名: <div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;&emsp;&emsp;&emsp;{{ formData.name }}&emsp;&emsp;&emsp;&emsp;&emsp;
                    </div>
                ，
                账号:<div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;&emsp;&emsp;&emsp;{{ formData.account }}&emsp;&emsp;&emsp;&emsp;&emsp;
                    </div>
                ，
                开户行:<div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;&emsp;&emsp;&emsp;{{ formData.bank }}&emsp;&emsp;&emsp;&emsp;&emsp;
                    </div>
              </div>
            </el-form-item>
            <el-form-item>
              <div class="innerContent">
                本合同项下的贷款款项由乙方负责按学年分次发放。新学年学生再次用款时，由甲方持本人身份证和个人印章直接到乙方处填写借款凭证，办理贷款手续，并签署《辽宁省农村信用社国家助学贷款划款委托授权书》后，由乙方按照有关规定划款。但是，甲方不得提前申请使用下一学年的生源地国家助学贷款。
                高校在收到乙方汇划的款项后，按借款用途分别设立学费和住宿费分户账册，由高校按照合同约定用途安排使用。
              </div>
            </el-form-item>
            <el-form-item>
              <div>
                <b style="font-size: 20px;">第五条 贷款偿还</b>
                <div class="innerContent">
                  一、甲方积极履行贷款本息的还款义务。当甲方未按照与乙方签订的还款协议约定的期限、数额及时归还贷款本息时，乙方对其违约还款金额计收罚息。
                  <br>
                  二、乙方应允许甲方有条件时提前还贷，并按实际使用的期间计算利息，不加收除应付利息之外的其他任何费用。
                  <br>
                  三、学生对本合同项下的贷款本息承担连带责任。
                  <br>
                  四、学生毕业后，由甲方全额偿还贷款利息，还本付息可以采取多种方式。当学生毕业后继续攻读学位时，要及时向乙方提供连续攻读学位的书面证明，乙方应为其办理展期手续，财政部门继续按在校生实施贴息。
                  <br>
                  五、乙方应允许甲方根据学生的就业和收入水平，自主选择毕业后24个月内的任何一个月起开始偿还贷款本金。
                </div>

              </div>
            </el-form-item>
            <el-form-item>
              <div>
                <b style="font-size: 20px;">第六条 合同变更</b>
                <div class="innerContent">
                  除以下情况外，本合同规定的各方的权利和义务在合同期内保持不变。
                  <br>
                  一、甲方自愿终止合同:学生在校期间，乙方允许甲方自愿提出终止贷款发放;有终止贷款发放意向时，甲方应通过高校向乙方提出书面申请;
                  <br>
                  二、学生转学:学生转学时，必须由乙方与待转入学校的相应经办农村信用社办理贷款的债务划转手续后，或者在甲方还清贷款本息后，高校方可为其办理转学手续;
                  <br>
                  三、学生发生休学、退学、出国、被开除学籍等情况，高校应及时通知乙方，乙方有权按合同约定采取停止发放尚未发放的贷款、提前收回贷款本息等措施。
                </div>

              </div>
            </el-form-item>
            <el-form-item>
              <div>
                <b style="font-size: 20px;">第七条 甲方承诺</b>
                <div class="innerContent">
                  一、按照本合同约定清偿贷款本息;
                  <br>
                  二、甲方应在乙方开立个人还款账户，保证在每次还款日前足额存入当期应还款额，由乙方直接从账户中扣收;如甲方账户存款额不足扣收时，乙方有权从甲方在乙方或其他银行开立的其他账户中划收;
                  <br>
                  三、甲方如未按期偿还贷款本息，应如实提供乙方要求的资料(包括对外所欠款项、新发生大额借款等)，并配合乙方调查、审查和检查与借款有关的个人经济收入、开支等情况;
                  <br>
                  四、如实提供本合同要求的有关情况。
                </div>

              </div>
            </el-form-item>
            <el-form-item>
              <div>
                <b style="font-size: 20px;">第八条 乙方承诺</b>
                <div class="innerContent">
                  一、按合同约定按期足额发放贷款;
                  <br>
                  二、对甲方和学生的职业性质或变化情况、经济收入、开支等情况给予保密。但因甲方未按期还款，乙方为催收贷款而必须依本合同约定予以公布的情况除外。
                </div>

              </div>
            </el-form-item>
            <el-form-item>
              <div>
                <b style="font-size: 20px;">第九条 违约责任</b>
                <div class="innerContent">
                  一、甲方违约责任:
                  <br>
                  (一)未按合同约定的期限归还贷款的，乙方作为逾期贷款处理，在借款合同载明的贷款利率水平上加收百分之的利息，并依法采取其他的经济制裁措施;
                  <br>
                  (二)违反本合同第八条规定的义务的，乙方可以停止发放贷款，并提前收回已发放的部分或全部贷款;
                  <br>
                  (三)按还款协议进入还款期后，连续拖欠还款超过一年且不与乙方主动联系办理有关手续的，乙方和省国家助学贷款管理中心有权在新闻媒体和网站上公布甲方及其学生的姓名、公民身份号码、毕业学校及违约行为等信息;
                  <br>
                  (四)因甲方违约致使乙方采取诉讼方式实现债权的，甲方应承担乙方为此支付的诉讼费及其他实现债权的费用。
                  <br><br>
                  二、乙方违约责任
                  <br>
                  (一)乙方违反本合同第九条第1款规定给甲方造成损失的，应根据违约数额和延期天数，按逾期贷款计息的有关规定计收罚金;
                  <br>
                  (二)乙方违反本合同第九条第2款规定给甲方造成损失的，应承担─切法律责任。
                </div>

              </div>
            </el-form-item>
            <el-form-item>
              <div>
                <b style="font-size: 20px;">第十条 纠纷解决</b>
                <div class="innerContent">
                  与本合同有关的一切纠纷应通过协商解决。如果协商开始后60天仍无法达成一致意见，任何一方都可向乙方所在地人民法院申请诉讼。诉讼裁决对各方均具有约束力。除另有裁决外，诉讼费由败诉方负担。在裁决期间，除正在进行裁决部分外，合同其他部分应继续执行。
                </div>

              </div>
            </el-form-item>
            <el-form-item>
              <div>
                <b style="font-size: 20px;">第十一条 合同生效与其他约定</b>
                <div class="innerContent">
                  一、本合同未尽事宜，各方可以签订补充协议。补充协议与本合同具有同等法律效力。
                  <br>
                  二、本合同经各方签章后生效。
                  <br>
                  三、本合同一式份，甲、乙双方各执一份，效力相同。
                </div>

              </div>
            </el-form-item>
            <el-row v-if="student.uisapply != 3">
              <el-col :span="7">
                <el-form-item prop="">
                  <div class="innerContent">
                    甲方(签章):
                    <div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;
                    </div>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="7">
                <el-form-item prop="">
                  <div class="innerContent">
                    身份证号:
                    <div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;</div>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="7">
                <el-form-item prop="">
                  <div class="innerContent">
                    通讯地址:
                    <div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;
                    </div>
                  </div>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row v-else>
              <el-col :span="7">
                <el-form-item prop="resultImg">
                  <div class="innerContent">
                    <div style="display: inline-block;position: relative; bottom: 40px;">
                      甲方(签章):
                    </div>
                    <img :src="formData.stusign" alt="" style="width: 200px; height: 100px;">
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="7">
                <el-form-item prop="idcard">
                  <div class="innerContent" style="position: relative;top: 40px;">
                    身份证号:
                    <div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;{{ formData.idcard }}&emsp;&emsp;
                    </div>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item prop="stuaddress">
                  <div class="innerContent" style="position: relative;top: 40px;">
                    通讯地址:
                    <div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;{{ formData.stuaddress }}&emsp;&emsp;
                    </div>
                  </div>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row v-if="student.uisapply != 3">
              <el-col :span="7">
                <el-form-item prop="">
                  <div class="innerContent">
                    邮政编码:
                    <div style="text-decoration: underline; display: inline-block;" v-if="formData.stuzip == null">
                      &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;</div>
                    <el-input class="myinput" v-model="formData.stuzip" style="width: 200px;" disabled v-else />
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="7">
                <el-form-item prop="">
                  <div class="innerContent">
                    联系电话:
                    <div style="text-decoration: underline; display: inline-block;" v-if="formData.stutel == null">
                      &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;</div>
                    <el-input class="myinput" v-model="formData.stutel" style="width: 200px;" disabled v-else />
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="7">
                <el-form-item prop="">
                  <div class="innerContent">
                    签约日期:
                    <div style="text-decoration: underline; display: inline-block;" v-if="formData.studate == null">
                      &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;
                    </div>
                    <el-date-picker v-model="formData.studate" type="date" placeholder="选择日期" disabled
                      v-else></el-date-picker>
                  </div>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row v-else>
              <el-col :span="7">
                <el-form-item prop="stuzip">
                  <div class="innerContent">
                    邮政编码:<div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;&emsp;&emsp;{{ formData.stuzip }}&emsp;&emsp;&emsp;&emsp;
                    </div>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="7">
                <el-form-item prop="stutel">
                  <div class="innerContent">
                    联系电话:
                    <div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;&emsp;{{ formData.stutel }}&emsp;&emsp;&emsp;
                    </div>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="7">
                <el-form-item prop="studate">
                  <div class="innerContent">
                    签约日期: 
                    <div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;&emsp;&emsp;&emsp;{{ formData.studate }}&emsp;&emsp;&emsp;&emsp;&emsp;
                    </div>
                  </div>
                </el-form-item>
              </el-col>
            </el-row>
            <el-divider></el-divider>
            <el-row v-if="student.uisapply != 1">
              <el-col :span="12">
                <el-form-item prop="">
                  <div class="innerContent">
                    <div style="display: inline-block;position: relative; bottom: 40px;">
                      法定代表人或授权代理人(签章)
                    </div>
                    <img :src="formData.banksign" alt="" v-if="formData.banksign != ''"
                      style="width: 200px; height: 100px;">
                    <img :src="user.sign" alt="" v-else style="width: 200px; height: 100px;">
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="10">
                <el-form-item prop="bankaddress">
                  <div class="innerContent" style="position: relative;top: 40px;">
                    注册地址: <el-input class="myinput" v-model="formData.bankaddress" style="width: 300px;" v-if="student.uisapply != 3 && student.uisapply != 2"/>
                    <div style="text-decoration: underline; display: inline-block;" v-else>
                      &emsp;&emsp;&emsp;&emsp;{{ formData.bankaddress }}&emsp;&emsp;&emsp;&emsp;
                    </div>
                  </div>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row v-else>
              <el-col :span="12">
                <el-form-item prop="">
                  <div class="innerContent">
                      法定代表人或授权代理人(签章)
                    <div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;
                    </div>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="10">
                <el-form-item prop="bankaddress">
                  <div class="innerContent">
                    注册地址:
                     <div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;
                    </div>
                  </div>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row v-if="student.uisapply != 1">
              <el-col :span="7">
                <el-form-item prop="bankzip">
                  <div class="innerContent">
                    邮政编码:<el-input class="myinput" v-model="formData.bankzip" style="width: 300px;" v-if="student.uisapply != 3 && student.uisapply != 2"/>
                    <div style="text-decoration: underline; display: inline-block;" v-else>
                      &emsp;&emsp;&emsp;&emsp;{{ formData.bankzip }}&emsp;&emsp;&emsp;&emsp;
                    </div>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="7">
                <el-form-item prop="banktel">
                  <div class="innerContent">
                    联系电话:
                    <el-input class="myinput" v-model="formData.banktel" style="width: 300px;" v-if="student.uisapply != 3 && student.uisapply != 2"/>
                    <div style="text-decoration: underline; display: inline-block;" v-else>
                      &emsp;&emsp;&emsp;&emsp;{{ formData.banktel }}&emsp;&emsp;&emsp;&emsp;
                    </div>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="7">
                <el-form-item prop="bankdate">
                  <div class="innerContent">
                    签约日期： 
                    <el-date-picker v-model="formData.bankdate" type="date" placeholder="选择日期" v-if="student.uisapply != 3 && student.uisapply != 2"></el-date-picker>
                    <div style="text-decoration: underline; display: inline-block;" v-else>
                      &emsp;&emsp;&emsp;&emsp;{{ formData.bankdate }}&emsp;&emsp;&emsp;&emsp;
                    </div>
                    
                  </div>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row v-else>
              <el-col :span="7">
                <el-form-item prop="bankzip">
                  <div class="innerContent">
                    邮政编码:
                    <div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;
                    </div>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="7">
                <el-form-item prop="banktel">
                  <div class="innerContent">
                    联系电话:
                    <div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;
                    </div>
                  </div>
                </el-form-item>
              </el-col>
              <el-col :span="7">
                <el-form-item prop="bankdate">
                  <div class="innerContent">
                    签约日期： 
                    <div style="text-decoration: underline; display: inline-block;">
                      &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;
                    </div>
                    
                  </div>
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Qianming',
  data() {
    return {
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
      student: {},//学生对象
      lineWidth: 6,
      lineColor: '#000000',
      bgColor: '',
      resultImg: '',
      isCrop: false,
      formData: {},//表单合同内容
      applyform: {},//申请表
      rules: {
        bankaddress: [
          { required: true, message: ' ', trigger: 'blur' },
        ],
        bankzip: [
          { required: true, message: ' ', trigger: 'blur' },
        ],
        banktel: [
          { required: true, message: ' ', trigger: 'blur' },
        ],
        bankdate: [
          { required: true, message: ' ', trigger: 'blur' },
        ],
      },//表单校验规则
      auditContent: '合同已发放，等待学生签订!',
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
        console.log(res);
      })
    },
    async load() {
      let res = await this.$http.get('/users/uaccount/' + this.user.uaccount)//银行人员
      let res2 = await this.$http.get('/users/' + this.$route.query.uid)//学生
      let res3 = await this.$http.get('/forms/' + this.$route.query.uid)//学生申请表
      let res4 = await this.$http.get('/contract/'+this.$route.query.uid)
      console.log(res4);
      this.user = res.data
      this.student = res2.data
      this.applyform = res3.data
      if (res4.data != null) {
        this.isdisable = true
        this.formData = res4.data
      } else {
        this.formData.banksign = ''
      }
      console.log('this is ' + this.formData.banksign);
      if (res2.data.uisapply == '2') {
        this.auditContent = '合同已发放，等待学生签订!'
      } else if (res2.data.uisapply == '3') {
        this.auditContent = '合同已签订!'
      }
    },
    save() {
      this.$refs.formData.validate(async (valid) => {
        if (valid) {
          this.formData.stuid = this.$route.query.uid
          this.formData.bankid = this.user.uid
          this.formData.banksign = this.user.sign
          this.formData.bankdate = this.handleDate(this.formData.bankdate)
          this.formData.amount = this.applyform.tapplicationamount
          let res = await this.$http.post('/contract', this.formData)//添加合同
          if (res.code == '200') {
            this.$message.success('合同发放成功！')
            this.student.uisapply = 2
            let res2 = await this.$http.put('users', this.student)
            this.load()
          }
        } else {
          this.$message.error('请填写完表单内容！')
        }
      });

      this.saveDialogVisible = false

      // let res = await this.$http.post('/contract')
    },
    handleDate(date) {//日期处理函数 将日期选择器中的数据处理成YYYY-MM-DD类型
      date = + date.getTime()
      let date1 = new Date(date)
      let time = date1.getFullYear() + '-' + (date1.getMonth() + 1) + '-' + date1.getDate()
      return time
    },
  },
  created() {
    this.load()
  }
}
</script> 

<style scoped lang="less">
.innerContent {
  font-size: 18px;
}

.myinput {
  /deep/ .el-input__inner {
    border-radius: 0px;
    border-top-width: 0px;
    border-left-width: 0px;
    border-right-width: 0px;
    border-bottom-width: 1px;
    text-align: center;
    // display: inline;
  }
}

.content {
  background-color: white;
  height: 85vh;
}

button {
  height: 40px;
}

.show-img {
  width: 400px;
  height: 200px;
  border: 1px solid #123456;
}

.show-info {
  width: 400px;
  height: 200px;
  font-size: 24px;
  display: flex;
  align-items: center;
  justify-content: center;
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
  // bottom: 25px;
  // margin-bottom: 25px;
}

.qianming-container {
  width: 600px;
  height: 350px;
  margin: 5px auto;
  padding-bottom: 5px;
  position: relative;
}

.text {
  font-size: 14px;
}

.item {
  margin-bottom: 18px;
}


.clearfix {
  text-align: center;
  font-size: 20px;
}

.box-card {
  width: 95%;
  margin-left: 2.5%;
  margin-top: 20px;
}</style>