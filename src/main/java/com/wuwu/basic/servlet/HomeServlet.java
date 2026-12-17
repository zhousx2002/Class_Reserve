package com.wuwu.basic.servlet;

import com.alibaba.fastjson.JSONObject;
import com.wuwu.basic.bean.ClassRoom;
import com.wuwu.basic.bean.ClassType;
import com.wuwu.basic.bean.EchartsData3;
import com.wuwu.basic.service.IApplicationRecordService;
import com.wuwu.basic.service.IClassRoomService;
import com.wuwu.basic.service.IClassTypeService;
import com.wuwu.basic.service.impl.ApplicationRecordServiceImpl;
import com.wuwu.basic.service.impl.ClassRoomServiceImpl;
import com.wuwu.basic.service.impl.ClassTypeServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet(name = "homeServlet",urlPatterns = {"/basic/homeServlet"})
public class HomeServlet extends HttpServlet {
    private IClassTypeService typeService = new ClassTypeServiceImpl();
    private IClassRoomService classRoomService = new ClassRoomServiceImpl();

    private IApplicationRecordService applicationRecordService = new ApplicationRecordServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //查询统计相关的数据 查询出所有的类别信息。以及对应的类型的教室数量
        List<ClassType> types = typeService.list();
        //需要返回的统计的数据
        List<String> typeNames = new ArrayList<>();
        List<Integer> classNums = new ArrayList<>();
        //为饼图生成相关的数据
        List<Map<String,Object>> charts2 = new ArrayList<>();
        if (types != null && types.size() >0) {
            for(ClassType type : types){
                //根据类型的编号查询教室的数量
                ClassRoom classRoom = new ClassRoom();
                classRoom.setTypeId(type.getId());
                List<ClassRoom> list = classRoomService.list(classRoom);
                typeNames.add(type.getName());
                classNums.add(list.size());

                //pie
                Map<String,Object> map = new HashMap<>();
                map.put("name",type.getName());
                map.put("value",list.size());
                charts2.add(map);

            }
        }

        //统计每个院系对应的申请记录
        List<EchartsData3> data3s =  applicationRecordService.getEchartsData3();
        //把统计的结果集拆分为院系名称和申请的数量
        List<String> departNames = new ArrayList<>();
        List<Integer> departNums = new ArrayList<>();
        if(data3s != null && data3s.size() > 0){
            for (EchartsData3 data3 : data3s){
                departNames.add(data3.getName());
                departNums.add(data3.getRecodernum());
            }
        }

        //返回的统计数据通过Map统一处理
        //第一个统计图
        Map<String,Object> map = new HashMap<>();
        map.put("typeNames",typeNames);
        map.put("classNums",classNums);

        //第二个统计图
        map.put("charts2",charts2);

        //第三个统计图
        //每个院系对应的申请记录的返回
        map.put("departNames",departNames);
        map.put("departNums",departNums);

        resp.setContentType("application/json;charset=utf-8");
        String json = JSONObject.toJSONString(map);
        PrintWriter writer = resp.getWriter();
        writer.write(json);
        writer.flush();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req,resp);
    }
}
