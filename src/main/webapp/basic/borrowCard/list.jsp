<%--
  Created by IntelliJ IDEA.
  User: Zhou
  Date: 2024/4/16
  Time: 17:34
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>

<head>

    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">


    <title>用户凭证管理</title>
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
    <style>
        td{
            border-top: 1px solid #E7EAB0;
        }
    </style>
</head>

<body class="gray-bg">
<div class="wrapper wrapper-content animated fadeInRight">
    <div class="row">
        <div class="col-sm-12">
            <div class="ibox float-e-margins">
                <div class="ibox-title">
                    <h5>用户凭证管理</h5>
                    <div class="ibox-tools">
                        <a class="collapse-link">
                            <i class="fa fa-chevron-up"></i>
                        </a>
                        <a class="dropdown-toggle" data-toggle="dropdown" href="table_basic.html#">
                            <i class="fa fa-wrench"></i>
                        </a>
                        <ul class="dropdown-menu dropdown-user">
                            <li><a href="table_basic.html#">选项1</a>
                            </li>
                            <li><a href="table_basic.html#">选项2</a>
                            </li>
                        </ul>
                        <a class="close-link">
                            <i class="fa fa-times"></i>
                        </a>
                    </div>
                </div>
                <div class="ibox-content">
                    <div class="row">
                        <div class="col-sm-9 m-b-xs">
                            <c:if test="${sessionScope.loginUser.isAdmin}">
                                <a href="/basic/borrowCardServlet?action=saveOrUpdatePage" class="btn btn-success " type="button">
                                    <i class="fa fa-plus"></i>&nbsp;添加
                                </a>
                            </c:if>
                        </div>
                        <div class="col-sm-3">
                            <form action="/basic/borrowCardServlet" id="myForm" method="get">
                                <div class="input-group">
                                        <input style="border: 1px solid #b3b3b3" name="key" value="${pageUtils.key}"
                                               type="text" placeholder="请输入关键词" class="input-sm form-control">
                                        <span class="input-group-btn">
                                            <button type="submit" class="btn btn-sm btn-primary"> 搜索</button>
                                        </span>
                                        <input type="hidden" name="action" value="list">
                                        <input type="hidden" id="pageNum" name="pageNum" value="${pageUtils.pageNum}">
                                        <input type="hidden" id="pageSize" name="pageSize" value="${pageUtils.pageSize}">
                                </div>
                            </form>
                        </div>
                    </div>

                    <div class="table-responsive">
                        <table class="table table-striped">
                            <thead>
                            <tr>
                                <th>凭证编号</th>
                                <th>学生姓名</th>
                                <th>开始时间</th>
                                <th>过期时间</th>
                                <th>状态</th>
                                <th>操作</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach items="${requestScope.pageUtils.list}" var="entity">
                                <tr>
                                    <td>${entity.id}</td>
                                    <td>${entity.stuname}</td>
                                    <td>${entity.starttime}</td>
                                    <td>${entity.endtime}</td>
                                    <td>
                                        <c:if test="${entity.state==0}">
                                            未使用
                                        </c:if>
                                        <c:if test="${entity.state==1}">
                                            使用中
                                        </c:if>
                                        <c:if test="${entity.state==2}">
                                            用户权限已被移除
                                        </c:if>
                                    </td>
                                    <td>
                                        <c:if test="${sessionScope.loginUser.isAdmin}">
                                            <a href="/basic/borrowCardServlet?action=saveOrUpdatePage&id=${entity.id}"
                                               class="btn btn-primary " type="button">
                                                <i class="fa fa-edit"></i>&nbsp;更新
                                            </a>
                                            <c:if test="${entity.state == 0}">
                                                <button class="btn btn-warning" onclick="removeDate(${entity.id})" type="button">
                                                    <i class="fa fa-remove"></i>&nbsp;移除
                                                </button>
                                            </c:if>
                                        </c:if>
                                    </td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                    </div>
                    <%@include file="/common/commonPage.jsp"%>
                </div>
            </div>
        </div>

    </div>
</div>

<!-- 全局js -->
<script src="/js/jquery.min.js?v=2.1.4"></script>
<script src="/js/bootstrap.min.js?v=3.3.7"></script>



<!-- Peity -->
<script src="/js/plugins/peity/jquery.peity.min.js"></script>

<!-- 自定义js -->
<script src="/js/content.js?v=1.0.0"></script>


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
            title: "您确定要移除该用户的权限吗",
            text: "移除后将无法恢复，请谨慎操作！",
            type: "warning",
            showCancelButton: true,
            confirmButtonColor: "#DD6B55",
            confirmButtonText: "移除",
            closeOnConfirm: false
        }, function () {
            swal({
                title: "移除成功！",
                text: "您已经永久移除了该用户的权限。",
                type: "success"
            },function (){
                $.get("/basic/borrowCardServlet?action=remove&id=" + id,function (msg){
                    //再发起一个查询的操作
                    window.location.href="/basic/borrowCardServlet?action=list"
                });
            });
        });
    }
</script>


<!--统计代码，可删除-->

</body>

</html>

