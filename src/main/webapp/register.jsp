<%--
  Created by IntelliJ IDEA.
  User: Zhou
  Date: 2024/5/7
  Time: 11:09
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>

<head>

    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">


    <title>注册页面</title>
    <meta name="keywords" content="H+后台主题,后台bootstrap框架,会员中心主题,后台HTML,响应式后台">
    <meta name="description" content="H+是一个完全响应式，基于Bootstrap3最新版本开发的扁平化主题，她采用了主流的左右两栏式布局，使用了Html5+CSS3等现代技术">

    <link rel="shortcut icon" href="favicon.ico"> <link href="/css/bootstrap.min.css?v=3.3.7" rel="stylesheet">
    <link href="/css/font-awesome.css?v=4.4.0" rel="stylesheet">
    <link href="/css/plugins/iCheck/custom.css" rel="stylesheet">
    <link href="/css/animate.css" rel="stylesheet">
    <link href="/css/style.css?v=4.1.0" rel="stylesheet">
    <script>if(window.top !== window.self){ window.top.location = window.location;}</script>

    <style>
        body.gray-bg{
            background: #18c8f6;
            height: auto;
            background:url("img/login-background.jpg") no-repeat center fixed;
            -webkit-background-size: cover;
            -moz-background-size: cover;
            -o-background-size: cover;
            background-size: cover;
            color: rgba(255,255,255,.95);
        }
        .form-control{
            color: black;
        }
    </style>
</head>

<body class="gray-bg">

<div class="middle-box text-center loginscreen   animated fadeInDown">
    <div>
        <div style="margin-top: 90px">
            <img src="img/touxiang.jpg" style="border-radius: 50%; width: 120px; height: 120px">
        </div>
        <h2 style="color: black">欢迎注册 教室资源管理系统</h2>
        <p>创建一个新账户</p>
        <form class="m-t" role="form" action="/sys/userServlet?action=register" method="post" onsubmit="return check()">
            <div class="form-group">
                <input id="username" name="username" class="form-control error"
                           style="border: 1px solid #b3b3b3;" type="text" aria-required="true" aria-invalid="true" placeholder="请输入用户名">
            </div>

            <div class="form-group">
                <input id="lastname" name="nickname" class="form-control valid"
                           style="border: 1px solid #b3b3b3;" type="text" aria-required="true" aria-invalid="false" placeholder="请输入昵称">
            </div>

            <div class="form-group">
                <input id="password" name="password" class="form-control error"
                       aria-required="true" aria-invalid="true"  style="border: 1px solid #b3b3b3;" type="password" placeholder="请输入密码">
            </div>

            <div class="form-group">
                <input id="confirm_password" name="confirm_password" style="border: 1px solid #b3b3b3;"
                           class="form-control" type="password" placeholder="请再次输入您的密码">
            </div>

            <div class="form-group">
                <input type="hidden" name="roleId" value="4">
            </div>

            <div class="form-group text-left" style="color: blue">
                <div class="checkbox i-checks">
                    <label class="no-padding">
                        <input type="checkbox" style="background-color:#333333;"><i></i> 我同意注册协议</label>
                </div>
            </div>
            <button type="submit" class="btn btn-primary block full-width m-b">注 册</button>
            <p class="text-muted text-center" style="color: black"><small>已经有账户了？</small><a href="login.jsp">点此登录</a>
            </p>

        </form>
    </div>
</div>

<!-- 全局js -->
<script src="/js/jquery.min.js?v=2.1.4"></script>
<script src="/js/bootstrap.min.js?v=3.3.7"></script>
<!-- iCheck -->
<script src="/js/plugins/iCheck/icheck.min.js"></script>
<script>
    $(document).ready(function () {
        $('.i-checks').iCheck({
            checkboxClass: 'icheckbox_square-green',
            radioClass: 'iradio_square-green',
        });
    });
</script>

<script type="text/javascript" src="http://tajs.qq.com/stats?sId=9051096" charset="UTF-8"></script>
<!--统计代码，可删除-->

<script>
    function check(){
        if($("#username").val() == "" || $("#lastname").val() == "" || $("#password").val() == "" || $("#confirm_password").val() == ""){
            alert("请输入完整信息!");
            return false;
        }
        if($("#password").val() != $("#confirm_password").val()){
            alert("两次输入的密码不一致!");
            return false;
        }
        return true;
    }
</script>

</body>

</html>
