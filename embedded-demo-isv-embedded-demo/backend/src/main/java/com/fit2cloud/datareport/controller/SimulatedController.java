package com.fit2cloud.datareport.controller;

import com.alibaba.fastjson.JSON;
import com.fit2cloud.datareport.dto.SimulatedTokenDTO;
import com.fit2cloud.datareport.util.HttpUtil;
import com.fit2cloud.datareport.util.RsdUtil;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class SimulatedController {

    /**
     * 填写DataEase的访问地址
     */
    private static final String dataeaseEndpoint = "http://10.1.13.80:9081";
    /**
     * 密钥获取
     */
    private static final String keyPath = "/de2api/dekey";
    /**
     * token 获取
     */
    private static final String tokenPath = "/de2api/login/localLogin";

    /**
     * 模拟登陆要使用的用户
     */
    private static final String USERNAME = "admin";
    /**
     * 模拟登陆用户密码
     */
    private static final String PASSWORD = "Fit1234..";

    private static final String PK_SEPARATOR = "-pk_separator-";

    @GetMapping("/simulated/token")
    public SimulatedTokenDTO getToken() throws Exception {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Accept", "application/json;charset=UTF-8");

        String publicKey = RsdUtil.getDataEaseKey(HttpUtil.request(headers, "GET", "", dataeaseEndpoint + keyPath).toString(), PK_SEPARATOR);
        String username = RsdUtil.encrypt(USERNAME, RsdUtil.getPublicKey(publicKey));
        String password = RsdUtil.encrypt(PASSWORD, RsdUtil.getPublicKey(publicKey));

        String body = "{\n" +
                "  \"name\": \"" + username + "\",\n" +
                "  \"pwd\": \"" + password + "\"\n" +
                "}";
        String token = HttpUtil.request(headers, "POST", body, dataeaseEndpoint + tokenPath).toString();
        return JSON.parseObject(token, SimulatedTokenDTO.class);
    }

    // 省略包名及其他可能的 imports
//    @RequestMapping(value = "/front-login", method = RequestMethod.GET)
//    public String toDataEaseLogin(HttpServletResponse response) throws Exception {
//        SimulatedTokenDTO result = getToken();
//        String token = result.getToken();
//        String exp = result.getExp();
//
//        // 跳转地址和登出URL均使用Nginx的9081端口
//        String redirectUrl = "redirect:" + "http://10.1.13.80:9081" +
//                "/sso/login-template.html?token=" + token +
//                "&exp=" + exp +
//                "&logout_url=" + "http://10.1.13.80:9081/";
//        return redirectUrl;
//    }


}

