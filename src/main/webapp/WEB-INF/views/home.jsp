<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 2023/9/14
  Time: 下午 03:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Home</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f0f0f0;
            margin: 0;
            padding: 0;
        }

        header {
            background-color: #333;
            color: #fff;
            padding: 20px 0;
            text-align: center;
        }

        h1 {
            font-size: 36px;
        }

        h2 {
            font-size: 24px;
            color: #555;
        }

        .container {
            max-width: 800px;
            margin: 0 auto;
            padding: 20px;
            background-color: #fff;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
        }

        .user-info {
            margin-top: 20px;
        }

        .user-info h2 {
            margin-bottom: 10px;
        }
    </style>
</head>
<body>
<header>
    <h1>Welcome User！！！！！</h1>
</header>
<div class="container">
    <h2>您的個人信息：</h2>
    <div class="user-info">
        <h2>您的用戶名：</h2>
        <p>${uaccount}</p>
    </div>
    <div class="user-info">
        <h2>您的郵箱：</h2>
        <p>${umail}</p>
    </div>
</div>
</body>
</html>
