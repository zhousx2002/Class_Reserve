package com.wuwu.sys.servlet;

import com.wuwu.sys.bean.SysProblem;
import com.wuwu.sys.service.IProblemService;
import com.wuwu.sys.service.impl.ProblemServiceImpl;
import com.wuwu.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "problemServlet",urlPatterns = {"/sys/problemServlet"})
public class ProblemServlet extends BaseServlet{

    private IProblemService service = new ProblemServiceImpl();

   @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
       List<SysProblem> list = service.list(null);
       req.setAttribute("list",list);
       req.getRequestDispatcher("/sys/problem/list.jsp").forward(req, resp);
    }

    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {
    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //发布
        String id = req.getParameter("id");
        String username = req.getParameter("username");
        String title = req.getParameter("title");
        String notes = req.getParameter("notes");
        String status = req.getParameter("status");

        SysProblem problem = new SysProblem();

        problem.setUsername(username);
        problem.setTitle(title);
        problem.setNotes(notes);

        if(StringUtils.isNotEmpty(id)){
            //更新反馈状态
            problem.setId(Integer.parseInt(id));
            problem.setStatus(Integer.parseInt(status));
            service.updateById(problem);
        }
        if(StringUtils.isEmpty(id)){
            //添加
            problem.setStatus(0);
            service.save(problem);
        }
        resp.sendRedirect("/sys/problemServlet?action=list");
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
}
