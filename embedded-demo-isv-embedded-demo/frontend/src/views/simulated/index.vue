<template>
  <div class="button normal-font" style="padding-bottom:5px;">
    <el-button color="#426DF2" size="medium" rel="noopener noreferrer" @click="loginDataEase">登录 DataEase</el-button>
    <el-button color="#426DF2" size="medium" rel="noopener noreferrer" @click="logoutDataEase">登出 DataEase</el-button>
  </div>
  <div class="card content-box">
    <!-- 1. iframe 初始地址改为 Nginx 9081 端口 -->
    <iframe style="width: 100%; height: 100%;border: 0;" src="http://10.1.13.80:9081" />
  </div>
</template>
<script setup lang="ts" name="simulated">
import { getSimulatedToken } from "@/api/common";
const loginDataEase = function () {
  getSimulatedToken().then(result => {
    let timestamp = new Date().getTime();

    // 2. 登录后跳转的地址改为 Nginx 9081 端口
    let token = '{"c":' + timestamp + ',"e":253402300799000,"v":"\\"' + result.token + '\\""}'
    // 3. 登出 URL 改为 Nginx 9081 端口（确保登出后跳转正确）
    let custom_auth_logout_url = '{"c":' + timestamp + ',"e":253402300799000,"v":"\\"' + 'http://10.1.13.80:9081' + '\\""}'
    let exp = '{"c":' + timestamp + ',"e":253402300799000,"v":"\\"' + result.exp + '\\""}'

    localStorage.setItem("user.token", token);
    localStorage.setItem("user.exp", exp);
    localStorage.setItem("custom_auth_logout_url", custom_auth_logout_url);
    // 4. 登录后 iframe 地址改为 Nginx 9081 端口
    document.getElementsByTagName("iframe")[0].src = 'http://10.1.13.80:9081/sso/login-template.html?token=' + result.token + '&exp=' + result.exp + '&custom_auth_logout_url=' + custom_auth_logout_url ;
  })
}

const logoutDataEase = function () {

  localStorage.clear();
  document.getElementsByTagName("iframe")[0].src = 'http://10.1.13.80:9081/sso/logout-template.html' ;
}
</script>
<style scoped lang="scss">
@import "./index.scss";
</style>~
