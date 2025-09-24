<!--
   1、DIV 嵌入需要引用嵌入式 JS，一般可以在 index.html 里进行引用.
   2、定义一个 DIV 容器，并且设置好宽高。
   3、调用嵌入式 Token 生成接口，获取嵌入式 Token。
   4、获取仪表板 ID。
   5、创建 DataEaseBi 对象，传入相应参数，渲染 DIV 容器，完成嵌入。
-->
<template>
  <div class="card content-box">
    <div style="width: 100%; height: 100%" id="div-dashboard-designer-view"></div>
  </div>
</template>
<script setup lang="ts" name="dashboardDesigner">

import {getToken} from "@/api/common";
//仪表板 ID
let dvId = "1152606092308647936";
//DataEase 访问地址
let baseUrl = "http://10.1.13.80:9080/";

getToken().then(result => {
  const dataease = new DataEaseBi("DashboardEditor", {
    baseUrl: baseUrl,
    token: result,
    resourceId: dvId,
    opt: "create"
  });

  dataease.initialize({container: "#div-dashboard-designer-view"});

})
</script>
<style scoped lang="scss">
@import "index";
</style>
@/api/hook
