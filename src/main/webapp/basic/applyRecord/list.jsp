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


    <title>申请记录</title>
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
                    <h5>申请记录管理</h5>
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
                            <%--<c:if test="${sessionScope.loginUser.isAdmin}">
                                <a href="/basic/applicationRecordServlet?action=saveOrUpdatePage" class="btn btn-success " type="button">
                                    <i class="fa fa-plus"></i>&nbsp;添加
                                </a>
                            </c:if>--%>
                        </div>
                        <div class="col-sm-3">
                            <form action="/basic/applicationRecordServlet" id="myForm" method="get">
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
                                <th>学生姓名</th>
                                <th>凭证编号</th>
                                <th>教室名称</th>
                                <th>教室图片</th>
                                <th>申请时间</th>
                                <th>结束时间</th>
                                <th>教室状态</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach items="${requestScope.pageUtils.list}" var="entity">
                                <tr>
                                    <td>${entity.stuname}</td>
                                    <td>${entity.cardid}</td>
                                    <td>${entity.classname}</td>
                                    <td>
                                        <img src="/sys/downloadServlet?fileName=${entity.img}" style="width: 70px; height: 80px;">
                                    </td>
                                    <td>${entity.starttime}</td>
                                    <td>${entity.endtime}</td>
                                    <td>
                                        <c:if test="${sessionScope.loginUser.isAdmin}">
                                            <c:if test="${entity.endtime != null}">
                                                已被归还
                                            </c:if>
                                            <c:if test="${entity.endtime == null}">
                                                <button class="btn btn-warning" onclick="backClass(${entity.id})" type="button">
                                                    <i class="fa fa-backward"></i>&nbsp;强制收回
                                                </button>
                                            </c:if>
                                        </c:if>

                                        <c:if test="${!sessionScope.loginUser.isAdmin}">
                                            <c:if test="${entity.endtime == null}">
                                                <button class="btn btn-warning" onclick="backClass(${entity.id})" type="button">
                                                    <i class="fa fa-backward"></i>&nbsp;结束使用
                                                </button>
                                            </c:if>
                                            <c:if test="${entity.endtime != null}">
                                                已被归还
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

    function backClass(id){
        swal({
            title: "确定要结束使用吗?",
            text: "结束后将无法恢复，请谨慎操作！",
            type: "warning",
            showCancelButton: true,
            confirmButtonColor: "#DD6B55",
            confirmButtonText: "归还",
            closeOnConfirm: false
        }, function () {
            swal({
                title: "已结束使用！",
                text: "欢迎再次预约使用。",
                type: "success"
            },function (){
                $.get("/basic/applicationRecordServlet?action=backClass&id=" + id,function (msg){
                    window.location.href="/basic/applicationRecordServlet?action=list"
                });
            });
        });
    }
</script>


<!--统计代码，可删除-->

</body>

</html>

