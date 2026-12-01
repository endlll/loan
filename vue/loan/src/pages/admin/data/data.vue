<template>
  <div>
    <div style="margin: 10px;">
      <h1 style="display: inline-block; margin-right: 10px;">请选择要查看的数据年份:</h1>
      <el-select v-model="year" placeholder="请选择年份" style="display: inline-block;" @change="load">
        <el-option v-for="item in years" :key="item.value" :label="item.label" :value="item.value">
        </el-option>
      </el-select>
    </div>
    <el-row :gutter="10" style="margin-bottom: 40px;">
      <el-col :span="6">
        <el-card>
          <div style="color: #409EFE;"><i class="el-icon-user-solid"></i>用户总数</div>
          <div style="padding: 10px 0; text-align: center; font-weight: bold;">{{ totaluser }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <div style="color: #409EFE;"><i class="el-icon-user-solid"></i>贷款申请总数</div>
          <div style="padding: 10px 0; text-align: center; font-weight: bold;">{{ totalapplicant }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <div style="color: #409EFE;"><i class="el-icon-user-solid"></i>合同总数</div>
          <div style="padding: 10px 0; text-align: center; font-weight: bold;">{{ totalcontract }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <div style="color: #409EFE;"><i class="el-icon-user-solid"></i>贷款金额（单位：万元）</div>
          <div style="padding: 10px 0; text-align: center; font-weight: bold;">{{ totalamount }}</div>
        </el-card>
      </el-col>
    </el-row>
    <el-row>
      <el-col :span="12">
        <el-card>
          <div id="main" style="width: 600px;height:400px;"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card style=" margin-left: 20px;">
          <div id="pie" style="width: 600px;height:400px;"></div>
        </el-card>
      </el-col>
    </el-row>
    <el-row>
      <el-col :span="24">
        <el-card style="margin-top: 20px;">
          <div id="line" style="width: 100%;height:400px;"></div>
        </el-card>
      </el-col>
    </el-row>


  </div>
</template>

<script>
import * as echarts from 'echarts';
import moment from 'moment';

export default {
  data() {
    return {
      year: '2023',
      years: [
        {
          value: '2023',
          label: '2023'
        },
        {
          value: '2022',
          label: '2022'
        },
      ],
      option: {
        title: {
          text: '',
          left: 'center'
        },
        xAxis: {
          type: 'category',
          data: [],
          axisLabel: {
            interval: 0,
          },
        },
        yAxis: {
          type: 'value'
        },
        series: [
          {
            data: [],
            type: 'bar'
          },

        ],
        tooltip: {
          trigger: 'axis', //坐标轴触发，主要在柱状图，折线图等会使用类目轴的图表中使用
          axisPointer: {// 坐标轴指示器，坐标轴触发有效
            type: 'shadow' // 默认为直线，可选为：'line' | 'shadow'
          }
        }
      },
      option2: {
        title: {
          text: '2023年合同签订情况',
          left: 'center'
        },
        xAxis: {
          type: 'category',
          data: [],
          axisLabel: {
            interval: 0,
          },
        },
        yAxis: {
          type: 'value'
        },
        series: [
          // {
          //   data: [],
          //   type: 'bar'
          // },
          {
            data: [],
            type: 'line'
          }
        ],
        tooltip: {
          trigger: 'axis', //坐标轴触发，主要在柱状图，折线图等会使用类目轴的图表中使用
          axisPointer: {// 坐标轴指示器，坐标轴触发有效
            type: 'shadow' // 默认为直线，可选为：'line' | 'shadow'
          }
        }
      },
      options: {
        title: {
          text: '合同数据概览',
          left: 'center'
        },
        tooltip: {
          trigger: 'item'
        },
        legend: {
          orient: 'vertical',
          left: 'left'
        },
        series: [
          {
            // name: 'Access From',
            type: 'pie',
            radius: '70%',
            data: [
              { value: 1048, name: 'Search Engine' },
              { value: 735, name: 'Direct' },
              { value: 580, name: 'Email' },
              { value: 484, name: 'Union Ads' },
              { value: 300, name: 'Video Ads' }
            ],
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
          }
        ]
      },
      totaluser: 100,//用户总数
      totalapplicant: 0,//申请人总数
      totalcontract: 0,//合同数
      totalamount: 0,//合同涉及总金额
    }
  },
  methods: {
    async load() {
      console.log(this.year);
      this.totalamount = 0
      this.totalapplicant = 0
      this.totalcontract = 0
      let res = await this.$http.get('users')
      let res2 = await this.$http.get('forms')
      let res3 = await this.$http.get('contract')
      this.totaluser = res.data.length
      //申请总人数
      for(let item of res2.data){
        let date = moment(item.tapplicationdate)
          if(date.year() == this.year)
            this.totalapplicant ++
      }
      //合同总数
      for(let item of res2.data){
        if(item.tbankdate != null){
          let date = moment(item.tbankdate)
          if(date.year() == this.year)
            this.totalcontract ++
        }
        
      }
      //贷款总额
      for (let item of res3.data) {
        if(item.studate != null){
          let date = moment(item.studate)
          if(date.year() == this.year)
            this.totalamount += item.amount
        }
        
      }
      this.totalamount = this.totalamount / 10000

      this.option.title.text = this.year + '年贷款申请概览'
      this.options.title.text = this.year + '合同数据概览'
      this.option2.title.text = this.year + '合同签订情况'
      this.$http.get('/echarts/bank/bar/' + this.year).then(res => {
        this.option.xAxis.data = res.data.x
        this.option.series[0].data = res.data.y
        //柱状图
        var chartDom = document.getElementById('main');
        var myChart = echarts.init(chartDom);
        myChart.setOption(this.option);
      })

      //折线图
    this.$http.get('/echarts/bank/line/'+this.year).then(res => {
      this.option2.xAxis.data = res.data.x
      this.option2.series[0].data = res.data.y
      var chartDom = document.getElementById('line');
      var myChart = echarts.init(chartDom);
      myChart.setOption(this.option2);
    })

      //饼图
      this.$http.get('/echarts/bank/pie/' + this.year).then(res => {
        var chartDoms = document.getElementById('pie');
        var myCharts = echarts.init(chartDoms);
        this.options.series[0].data = res.data
        myCharts.setOption(this.options);
      })
    }
  },
  created() {
    this.load()
  },
}
</script>

<style></style>