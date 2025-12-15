package com.example.MyAction;

import com.example.Serivce.UserSerivce;
import com.example.bean.User;
import com.opensymphony.xwork2.ActionSupport;
import org.apache.struts2.convention.annotation.Action;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;

//@Action("/register")
public class RegisterAction extends ActionSupport {
    @Autowired
    private UserSerivce userSerivce;
    private String uaccount;
    private String upwd;
    private String umail;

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

    public void setUmail(String umail) {
        this.umail = umail;
    }

    public void setUserSerivce(UserSerivce userSerivce) {
        this.userSerivce = userSerivce;
    }

    public String execute() throws Exception {
        //已存在用戶判斷
        User existingUser = userSerivce.getUserByAccount(uaccount);
        //System.out.println("存在的user" + existingUser);
        if(existingUser != null){
            System.out.println("用戶名已經存在！");
            return ERROR;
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
            return SUCCESS;
        } else {
            // 注册失败，返回失败页面
            System.out.println("注冊失敗！");
            return ERROR;
        }
    }
}
