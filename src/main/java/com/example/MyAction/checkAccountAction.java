package com.example.MyAction;

import com.example.Serivce.UserSerivce;
import com.example.bean.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.opensymphony.xwork2.ActionSupport;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashMap;
import java.util.Map;

public class checkAccountAction extends ActionSupport {
    @Autowired
    private UserSerivce userSerivce;
    private String uaccount;
    private String data;

    //private InputStream streamActionResult = null;

//    public InputStream getStreamActionResult() {
//        return streamActionResult;
//    }


    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void setUserSerivce(UserSerivce userSerivce) {
        this.userSerivce = userSerivce;
    }

    public String getUaccount() {
        return uaccount;
    }

    public void setUaccount(String uaccount) {
        this.uaccount = uaccount;
    }

    public String execute() throws Exception {
        System.out.println("執行AJAX");
        System.out.println(uaccount);
        Map<String,String> result = new HashMap<>();
        try {
            User user = userSerivce.getUserByAccount(uaccount);
            if (user != null) {
                result.put("message","Account Exists!");
            } else {
                result.put("message","Account can use!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        ObjectMapper mapper = new ObjectMapper();
        System.out.println(result);
        //轉成json格式
        data = mapper.writeValueAsString(result);
        System.out.println(data);
        return SUCCESS;

//        HttpServletResponse response = ServletActionContext.getResponse();
//        response.setContentType("text/html;charset=UTF-8");
//        PrintWriter out = null;
//        try {
//            out = response.getWriter();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }

//        User user = userSerivce.getUserByAccount(uaccount);
//        System.out.println(user);
//        if (user != null) {
//            String a = "Exist Account!";
//            out.print(a);
//            out.close();
//            return a;
//        } else {
//            String b = "Account can use!";
//            out.print(b);
//            out.close();
//            return b;
//        }
    }
}
