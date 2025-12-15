package com.example.controller;

import com.example.Serivce.UserSerivce;
import com.example.bean.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


public class LoginController {
    @Autowired
    private  UserSerivce userSerivce;

    //Portal
    @RequestMapping("/")
    public String portal() {
        return "login";
    }

    //用於處理GET請求，顯示登入頁面
    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public String showLoginFrom(){
        return "login"; //返回登入頁面的試圖名稱(login.jsp)
    }

    @RequestMapping(value = "/checkAccount", method = RequestMethod.GET)
    @ResponseBody
    public String checkAccount(@RequestParam String uaccount) {
        User user = userSerivce.getUserByAccount(uaccount);
        if (user != null) {
            return "Acccount Exist!";
        } else {
            return "Account can Use!";
        }
    }

    //用於處理POST請求，驗證用戶名和密碼
    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public String processLogin(Model model, @RequestParam String uaccount, @RequestParam String upwd){
        // 这里可以添加验证逻辑，检查用户名和密码是否正确
        // 如果验证成功，可以重定向到用户的主页或其他页面
        // 如果验证失败，可以返回登录页面并显示错误消息
        String md5upwd = DigestUtils.md5DigestAsHex(upwd.getBytes());
        User user = userSerivce.getUserByAccount(uaccount);
        if(user != null && user.getUpwd().equals(md5upwd)){
            //登入成功
            String umail = user.getUmail();
            model.addAttribute("uaccount", uaccount);
            model.addAttribute("umail", umail);
            return "home";
        }else {
            //登入失敗
            model.addAttribute("error", "Invalid username or password.");
            return "login";
        }




        // 示例：假设用户名和密码都是 "admin"
//        if ("admin".equals(uaccount) && "password".equals(upwd)) {
//            // 登录成功，重定向到主页
//            return "home";
//        } else {
//            // 登录失败，返回登录页面并显示错误消息
//            model.addAttribute("error", "Invalid username or password.");
//            return "login";
//        }
    }
    //處理登入請求的方法
}
