<%--
  Created by IntelliJ IDEA.
  User: Zhou
  Date: 2024/4/16
  Time: 16:08
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%--首页面--%>

<html>
<head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />

    <!--360浏览器优先以webkit内核解析-->

    <title>首页</title>

    <link rel="shortcut icon" href="favicon.ico" />
    <link href="css/bootstrap.min.css?v=3.3.7" rel="stylesheet" />
    <link href="css/font-awesome.css?v=4.4.0" rel="stylesheet" />

    <link href="css/animate.css" rel="stylesheet" />
    <link href="css/style.css?v=4.1.0" rel="stylesheet" />

    <style>
        .weather-iframe {
            border: none;
            width: 280px;
            height: 140px;
            margin: 0;
            overflow: hidden; /* 防止内容溢出时显示滚动条 */
        }

    </style>
</head>

<body class="gray-bg">
<div class="row border-bottom white-bg dashboard-header">
    <div class="col-sm-8">
        <blockquote class="text-warning" style="font-size: 14px;">
            基于Servlet实现的华北水利水电大学空闲教室资源管理系统
            <br />Servlet+JSP项目…
            <br />数据库使用的是MySQL…
            <br />通过Apache DBUtils来完成数据库的操作…………

        </blockquote>
    </div>
    <div class="col-sm-3">
        <span id="time" style="margin-left: 110px;font-size: 14px"></span>
        <iframe name="weather_inc" class="weather-iframe"
                src="http://i.tianqi.com/index.php?c=code&id=7">
        </iframe>
        <script src="https://code.jquery.com/jquery-3.1.1.min.js"></script>
    </div>
    <div class="col-sm-1">
        <%--    <div class="ibox" style="height: 160px">--%>
        <%--      <div class="ibox-title">--%>
        <%--        <h5>动画：Wandering cubes</h5>--%>
        <%--      </div>--%>
        <%--      <div class="ibox-content">--%>
        <%--        <div class="spiner-example">--%>
        <div class="sk-spinner sk-spinner-wandering-cubes">
            <div class="sk-cube1"></div>
            <div class="sk-cube2"></div>
        </div>
        <%--        </div>--%>
        <%--      </div>--%>
        <%--    </div>--%>
    </div>
    <div class="col-sm-12">
        <div class="ibox float-e-margins">
            <div class="ibox-title">
                <h5>统计教室信息-折线图</h5>
                <div class="ibox-tools">
                    <a class="collapse-link">
                        <i class="fa fa-chevron-up"></i>
                    </a>
                    <a class="dropdown-toggle" data-toggle="dropdown" href="graph_flot.html#">
                        <i class="fa fa-wrench"></i>
                    </a>
                    <ul class="dropdown-menu dropdown-user">
                        <li><a href="graph_flot.html#">选项1</a>
                        </li>
                        <li><a href="graph_flot.html#">选项2</a>
                        </li>
                    </ul>
                    <a class="close-link">
                        <i class="fa fa-times"></i>
                    </a>
                </div>
            </div>
            <div class="ibox-content">
                <div class="echarts" id="echarts-class-chart1" style="height: 400px"></div>
            </div>
        </div>
    </div>
    <div class="col-sm-12">
        <div class="ibox float-e-margins">
            <div class="ibox-title">
                <h5>统计教室信息-饼图</h5>
                <div class="ibox-tools">
                    <a class="collapse-link">
                        <i class="fa fa-chevron-up"></i>
                    </a>
                    <a class="dropdown-toggle" data-toggle="dropdown" href="graph_flot.html#">
                        <i class="fa fa-wrench"></i>
                    </a>
                    <ul class="dropdown-menu dropdown-user">
                        <li><a href="graph_flot.html#">选项1</a>
                        </li>
                        <li><a href="graph_flot.html#">选项2</a>
                        </li>
                    </ul>
                    <a class="close-link">
                        <i class="fa fa-times"></i>
                    </a>
                </div>
            </div>
            <div class="ibox-content">
                <div class="echarts" id="echarts-class-chart2" style="height: 400px"></div>
            </div>
        </div>
    </div>

    <div class="col-sm-12">
        <div class="ibox float-e-margins">
            <div class="ibox-title">
                <h5>院系申请使用记录-柱状图</h5>
                <div class="ibox-tools">
                    <a class="collapse-link">
                        <i class="fa fa-chevron-up"></i>
                    </a>
                    <a class="dropdown-toggle" data-toggle="dropdown" href="graph_flot.html#">
                        <i class="fa fa-wrench"></i>
                    </a>
                    <ul class="dropdown-menu dropdown-user">
                        <li><a href="graph_flot.html#">选项1</a>
                        </li>
                        <li><a href="graph_flot.html#">选项2</a>
                        </li>
                    </ul>
                    <a class="close-link">
                        <i class="fa fa-times"></i>
                    </a>
                </div>
            </div>
            <div class="ibox-content">
                <div class="echarts" id="echarts-class-chart3" style="height: 400px"></div>
            </div>
        </div>
    </div>

</div>

<!-- 全局js -->
<script src="js/jquery.min.js?v=2.1.4"></script>
<script src="js/bootstrap.min.js?v=3.3.7"></script>
<script src="js/plugins/layer/layer.min.js"></script>

<!-- 自定义js -->
<script src="js/content.js"></script>

<!-- ECharts -->
<script src="js/echarts.min.js"></script>

<!-- 欢迎信息 -->
<script src="js/welcome.js"></script>

<script type="text/javascript">
    function mytime(){
        var a = new Date();
        var b = a.toLocaleTimeString();
        var c = a.toLocaleDateString();
        document.getElementById("time").innerHTML = c+"&nbsp"+b;
    }
    setInterval(function() {mytime()},1000);
</script>

<script type="text/javascript">

    $(document).ready(function () {
        initChart1()
        initChart2()
        initChart3()

    });

    //第一个统计图
    function initChart1(){
        //基于准备好的dom,初始化echarts实例
        var myChart = echarts.init(document.getElementById('echarts-class-chart1'));
        //制定图标的配置项和数据
        var option = {
            tooltip:{},
            legend:{
                data:['数量']
            },
            xAxis:{
                data:['','','','','','']
            },
            yAxis:{},
            series:[
                {
                    name:'教室数量',
                    type:'line',
                    data:[5,20,36,10,10,20]
                }
            ]
        };
        //使用刚指定的配置项和数据显示图标
        myChart.setOption(option);
        //需要去后台加载相关的数据
        $.get("/basic/homeServlet",function (data){
            //更新option中的信息
            option.xAxis.data = data.typeNames
            option.series[0].data = data.classNums
            //使用刚指定的配置项和数据显示图标
            myChart.setOption(option);
        })
    }

    //第二个统计图
    function initChart2(){
        //基于准备好的dom,初始化echarts实例
        var myChart = echarts.init(document.getElementById('echarts-class-chart2'));
        //制定图标的配置项和数据
        var option = {
            tooltip: {
                trigger:'item'
            },
            legend:{
                orient:'vertical',
                left:'left'
            },
            series: [
                {
                    type: 'pie',
                    data: [
                        {
                            value: 335,
                            name: '1'
                        },
                        {
                            value: 234,
                            name: '2'
                        }, {
                            value: 1548,
                            name: '3'
                        }
                    ]
                }
            ]
        };
        //使用刚指定的配置项和数据显示图标
        myChart.setOption(option);
        //使用刚指定的配置项和数据显示图标
        myChart.setOption(option);
        //需要去后台加载相关的数据
        $.get("/basic/homeServlet",function (data){
            //更新option中的信息
            option.series[0].data = data.charts2
            //使用刚指定的配置项和数据显示图标
            myChart.setOption(option);
        })
    }

    //第三个统计图
    function initChart3(){
        //基于准备好的dom,初始化echarts实例
        var myChart = echarts.init(document.getElementById('echarts-class-chart3'));
        //制定图标的配置项和数据
        var option = {
            tooltip:{},
            legend:{
                data:['数量']
            },
            xAxis:{
                data:['','','','','','']
            },
            yAxis:{},
            series:[
                {
                    name:'各院系申请信息',
                    type:'bar',
                    data:[5,20,36,10,10,20]
                }
            ]
        };
        //使用刚指定的配置项和数据显示图标
        myChart.setOption(option);
        //需要去后台加载相关的数据
        $.get("/basic/homeServlet",function (data){
            //更新option中的信息
            option.xAxis.data = data.departNames
            option.series[0].data = data.departNums
            //使用刚指定的配置项和数据显示图标
            myChart.setOption(option);
        })
    }

</script>
</body>
</html>
