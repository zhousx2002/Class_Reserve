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


    <title>教室信息管理</title>
    <meta name="keywords" content="H+后台主题,后台bootstrap框架,会员中心主题,后台HTML,响应式后台">
    <meta name="description" content="H+是一个完全响应式，基于Bootstrap3最新版本开发的扁平化主题，她采用了主流的左右两栏式布局，使用了Html5+CSS3等现代技术">

    <link rel="shortcut icon" href="favicon.ico"> <link href="/css/bootstrap.min.css?v=3.3.7" rel="stylesheet">
    <link href="/css/font-awesome.css?v=4.4.0" rel="stylesheet">
    <link href="/css/animate.css" rel="stylesheet">
    <link href="/css/style.css?v=4.1.0" rel="stylesheet">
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
                    <h5>教室信息管理</h5>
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
                    <form class="form-horizontal m-t" id="signupForm" action="/basic/classRoomServlet?action=saveOrUpdate" method="post" onsubmit=" return check()">
                        <input type="hidden" name="id" value="${entity.id}">
                        <div class="form-group">
                            <label class="col-sm-3 control-label">教室名称：</label>
                            <div class="col-sm-8">
                                <input id="name" name="name" class="form-control error" value="${entity.name}"
                                       style="border: 1px solid #b3b3b3;" type="text" aria-required="true"
                                       aria-invalid="true" placeholder="请输入教室名称或编号">
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3 control-label">容纳人数：</label>
                            <div class="col-sm-8">
                                <input id="capacity" name="capacity" class="form-control valid" value="${entity.capacity}"
                                       style="border: 1px solid #b3b3b3;" type="text" aria-required="true"
                                       aria-invalid="false" placeholder="请输入教室最大可容纳人数">
                            </div>
                        </div>



                        <div class="form-group">
                            <label class="col-sm-3 control-label">教室类型：</label>
                            <div class="col-sm-8">
                                <select class="form-control m-b" name="classtype" style="border:1px solid #b3b3b3">
                                    <option value="教学教室" ${entity.classtype =='教学教室楼'?'selected':''}>教学教室</option>
                                    <option value="计算机教室" ${entity.classtype =='计算机教室'?'selected':''}>计算机教室</option>
                                    <option value="多媒体教室" ${entity.classtype =='多媒体教室'?'selected':''}>多媒体教室</option>
                                    <option value="会议室" ${entity.classtype =='会议室'?'selected':''}>会议室</option>
                                    <option value="活动专用教室" ${entity.classtype =='活动专用教室'?'selected':''}>活动专用教室</option>
                                </select>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3 control-label">所属楼栋：</label>
                            <div class="col-sm-8">
                                <select class="form-control m-b" name="typeId" style="border: 1px solid #b3b3b3;">
                                    <c:forEach items="${requestScope.types}" var="type">
                                        <option value="${type.id}" ${type.id == entity.typeId?'selected':''}>${type.name}</option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>

                        <div class="form-group">
                            <input type="hidden" name="img" value="${entity.img}"  id="imgName">
                            <label class="col-sm-3 control-label">教室照片：</label>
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
                            <label class="col-sm-3 control-label">教室状态：</label>
                            <div class="col-sm-8">
                                <select class="form-control m-b" name="state" style="border: 1px solid #b3b3b3;">
                                    <option value="-1">请选择</option>
                                    <option value="0">空闲中</option>
                                    <option value="1">使用中</option>
                                    </option>
                                </select>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3 control-label">备注：</label>
                            <div class="col-sm-8">
                                <input id="notes" name="notes" class="form-control valid" value="${entity.notes}"
                                       style="border: 1px solid #b3b3b3;" type="textarea" aria-required="true"
                                       aria-invalid="false" placeholder="请输入教室备注">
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


<!--统计代码，可删除-->

<script>
    function resetPage(){
        window.location.href="/basic/classRoomServlet?action=list"
    }
    // $(document).ready(function () { })
    // var $ = jQuery,
    //     $list = $('#thelist'),
    //     $btn = $('#ctlBtn'),
    //     state = 'pending',
    //     uploader;
    // 初始化Web Uploader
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

    function check(){
        if($("#name").val() == "" || $("#capacity").val() == ""){
            alert("请输入完整信息!");
            return false;
        }
        return true;
    }
</script>
</body>

</html>

