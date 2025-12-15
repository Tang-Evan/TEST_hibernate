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


public class RegisterController {
    @Autowired
    private UserSerivce userSerivce;

    //用於處理GET請求，顯示登入頁面
    @RequestMapping(value = "/register", method = RequestMethod.GET)
    public String showRegisterFrom(){
        return "register"; //返回登入頁面的試圖名稱(register.jsp)
    }

    //用於處理POST請求，驗證用戶名和密碼
    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public String processRegister(Model model, @RequestParam String uaccount, @RequestParam String upwd, @RequestParam String umail){
        //已存在用戶判斷
        User existingUser = userSerivce.getUserByAccount(uaccount);
        if(existingUser != null){
            model.addAttribute("error", "Username already exists!");
            return "register";
        }

        // 创建一个 User 对象并设置属性
        String md5upwd = DigestUtils.md5DigestAsHex(upwd.getBytes());
        User user = new User();
        user.setUaccount(uaccount);
        user.setUpwd(md5upwd);
        user.setUmail(umail);

        // 调用 userDao.RegisterUser(user) 方法
        boolean registrationResult = userSerivce.RegisterUser(user);

        // 根据注册结果返回不同的视图
        if (registrationResult) {
            // 注册成功，返回成功页面
            return "login";
        } else {
            // 注册失败，返回失败页面
            model.addAttribute("error", "Registration failed.");
            return "register";
        }
    }
}
