package com.wuwu.basic.servlet;

import com.wuwu.basic.bean.ClassRoom;
import com.wuwu.basic.bean.ClassType;
import com.wuwu.basic.service.IClassRoomService;
import com.wuwu.basic.service.IClassTypeService;
import com.wuwu.basic.service.impl.ClassRoomServiceImpl;
import com.wuwu.basic.service.impl.ClassTypeServiceImpl;
import com.wuwu.sys.servlet.BaseServlet;
import com.wuwu.sys.utils.Constant;
import com.wuwu.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "classRoomServlet",urlPatterns = {"/basic/classRoomServlet"})
public class ClassRoomServlet extends BaseServlet {
    private IClassRoomService service = new ClassRoomServiceImpl();
    private IClassTypeService typeService = new ClassTypeServiceImpl();
    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp);
        service.listPage(pageUtils);
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        req.getRequestDispatcher("/basic/classRoom/list.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter(Constant.PARAMETER_ID);
        if(StringUtils.isNotEmpty(id)){
            //说明是更新
            ClassRoom entity = service.findById(Integer.parseInt(id));
            req.setAttribute(Constant.UPDATE_ENTITY,entity);
        }
        //查询出所有的教室类别信息
        List<ClassType> list = typeService.list();
        req.setAttribute("types",list);
        req.getRequestDispatcher("/basic/classRoom/addOrUpdate.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //接收表单提交的数据
        String id = req.getParameter(Constant.PARAMETER_ID);
        String name = req.getParameter("name");
        String notes = req.getParameter("notes");
        String capacity = req.getParameter("capacity");
        String classtype = req.getParameter("classtype");
        String img = req.getParameter("img");
        String typeId = req.getParameter("typeId");
        String state = req.getParameter("state");

        ClassRoom classRoom = new ClassRoom();
        classRoom.setName(name);
        classRoom.setNotes(notes);
        classRoom.setCapacity(capacity);
        classRoom.setImg(img);
        classRoom.setClasstype(classtype);

        if(StringUtils.isNotEmpty(typeId)){
            ClassType type = typeService.findById(Integer.parseInt(typeId));
            classRoom.setTypeId(Integer.parseInt(typeId));
            classRoom.setTypename(type.getName());
        }

        if(StringUtils.isNotEmpty(id)){
            if(StringUtils.isNotEmpty(state)){
                classRoom.setState(Integer.parseInt(state));
            }
            //更新
            classRoom.setId(Integer.parseInt(id));
            service.updateById(classRoom);
        }else {
            classRoom.setState(0);
            //保存数据
            service.save(classRoom);
        }
        //更新或者添加后需要重新查询相关的数据
        resp.sendRedirect("/basic/classRoomServlet?action=list");
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //同样的需要做删除数据的校验。也就是如果这个教室已经被分配了。那么就不能删除该记录
        //TODO 删除数据的校验
        String id = req.getParameter(Constant.PARAMETER_ID);
        service.deleteById(Integer.parseInt(id));
        PrintWriter writer = resp.getWriter();
        writer.write("ok");
        writer.flush();
    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }
}
