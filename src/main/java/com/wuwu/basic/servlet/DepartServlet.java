package com.wuwu.basic.servlet;

import com.wuwu.basic.bean.Depart;
import com.wuwu.basic.service.IDepartService;
import com.wuwu.basic.service.impl.DepartServiceImpl;
import com.wuwu.sys.servlet.BaseServlet;
import com.wuwu.sys.utils.Constant;
import com.wuwu.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

@WebServlet(name = "departServlet",urlPatterns = {"/basic/departServlet"})
public class DepartServlet extends BaseServlet {
    private IDepartService service = new DepartServiceImpl();

    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp);
        service.listPage(pageUtils);
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        //页面跳转
        req.getRequestDispatcher("/basic/depart/list.jsp").forward(req,resp);
    }

    /**
     * 添加还是更新
     * @param req
     * @param resp
     * @throws Exception
     */
    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter("id");
        if(StringUtils.isNotEmpty(id)){
            //说明是更新
            Depart entity = service.findById(Integer.parseInt(id));
            req.setAttribute("entity",entity);
        }
        req.getRequestDispatcher("/basic/depart/addOrUpdate.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //接收表单提交的数据
        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String notes = req.getParameter("notes");
        Depart depart = new Depart();
        depart.setName(name);
        depart.setNotes(notes);
        if(StringUtils.isNotEmpty(id)){
            //更新
            depart.setId(Integer.parseInt(id));
            service.updateById(depart);
        }else {
            //保存数据
            service.save(depart);
        }
        //更新或者添加后需要重新查询相关的数据
        resp.sendRedirect("/basic/departServlet?action=list");
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter("id");
        //TODO 可以增加应该院系的检查操作。也就是如果id存在于班级表中。那么就不让删除
        service.deleteById(Integer.parseInt(id));
        PrintWriter writer = resp.getWriter();
        writer.write("ok");
        writer.flush();
//        resp.sendRedirect("/basic/departServlet?action=list");
    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }
}
