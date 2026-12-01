module.exports={
  devServer:{
    port: 3000,
    open: true,//自动打开浏览器
    proxy:'http://localhost:9090'
  }
}