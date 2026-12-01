<template>
  <div>
    <div style="margin: 10px 0;">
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
        <el-table-column prop="udepartment" label="学院" width="180">
        </el-table-column>
        <el-table-column prop="umajor" label="专业">
        </el-table-column>
        <el-table-column prop="ustuid" label="学号">
        </el-table-column>
        <el-table-column label="操作">
          <template slot-scope="scope">
            <el-button type="success" @click="readDetail(scope.row)" size="small">查看详情<i class="el-icon-search"
                style="margin-left: 5px;"></i>
            </el-button>
            <el-button type="primary" @click="downLoad(scope.row)" size="small">下载附件<i class="el-icon-download"
                style="margin-left: 5px;"></i>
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
      tableData: [
        {
          uid: 1,
          uname: 'zs',
          usex: '男',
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
      let res = await this.$http.get('/forms')
      this.pageDTO.ids = res.data.map(v => v.tuid)//获取已申请贷款学生的id
      this.$http.post('users/page/findByIds', this.pageDTO).then(res1 => {
        this.total = res1.data.total
        this.tableData = res1.data.records
      })
    },
    readDetail(row) {
      this.$router.push(
        {
          path:'/admin/formdetail',
          query:{
            uid:row.uid
          }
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
    downLoad(row){
      window.open('http://localhost:9090/file/'+row.uid, '_blank')
    },
    del(row){
      this.$confirm('此操作将永久删除该数据, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$http.delete('forms/' + row.uid).then(res => {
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
        this.$http.delete('families/' + row.uid)
      }).catch(() => {
        this.$message({
          type: 'info',
          message: '已取消删除'
        });
      });
    }
  }
}
</script>

<style></style>