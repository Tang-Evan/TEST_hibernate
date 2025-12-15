package com.example.MyAction;

import com.example.Serivce.UserSerivce;
import com.example.bean.User;
import com.opensymphony.xwork2.ActionSupport;
import org.apache.struts2.convention.annotation.Action;
import org.apache.struts2.convention.annotation.Namespace;
import org.apache.struts2.convention.annotation.Result;
import org.apache.struts2.convention.annotation.ResultPath;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;

//@Action("/login")
//@Namespace("/")
//@ResultPath(value = "/")
//@Result(name = "success", location = "login.jsp")
public class LoginAction extends ActionSupport {
    @Autowired
    private UserSerivce userService;
    private String uaccount;
    private String upwd;
    private String umail;

    LoginAction(){
        System.out.println("啓動");
    }
//    @Action(value = "login", results = {
//            @Result(name = "input", location = "login.jsp"),
//            @Result(name = "success", location = "home.jsp"),
//            @Result(name = "error", location = "login.jsp")
//    })

    public String getUaccount() {
        return uaccount;
    }

    public void setUaccount(String uaccount) {
        this.uaccount = uaccount;
    }

    public String getUpwd() {
        return upwd;
    }

    public void setUpwd(String upwd) {
        this.upwd = upwd;
    }

    public String getUmail() {
        return umail;
    }

    public void setUserService(UserSerivce userService) {
        this.userService = userService;
    }

    public String execute() throws Exception {
        // 在这里进行登录验证
        String md5upwd = DigestUtils.md5DigestAsHex(upwd.getBytes());
        System.out.println("準備數據庫查詢");
        User user = userService.getUserByAccount(uaccount);
        //System.out.println("數據庫查詢成功"+ user.toString());
        if (user != null && user.getUpwd().equals(md5upwd)) {
            // 登录成功
            System.out.println("成功登入！");
            umail = user.getUmail();
            return SUCCESS;
        } else {
            // 登录失败
            System.out.println("帳號或密碼錯誤");
            addActionError("Invalid username or password.");
            return ERROR;
        }
    }
}
