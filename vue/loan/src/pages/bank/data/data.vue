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
      <el-col :span="8">
        <el-card>
          <div style="color: #409EFE;"><i class="el-icon-user-solid"></i> {{ year }} 申请总人数</div>
          <div style="padding: 10px 0; text-align: center; font-weight: bold;">{{ totaluser }}</div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <div style="color: #409EFE;"><i class="el-icon-user-solid"></i> {{ year }} 合同总数</div>
          <div style="padding: 10px 0; text-align: center; font-weight: bold;">{{ totalcontract }}</div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <div style="color: #409EFE;"><i class="el-icon-user-solid"></i> {{ year }} 贷款总额（单位：万元）</div>
          <div style="padding: 10px 0; text-align: center; font-weight: bold;">{{ totalamount }}</div>
        </el-card>
      </el-col>
      <!--<el-col :span="6">
        <el-card>4</el-card>
      </el-col> -->
    </el-row>
    <el-row>
      <el-col :span="12">
        <el-card>
          <div id="main" style="width: 600px;height:400px;">
          </div>
        </el-card>

      </el-col>
      <el-col :span="12">
        <el-card style="margin-left: 20px;">
          <div id="pie" style="width: 600px;height:400px;"></div>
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
      //柱状图及折线图数据
      option: {
        title: {
          text: '',
          left: 'center'
        },
        xAxis: {//x轴
          type: 'category',
          data: [],
          axisLabel: {
            interval: 0,
          },
        },
        yAxis: {//y轴
          type: 'value'
        },
        series: [//数据
          {
            data: [],
            type: 'bar'
          },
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
        },
      },
      //饼图数据
      options: {
        title: {
          text: '合同数据概览',
          // subtext: 'Fake Data',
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
            name: 'Access From',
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
      totaluser: 0,//申请总人数
      totalcontract: 0,//合同总数
      totalamount: 0,//申请总金额
    }
  },
  methods: {
    async load() {
      this.totalamount = 0
      this.totaluser = 0
      this.totalcontract = 0
      let res = await this.$http.get('forms')
      let res2 = await this.$http.get('contract')
      //申请总人数
      for(let item of res.data){
        // console.log(item);
        // console.log(this.totaluser);
        let date = moment(item.tapplicationdate)
        // console.log(date.year());
          if(date.year() == this.year)
            this.totaluser ++
      }
      //合同总数
      for(let item of res.data){
        if(item.tbankdate != null){
          let date = moment(item.tbankdate)
          if(date.year() == this.year)
          {
            console.log(item.tname);
            console.log(item.tbankdate);
            console.log(date.year());
            this.totalcontract ++
          }
            
        }
        
      }
      //贷款总额
      for (let item of res2.data) {
        if(item.studate != null){
          let date = moment(item.studate)
          if(date.year() == this.year)
            this.totalamount += item.amount
        }
        
      }
      this.totalamount = this.totalamount / 10000

      this.option.title.text = this.year + '年贷款申请概览'
      this.options.title.text = this.year + '合同数据概览'
      this.$http.get('/echarts/bank/bar/' + this.year).then(res => {
        this.option.xAxis.data = res.data.x
        this.option.series[0].data = res.data.y
        this.option.series[1].data = res.data.y
        //柱状图
        var chartDom = document.getElementById('main');
        var myChart = echarts.init(chartDom);
        myChart.setOption(this.option);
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