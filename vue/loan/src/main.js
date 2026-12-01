import Vue from 'vue'
import App from './App.vue'
import './plugins/element.js'
import router from './router'
// import axios from 'axios'
import request from './utils/request'
import ElementUI from 'element-ui';
import 'element-ui/lib/theme-chalk/index.css';
import store from './store'
import vueEsign from 'vue-esign'
//import Echarts from 'echarts'



Vue.config.productionTip = false


// Vue.prototype.echarts = Echarts
// Vue.use(Echarts)
Vue.use(ElementUI,{size:"mini"});
Vue.use(vueEsign)

//在全局配置axios
// axios.defaults.baseURL = 'https://localhost:9090/'
Vue.prototype.$http=request

new Vue({
  router,
  store,
  render: h => h(App),
}).$mount('#app')
