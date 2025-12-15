package com.example.MyAction;

import com.example.Serivce.UserSerivce;
import com.example.bean.User;
import com.opensymphony.xwork2.ActionSupport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;

import javax.mail.*;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.security.SecureRandom;
import java.util.Properties;

public class ForgotPasswordAction extends ActionSupport {
    @Autowired
    private UserSerivce userService;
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

    public void setUserService(UserSerivce userService) {
        this.userService = userService;
    }

    public String execute() throws Exception {
        //不存在用戶信息
        User NoexistUser = userService.getUserByAccount(uaccount);
        if(NoexistUser == null){
            System.out.println("帳號不存在！！");
            return ERROR;
        }

        // 创建一个 User 对象并设置属性
        String newpwd = generateRandomPassword(6); //明文
        String md5newupwd = DigestUtils.md5DigestAsHex(newpwd.getBytes()); //MD5加密
        System.out.println("新密碼是： " + newpwd);
        User user = userService.getUserByAccount(uaccount);
        umail= user.getUmail();
        user.setUaccount(uaccount);
        user.setUpwd(md5newupwd);
        user.setUmail(umail);
        // 调用 userDao.updateUserPassword(user) 方法
        int updateResult = userService.updateUserPassword(user);
        System.out.println(updateResult);
        // 根据注册结果返回不同的视图
        if (updateResult == 1) {
            // 更新成功，返回成功页面
            //*添加email寄送新密碼(新密碼是 newpwd,明文密碼！)的功能再return登入頁面
            System.out.println("更新成功");
            System.out.println("獲取到的email是： " + umail);
            EmailSender(umail, newpwd);

            return SUCCESS;
        } else {
            // 更新失败，返回失败页面
            return ERROR;
        }
    }

    // 生成特定長度的隨機字母數字密碼的方法
    private static String generateRandomPassword(int len)
    {
        // ASCII 範圍 – 字母數字 (0-9, a-z, A-Z)
        final String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder();

        // 循環的每次迭代從給定的字符中隨機選擇一個字符
        // ASCII 範圍並將其附加到 `StringBuilder` 實例

        for (int i = 0; i < len; i++)
        {
            int randomIndex = random.nextInt(chars.length());
            sb.append(chars.charAt(randomIndex));
        }

        return sb.toString();
    }



    private static void EmailSender(String umail, String newpassword){
        final String mailname = "aven814@gmail.com";
        final String mailpassword = "ncizqzwjwwltzcde";

        //配置郵件服務器信息
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable","true");
        props.put("mail.smtp.host", "smtp.gmail.com"); //使用Gmail SMTP服務器
        props.put("mail.smtp.port", "587"); //Gmail SMTP 端口

        //創建Session對象
        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(mailname, mailpassword);
                    }
                });
        try{
            //創建消息對象
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(mailname));//發件人地址
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(umail)); //收件人地址
            message.setSubject("密碼重置"); //郵件主題
            message.setText("您的新密碼是： " + newpassword); //郵件正文

            //發送郵件
            Transport.send(message);

            System.out.println("電子郵件已發送成功！");

        } catch (AddressException e) {
            e.printStackTrace();
            System.out.println("無此帳號存在");
        } catch (MessagingException e) {
            e.printStackTrace();
        }

    }
}
