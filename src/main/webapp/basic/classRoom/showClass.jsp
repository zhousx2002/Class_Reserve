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
    <title>教室信息管理</title>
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
<div class="modal inmodal" id="myModal" tabindex="-1" role="dialog" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content animated bounceInRight">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">关闭</span>
                </button>
                <i class="fa fa-laptop modal-icon"></i>
                <h4 class="modal-title">申请教室</h4>
                <small class="font-bold">请选择您有效的身份凭证。</small>
            </div>
            <div class="modal-body">
                <div class="form-group">
                    <label>有效凭证</label>
                    <select class="form-control m-b" id="borrowCard" name="borrowCard" style="border:1px solid #b3b3b3">

                    </select>
                    <%--<input type="email" placeholder="请输入您的Email" class="form-control">--%>
                    <input type="hidden" id="classId" name="classId" value="">
                </div>
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-white" data-dismiss="modal">关闭</button>
                <button type="button" class="btn btn-primary" onclick="submitDate()">申请</button>
            </div>
        </div>
    </div>
</div>
</div>
<div class="wrapper wrapper-content animated fadeInRight">
    <div class="row">
        <div class="col-sm-12">
            <div class="tabs-container">
                <ul class="nav nav-tabs">
                    <c:forEach items="${list}" var="entity">
                        <li class="">
                            <a data-toggle="tab" href="tab-${entity.id}" aria-expanded="true"> ${entity.name}</a>
                        </li>
                    </c:forEach>
                    <%--<li class="">
                        <a data-toggle="tab" href="#tab-2" aria-expanded="false">第二个选项卡</a>
                    </li>--%>
                </ul>
                <div class="tab-content">
                    <c:forEach items="${list}" var="entity">
                        <div id="tab-${entity.id}" class="tab-pane">
                            <div class="panel-body">
                                <div class="row">
                                    <c:forEach items="${entity.classRooms}" var="classRoom">
                                        <div class="col-sm-4">
                                            <div class="contact-box" style="border: 2px solid #ddd;">
                                                <div class="col-sm-4">
                                                    <div class="text-center">
                                                        <img alt="image" class="m-t-xs img-responsive" style="width: 130px;height: 150px;border-radius: 10%"
                                                             src="/sys/downloadServlet?fileName=${classRoom.img}">
                                                        <div class="m-t-xs font-bold"></div>
                                                    </div>
                                                </div>
                                                <div class="col-sm-8">
                                                    <h3><strong>${classRoom.name}</strong></h3>
                                                    <p>最多容纳:${classRoom.capacity}人</p>
                                                    <p>所属楼栋:${classRoom.typename}</p>
                                                    <p>教室类型:${classRoom.classtype}</p>
                                                    <div>备注信息:${classRoom.notes}</div>

                                                        <c:if test="${classRoom.state == 0}">
                                                            <button type="button" onclick="goApply(${classRoom.id})" style="margin-top: 5px"
                                                                    data-target="#myModal" class="btn btn-w-m btn-primary">空闲中</button>
                                                        </c:if>
                                                        <c:if test="${classRoom.state != 0}">
                                                            <button type="button" style="margin-top: 5px" class="btn btn-w-m btn-warning">使用中</button>
                                                        </c:if>
                                                </div>
                                                <div class="clearfix"></div>
                                            </div>
                                        </div>
                                    </c:forEach>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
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

        $(".tabs-container .nav-tabs li").click(function (){
            var href = $(this).children()[0].href
            //做字符串截取操作
            var aId =  href.substring(href.lastIndexOf('tab-'),href.length);
            //先给所有的class = tab-pane 都移除掉active属性
            $(".tab-pane").removeClass('active')
            //然后单独给当前点击的添加active属性
            $("#"+aId).addClass("active");
        })
        initTab();
    });

    function initTab(){
        var li = $(".tabs-container .nav-tabs").children()[0];
        $(li).addClass('active')
        var href = $($(".tabs-container .nav-tabs").children()[0]).children()[0].href
        //做字符串截取操作
        var aId =  href.substring(href.lastIndexOf('tab-'),href.length);
        //先给所有的class = tab-pane 都移除掉active属性
        $(".tab-pane").removeClass('active')
        //然后单独给当前点击的添加active属性
        $("#"+aId).addClass("active");
    }


    function removeDate(id){
        swal({
            title: "您确定要删除这条信息吗",
            text: "删除后将无法恢复，请谨慎操作！",
            type: "warning",
            showCancelButton: true,
            confirmButtonColor: "#DD6B55",
            confirmButtonText: "删除",
            closeOnConfirm: false
        }, function () {
            swal({
                title: "删除成功！",
                text: "您已经永久删除了这条信息。",
                type: "success"
            },function (){
                $.get("/basic/classRoomServlet?action=remove&id=" + id,function (msg){
                    //再发起一个查询的操作
                    window.location.href="/basic/classRoomServlet?action=list"
                });
            });
        });
    }

    //申请教室的方法
    function goApply(classId){
        //判断是否有可用的身份凭证
        $.get("/basic/borrowCardServlet?action=checkHaveCard",function (data){
            //console.log("data",data);
            if(data.msg === 'ok'){
                //表示可以申请
                //绑定数据
                $("#classId").val(classId);
                var option = "";
                //下拉菜单的信息
                for (var i = 0; i < data.cards.length; i++) {
                    var card = data.cards[i];
                    option += "<option value = '"+card.id+"'> "+card.id +"  ["+timeStampToDate(card.starttime)+" ~ "+timeStampToDate(card.endtime)+"]"+"</option>"
                }
                $("#borrowCard").html(option)
                //打开模态窗口
                $("#myModal").modal()
            }else {
                //表示不可以申请
                swal({
                    title: "申请失败！",
                    text: "您的身份凭证无法使用，请重新申请！",
                    type: "warning"
                });
            }

        })
    }

    function timeStampToDate(timestamp){
        var date = new Date(timestamp);
        var year = date.getFullYear();
        var month = date.getMonth() + 1 < 10 ? "0" + (date.getMonth()+1): (date.getMonth()+1);
        var day = date.getDate() < 10 ? "0" + date.getDate() : date.getDate();
        return year + "-" + month + "-" +day;
    }

    //提交申请信息
    function submitDate(){
        //获取classId 和 cardId
        var classId = $("#classId").val();
        var cardId = $("#borrowCard").val();
        $.get("/basic/applicationRecordServlet?action=saveOrUpdate&classId=" + classId + "&cardId=" + cardId,function (data){
            //重定向
            location.href = "/basic/showClassServlet";
        })
    }
</script>


<!--统计代码，可删除-->

</body>

</html>

