package com.wuwu.basic.servlet;

import com.alibaba.fastjson.JSONObject;
import com.wuwu.basic.bean.BorrowCard;
import com.wuwu.basic.bean.Student;
import com.wuwu.basic.service.IBorrowCardService;
import com.wuwu.basic.service.IStudentService;
import com.wuwu.basic.service.impl.BorrowCardService;
import com.wuwu.basic.service.impl.StudentServiceImpl;
import com.wuwu.sys.servlet.BaseServlet;
import com.wuwu.sys.utils.Constant;
import com.wuwu.sys.utils.DateUtils;
import com.wuwu.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet(name = "borrowCardServlet",urlPatterns = {"/basic/borrowCardServlet"})
public class BorrowCardServlet extends BaseServlet {
    private IBorrowCardService service = new BorrowCardService();
    private IStudentService studentService = new StudentServiceImpl();
    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp);//处理分页操作
        //获取当前登录的用户信息
        service.listPage(pageUtils,getCurrentLoginUser(req,resp));
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        req.getRequestDispatcher("/basic/borrowCard/list.jsp").forward(req,resp);
    }

    /**
     * 添加和更新页面
     * @param req
     * @param resp
     * @throws Exception
     */
    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //需要查询出所有的学生信息
        List<Student> list = studentService.list();
        req.setAttribute("stus",list);
        String id = req.getParameter(Constant.PARAMETER_ID);
        if(StringUtils.isNotEmpty(id)){
            //更新
            BorrowCard entity = service.findById(Integer.parseInt(id));
            req.setAttribute(Constant.UPDATE_ENTITY,entity);
        }
        //进入添加或者更新页面
        req.getRequestDispatcher("/basic/borrowCard/addOrUpdate.jsp").forward(req,resp);
    }

    /**
     * 获取页面提交的数据
     * @param req
     * @param resp
     * @throws Exception
     */
    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //获取表单提交的数据
        String id = req.getParameter(Constant.PARAMETER_ID);
        String stuid = req.getParameter("stuid");
        String starttime = req.getParameter("starttime");
        String endtime = req.getParameter("endtime");
        String state = req.getParameter("state");

        BorrowCard card = new BorrowCard();
        if(StringUtils.isNotEmpty(state)){
            card.setState(Integer.parseInt(state));
        }else {
            card.setState(0); //如果状态为空，设置state为空闲状态
        }

        if(StringUtils.isNotEmpty(stuid)){
            Integer stuId = Integer.parseInt(stuid);
            Student stu = studentService.findById(stuId);
            card.setStuid(stuId);
            card.setStuname(stu.getName());
            card.setUserid(stu.getAccount());
        }
        if(StringUtils.isNotEmpty(starttime)){
            //日期格式的字符串转换
            card.setStarttime(DateUtils.stringToDate(starttime,DateUtils.DATE_PARTTERN1));
        }
        if(StringUtils.isNotEmpty(endtime)){
            card.setEndtime(DateUtils.stringToDate(endtime,DateUtils.DATE_PARTTERN1));
        }

        if (StringUtils.isNotEmpty(id)) {
            //更新
            card.setId(Integer.parseInt(id));
            service.updateById(card);
        }else {
            service.save(card);
        }
        resp.sendRedirect("/basic/borrowCardServlet?action=list");
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter(Constant.PARAMETER_ID);
        //删除操作本质上做的是移除操作，更新状态为2
        BorrowCard entity = service.findById(Integer.parseInt(id));
        entity.setState(2);
        service.updateById(entity);
        PrintWriter writer = resp.getWriter();
        writer.write("ok");
        writer.flush();
    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }

    /**
     * 检查当前登录用户是否有可用的凭证
     * @param req
     * @param resp
     * @throws Exception
     */
    public  void checkHaveCard(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //根据当前登录的用户 查询对应的凭证信息
        List<BorrowCard> list = service.listCanUseCard(getCurrentLoginUser(req,resp).getId());
        Map<String,Object> map = new HashMap<>();

        String msg = "error";
        if(list != null && list.size() > 0){
            msg  = "ok";
        }
        map.put("msg",msg);
        map.put("cards",list);
        //把这个map转换为Json数据
        String s = JSONObject.toJSONString(map);
        //设置响应的编码
        resp.setContentType("application/json;charset=utf-8");
        PrintWriter writer = resp.getWriter();
        writer.write(s);
        writer.flush();
    }
}
