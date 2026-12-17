<%--
  Created by IntelliJ IDEA.
  User: Zhou
  Date: 2024/4/16
  Time: 15:22
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html lang="en">

<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0">

    <title>空闲教室资源管理系统 - 登录</title>
    <meta name="keywords" content="H+后台主题,后台bootstrap框架,会员中心主题,后台HTML,响应式后台">
    <meta name="description" content="H+是一个完全响应式，基于Bootstrap3最新版本开发的扁平化主题，她采用了主流的左右两栏式布局，使用了Html5+CSS3等现代技术">
    <link href="/css/bootstrap.min.css" rel="stylesheet">
    <link href="/css/font-awesome.css?v=4.4.0" rel="stylesheet">
    <link href="/css/animate.css" rel="stylesheet">
    <link href="/css/style.css" rel="stylesheet">
    <link href="/css/login.css" rel="stylesheet">
    <!--[if lt IE 9]>
    <meta http-equiv="refresh" content="0;ie.html" />
    <![endif]-->
    <script>
        if (window.top !== window.self) {
            window.top.location = window.location;
        }
    </script>
</head>

<body class="signin">
<div class="signinpanel">
    <div class="row">
        <div class="col-sm-7">
            <div class="signin-info">
                <div class="logopanel m-b">
                    <h1>[ 教室 ]</h1>
                </div>
                <div class="m-b"></div>
                <h4>欢迎使用 <strong>华北水利水电大学空闲教室资源管理系统</strong></h4>
                <ul class="m-b">
                    <li><i class="fa fa-arrow-circle-o-right m-r-xs"></i> ...</li>
                    <li><i class="fa fa-arrow-circle-o-right m-r-xs"></i> ...</li>
                    <li><i class="fa fa-arrow-circle-o-right m-r-xs"></i> ...</li>
                    <li><i class="fa fa-arrow-circle-o-right m-r-xs"></i> ...</li>
                    <li><i class="fa fa-arrow-circle-o-right m-r-xs"></i> ...</li>
                </ul>
                <strong>还没有账号？ <a href="register.jsp">立即注册&raquo;</a></strong>
            </div>
        </div>
        <div class="col-sm-5">
            <form method="post" action="/sys/loginServlet">
                <h4 class="no-margins">登录：</h4>
                <p class="m-t-md">登录到教室管理系统</p>
                <input type="text" name="userName" class="form-control uname" placeholder="用户名" />
                <input type="password" name="password" class="form-control pword m-b" placeholder="密码" />
                <div style="display: flex">
                    <input type="text" id="code_input" value="" placeholder="请输入验证码" style="width: 130px;color: black">
                    &nbsp;&nbsp;&nbsp;
                    <div id="v_container" style="width: 130px;height: 30px;"></div>
                </div>
                <a href="forgetPassword.jsp">忘记密码</a> <span style="color: red; margin-left: 20px">${msg}</span>
                <button id="my_button" onclick="check()" class="btn btn-success btn-block">登录</button>
            </form>
        </div>
    </div>
    <div class="signup-footer">
        <div class="pull-left">
            &copy;
        </div>
    </div>
</div>

<%--验证码--%>
<script src="http://libs.baidu.com/jquery/2.1.1/jquery.min.js" type="text/javascript"></script>
<script src="/js/gVerify.js"></script>
<script>
    //按钮点击事件处理函数
    var verifyCode = new GVerify("v_container");
    document.getElementById("my_button").onclick = function check(){
        var res = verifyCode.validate(document.getElementById("code_input").value);
        if(res){
            alert("验证正确");
            return true;
        }else{
            alert("验证码错误");
            return false;
        }
    }
</script>
</body>

</html>
