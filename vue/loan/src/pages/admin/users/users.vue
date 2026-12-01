<template>
  <div>
    <div style="margin: 10px 0;">
      <el-input style="width: 200px;" suffix-icon="el-icon-search" placeholder="请输入姓名" v-model="searchName"></el-input>
      <el-button style="margin-left: 5px;" type="primary" size="medium" @click="search">搜索</el-button>
      <el-button style="margin-left: 5px;" type="warning" size="medium" @click="reset">重置</el-button>
    </div>
    <div style="margin: 10px 0;">
      <el-button type="success" @click="handleAdd" size="mini">新增 <i class="el-icon-circle-plus-outline"></i></el-button>
      <el-button type="danger" @click="delBatch" size="mini">批量删除 <i class="el-icon-delete"></i></el-button>
      <el-upload class="upload-demo" action="http://localhost:9090/users/import" style="display: inline-block; margin: 0 5px;"
      :show-file-list="false" accept="'xlsx'" :on-success="handleExcelImportSuccess">
        <el-button type="primary" size="mini">导入 <i class="el-icon-bottom"></i></el-button>
      </el-upload>
      <el-button type="primary" size="mini" @click="exp">导出 <i class="el-icon-top"></i></el-button>
    </div>
    <el-table :data="tableData" border stripe @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55">
      </el-table-column>
      <el-table-column prop="uname" label="姓名" width="140">
      </el-table-column>
      <el-table-column prop="uaccount" label="账号" width="120">
      </el-table-column>
      <el-table-column prop="uidentity" label="身份">
      </el-table-column>
      <el-table-column prop="usex" label="性别">
      </el-table-column>
      <el-table-column prop="utel" label="联系电话">
      </el-table-column>
      <el-table-column label="操作">
        <template slot-scope="scope">
          <el-button type="success" @click="handleEdit(scope.row)" size="small">编辑<i class="el-icon-edit"
              style="margin-left: 5px;"></i></el-button>
          <el-button type="danger" @click="handleDelete(scope.row.uid)" size="small">删除<i class="el-icon-delete"
              style="margin-left: 5px;"></i></el-button>
        </template>
      </el-table-column>
    </el-table>
    <div style="padding: 10px 0;">
      <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange" :current-page="pageNum"
        :page-sizes="[2, 5, 10, 20]" :page-size="pageSize" layout="total, sizes, prev, pager, next, jumper"
        :total="total">
      </el-pagination>
    </div>

    <!-- 用户表单 -->
    <el-dialog title="用户信息" :visible.sync="userDialogFormVisible" center width="30%">
      <el-form :model="userForm" :rules="rules" style="position: relative; left: 8%;">
        <div style="text-align: center; margin: 10px 0;">
          <!-- <el-upload class="avatar-uploader" action="http://localhost:9090/file/upload/avatar" :show-file-list="false"
            :data="fileData" :on-success="handleAvatarSuccess" :before-upload="beforupload">
            <img v-if="userForm.avatar" :src="userForm.avatar" class="avatar">
            <i v-else class="el-icon-plus avatar-uploader-icon"></i>
          </el-upload> -->
        </div>
        <el-form-item label="姓名" prop="uname">
          <label slot="label"><b>姓&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;名:</b></label>
          <el-input v-model="userForm.uname" autocomplete="on" style="width: 350px;"></el-input>
        </el-form-item>
        <el-form-item label="账号" prop="uaccount">
          <label slot="label"><b>账&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;号:</b></label>
          <el-input v-model="userForm.uaccount" autocomplete="off" style="width: 350px;"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="upassword">
          <label slot="label"><b>密&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;码:</b></label>
          <el-input v-model="userForm.upassword" autocomplete="off" style="width: 350px;"></el-input>
        </el-form-item>
        <el-form-item label="身份" prop="uidentity">
          <label slot="label"><b>身&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;份:</b></label>
          <el-select v-model="userForm.uidentity" placeholder="请选择身份" style="width: 350px;">
            <el-option v-for="item in identities" :key="item.value" :label="item.label" :value="item.value">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="性别">
          <label slot="label"><b>&nbsp;&nbsp;性&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;别:</b></label>
          <el-select v-model="userForm.usex" placeholder="请选择性别" style="width: 350px;">
            <el-option v-for="item in sexs" :key="item.value" :label="item.label" :value="item.value">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="联系电话">
          <label slot="label"><b>&nbsp;&nbsp;联系电话:</b></label>
          <el-input v-model="userForm.utel" autocomplete="off" style="width: 350px;"></el-input>
        </el-form-item>
        <el-form-item label="学校">
          <label slot="label"><b>&nbsp;&nbsp;学&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;校:</b></label>
          <el-input v-model="userForm.uschool" autocomplete="off" style="width: 350px;"></el-input>
        </el-form-item>
        <el-form-item label="学院">
          <label slot="label"><b>&nbsp;&nbsp;学&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;院:</b></label>
          <el-input v-model="userForm.udepartment" autocomplete="off" style="width: 350px;"></el-input>
        </el-form-item>
        <el-form-item label="专业">
          <label slot="label"><b>&nbsp;&nbsp;专&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;业:</b></label>
          <el-input v-model="userForm.umajor" autocomplete="off" style="width: 350px;"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancelEdit">取 消</el-button>
        <el-button type="primary" @click="submit">保 存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  data() {
    return {
      tableData: [],
      total: 0,//数据总条数
      pageNum: 1,//页数
      pageSize: 10,//页面条数
      multipleSelection: [],//多选框
      userForm: {},//用户信息表单
      userDialogFormVisible: false,//用户信息对话框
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
      identities: [//身份选择
        {
          value: '学生',
          label: '学生'
        },
        {
          value: '学校',
          label: '学校'
        },
        {
          value: '银行',
          label: '银行'
        },
        {
          value: '管理员',
          label: '管理员'
        },
      ],
      formLabelWidth: '120px',
      searchName: '',//搜索输入框
      rules:{
        uname:[
          {required: true, message: '请输入姓名', trigger: 'blur'}
        ],
        uaccount:[
          {required: true, message: '账号', trigger: 'blur'}
        ],
        upassword:[
          {required: true, message: '请输入密码', trigger: 'blur'}
        ],
        uidentity:[
          {required: true, message: '请选择身份', trigger: 'blur'}
        ],
      },
      // fileData: {
      //   uId: 0
      // },
    }
  },
  created() {
    this.load()
  },
  methods: {
    handleSizeChange(pageSize) {//改变页面数据条数时触发
      this.pageSize = pageSize
      this.load()
    },
    handleCurrentChange(pageNum) {//改变当前页数时触发
      this.pageNum = pageNum
      this.load()
    },
    load() {//加载页面
      this.$http.get('users/page', {
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize
        }
      }).then(res => {
        this.total = res.data.total
        this.tableData = res.data.records
      })
    },
    handleEdit(row) {//点击编辑按钮
      this.userForm = row
      this.userDialogFormVisible = true
    },
    handleDelete(uid) {//点击删除按钮
      this.$confirm('此操作将永久删除该数据, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$http.delete('users/' + uid).then(res => {
          if (res.code === '200') {
            this.$message({
              type: 'success',
              message: '删除成功!'
            });
            this.load()
          } else {
            this.$message({
              type: 'error',
              message: '删除失败!'
            });
          }
        })
      }).catch(() => {
        this.$message({
          type: 'info',
          message: '已取消删除'
        });
      });
    },
    handleSelectionChange(val) {//多选内容变化时
      this.multipleSelection = val
    },
    handleAdd() {//新增按钮
      this.userForm = {}
      this.userDialogFormVisible = true
    },
    delBatch() {//批量删除按钮
      let ids = this.multipleSelection.map(v => v.uid)//让multipleSelection中的对象数组变为其id的数组
      if (ids.length != 0) {
        this.$confirm('此操作将永久删除所选中数据, 是否继续?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          console.log(ids);
          this.$http.delete('users/del/batch', { data: ids }).then(res => {
            if (res.code === '200') {
              this.$message({
                type: 'success',
                message: '删除成功!'
              });
              this.load()
            } else {
              this.$message({
                type: 'error',
                message: '删除失败!'
              });
            }
          })
        }).catch(() => {
          this.$message({
            type: 'info',
            message: '已取消删除'
          });
        });
      } else {
        this.$message({
          type: 'info',
          message: '未选中任何数据'
        });
      }
    },
    submit() {//提交表单
      if (this.userForm.uid != null) {
        this.$http.put('users', this.userForm).then(res => {
          if (res.code === '200') {
            this.$message({
              type: 'success',
              message: '编辑成功!'
            });
            this.load()
            this.userDialogFormVisible = false
          } else {
            this.$message({
              type: 'error',
              message: '编辑失败!'
            });
          }
        })
      } else {
        this.$http.post('users', this.userForm).then(res => {
          if (res.code === '200') {
            this.$message({
              type: 'success',
              message: '添加成功!'
            });
            this.load()
            this.userDialogFormVisible = false
          } else {
            this.$message({
              type: 'error',
              message: '添加失败!'
            });
          }
        })
      }
    },
    cancelEdit() {//取消编辑时
      this.userDialogFormVisible = false
      this.userForm = {}
    },
    search() {//根据姓名模糊搜索
      this.$http.get('users/page', {
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          uName: this.searchName
        }
      }).then(res => {
        this.total = res.data.total
        this.tableData = res.data.records
      })
    },
    reset() {//重置
      this.searchName = ''
      this.load()
    },
    exp() {//导出
      window.open("http://localhost:9090/users/export")
    },
    handleExcelImportSuccess(){
      this.$message.success("导入成功！")
      this.load()
    },
    // handleAvatarSuccess(res) {
    //   this.userForm.avatar = res
    // },
    // beforupload(){
    //   this.fileData.uId = this.userForm.uid
    //   return true
    // }
  },
}
</script>

<style></style>