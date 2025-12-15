<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 2023/9/14
  Time: 下午 04:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Register</title>
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script>
        $(document).ready(function() {
            $("#uaccount").on("blur", function() {
                var uaccount = $(this).val();
                $.ajax({
                    url: "checkAccount",
                    method: "GET",
                    data: { uaccount: uaccount },
                    dataType:"json",
                    success: function(data) {
                        console.log(data);
                        //轉成json格式
                        var responseObject = JSON.parse(data);
                        $("#accountResult").text(responseObject.message);
                    },
                    error: function(xhr, status, error) {
                        console.error(xhr.responseText);
                    }
                });
            });
        });
    </script>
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
        input[type="text"], input[type="password"], input[type="email"] {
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
<h1>注冊界面</h1>
<form action="register_" method="post">
    <label for="uaccount">輸入用戶名:</label>
    <input type="text" id="uaccount" name="uaccount" required>
    <div id="accountResult"></div><br>
    <br>

    <label for="upwd">輸入密碼:</label>
    <input type="password" id="upwd" name="upwd" required><br>
    <br>

    <label for="umail">輸入郵箱:</label>
    <input type="email" id="umail" name="umail" required><br>

    <input type="submit" value="注冊">
</form>
</body>
</html>
