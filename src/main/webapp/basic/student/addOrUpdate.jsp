<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Zhou
  Date: 2024/4/16
  Time: 18:35
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>

<head>

    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">


    <title>学生管理</title>
    <meta name="keywords" content="H+后台主题,后台bootstrap框架,会员中心主题,后台HTML,响应式后台">
    <meta name="description" content="H+是一个完全响应式，基于Bootstrap3最新版本开发的扁平化主题，她采用了主流的左右两栏式布局，使用了Html5+CSS3等现代技术">

    <link rel="shortcut icon" href="favicon.ico"> <link href="/css/bootstrap.min.css?v=3.3.7" rel="stylesheet">
    <link href="/css/font-awesome.css?v=4.4.0" rel="stylesheet">
    <link href="/css/animate.css" rel="stylesheet">
    <link href="/css/style.css?v=4.1.0" rel="stylesheet">
    <link href="/css/plugins/iCheck/custom.css" rel="stylesheet">
    <!-- 百度的WebUpload插件需要的样式文件 -->
    <link rel="stylesheet" type="text/css" href="/css/plugins/webuploader/webuploader.css">
    <link rel="stylesheet" type="text/css" href="/css/demo/webuploader-demo.css">
</head>

<body class="gray-bg">
<div class="wrapper wrapper-content animated fadeInRight">
    <div class="row">
        <div class="col-sm-6">
            <div class="ibox float-e-margins">
                <div class="ibox-title">
                    <h5>学生管理</h5>
                    <div class="ibox-tools">
                        <a class="collapse-link">
                            <i class="fa fa-chevron-up"></i>
                        </a>
                        <a class="dropdown-toggle" data-toggle="dropdown" href="form_basic.html#">
                            <i class="fa fa-wrench"></i>
                        </a>
                        <ul class="dropdown-menu dropdown-user">
                            <li><a href="form_basic.html#">选项1</a>
                            </li>
                            <li><a href="form_basic.html#">选项2</a>
                            </li>
                        </ul>
                        <a class="close-link">
                            <i class="fa fa-times"></i>
                        </a>
                    </div>
                </div>
                <div class="ibox-content">
                    <form class="form-horizontal m-t" id="signupForm" action="/basic/studentServlet?action=saveOrUpdate" method="post" onsubmit=" return check()">
                        <input type="hidden" name="id" value="${entity.id}">
                        <div class="form-group">
                            <label class="col-sm-3 control-label">名称：</label>
                            <div class="col-sm-8">
                                <input id="name" name="name" class="form-control error" value="${entity.name}"
                                       style="border: 1px solid #b3b3b3;" type="text" aria-required="true"
                                       aria-invalid="true" placeholder="请输入名称">
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3 control-label">学号：</label>
                            <div class="col-sm-8">
                                <input id="stuno" name="stuno" class="form-control error" value="${entity.stuno}"
                                       style="border: 1px solid #b3b3b3;" type="text" aria-required="true"
                                       aria-invalid="true" placeholder="请输入学号">
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3 control-label">年龄：</label>
                            <div class="col-sm-8">
                                <input id="age" name="age" class="form-control error" value="${entity.age}"
                                       style="border: 1px solid #b3b3b3;" type="text" aria-required="true"
                                       aria-invalid="true" placeholder="请输入年龄">
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3 control-label">性别：</label>
                            <div class="col-sm-8">
                                    <label class="radio-inline">
                                        <input type="radio" ${entity.gender == '男'?'checked':''} value="男" id="gender1" name="gender">男</label>
                                    <label class="radio-inline">
                                        <input type="radio" ${entity.gender == '女'?'checked':''} value="女" id="gender2" name="gender">女</label>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3 control-label">电话：</label>
                            <div class="col-sm-8">
                                <input id="talephone" name="talephone" class="form-control error" value="${entity.talephone}"
                                       style="border: 1px solid #b3b3b3;" type="text" aria-required="true"
                                       aria-invalid="true" placeholder="请输入电话号码">
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3 control-label">邮箱：</label>
                            <div class="col-sm-8">
                                <input id="email" name="email" class="form-control error" value="${entity.email}"
                                       style="border: 1px solid #b3b3b3;" type="text" aria-required="true"
                                       aria-invalid="true" placeholder="请输入邮箱">
                            </div>
                        </div>

                        <div class="form-group">
                            <input type="hidden" name="img" value="${entity.img}"  id="imgName">
                            <label class="col-sm-3 control-label">头像：</label>
                            <div class="col-sm-8">
                                <!-- dom结构部分 -->
                                <div id="uploader-demo">
                                    <!-- 用来存放item -->
                                    <div id="fileList" class="uploader-list">${entity.img}</div>
                                    <div id="filePicker">选择图片</div>
                                </div>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3 control-label">分配院系：</label>
                            <div class="col-sm-8">
                                <select class="form-control m-b" id="departId" name="departId" onchange="dispatcherClasses(this.value)" style="border:1px solid #b3b3b3">
                                    <option value="-1">----请选择院系----</option>
                                    <c:forEach items="${departs}" var="depart">
                                        <option value="${depart.id}" ${depart.id == entity.departId?'selected':''}>${depart.name}</option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3 control-label">分配班级：</label>
                            <div class="col-sm-8">
                                <select class="form-control m-b" name="classid" id="classesId" style="border:1px solid #b3b3b3">

                                </select>
                            </div>
                        </div>

                        <div class="form-group">
                            <div class="col-sm-8 col-sm-offset-3">
                                <button class="btn btn-default" onclick="resetPage()" type="button">取消</button>

                                <button class="btn btn-primary" type="submit">提交</button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

</div>


<!-- 全局js -->
<script src="/js/jquery.min.js?v=2.1.4"></script>
<script src="/js/bootstrap.min.js?v=3.3.7"></script>

<!-- 自定义js -->
<script src="/js/content.js?v=1.0.0"></script>

<!-- Web Uploader -->
<script type="text/javascript">
    // 添加全局站点信息
    var BASE_URL = '/js/plugins/webuploader';
</script>
<script src="/js/plugins/webuploader/webuploader.min.js"></script>

<script src="/js/demo/webuploader-demo.js"></script>

<!-- jQuery Validation plugin javascript-->
<script src="/js/plugins/validate/jquery.validate.min.js"></script>
<script src="/js/plugins/validate/messages_zh.min.js"></script>

<script src="/js/demo/form-validate-demo.js"></script>

<!-- iCheck -->
<script src="/js/plugins/iCheck/icheck.min.js"></script>
<script>
    $(document).ready(function () {
        $('.i-checks').iCheck({
            checkboxClass: 'icheckbox_square-green',
            radioClass: 'iradio_square-green',
        });

        dispatcherClasses($("#departId").val());
    });
    function resetPage(){
        window.location.href="/basic/studentServlet?action=list"
    }

    var uploader = WebUploader.create({
        // 选完文件后，是否自动上传。
        auto: true,
        // swf文件路径
        swf: BASE_URL + '/js/Uploader.swf',
        // 文件接收服务端。
        server: '/sys/uploadServlet',
        // 选择文件的按钮。可选。
        // 内部根据当前运行是创建，可能是input元素，也可能是flash.
        pick: '#filePicker',
        // 只允许选择图片文件。
        accept: {
            title: 'Images',
            extensions: 'gif,jpg,jpeg,bmp,png',
            mimeTypes: 'image/*'
        }
    });

    uploader.on( 'uploadSuccess', function( file,data ) {
        $("#imgName").val(data._raw);
        $("#fileList").text(data._raw)
        //console.log("uploadSuccess",file,data);
        // $( '#'+file.id ).addClass('upload-state-done');
    });

    function dispatcherClasses(deptId){
        if(deptId !== -1){
            //需要通过ajax异步查询出院系对应的班级信息
            $.get("/basic/classesServlet?action=findByDepartId&departId="+deptId,function (data){
                //console.log(data)
                var opt = "";
                for(let i = 0;i < data.length; i++){
                    opt += "<option value="+data[i].id+" >"+data[i].name+"</option>"
                }
                $("#classesId").html(opt);
            });
        }
    }

    function check(){
        if($("#name").val() == "" || $("#stuno").val() == "" || $("#age").val() == ""){
            alert("请输入完整信息!");
            return false;
        }

        var phoneNumber = document.getElementById('talephone').value;
        if (phoneNumber.length === 11 && /^\d{11}$/.test(phoneNumber)) {
            //如果手机号正确，判断邮箱输入是否正确

            // 获取邮箱输入框的值
            var emailInput = document.getElementById('email');
            var email = emailInput.value;

            // 正则表达式验证
            var emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

            // 检查邮箱是否匹配正则表达式
            if (emailRegex.test(email)) {
                // 邮箱格式合法，清除错误样式
                emailInput.classList.remove('error');
                emailInput.style.borderColor = '#b3b3b3';
                return true;
            } else {
                // 邮箱格式不合法，添加错误样式
                emailInput.classList.add('error');
                emailInput.style.borderColor = 'red'; // 表示错误的边框颜色
                alert('输入的邮箱不合法!');
                return false;
            }
        } else {
            alert('手机号码应为11位数字');
            return false;
        }
    }

</script>
</body>
</html>

