<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>

<head>

    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">


    <title>H+ 后台主题UI框架 - 查看</title>
    <meta name="keywords" content="H+后台主题,后台bootstrap框架,会员中心主题,后台HTML,响应式后台">
    <meta name="description" content="H+是一个完全响应式，基于Bootstrap3最新版本开发的扁平化主题，她采用了主流的左右两栏式布局，使用了Html5+CSS3等现代技术">

    <link rel="shortcut icon" href="favicon.ico"> <link href="/css/bootstrap.min.css?v=3.3.7" rel="stylesheet">
    <link href="/css/font-awesome.css?v=4.4.0" rel="stylesheet">
    <link href="/css/plugins/iCheck/custom.css" rel="stylesheet">
    <link href="/css/animate.css" rel="stylesheet">
    <link href="/css/style.css?v=4.1.0" rel="stylesheet">
    <!-- Sweet Alert -->
    <link href="/css/plugins/sweetalert/sweetalert.css" rel="stylesheet">
    <!-- Data Tables -->
    <link href="/css/plugins/dataTables/dataTables.bootstrap.css" rel="stylesheet">
</head>

<body class="gray-bg">
    <div class="wrapper wrapper-content">
        <div class="row">
            <div class="col-sm-9 animated fadeInRight">
                <div class="mail-box-header">
                    <h2>查看公告</h2>
                </div>
                <div class="mail-box">
                    <div class="mail-body">
                        <c:forEach items="${list}" var="entity">
                            <h3>公告标题：${entity.title}</h3>
                            <h4>公告内容：</h4>
                            <p>&nbsp;&nbsp;&nbsp;&nbsp;${entity.announcement}</p>
                            <p class="text-right">
                                <i>发布时间：${entity.createTime}</i>
                                &nbsp;&nbsp;&nbsp;发布者：管理员 &nbsp;&nbsp;&nbsp;
                                <c:if test="${sessionScope.loginUser.username == 'admin'}">
                                    <button title="" data-placement="top" data-toggle="tooltip" data-original-title="删除公告"
                                            onclick="removeDate(${entity.id})" class="btn btn-sm btn-warning">
                                        <i class="fa fa-trash-o"></i> 删除
                                    </button>
                                </c:if>
                            </p>
                            <div>-------------------------------------------------------------------------------------------------------------------------</div>
                        </c:forEach>
                    </div>
                    <div class="clearfix"></div>
                </div>
            </div>
            <div class="col-sm-3">
                <div class="ibox float-e-margins">
                    <div class="ibox-content mailbox-content">
                        <div class="file-manager">
                            <c:if test="${sessionScope.loginUser.username == 'admin'}">
                                <a class="btn btn-block btn-primary compose-mail" href="/sys/proclaim/mail_compose.jsp">发布公告</a>
                            </c:if>
                            <div class="space-25"></div>
                            <div class="clearfix"></div>
                        </div>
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

    <!-- Peity -->
    <script src="/js/plugins/peity/jquery.peity.min.js"></script>

    <!-- iCheck -->
    <script src="/js/plugins/iCheck/icheck.min.js"></script>

    <!-- Peity -->
    <script src="/js/demo/peity-demo.js"></script>

    <!-- Sweet alert -->
    <script src="/js/plugins/sweetalert/sweetalert.min.js"></script>

    <script>
        $(document).ready(function () {
            $('.i-checks').iCheck({
                checkboxClass: 'icheckbox_square-green',
                radioClass: 'iradio_square-green',
            });
        });

        function removeDate(id){
            swal({
                title: "您确定要删除这条信息吗",
                text: "删除后将无法恢复，请谨慎操作！",
                type: "warning",
                showCancelButton: true,
                confirmButtonColor: "#DD6B55",
                confirmButtonText: "删除",
                closeOnConfirm: false
            }, function (){
                $.get("/sys/proclaimServlet?action=remove&id=" + id,function (msg){
                    if(msg === 'ok'){
                        swal({
                            title: "删除成功！",
                            text: "您已经永久删除了这条信息！",
                            type: "success"
                        },function (){
                            //再发起一个查询的操作
                            window.location.href="/sys/proclaimServlet?action=list"
                        });
                    }else {
                        //表示不能被删除
                        swal({
                            title: "删除失败！",
                            text: "已经被分配，不能删除！！！",
                            type: "warning"
                        });
                    }
                });
            });
        }
    </script>
</body>

</html>
