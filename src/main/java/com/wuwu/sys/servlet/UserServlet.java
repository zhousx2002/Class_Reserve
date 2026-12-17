package com.wuwu.sys.servlet;

import com.wuwu.sys.bean.SysRole;
import com.wuwu.sys.bean.SysUser;
import com.wuwu.sys.service.IRoleService;
import com.wuwu.sys.service.IUserService;
import com.wuwu.sys.service.impl.RoleServiceImpl;
import com.wuwu.sys.service.impl.UserServiceImpl;
import com.wuwu.sys.utils.Constant;
import com.wuwu.sys.utils.PageUtils;
import com.wuwu.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "userServlet",urlPatterns = {"/sys/userServlet"})
public class UserServlet extends BaseServlet{

    private IUserService service = new UserServiceImpl();
    private IRoleService roleService = new RoleServiceImpl();

    /**
     * 查询用户信息
     * @param req
     * @param resp
     * @throws Exception
     */
    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req,resp);//调用父类中的方法完成分页数据的处理
        //做分页的查询
        service.listPage(pageUtils);
        //把查询的用户数据存储在request作用域中
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        //通过服务端转发的方式跳转页面
        req.getRequestDispatcher("/sys/user/list.jsp").forward(req, resp);
    }

    /**
     * 更新用户信息
     * @param req
     * @param resp
     * @throws Exception
     */
    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //查询出所有的角色信息
        List<SysRole> roles = roleService.list(null);
        req.setAttribute("roles",roles);
        //需要获取客户端提交的id信息
        String id  = req.getParameter("id");
        if(StringUtils.isNotEmpty(id)){
            //说明是更新操作，则需要根据id查询出用户的具体信息
            SysUser user = service.findById(Integer.parseInt(id));
            req.setAttribute("entity",user);
        }
        //表示需要进入到addOrUpdate.jsp页面   跳转到添加用户界面去更新
        req.getRequestDispatcher("/sys/user/addOrUpdate.jsp").forward(req, resp);
    }

    /**
     * 添加用户信息
     * @param req
     * @param resp
     * @throws Exception
     */
    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //表示添加数据
        //获取客户端提交的数据
        String id = req.getParameter("id");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String nickname = req.getParameter("nickname");
        String img = req.getParameter("img");
        String roleId = req.getParameter("roleId");

        SysUser user = new SysUser();
        if(StringUtils.isNotEmpty(roleId)){
            //根据角色id查询出对应的信息
            SysRole role = roleService.findById(Integer.parseInt(roleId));
            user.setRoleId(Integer.parseInt(roleId));
            user.setRolename(role.getName());
        }
        user.setUsername(username);
        user.setPassword(password);
        user.setNickname(nickname);
        user.setImg(img);
        //更新用户信息
        if(StringUtils.isNotEmpty(id)){
            //表示是更新操作
            user.setId(Integer.parseInt(id));
            service.updateById(user);//更新用户信息
        }else {
            //表示是添加操作
            //调用Service的方法完成数据的存储
            service.save(user);
        }
        //要做数据的查询
        resp.sendRedirect("/sys/userServlet?action="+ Constant.BASE_ACTION_LIST);
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter("id");
        int count = service.deleteById(Integer.parseInt(id));
        PrintWriter writer = resp.getWriter();
        writer.write(count+"");
        writer.flush();
        writer.close();
    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }

    public void register(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //表示添加数据
        //获取客户端提交的数据
        String id = req.getParameter("id");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String nickname = req.getParameter("nickname");
        String img = req.getParameter("img");
        String roleId = req.getParameter("roleId");

        SysUser user = new SysUser();
        if(StringUtils.isNotEmpty(roleId)){
            //根据角色id查询出对应的信息
            SysRole role = roleService.findById(Integer.parseInt(roleId));
            user.setRoleId(Integer.parseInt(roleId));
            user.setRolename(role.getName());
        }
        user.setUsername(username);
        user.setPassword(password);
        user.setNickname(nickname);
        user.setImg(img);

        if(StringUtils.isEmpty(id)){
            //表示是添加操作
            //调用Service的方法完成数据的存储
            service.register(user);
        }

        resp.setContentType("text/html;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter out = resp.getWriter();
        out.write("<script> alert(\"注册成功!\"); window.location.href = \"/login.jsp\"; </script>");
    }

    /**
     * 修改密码
     * @param req
     * @param resp
     * @throws Exception
     */
    public void updPassword(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String newPassword = req.getParameter("newPassword");

        SysUser user = service.findByName(username);

        resp.setContentType("text/html;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter out = resp.getWriter();

        if(user.getPassword().equals(password)){
            user.setPassword(newPassword);
            service.updPassword(user);
            out.write("<script> alert(\"密码修改成功!\"); window.location.href = \"/updPass.jsp\"; </script>");
        }else{
            out.write("<script> alert(\"修改失败,原密码不符!\"); window.location.href = \"/updPass.jsp\"; </script>");
        }
    }

    /**
     * 忘记密码
     * @param req
     * @param resp
     * @throws Exception
     */
    public void forgetPass(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String username = req.getParameter("username");
        String newPassword = req.getParameter("newPassword");

        SysUser user = service.findByName(username);

        if (user == null) {
            // 没有找到用户，返回错误信息
            resp.setContentType("text/html;charset=UTF-8");
            resp.setCharacterEncoding("UTF-8");
            PrintWriter out = resp.getWriter();
            out.write("<script> alert(\"根据用户名没有找到用户，请检查您的输入!\"); window.location.href = \"/forgetPassword.jsp\"; </script>");
            return;
        }

        // 如果找到了用户，继续执行密码修改逻辑
        resp.setContentType("text/html;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter out = resp.getWriter();

        user.setPassword(newPassword);
        service.updPassword(user);
        out.write("<script> alert(\"密码修改成功!\"); window.location.href = \"/login.jsp\"; </script>");
    }
}
