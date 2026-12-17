package com.wuwu.basic.servlet;

import com.wuwu.basic.bean.ClassType;
import com.wuwu.basic.bean.Depart;
import com.wuwu.basic.service.IClassTypeService;
import com.wuwu.basic.service.impl.ClassTypeServiceImpl;
import com.wuwu.sys.servlet.BaseServlet;
import com.wuwu.sys.utils.Constant;
import com.wuwu.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

@WebServlet(name = "classTypeServlet",urlPatterns = {"/basic/classTypeServlet"})
public class ClassTypeServlet extends BaseServlet {
    private IClassTypeService service = new ClassTypeServiceImpl();
    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp);
        service.listPage(pageUtils);
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        req.getRequestDispatcher("/basic/classType/list.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter(Constant.PARAMETER_ID);
        if(StringUtils.isNotEmpty(id)){
            //说明是更新
            ClassType entity = service.findById(Integer.parseInt(id));
            req.setAttribute(Constant.UPDATE_ENTITY,entity);
        }
        req.getRequestDispatcher("/basic/classType/addOrUpdate.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //接收表单提交的数据
        String id = req.getParameter(Constant.PARAMETER_ID);
        String name = req.getParameter("name");
        String notes = req.getParameter("notes");
        ClassType type = new ClassType();
        type.setName(name);
        type.setNotes(notes);
        if(StringUtils.isNotEmpty(id)){
            //更新
            type.setId(Integer.parseInt(id));
            service.updateById(type);
        }else {
            //保存数据
            service.save(type);
        }
        //更新或者添加后需要重新查询相关的数据
        resp.sendRedirect("/basic/classTypeServlet?action=list");
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //同样的需要做删除数据的校验。也就是如果这个类型已经被教室分配了。那么就不能删除该记录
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
