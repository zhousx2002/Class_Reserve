package com.wuwu.basic.servlet;

import com.alibaba.fastjson.JSONArray;
import com.wuwu.basic.bean.Classes;
import com.wuwu.basic.bean.Depart;
import com.wuwu.basic.service.IClassesService;
import com.wuwu.basic.service.IDepartService;
import com.wuwu.basic.service.impl.ClassesServiceImpl;
import com.wuwu.basic.service.impl.DepartServiceImpl;
import com.wuwu.sys.servlet.BaseServlet;
import com.wuwu.sys.utils.Constant;
import com.wuwu.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "classesServlet",urlPatterns = {"/basic/classesServlet"})
public class ClassesServlet extends BaseServlet {
    private IClassesService service = new ClassesServiceImpl();
    private IDepartService departService = new DepartServiceImpl();

    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp);
        service.listPage(pageUtils);
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        //页面跳转
        req.getRequestDispatcher("/basic/classes/list.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter("id");
        if(StringUtils.isNotEmpty(id)){
            //更新
            Classes entity = service.findById(Integer.parseInt(id));
            req.setAttribute(Constant.UPDATE_ENTITY,entity);
        }
        //需要分配院系，所以此处需要查询出所有的院系信息
        List<Depart> departs = departService.list();
        req.setAttribute(Constant.DEPARTS,departs);
        req.getRequestDispatcher("/basic/classes/addOrUpdate.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //接收表单的数据
        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String notes = req.getParameter("notes");
        String departId = req.getParameter("departId");
        Classes cls = new Classes();
        cls.setName(name);
        cls.setNotes(notes);
        if(StringUtils.isNotEmpty(departId)){
            //说明有分配院系，那么要查询名称
            Depart depart = departService.findById(Integer.parseInt(departId));
            cls.setDepartId(Integer.parseInt(departId));
            cls.setDepartName(depart.getName());
        }
        if(StringUtils.isNotEmpty(id)){
            //更新
            cls.setId(Integer.parseInt(id));
            service.updateById(cls);
        }else {
            //添加
            service.save(cls);
        }
        resp.sendRedirect("/basic/classesServlet?action=list");
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter("id");
        service.deleteById(Integer.parseInt(id));
        //ajax 异步响应
        PrintWriter writer = resp.getWriter();
        writer.write("ok");
        writer.flush();
    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }

    /**
     * 根据院系编号查询班级信息
     * @param req
     * @param resp
     * @throws Exception
     */
    public void findByDepartId(HttpServletRequest req, HttpServletResponse resp) throws Exception{
        //获取传递的部门编号
        String departId = req.getParameter("departId");
        Classes cls = new Classes();
        cls.setDepartId(Integer.parseInt(departId));
        List<Classes> list = service.list(cls);
        //需要把这个集合对象转换我为JSON字符串响应给前端的客户端
        String json = JSONArray.toJSONString(list);
        //设置字符编码方式
        resp.setContentType("application/json;charset=utf-8");
        PrintWriter writer = resp.getWriter();
        writer.write(json);
        writer.flush();
    }
}
