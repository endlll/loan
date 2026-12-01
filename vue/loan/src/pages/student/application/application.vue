<template>
  <div>
    <el-card>
      <el-form :model="ruleForm" :rules="rules" ref="ruleForm1" label-width="100px" class="applyForm"
        style="background: #fcfdfa;">
        <!-- 表单第一行 -->
        <el-row>
          <el-col :span="8">
            <el-form-item label="姓名" prop="tname">
              <el-input v-model="ruleForm.tname"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="性别" prop="tsex">
              <el-select v-model="ruleForm.tsex" placeholder="请选择性别" style="width: 350px;">
                <el-option v-for="item in sexs" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="出生日期" prop="tbirthday">
              <el-date-picker v-model="ruleForm.tbirthday" type="date" placeholder="选择日期"
                style="width: 350px;"></el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <!-- 表单第二行 -->
        <el-row>
          <el-col :span="8">
            <el-form-item label="所在院系" prop="tdepartment">
              <el-input v-model="ruleForm.tdepartment"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="专业" prop="tmajor">
              <el-input v-model="ruleForm.tmajor"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="班级" prop="tclass">
              <el-input v-model="ruleForm.tclass"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <!-- 表单第三行 -->
        <el-row>
          <el-col :span="8">
            <el-form-item label="学历" prop="tdegree">
              <el-select v-model="ruleForm.tdegree" placeholder="请选择学历" style="width: 350px;">
                <el-option v-for="item in degree" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="学制" prop="tsystem">
              <el-select v-model="ruleForm.tsystem" placeholder="请选择学制" style="width: 350px;">
                <el-option v-for="item in system" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="民族" prop="tnationality">
              <el-input v-model="ruleForm.tnationality"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <!-- 表单第四行 -->
        <el-row>
          <el-col :span="8">
            <el-form-item label="籍贯" prop="torign">
              <el-input v-model="ruleForm.torign"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="政治面貌" prop="tpoliticalstatus">
              <el-select v-model="ruleForm.tpoliticalstatus" placeholder="请选择政治面貌" style="width: 350px;">
                <el-option v-for="item in politicalstatus" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="身份证号" prop="tidcard">
              <el-input v-model="ruleForm.tidcard"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <!-- 表单第五行 -->
        <el-row>
          <el-col :span="8">
            <el-form-item label="家庭地址" prop="taddress">
              <el-input v-model="ruleForm.taddress"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="邮编" prop="tzip">
              <el-input v-model="ruleForm.tzip"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="联系电话" prop="ttel">
              <el-input v-model="ruleForm.ttel"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>

      <el-form :model="family" :rules="rules" ref="ruleForm2" label-width="100px"
        style="background: #fcfdfa; padding: 0px 30px 0px 20px; box-shadow: 0 2px 0 0 rgba(0, 0, 0, 0.1); text-align: end;">
        <!-- 表单第六行（家庭成员） -->
        <el-row>
          <el-col :span="13">
            <el-button type="primary" round icon="el-icon-circle-plus-outline" @click="addNewMember"
              style="margin-bottom: 5px;">添加家庭成员</el-button>
          </el-col>
        </el-row>
        <el-row v-for="(item, index) in family.family_member" :key="item.id" class="family">
          <el-divider content-position="left">家庭成员{{ index + 1 }}</el-divider>
          <el-col :span="8">
            <el-form-item label="姓名" :prop="'family_member.' + index + '.fname'" :rules="rules.fname">
              <el-input v-model="item.fname"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="称谓" :prop="'family_member.' + index + '.fappellation'" :rules="rules.fappellation">
              <el-input v-model="item.fappellation"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="年龄" :prop="'family_member.' + index + '.fage'" :rules="rules.fage">
              <el-input v-model="item.fage"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="联系电话" :prop="'family_member.' + index + '.ftel'" :rules="rules.ftel">
              <el-input v-model="item.ftel"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="工作单位" :prop="'family_member.' + index + '.fworkplace'" :rules="rules.fworkplace">
              <el-input v-model="item.fworkplace"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="5">
            <el-button type="danger" icon="el-icon-delete" @click="deleteMember(item)">删除该项</el-button>
          </el-col>
          <el-col :span="24"><el-divider></el-divider></el-col>
        </el-row>
      </el-form>

      <el-form :model="ruleForm" :rules="rules" ref="ruleForm3" label-width="100px"
        style="background: #fcfdfa; padding: 10px 30px 0px 20px; box-shadow: 0 2px 0 0 rgba(0, 0, 0, 0.1); text-align: end;">
        <!-- 表单第七行 -->
        <el-row style="margin-top: 5px;">
          <el-col :span="8">
            <el-form-item label="人均年收入" prop="tyearincome">
              <el-input v-model="ruleForm.tyearincome">
                <template slot="append">元</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="人均月收入" prop="tmonthincome">
              <el-input v-model="ruleForm.tmonthincome">
                <template slot="append">元</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="困难生等级" prop="tdifficultlevel">
              <el-select v-model="ruleForm.tdifficultlevel" placeholder="请选择困难等级" style="width: 350px;">
                <el-option v-for="item in difficults" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <!-- 表单第八行 -->
        <el-row>
          <el-col :span="8">
            <el-form-item label="申请日期" prop="tapplicationdate">
              <el-date-picker v-model="ruleForm.tapplicationdate" type="date" placeholder="选择日期"
                style="width: 350px;"></el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="期限" prop="tdeadline">
              <el-input v-model="ruleForm.tdeadline">
                <template slot="append">个月</template>
              </el-input>
            </el-form-item>
          </el-col>
          <!-- <el-col :span="8">
            <el-form-item label="贷款到期日" prop="tmaturitydate">
              <el-input disabled v-model="ruleForm.tmaturitydate"></el-input>
            </el-form-item>
          </el-col> -->
        </el-row>
        <!-- 表单第九行 -->
        <el-row>
          <el-col :span="8">
            <el-form-item label="申请金额" prop="tapplicationamount">
              <el-input-number v-model="ruleForm.tapplicationamount" :min="1000" :max="12000" :step="1000" label="申请金额"
                style="width: 350px;"></el-input-number>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="金额大写" prop="tamountcapital">
              <el-input v-model="ruleForm.tamountcapital"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <!-- 表单第十行 -->
        <el-row>
          <el-col>
            <el-form-item label="申请理由" prop="treason">
              <el-input type="textarea" v-model="ruleForm.treason" :autosize="{ minRows: 3, maxRows: 5 }"
                placeholder="请输入申请理由"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <!-- 表单第十一行 -->
        <el-row>
          <el-form-item label="附件" prop="remark">
            <el-col :span="5" style="text-align: center;">
              <el-upload class="upload-demo" action="http://localhost:9090/file/upload" :limit="1" :data="fileData"
                :file-list="fileList">
                <el-button size="small" type="primary">点击上传</el-button>
                <div slot="tip" class="el-upload__tip">只能上传1个文件，若有多个，请打包压缩后上传</div>
              </el-upload>
            </el-col>
          </el-form-item>


        </el-row>
        <!-- 表单第十二行 -->
        <el-row>
          <el-col :span="20">
            <el-form-item label="备注" prop="remark">
              <el-row type="flex" justify="left">
                <div>1、学生在校无息助学金贷款金额在12000元额度内，申请无息助学贷款的学生要按期归还贷款，到期未归还不得再次申请。
                </div>
              </el-row>
              <el-row type="flex" justify="left">
                <div>
                  2、本人保证以上所填内容真实准确，如有弄虚作假一经查实，取消无息贷款资格。
                </div>
              </el-row>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item>
          <el-button type="primary" @click="commit">提交申请</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
export default {
  data() {
    //正则验证年龄
    let checkAge = (rule, value, callback) => {
      let reg = /^(?:[1-9][0-9]?|1[01][0-9]|120)$/
      // /^(?:[1-9][0-9]?|1[01][0-9]|120)$/; //年龄是1-120之间有效
      if (value == undefined) {
        callback([new Error("请输入年龄")]);
      } else {
        if (value) {
          if (!reg.test(value)) {
            callback([new Error("年龄输入不合法")]);
          } else {
            callback();
          }
        } else if (value.length == 0) {
          callback(new Error("请输入年龄"));
        } else {
          callback(new Error("年龄输入不合法2"));
        }
      }
    }
    let checktel = (rule, value, callback) => {
      let reg = /^((0\d{2,3}-\d{7,8})|(1[34578]\d{9}))$/
      if (value == undefined) {
        callback([new Error("请输入电话号码")]);
      } else {
        if (value && value.length > 0) {
          if (!reg.test(value)) {
            callback([new Error("电话输入不合法")]);
          } else {
            callback();
          }
        } else if (value.length == 0) {
          callback(new Error("请输入电话号码"));
        } else {
          callback(new Error("其他错误"));
        }
      }
    }
    let checkdeadline = (rule, value, callback) => {
      if (value == undefined || value == '') {
        callback(new Error("请输入期限"));
      } else if (Number(value) && value % 1 === 0 && value >= 0) {
        if (this.ruleForm.tapplicationdate != '') {
          let date = + this.ruleForm.tapplicationdate.getTime()
          let date1 = new Date(date)
          let year = date1.getFullYear()
          let month = date1.getMonth() + 1
          let day = date1.getDate()
          month = parseInt(month) + parseInt(value)
          if (month > 12) {
            year += Math.floor(month / 12)
            month = month % 12
          }
          let time = year + '-' + month + '-' + day
          this.ruleForm.tmaturitydate = time
        }
      }
      else {
        callback(new Error("请输入正整数"));
      }
    }
    let checkdeaddate = (rule, value, callback) => {
      if (!value) {
        callback(new Error("请选择申请日期"));
      } else if (this.ruleForm.tdeadline != '') {
        let date2 = new Date()
        if (Date.parse(value) > Date.parse(date2)) {
          callback(new Error("日期应不超过今天！"))
        } else {
          callback();
        }
        let date = + value.getTime()
        let date1 = new Date(date)
        let year = date1.getFullYear()
        let month = date1.getMonth() + 1
        let day = date1.getDate()
        month = parseInt(month) + parseInt(this.ruleForm.tdeadline)
        if (month > 12) {
          year += Math.floor(month / 12)
          month = month % 12
        }
        let time = year + '-' + month + '-' + day
        this.ruleForm.tmaturitydate = time
      } else {
        callback();
      }
    }
    let checknum = (rule, value, callback) => {
      if (!(Number(value) && value >= 0)) {
        callback(new Error("请输入正确的数据"));
      }
    }
    //校验日期
    let checkEndTime = (rule, value, callback) => {
      if (!value) {
        callback(new Error("请选择日期"));
      } else {
        let date = new Date()
        if (Date.parse(value) > Date.parse(date)) {
          callback(new Error("日期应不超过今天！"))
        } else {
          callback();
        }
      }
    }

    return {
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
      ruleForm: {
        tuid: 0,
        tname: 'z',//学生姓名
        tsex: '男',//性别
        tclass: '1901班',//班级
        tbirthday: '',//出生日期
        tdepartment: '信息科学与工程学院',//所在院系
        tmajor: '计算机科学与技术',//专业
        tdegree: '大学本科',//学历
        tsystem: '四年',//学制
        tnationality: '汉',//民族
        torign: '重庆市',//籍贯
        tpoliticalstatus: '共青团员',//政治面貌
        tidcard: '500000200107111115',//身份证号
        taddress: '重庆市南岸区',//家庭地址
        tzip: '400000',//邮编
        ttel: '18897314682',//联系电话
        //
        tyearincome: '70000',//家庭人均年收入
        tmonthincome: '5000',//家庭人均月收入
        tdifficultlevel: '困难',//已认定困难生等级
        tapplicationdate: '',//申请无息贷款日期
        tdeadline: '7',//期限
        tapplicationamount: '12000',//申请无息贷款金额
        tamountcapital: '壹万贰仟',//金额大写
        tmaturitydate: '',//贷款到期日
        treason: '家庭困难',//申请理由      
      },
      //家庭成员信息
      family: {
        family_member: [
          {
            fname: 'z',
            fappellation: '父亲',
            fage: 54,
            ftel: '17799338846',
            fworkplace: '重庆市南岸区'
          }
        ],
      },

      sexs: [
        {
          value: '男',
          label: '男',
        },
        {
          value: '女',
          label: '女',
        },
      ],
      degree: [
        {
          value: '大学专科',
          label: '大学专科',
        },
        {
          value: '大学本科',
          label: '大学本科',
        },
        {
          value: '硕士研究生',
          label: '硕士研究生',
        },
        {
          value: 'MBA',
          label: 'MBA',
        },
        {
          value: '博士研究生',
          label: '博士研究生',
        },
      ],
      system: [
        {
          value: '三年',
          label: '三年',
        },
        {
          value: '四年',
          label: '四年',
        },
        {
          value: '五年',
          label: '五年',
        },
      ],
      difficults: [
        {
          value: '一般困难',
          label: '一般困难',
        },
        {
          value: '困难',
          label: '困难',
        },
        {
          value: '特别困难',
          label: '特别困难',
        }
      ],
      politicalstatus: [
        {
          value: '群众',
          label: '群众',
        },
        {
          value: '无党派人士',
          label: '无党派人士',
        },
        {
          value: '民主党派',
          label: '民主党派',
        },
        {
          value: '共青团员',
          label: '共青团员',
        },
        {
          value: '中共党员（含预备党员）',
          label: '中共党员（含预备党员）',
        }
      ],
      rules: {
        fname: [
          { required: true, message: '请输入姓名', trigger: 'blur' }
        ],
        fworkplace: [
          { required: true, message: '请输入工作单位', trigger: 'blur' }
        ],
        fappellation: [
          { required: true, message: '请输入称谓', trigger: 'blur' }
        ],
        ftel: [
          { required: true, validator: checktel, trigger: 'blur' }
        ],
        fage: [
          { required: true, validator: checkAge, trigger: 'blur' }
        ],
        tname: [
          { required: true, message: '请填写姓名', trigger: 'blur' },
        ],
        tsex: [
          { required: true, message: '请选择性别', trigger: 'blur' }
        ],
        tclass: [
          { required: true, message: '请填写班级', trigger: 'blur' }
        ],
        tbirthday: [
          { type: 'date', required: true, validator: checkEndTime, trigger: 'blur' }
        ],
        tdepartment: [
          { required: true, message: '请填写所在院系', trigger: 'blur' }
        ],
        tmajor: [
          { required: true, message: '请填写专业', trigger: 'blur' }
        ],
        tdegree: [
          { required: true, message: '请填写学历', trigger: 'blur' }
        ],
        tsystem: [
          { required: true, message: '请填写学制', trigger: 'blur' }
        ],
        tnationality: [
          { required: true, message: '请填写民族', trigger: 'blur' }
        ],
        torign: [
          { required: true, message: '请填写籍贯', trigger: 'blur' }
        ],
        tpoliticalstatus: [
          { required: true, message: '请填写政治面貌', trigger: 'blur' }
        ],
        tidcard: [
          { required: true, message: '请填写身份证号', trigger: 'blur' }
        ],
        taddress: [
          { required: true, message: '请填写家庭地址', trigger: 'blur' }
        ],
        tzip: [
          { required: true, message: '请填写邮编', trigger: 'blur' }
        ],
        ttel: [
          { required: true, validator: checktel, trigger: 'blur' },
        ],
        tyearincome: [
          { required: true, validator: checknum, message: '请正确填写人均年收入', trigger: 'blur' }
        ],
        tmonthincome: [
          { required: true, validator: checknum, message: '请填写家庭人均月收入', trigger: 'blur' }
        ],
        tdifficultlevel: [
          { required: true, message: '请选择困难等级', trigger: 'blur' }
        ],
        tapplicationdate: [
          { type: 'date', required: true, validator: checkdeaddate, trigger: 'blur' }
        ],
        tdeadline: [
          { required: true, validator: checkdeadline, trigger: 'blur' }
        ],
        tapplicationamount: [
          { required: true, message: '请填写申请金额', trigger: 'blur' },
          // { min: 1000, max: 12000, message: '申请金额应在1000-12000元内！', trigger: 'blur'}
        ],
        tamountcapital: [
          { required: true, message: '请填写金额大写', trigger: 'blur' }
        ],
        // tmaturitydate: [
        //   { required: true, validator: checktel, trigger: 'blur' }
        // ],
        treason: [
          { required: true, message: '请填写申请理由', trigger: 'blur' }
        ],
      },
      fileList: [],//
      fileData: {
        uId: JSON.parse(localStorage.getItem("user")).uid
      },
    }
  },
  methods: {
    addNewMember() {
      this.family.family_member.push({
        fuid: this.user.uid,
        fname: '',//家庭成员姓名
        fappellation: '',//称谓
        fage: '',//年龄
        fworkplace: '',//工作单位
        ftel: '',//联系电话
      })
    },
    deleteMember(item) {
      var index = this.family.family_member.indexOf(item)
      if (index !== -1) {
        this.family.family_member.splice(index, 1)
      }
    },
    async commit() {
      let item = 1
      this.$refs.ruleForm1.validate((valid) => {
        if (!valid) {
          item = 0
        }
      });
      this.$refs.ruleForm2.validate((valid) => {
        if (!valid) {
          item = 0
        }
      })
      this.$refs.ruleForm3.validate((valid) => {
        if (!valid) {
          item = 0
        }
      })
      if (item) {
        this.ruleForm.tuid = this.user.uid
        this.ruleForm.tbirthday = this.handleDate(this.ruleForm.tbirthday)
        this.ruleForm.tapplicationdate = this.handleDate(this.ruleForm.tapplicationdate)
        let res = await this.$http.post('/forms', this.ruleForm)
        if (this.family.family_member.length != 0) {
          this.family.family_member.forEach(element => {
            element.fuid = this.user.uid
          });
          let res1 = await this.$http.post('/families', this.family.family_member)
          if (res.code == '200' && res1.code == '200') {
            this.$message.success('提交成功！')
            this.$router.push('/student/myapply')
          }
        } else if (res.code == '200') {
          this.$message.success('提交成功！')
          this.$router.push('/student/myapply')
        } else {
          this.$message.error('提交失败')
        }
      } else {
        this.$message.error('请完整填写表单！')
      }
    },
    handleDate(date) {//日期处理函数 将日期选择器中的数据处理成YYYY-MM-DD类型
      date = + date.getTime()
      let date1 = new Date(date)
      let time = date1.getFullYear() + '-' + (date1.getMonth() + 1) + '-' + date1.getDate()
      return time
    },
  },
  created() {
    this.$http.get('/forms/' + this.user.uid).then(res => {
      if (res.code == '200') {
        if (res.data != null) {
          this.$message.warning('您已提交申请，请勿重复申请！')
          this.$router.push('/student/myapply')
        }
      }
    })
  }
}
</script>

<style lang="less" scoped>
.applyForm {
  text-align: end;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  padding: 30px 30px 30px 20px; //上右下左
}

.family {
  // box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  border-radius: 4px;
  padding: 10px 30px 5px 0px;
}
</style>