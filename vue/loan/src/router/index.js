import Vue from 'vue'
import VueRouter from 'vue-router'

import Login from '../pages/logpage/login/login.vue'
import Register from '../pages/logpage/register/register.vue'
import Log from '../pages/logpage/logpage.vue'
import Student from '../pages/student/home.vue'
import Process from '../pages/student/process/process.vue'
import Application from '../pages/student/application/application.vue'
import Myapply from '../pages/student/myapply/myapply.vue'
import Contract from '../pages/student/contract/contrac.vue'
import School from '../pages/school/home.vue'
import Bank from '../pages/bank/home.vue'
import Admin from '../pages/admin/home.vue'
import Users from '../pages/admin/users/users.vue'

Vue.use(VueRouter)

const router=new VueRouter({
  //在这声明路由规则
  routes:[
    { path:'/',redirect:'/log' },
    { 
      path:'/log', component:Log, 
      children:[
      { path:'',component:Login },
      { path:'register', component:Register }
      ]
    },
    { 
      path:'/student', component:Student,
      children:[
        { path:'',redirect:'/student/process'},
        { path:'process',component:Process },
        { path:'application', component:Application },
        { path:'myapply', component:Myapply },
        { path:'contract', component:Contract }
      ]
    },
    { 
      path:'/school', component:School,
      children:[
        { path:'', redirect:'/school/forms' },
        { path:'forms', component: ()=> import('../pages/school/applyForms/applyForms.vue') },
        { path:'detail', component: ()=> import('../pages/school/formDetail/formDetail.vue') },
        { path:'person', component: () => import( '../pages/school/person/person.vue' )},
        { path:'password', component: ()=> import('../pages/school/password/password.vue')},
      ]
    },
    { 
      path:'/bank', component:Bank,
      children:[
        { path:'',redirect:'/bank/forms'},
        { path:'forms', component:()=> import('../pages/bank/applyForms/applyForms.vue') },
        { path:'formdetail', component: () => import( '../pages/bank/formDetail/formDetail.vue' )},
        { path:'contract', component: () => import( '../pages/bank/contract/contract.vue' )},
        { path:'contractdetail', component: () => import( '../pages/bank/contractDetail/contractDetail.vue' )},
        { path:'data', component: () => import('../pages/bank/data/data.vue')},
        { path:'person', component: () => import( '../pages/bank/person/person.vue' )},
        { path:'password', component: ()=> import('../pages/bank/password/password.vue')},
        { path:'sign', component: ()=> import('../pages/bank/sign/sign.vue')},
      ]
    },
    {
      path:'/admin', component:Admin,
      children:[
        { path:'',redirect:'/admin/users'},
        { path:'users', component:Users },
        { path:'person', component: () => import( '../pages/admin/person/person.vue' )},
        { path:'data', component: () => import('../pages/admin/data/data.vue')},
        { path: 'application', component: ()=> import('../pages/admin/application/application.vue')},
        { path: 'contract', component: ()=> import('../pages/admin/contract/contract.vue')},
        { path:'contractdetail', component: () => import( '../pages/admin/contractdetail/contractdetail.vue' )},
        { path: 'warning', component: ()=> import('../pages/admin/warning/warning.vue')},
        { path: 'condition', component: ()=> import('../pages/admin/condition/condition.vue')},
        { path: 'process', component: ()=> import('../pages/admin/process/process.vue')},
        { path: 'attachment', component: ()=> import('../pages/admin/attachment/attachment.vue')},
        { path: 'others', component: ()=> import('../pages/admin/others/others.vue')},
        { path:'formdetail', component: () => import( '../pages/admin/formDetail/formDetail.vue' )},
        { path: 'password', component: ()=> import('../pages/admin/password/password.vue')},
      ]
    }
  ]
})

router.beforeEach((to, from ,next)=>{
  // const token = localStorage.getItem("token")
  // if(to.path == '/admin/users'){
  //   if(token){
  //   next()
  // }else{
  //   next("/log")
  // }
  // }
  next()
  
  
})

export default router