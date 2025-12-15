<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 2023/9/14
  Time: 下午 04:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>Forgot Password</title>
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
        input[type="text"]{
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
    </style>
</head>
<body>
<h1>忘記密碼</h1>
<form action="forgotPassword_" method="post">
    <label for="uaccount">輸入用戶名:</label>
    <input type="text" id="uaccount" name="uaccount" required><br>
    <br>

    <input type="submit" value="建立新密碼">
</form>
</body>
</html>
