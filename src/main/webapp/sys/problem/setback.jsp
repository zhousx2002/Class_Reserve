<%--
  Created by IntelliJ IDEA.
  User: Zhou
  Date: 2024/5/21
  Time: 18:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />

  <title>问题反馈</title>
  <meta name="keywords" content="H+后台主题,后台bootstrap框架,会员中心主题,后台HTML,响应式后台" />
  <meta name="description" content="H+是一个完全响应式，基于Bootstrap3最新版本开发的扁平化主题，她采用了主流的左右两栏式布局，使用了Html5+CSS3等现代技术" />

  <link rel="shortcut icon" href="favicon.ico" />
  <link href="../../css/bootstrap.min.css?v=3.3.7" rel="stylesheet" />
  <link href="../../css/font-awesome.css?v=4.4.0" rel="stylesheet" />
  <link href="../../css/plugins/iCheck/custom.css" rel="stylesheet" />
  <link href="../../css/plugins/summernote/summernote.css" rel="stylesheet" />
  <link href="../../css/plugins/summernote/summernote-bs3.css" rel="stylesheet" />
  <link href="../../css/animate.css" rel="stylesheet" />
  <link href="../../css/style.css?v=4.1.0" rel="stylesheet" />
</head>

<body class="gray-bg">
<div class="wrapper wrapper-content">
  <div class="row">
    <div class="col-sm-9 animated fadeInRight">
      <div class="mail-box-header">
        <h2>
          发布问题反馈
        </h2>
      </div>
      <div class="ibox-content">
        <form class="form-horizontal m-t" id="signupForm" action="/sys/problemServlet?action=saveOrUpdate" method="post">
          <div class="form-group">
            <label class="col-sm-3 control-label">发送给：</label>
              <div class="col-sm-5">
                <input class="form-control" value="管理员" readonly
                       style="border: none;" type="text" aria-required="true"
                       aria-invalid="true">
              </div>
          </div>
          <div class="form-group">
            <label class="col-sm-3 control-label">反馈问题：</label>
            <div class="col-sm-5">
              <input id="title" name="title" class="form-control"
                     style="border: 1px solid #b3b3b3;" type="text" aria-required="true"
                     aria-invalid="true">
            </div>
            <label class="col-sm-1 control-label">发送人：</label>
            <div class="col-sm-2">
              <input id="username" name="username" class="form-control" value="${sessionScope.loginUser.username}"
                     style="border: none;" type="text" aria-required="true" readonly
                     aria-invalid="true">
            </div>
          </div>
          <textarea id="notes" name="notes" class="form-control"
                    style="border: 1px solid #b3b3b3;height: 300px" type="text"  placeholder="请输入问题描述信息"></textarea>
          <div class="mail-body text-right tooltip-demo">
            <button class="btn btn-primary" type="submit">提交</button>
          </div>
        </form>
      </div>
    </div>
    <div class="col-sm-3">
      <div class="ibox float-e-margins">
        <div class="ibox-content mailbox-content">
          <div class="file-manager">
            <a class="btn btn-block btn-primary compose-mail" href="/sys/problemServlet?action=list">查看问题反馈</a>
            <div class="space-25"></div>

            <div class="clearfix"></div>
          </div>
        </div>
      </div>
    </div>
  </div>
</div>

<!-- 全局js -->
<script src="../../js/jquery.min.js?v=2.1.4"></script>
<script src="../../js/bootstrap.min.js?v=3.3.7"></script>

<!-- 自定义js -->
<script src="../../js/content.js?v=1.0.0"></script>

<!-- iCheck -->
<script src="../../js/plugins/iCheck/icheck.min.js"></script>

<!-- SUMMERNOTE -->
<script src="../../js/plugins/summernote/summernote.min.js"></script>
<script src="../../js/plugins/summernote/summernote-zh-CN.js"></script>
<script>
  $(document).ready(function () {
    $('.i-checks').iCheck({
      checkboxClass: 'icheckbox_square-green',
      radioClass: 'iradio_square-green'
    });

    $('.summernote').summernote({
      lang: 'zh-CN'
    });
  });
  var edit = function () {
    $('.click2edit').summernote({
      focus: true
    });
  };
  var save = function () {
    var aHTML = $('.click2edit').code(); //save HTML If you need(aHTML: array).
    $('.click2edit').destroy();
  };
</script>

<script type="text/javascript" src="http://tajs.qq.com/stats?sId=9051096" charset="UTF-8"></script>
<!--统计代码，可删除-->
</body>
</html>
