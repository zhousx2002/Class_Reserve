package com.wuwu.sys.servlet;

import com.wuwu.sys.bean.SysMenu;
import com.wuwu.sys.bean.SysProclaim;
import com.wuwu.sys.service.IProclaimService;
import com.wuwu.sys.service.impl.ProclaimServiceImpl;
import com.wuwu.sys.utils.Constant;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "proclaimServlet",urlPatterns = {"/sys/proclaimServlet"})
public class ProclaimServlet extends BaseServlet{

    private IProclaimService service = new ProclaimServiceImpl();

   @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
       List<SysProclaim> list = service.list(null);
       req.setAttribute("list",list);
        req.getRequestDispatcher("/sys/proclaim/mail_detail.jsp").forward(req, resp);
    }

    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //发布
        String id = req.getParameter("id");
        String title = req.getParameter("title");
        String announcement = req.getParameter("announcement");

        SysProclaim proclaim = new SysProclaim();

        proclaim.setTitle(title);
        proclaim.setAnnouncement(announcement);

        service.save(proclaim);
        resp.sendRedirect("/sys/proclaimServlet?action=list");
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter("id");
        service.deleteById(Integer.parseInt(id));

        PrintWriter writer = resp.getWriter();
        writer.write("ok");
        writer.flush();
    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }
}
