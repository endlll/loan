<template>
  <div class="content_box">
    <div>
      <div v-if="detailshow">
        <el-card>
          <el-descriptions class="margin-top" title="基本信息" :column="3" border>
            <template slot="extra">
              <el-button type="primary" size="small" @click="handleupdate" v-if="useButton">修改申请信息</el-button>
            </template>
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
          <el-descriptions v-for="(item, index) in family.familyMember" :key="item.fid" :column="3" border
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

          <el-steps :active="active" finish-status="success" style="margin: 15px;" align-center>
            <el-step title="步骤 1" icon="el-icon-edit" description="学生提交申请"></el-step>
            <el-step title="步骤 2" icon="el-icon-document" :description="description2"></el-step>
            <el-step title="步骤 3" icon="el-icon-document" :description="description3"></el-step>
            <el-step title="步骤 4" icon="el-icon-notebook-2" :description="description4"></el-step>
          </el-steps>
        </el-card>
      </div>


      <div v-if="updateshow">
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
                <el-input v-model="ruleForm.tdegree"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="学制" prop="tsystem">
                <el-input v-model="ruleForm.tsystem"></el-input>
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
                <el-input v-model="ruleForm.tpoliticalstatus"></el-input>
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
          <el-row v-for="(item, index) in family.familyMember" :key="item.id" class="family">
            <el-divider content-position="left">家庭成员{{ index + 1 }}</el-divider>
            <el-col :span="8">
              <el-form-item label="姓名" :prop="'familyMember.' + index + '.fname'" :rules="rules.fname">
                <el-input v-model="item.fname"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="称谓" :prop="'familyMember.' + index + '.fappellation'" :rules="rules.fappellation">
                <el-input v-model="item.fappellation"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <!-- <el-form-item label="年龄" :prop="`familyMember.${index}.fage`" :rules="rules.fage"> -->
              <el-form-item label="年龄" :prop="'familyMember.' + index + '.fage'" :rules="rules.fage">
                <el-input v-model="item.fage"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="联系电话" :prop="'familyMember.' + index + '.ftel'" :rules="rules.ftel">
                <el-input v-model="item.ftel"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="工作单位" :prop="'familyMember.' + index + '.fworkplace'" :rules="rules.fworkplace">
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
          style="background: #fcfdfa; padding: 10px 30px 0px 20px; box-shadow: 0 2px 0 0 rgba(0, 0, 0, 0.1); text-align:end">
          <!-- 表单第七行 -->
          <el-row style="margin-top: 5px;">
            <el-col :span="8">
              <el-form-item label="人均年收入" prop="tyearincome">
                <el-input v-model="ruleForm.tyearincome"><template slot="append">元</template></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="人均月收入" prop="tmonthincome">
                <el-input v-model="ruleForm.tmonthincome"><template slot="append">元</template></el-input>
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
            <el-button type="info" @click="handleupdate">取&nbsp;&nbsp;&nbsp;&nbsp;消</el-button>
            <el-button type="primary" @click="commit">保&nbsp;&nbsp;&nbsp;&nbsp;存</el-button>
          </el-form-item>
        </el-form>

      </div>
    </div>

  </div>
</template>

<script>
export default {
  data() {
    //正则验证年龄
    let checkAge = (rule, value, callback) => {
      let reg = /^(?:[1-9][0-9]?|1[01][0-9]|120)$/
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
      },
      //家庭成员信息
      family: {
        familyMember: [],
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
          // { min: 3, max: 5, message: '长度在 3 到 5 个字符', trigger: 'blur' }
        ],
        tsex: [
          { required: true, message: '请选择性别', trigger: 'blur' }
        ],
        tclass: [
          { required: true, message: '请填写班级', trigger: 'blur' }
        ],
        tbirthday: [
          { required: true, validator: checkEndTime, trigger: 'blur' }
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
          // { min: 11, max: 11, message: '长度应为11个字符', trigger: 'blur' }
        ],
        tyearincome: [
          { required: true, validator:checknum, message: '请填写家庭人均年收入', trigger: 'blur' }
        ],
        tmonthincome: [
          { required: true, validator:checknum, message: '请填写家庭人均月收入', trigger: 'blur' }
        ],
        tdifficultlevel: [
          { required: true, message: '请选择困难等级', trigger: 'blur' }
        ],
        tapplicationdate: [
          { required: true,  validator: checkEndTime, trigger: 'blur' }
        ],
        tdeadline: [
          { required: true, message: '请填写期限', trigger: 'blur' }
        ],
        tapplicationamount: [
          { required: true, message: '请填写申请金额', trigger: 'blur' },
          // { min: 1000, max: 12000, message: '申请金额应在1000-12000元内！', trigger: 'blur'}
        ],
        tamountcapital: [
          { required: true, message: '请填写金额大写', trigger: 'blur' }
        ],
        treason: [
          { required: true, message: '请填写申请理由', trigger: 'blur' }
        ],
      },
      // 进度条提示信息
      description2: '等待审核',
      description3: '等待审核',
      description4: '签订合同',
      //进度条激活项
      active: 0,
      updateshow: false,//修改页
      detailshow: true,//详情页
      fileList: [],//文件显示列表
      fileData: {
        uId: JSON.parse(localStorage.getItem("user")).uid
      },
      useButton: false,//修改按钮是否可用
      ftest:[{
            fuid: 0,
            fname: '',//家庭成员姓名
            fappellation: '',//称谓
            fage: '',//年龄
            fworkplace: '',//工作单位
            ftel: '',//联系电话
          }]
    }
  },
  methods: {
    async load() {
      let res1 = await this.$http.get('/forms/' + this.user.uid)
      if (res1.code == '600') {
        this.$message.warning('您还未申请贷款，请先申请！')
        this.$router.push('/student/application')
      }
      let res2 = await this.$http.get('/families/' + this.user.uid)
      let res3 = await this.$http.get('/users/uaccount/' + this.user.uaccount)
      this.ruleForm = res1.data
      this.family.familyMember = res2.data
      if (res3.data.uisapply == 3) {
        this.active = 4
        this.description2 = '学校审核已通过'
        this.description3 = '银行审核已通过'
        this.description4 = '合同已签订'
      } else {
        if (res1.data.tbankopinion == 1) {
          this.active = 3
          this.description2 = '学校审核已通过'
          this.description3 = '银行审核已通过'
        } else if (res1.data.tbankopinion == 2) {
          this.useButton = true
          this.active = 2
          this.description2 = '学校审核已通过'
          this.description3 = '申请已被银行驳回，请修改申请信息！'
        } else {
          this.description3 = '等待银行审核'
          if (res1.data.tschoolopinion == 1) {
            this.active = 2
            this.description2 = '学校审核已通过'
          } else if (res1.data.tschoolopinion == 2) {
            this.useButton = true
            this.active = 1
            this.description2 = '申请已被学校驳回，请修改申请信息！'
          } else {
            this.active = 1
            this.useButton = true
            this.description2 = '等待学校审核'
            this.description3 = '等待银行审核'
          }
        }
      }
    },
    handleupdate() {
      this.detailshow = !this.detailshow
      this.updateshow = !this.updateshow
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
        this.ruleForm.tschoolopinion = 0
        this.ruleForm.tbankopinion = 0
        if (typeof this.ruleForm.tbirthday != 'string')
          this.ruleForm.tbirthday = this.handleDate(this.ruleForm.tbirthday)
        if (typeof this.ruleForm.tapplicationdate != 'string')
          this.ruleForm.tapplicationdate = this.handleDate(this.ruleForm.tapplicationdate)
        let res = await this.$http.post('/forms', this.ruleForm)
        if (this.family.familyMember.length != 0) {
          this.family.familyMember.forEach(element => {
            element.fuid = this.user.uid
          });
          let res1 = await this.$http.post('/families', this.family.familyMember)
          if (res.code == '200' && res1.code == '200') {
            this.$message.success('提交成功！')
            this.handleupdate()
            this.load()
          } else {
            this.$message.error('提交失败')
          }
        } else {
          this.ftest[0].fuid = this.user.uid
          console.log(this.ftest);
          let res2 = await this.$http.post('/families', this.ftest)
          if (res2.code == '200') {
            this.$message.success('提交成功！')
            this.handleupdate()
            this.load()
          } else {
            this.$message.error('提交失败')
          }
        }
      } else {
        this.$message.error('请完整填写表单！')
      }
      // this.$refs.ruleForm.validate(async (valid) => {
      //   if (valid) {


      //     let res = await this.$http.post('/forms', this.ruleForm)
      //     // if (this.familyMember != []) {
      //       if (this.family.familyMember != []) {
      //       // let res1 = await this.$http.post('/families', this.familyMember)
      //       let res1 = await this.$http.post('/families', this.family.familyMember)
      //       if (res.code == '200' && res1.code == '200') {
      //         this.$message.success('提交成功！')
      //         this.handleupdate()
      //         this.load()
      //       }
      //     } else {
      //       this.$message.success('提交成功！')
      //       this.handleupdate()
      //       this.load()
      //     }
      //   } else {
      //     this.$message.error('请完整填写表单！')
      //   }
      // });

    },
    handleDate(date) {//日期处理函数 将日期选择器中的数据处理成YYYY-MM-DD类型
      date = + date.getTime()
      let date1 = new Date(date)
      let time = date1.getFullYear() + '-' + (date1.getMonth() + 1) + '-' + date1.getDate()
      return time
    },
    addNewMember() {
      this.family.familyMember.push({
        fuid: this.user.uid,
        fname: '',//家庭成员姓名
        fappellation: '',//称谓
        fage: '',//年龄
        fworkplace: '',//工作单位
        ftel: '',//联系电话
      })
    },
    deleteMember(item) {
      var index = this.family.familyMember.indexOf(item)
      if (index !== -1) {
        this.family.familyMember.splice(index, 1)
      }
    },
  },
  created() {
    this.load()
  }
}
</script>

<style scoped lang="less">
.content_box {
  background: #fcfdfa;
  padding: 20px;
  /* height: 85vh; */
}

.applyForm {
  text-align: end;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  padding: 30px 30px 30px 20px;
}

.family {
  // box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  border-radius: 4px;
  padding: 10px 30px 5px 0px;
}
</style>