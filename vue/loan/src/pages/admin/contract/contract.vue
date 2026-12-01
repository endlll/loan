<template>
  <div>
    <div style="margin: 10px 0;">
      <el-input style="width: 200px; margin: 0 5px;" suffix-icon="el-icon-search" placeholder="请输入学校"
        v-model="pageDTO.searchschool"></el-input>
        <el-input style="width: 200px; margin: 0 5px;" suffix-icon="el-icon-search" placeholder="请输入学院"
        v-model="pageDTO.searchdepartment"></el-input>
      <el-input style="width: 200px; margin: 0 5px;" suffix-icon="el-icon-search" placeholder="请输入专业"
        v-model="pageDTO.searchmajor"></el-input>
      <el-input style="width: 200px; margin: 0 5px;" suffix-icon="el-icon-search" placeholder="请输入姓名"
        v-model="pageDTO.searchname"></el-input>
      <el-button style="margin-left: 5px;" type="primary" size="medium" @click="search">搜索</el-button>
      <el-button style="margin-left: 5px;" type="warning" size="medium" @click="reset">重置</el-button>
    </div>
    <div>
      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="uname" label="姓名" width="180">
        </el-table-column>
        <el-table-column prop="usex" label="性别" width="180">
        </el-table-column>
        <el-table-column prop="uschool" label="学校" width="180">
        </el-table-column>
        <el-table-column prop="udepartment" label="学院" width="180">
        </el-table-column>
        <el-table-column prop="umajor" label="专业">
        </el-table-column>
        <el-table-column prop="ustuid" label="学号">
        </el-table-column>
        <el-table-column prop="uisapply" label="状态"
        :filters="[{ text: '合同未发放', value: 1 }, { text: '合同已发放', value: 2 }, { text: '合同已签订', value: 3 }]"
        :filter-method="filterTag">
          <template slot-scope="scope">
            <el-tag size="small" v-if="scope.row.uisapply == 1" type="warning">合同未发放</el-tag>
          <el-tag size="small" v-else-if="scope.row.uisapply == 2">合同已发放</el-tag>
          <el-tag size="small" v-else-if="scope.row.uisapply == 3" type="success">合同已签订</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" prop="uisapply">
          <template slot-scope="scope" >
            <el-button type="primary" @click="readDetail(scope.row)" size="small">查看详情<i class="el-icon-search"
                style="margin-left: 5px;" ></i>
            </el-button>
            <el-button type="danger" @click="del(scope.row)" size="small">删除<i class="el-icon-delete"
                style="margin-left: 5px;"></i>
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <div style="padding: 10px 0;">
        <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
          :current-page="pageDTO.pageNum" :page-sizes="[2, 5, 10, 20]" :page-size="pageDTO.pageSize"
          layout="total, sizes, prev, pager, next, jumper" :total="total">
        </el-pagination>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
      tableData: [
        {
          uid: 1,
          uname: 'zs',
          usex: '男',
          uschool:'',
          udepartment: '',
          umajor: '',
          ustuid: ''
        }
      ],
      total: 0,//数据总条数
      pageDTO: {
        pagenum: 1,//页数
        pagesize: 10,//页面条数
        ids: [],
        searchschool:'',
        searchdepartment: '',//
        searchmajor: '',//
        searchname: '',//
      },
      student:{},//接收所点击表格项的学生信息
    }
  },
  created() {
    this.load()
  },
  methods: {
    handleSizeChange(pageSize) {//改变页面数据条数时触发
      this.pageDTO.pagesize = pageSize
      this.load()
    },
    handleCurrentChange(pageNum) {//改变当前页数时触发
      this.pageDTO.pagenum = pageNum
      this.load()
    },
    async load() {
      let res = await this.$http.get('/forms/contract')
      console.log(res);
      this.pageDTO.ids = res.data.map(v => v.tuid)//获取已申请贷款学生的id
      this.$http.post('users/page/findByIds', this.pageDTO).then(res1 => {
        this.total = res1.data.total
        this.tableData = res1.data.records
      })
    },
    readDetail(row) {
      this.$router.push(
        {
          path:'/admin/contractdetail',
          query:{uid:row.uid}
        })
    },
    search() {
      this.load()
    },
    reset() {
      this.pageDTO.searchschool = ''
      this.pageDTO.searchdepartment = ''
      this.pageDTO.searchmajor = ''
      this.pageDTO.searchname = ''
      this.load()
     },
    async sendContract(row){
      let res = await this.$http.get('users/uaccount/'+row.uaccount)
      if(res.data.uisapply == 0){
        let res2 = await this.$http.get('users/uaccount/'+this.user.uaccount)
        if(res2.data.sign == null){
          this.$message.error('您还未完善签名！')
        }
      }
    },
    del(row){
      this.$confirm('此操作将永久删除该数据, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        await this.$http.delete('contract/' + row.uid).then(async res => {
          if (res.code === '200') {
            this.$message({
              type: 'success',
              message: '删除成功!'
            });
           await this.$http.get('users/uaccount/'+row.uaccount).then(res2 =>{
              this.student = res2.data
              console.log(this.student);
              this.student.uisapply = 0
              this.$http.put('users',this.student)
            })
            await this.$http.delete('/forms/'+row.uid)
          } else {
            this.$message({
              type: 'error',
              message: '删除失败!'
            });
          }
        })
        this.load()
      }).catch(() => {
        this.$message({
          type: 'info',
          message: '已取消删除'
        });
      });
    },
    filterTag(value, row){
      return row.uisapply === value
    }
  }
}
</script>

<style></style>