<%--
  Created by IntelliJ IDEA.
  User: Zhou
  Date: 2024/5/11
  Time: 12:41
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>

<head>

  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">


  <title>华水风光</title>
  <meta name="keywords" content="H+后台主题,后台bootstrap框架,会员中心主题,后台HTML,响应式后台">
  <meta name="description" content="H+是一个完全响应式，基于Bootstrap3最新版本开发的扁平化主题，她采用了主流的左右两栏式布局，使用了Html5+CSS3等现代技术">

  <link rel="shortcut icon" href="favicon.ico"> <link href="css/bootstrap.min.css?v=3.3.7" rel="stylesheet">
  <link href="css/font-awesome.css?v=4.4.0" rel="stylesheet">
  <link href="js/plugins/fancybox/jquery.fancybox.css" rel="stylesheet">
  <link href="css/animate.css" rel="stylesheet">
  <link href="css/style.css?v=4.1.0" rel="stylesheet">

  <style>
    .carousel-caption p{
      position:absolute;
      bottom: -30px;
      left: -180px;
      height: 50px;
      background: rgba(0,0,0,0.6);
      color: #fff;
      line-height: 50px;
      z-index: 10;
      width: 167%;
      padding: 0 10px;
      white-space: nowrap;
      overflow: hidden;
      text-overflow: ellipsis;
      font-size: 18px;
    }
  </style>
</head>

<body class="gray-bg">
<div class="wrapper wrapper-content">
  <div class="row">
    <div class="col-sm-5">
      <div class="ibox float-e-margins">
        <div class="ibox-title">
          <h5>华水教室</h5>
          <div class="ibox-tools">
            <a class="collapse-link">
              <i class="fa fa-chevron-up"></i>
            </a>
            <a class="dropdown-toggle" data-toggle="dropdown" href="carousel.html#">
              <i class="fa fa-wrench"></i>
            </a>
            <ul class="dropdown-menu dropdown-user">
              <li><a href="carousel.html#">选项1</a>
              </li>
              <li><a href="carousel.html#">选项2</a>
              </li>
            </ul>
            <a class="close-link">
              <i class="fa fa-times"></i>
            </a>
          </div>
        </div>
        <div class="ibox-content">
          <div class="carousel slide" id="carousel1">
            <div class="carousel-inner">
              <div class="item active">
                <img alt="image" class="img-responsive" src="img/lunbotu/classrooms/01.jpg">
              </div>
              <div class="item">
                <img alt="image" class="img-responsive" src="img/lunbotu/classrooms/02.jpg">
              </div>
              <div class="item ">
                <img alt="image" class="img-responsive" src="img/lunbotu/classrooms/12.jpg">
              </div>
              <div class="item ">
                <img alt="image" class="img-responsive" src="img/lunbotu/classrooms/31.jpg">
              </div>
              <div class="item ">
                <img alt="image" class="img-responsive" src="img/lunbotu/classrooms/44.jpg">
              </div>
              <div class="item ">
                <img alt="image" class="img-responsive" src="img/lunbotu/classrooms/44.jpg">
              </div>
            </div>
            <a data-slide="prev" href="carousel.html#carousel1" class="left carousel-control">
              <span class="icon-prev"></span>
            </a>
            <a data-slide="next" href="carousel.html#carousel1" class="right carousel-control">
              <span class="icon-next"></span>
            </a>
          </div>
        </div>
      </div>
    </div>
    <div class="col-sm-7">
      <div class="ibox float-e-margins">
        <div class="ibox-title">
          <h5>图说华水</h5>
          <div class="ibox-tools">
            <a class="collapse-link">
              <i class="fa fa-chevron-up"></i>
            </a>
            <a class="dropdown-toggle" data-toggle="dropdown" href="carousel.html#">
              <i class="fa fa-wrench"></i>
            </a>
            <ul class="dropdown-menu dropdown-user">
              <li><a href="carousel.html#">选项1</a>
              </li>
              <li><a href="carousel.html#">选项2</a>
              </li>
            </ul>
            <a class="close-link">
              <i class="fa fa-times"></i>
            </a>
          </div>
        </div>
        <div class="ibox-content ">
          <img alt="雪后的校园" class="img-responsive" src="img/lunbotu/tushuo/01.jpg">
        </div>
      </div>
    </div>
  </div>
  <div class="row">
    <div class="col-sm-12">
      <div class="ibox float-e-margins">
        <div class="ibox-title">
          <h5>校园风光</h5>
          <div class="ibox-tools">
            <a class="collapse-link">
              <i class="fa fa-chevron-up"></i>
            </a>
            <a class="dropdown-toggle" data-toggle="dropdown" href="carousel.html#">
              <i class="fa fa-wrench"></i>
            </a>
            <ul class="dropdown-menu dropdown-user">
              <li><a href="carousel.html#">选项1</a>
              </li>
              <li><a href="carousel.html#">选项2</a>
              </li>
            </ul>
            <a class="close-link">
              <i class="fa fa-times"></i>
            </a>
          </div>
        </div>
        <div class="ibox-content">
          <a class="fancybox" href="img/lunbotu/huashui/01.jpg" title="图片1">
            <img alt="image" src="img/lunbotu/huashui/01.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/02.jpg" title="图片2">
            <img alt="image" src="img/lunbotu/huashui/02.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/03.jpg" title="图片3">
            <img alt="image" src="img/lunbotu/huashui/03.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/04.jpg" title="图片4">
            <img alt="image" src="img/lunbotu/huashui/04.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/05.jpg" title="图片5">
            <img alt="image" src="img/lunbotu/huashui/05.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/06.jpg" title="图片6">
          <img alt="image" src="img/lunbotu/huashui/06.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/07.jpg" title="图片7">
            <img alt="image" src="img/lunbotu/huashui/07.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/08.jpg" title="图片8">
            <img alt="image" src="img/lunbotu/huashui/08.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/09.jpg" title="图片9">
            <img alt="image" src="img/lunbotu/huashui/09.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/10.jpg" title="图片10">
            <img alt="image" src="img/lunbotu/huashui/10.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/11.jpg" title="图片11">
            <img alt="image" src="img/lunbotu/huashui/11.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/12.jpg" title="图片12">
            <img alt="image" src="img/lunbotu/huashui/12.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/13.jpg" title="图片13">
            <img alt="image" src="img/lunbotu/huashui/13.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/14.jpg" title="图片14">
            <img alt="image" src="img/lunbotu/huashui/14.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/15.jpg" title="图片15">
            <img alt="image" src="img/lunbotu/huashui/15.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/16.jpg" title="图片16">
            <img alt="image" src="img/lunbotu/huashui/16.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/17.jpg" title="图片17">
            <img alt="image" src="img/lunbotu/huashui/17.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/18.jpg" title="图片18">
            <img alt="image" src="img/lunbotu/huashui/18.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/19.jpg" title="图片19">
            <img alt="image" src="img/lunbotu/huashui/19.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/20.jpg" title="图片20">
            <img alt="image" src="img/lunbotu/huashui/20.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/21.jpg" title="图片21">
            <img alt="image" src="img/lunbotu/huashui/21.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/22.jpg" title="图片22">
            <img alt="image" src="img/lunbotu/huashui/22.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/23.jpg" title="图片23">
            <img alt="image" src="img/lunbotu/huashui/23.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/24.jpg" title="图片24">
            <img alt="image" src="img/lunbotu/huashui/24.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/25.jpg" title="图片25">
            <img alt="image" src="img/lunbotu/huashui/25.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/26.jpg" title="图片26">
            <img alt="image" src="img/lunbotu/huashui/26.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/27.jpg" title="图片27">
            <img alt="image" src="img/lunbotu/huashui/27.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/28.jpg" title="图片28">
            <img alt="image" src="img/lunbotu/huashui/28.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/29.jpg" title="图片29">
            <img alt="image" src="img/lunbotu/huashui/29.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/30.jpg" title="图片30">
            <img alt="image" src="img/lunbotu/huashui/30.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/31.jpg" title="图片31">
            <img alt="image" src="img/lunbotu/huashui/31.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/32.jpg" title="图片32">
            <img alt="image" src="img/lunbotu/huashui/32.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/33.jpg" title="图片33">
            <img alt="image" src="img/lunbotu/huashui/33.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/34.jpg" title="图片34">
            <img alt="image" src="img/lunbotu/huashui/34.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/35.jpg" title="图片35">
            <img alt="image" src="img/lunbotu/huashui/35.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/36.jpg" title="图片36">
            <img alt="image" src="img/lunbotu/huashui/36.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/37.jpg" title="图片37">
            <img alt="image" src="img/lunbotu/huashui/37.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/38.jpg" title="图片38">
            <img alt="image" src="img/lunbotu/huashui/38.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/39.jpg" title="图片39">
            <img alt="image" src="img/lunbotu/huashui/39.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/40.jpg" title="图片40">
            <img alt="image" src="img/lunbotu/huashui/40.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/41.jpg" title="图片41">
            <img alt="image" src="img/lunbotu/huashui/41.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/42.jpg" title="图片42">
            <img alt="image" src="img/lunbotu/huashui/42.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/43.jpg" title="图片43">
            <img alt="image" src="img/lunbotu/huashui/43.jpg" />
          </a>
          <a class="fancybox" href="img/lunbotu/huashui/44.jpg" title="图片44">
            <img alt="image" src="img/lunbotu/huashui/44.jpg" />
          </a>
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

<!-- Fancy box -->
<script src="js/plugins/fancybox/jquery.fancybox.js"></script>


<script>
  $(document).ready(function () {
    $('.fancybox').fancybox({
      openEffect: 'none',
      closeEffect: 'none'
    });
  });
</script>

<script type="text/javascript" src="http://tajs.qq.com/stats?sId=9051096" charset="UTF-8"></script>
<!--统计代码，可删除-->

</body>

</html>
