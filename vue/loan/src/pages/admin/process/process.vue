<template>
  <div>
    <div>
      <div style="margin: 10px 0;">
        <el-button type="success" @click="handleAdd" size="mini">新增 <i
            class="el-icon-circle-plus-outline"></i></el-button>
        <el-button type="danger" @click="delBatch" size="mini">批量删除 <i class="el-icon-delete"></i></el-button>
        <!-- <el-upload class="upload-demo" action="http://localhost:9090/users/import"
        style="display: inline-block; margin: 0 5px;" :show-file-list="false" accept="'xlsx'"
        :on-success="handleExcelImportSuccess">
        <el-button type="primary" size="mini">导入 <i class="el-icon-bottom"></i></el-button>
      </el-upload>
      <el-button type="primary" size="mini" @click="exp">导出 <i class="el-icon-top"></i></el-button> -->
      </div>
      <el-table :data="tableData" border stripe @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55">
        </el-table-column>
        <el-table-column prop="pid" label="序号" width="140">
        </el-table-column>
        <el-table-column prop="content" label="内容">
        </el-table-column>
        <el-table-column label="操作" width="220">
          <template slot-scope="scope">
            <el-button type="success" @click="handleEdit(scope.row)" size="small">编辑<i class="el-icon-edit"
                style="margin-left: 5px;"></i></el-button>
            <el-button type="danger" @click="handleDelete(scope.row.pid)" size="small">删除<i class="el-icon-delete"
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
    </div>

    <div>
      <!-- 编辑显示框 -->
      <div>
        <el-dialog title="请输入内容" :visible.sync="dialogshow" center>
          <el-input type="textarea" :rows="10" placeholder="请输入内容" v-model="editbox.content">
          </el-input>
          <span slot="footer" class="dialog-footer">
            <el-button @click="cancel">取 消</el-button>
            <el-button type="primary" @click="save">保 存</el-button>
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
      tableData: [],
      total: 0,//数据总条数
      pageNum: 1,//页数
      pageSize: 10,//页面条数
      multipleSelection: [],//多选框
      dialogshow: false,
      editbox: {
        pid: '',
        content: ''//编辑显示框的文本域内容
      },
    }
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
    async load() {
      let res = await this.$http.get('/process/page',
        {
          params: {
            pageNum: this.pageNum,
            pageSize: this.pageSize
          }
        })
      this.total = res.data.total
      this.tableData = res.data.records
    },
    handleSelectionChange(val) {//多选内容变化时
      this.multipleSelection = val
    },
    handleAdd() {
      this.reset()
      this.dialogshow = true
    },
    delBatch() {
      let ids = this.multipleSelection.map(v => v.pid)//让multipleSelection中的对象数组变为其id的数组
      if (ids.length != 0) {
        this.$confirm('此操作将永久删除所选中数据, 是否继续?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(async () => {
          await this.$http.delete('process/del/batch', { data: ids }).then(res => {
            if (res.code === '200') {
              this.$message({
                type: 'success',
                message: '删除成功!'
              });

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
      } else {
        this.$message({
          type: 'info',
          message: '未选中任何数据'
        });
      }
    },
    handleEdit(row) {//点击编辑按钮时
      this.editbox.pid = row.pid
      this.editbox.content = row.content
      this.dialogshow = true
    },
    async save() {//编辑完成后保存
      let res = await this.$http.post('process', this.editbox)
      if (res.code == '200') {
        this.$message.success('保存成功！')
      }
      this.dialogshow = false
      this.reset()
      this.load()
    },
    cancel() {//取消编辑
      this.dialogshow = false
      this.reset()
    },
    reset() {//重置编辑对话框
      this.editbox.pid = ''
      this.editbox.content = ''
    },
    handleDelete(id) {//点击删除按钮
      this.$confirm('此操作将永久删除该数据, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        await this.$http.delete('process/' + id).then(res => {
          if (res.code === '200') {
            this.$message({
              type: 'success',
              message: '删除成功!'
            });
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
  },
  created() {
    this.load()
  }
}
</script>

<style></style>