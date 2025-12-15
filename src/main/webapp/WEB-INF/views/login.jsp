<%@ page language="java" contentType="text/html; charset=UTF-8"

         pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <title>Login Page</title>
    <style type="text/css">
        /* 页面背景颜色 */
        body {
            background-color: #f2f2f2;
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
        }

        h1{
            text-align: center;
        }


        /* 表单样式 */
        form {
            max-width: 400px;
            margin: 0 auto;
            padding: 20px;
            background-color: #ffffff;
            border-radius: 5px;
            box-shadow: 0px 0px 10px rgba(0, 0, 0, 0.1);
        }

        /* 输入框样式 */
        input[type="text"], input[type="password"] {
            width: 100%;
            font-size: 2em;
            margin-bottom: 10px;
            border: 1px solid #ccc;
            border-radius: 3px;
        }

        /* 登录按钮样式 */
        input[type="submit"] {
            background-color: #007bff;
            color: #fff;
            padding: 10px 20px;
            border: none;
            border-radius: 3px;
            cursor: pointer;
        }

        /* 注册和忘记密码链接样式 */
        a {
            text-decoration: none;
            margin-right: 10px;
            color: #007bff;
        }
    </style>
</head>
<body>
<h1>Login</h1>
<form action="login_" method="post">
    <p>用戶名:</p>
    <input type="text" id="uaccount" name="uaccount" required><br>

    <p>密碼:</p>
    <input type="password" id="upwd" name="upwd" required><br>

    <input type="submit" value="登入">
    <a href="register">注冊</a>
    <a href="forgotPassword">忘記密碼</a>
</form>
</body>
</html>


<%--<head>--%>
<%--<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">--%>
<%--<title>Spring 4 MVC - HelloWorld Index Page</title>--%>
<%--</head>--%>
<%--<body>--%>

<%--<center>--%>
<%--<h2>Hello World</h2>--%>
<%--<h3>--%>
<%--<a href="hello?name=Evan">Click Here</a>--%>
<%--</h3>--%>
<%--</center>--%>
<%--</body>--%>