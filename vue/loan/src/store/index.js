import Vue from 'vue'
import Vuex from 'vuex'

Vue.use(Vuex)

const store = new Vuex.Store({
  state:{
    username:'',
    selected:'/student/process'
  },
  mutations: {
    setselect(state,payload){
      state.selected = payload.amount
    }
  }
})

export default store