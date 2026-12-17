package com.wuwu.basic.servlet;

import com.wuwu.basic.bean.ClassRoom;
import com.wuwu.basic.bean.ClassType;
import com.wuwu.basic.service.IClassRoomService;
import com.wuwu.basic.service.IClassTypeService;
import com.wuwu.basic.service.impl.ClassRoomServiceImpl;
import com.wuwu.basic.service.impl.ClassTypeServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "showClassServlet",urlPatterns = {"/basic/showClassServlet"})
public class ShowServlet extends HttpServlet {
    private IClassTypeService typeService = new ClassTypeServiceImpl();
    private IClassRoomService classRoomService = new ClassRoomServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //查询出所有的类别信息
        List<ClassType> list = typeService.list();
        if (list != null && list.size() > 0){
            //遍历 每个类型 查询对应的教室信息
            for (ClassType type : list){
                ClassRoom classRoom = new ClassRoom();
                classRoom.setTypeId(type.getId());
                List<ClassRoom> classRooms = classRoomService.list(classRoom);
                type.setClassRooms(classRooms);
            }
        }
        req.setAttribute("list",list);
        req.getRequestDispatcher("/basic/classRoom/showClass.jsp").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req,resp);
    }
}
