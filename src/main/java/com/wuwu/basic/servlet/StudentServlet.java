package com.wuwu.basic.servlet;

import com.wuwu.basic.bean.Classes;
import com.wuwu.basic.bean.Depart;
import com.wuwu.basic.bean.Student;
import com.wuwu.basic.service.IClassesService;
import com.wuwu.basic.service.IDepartService;
import com.wuwu.basic.service.IStudentService;
import com.wuwu.basic.service.impl.ClassesServiceImpl;
import com.wuwu.basic.service.impl.DepartServiceImpl;
import com.wuwu.basic.service.impl.StudentServiceImpl;
import com.wuwu.sys.bean.SysRole;
import com.wuwu.sys.bean.SysUser;
import com.wuwu.sys.service.IRoleService;
import com.wuwu.sys.service.IUserService;
import com.wuwu.sys.service.impl.RoleServiceImpl;
import com.wuwu.sys.service.impl.UserServiceImpl;
import com.wuwu.sys.servlet.BaseServlet;
import com.wuwu.sys.utils.Constant;
import com.wuwu.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "studentServlet",urlPatterns = {"/basic/studentServlet"})
public class StudentServlet extends BaseServlet {
    private IStudentService service = new StudentServiceImpl();
    private IDepartService departService = new DepartServiceImpl();
    private IClassesService classesService = new ClassesServiceImpl();

    private IUserService userService = new UserServiceImpl();
    private IRoleService roleService = new RoleServiceImpl();

    /**
     * 分页查询
     * @param req
     * @param resp
     * @throws Exception
     */
    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp); //处理分页相关的数据
        service.listPage(pageUtils);
        //存储数据到作用域中
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        req.getRequestDispatcher("/basic/student/list.jsp").forward(req,resp);
    }

    /**
     * 进入添加和更新页面
     * @param req
     * @param resp
     * @throws Exception
     */
    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //查询出所有的院系信息
        List<Depart> departs = departService.list();
        req.setAttribute(Constant.DEPARTS,departs);
        //判断是更新还是添加
        String id = req.getParameter("id");
        if(StringUtils.isNotEmpty(id)){
            //更新
            Student entity = service.findById(Integer.parseInt(id));
            //需要根据班级找到院系信息
            Classes cls = classesService.findById(entity.getClassid());
            entity.setDepartId(cls.getDepartId());

            req.setAttribute(Constant.UPDATE_ENTITY,entity);
        }
        req.getRequestDispatcher("/basic/student/addOrUpdate.jsp").forward(req,resp);
    }

    /**
     * 添加或者更新数据
     * @param req
     * @param resp
     * @throws Exception
     */
    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String stuno = req.getParameter("stuno");
        String age = req.getParameter("age");
        String gender = req.getParameter("gender");
        String talephone = req.getParameter("talephone");
        String email = req.getParameter("email");
        String img = req.getParameter("img");
        String classid = req.getParameter("classid");

        Student student = new Student();
        student.setName(name);
        student.setStuno(stuno);
        student.setGender(gender);
        student.setEmail(email);
        student.setImg(img);
        student.setTalephone(talephone);

        if(StringUtils.isNotEmpty(age)){
            student.setAge(Integer.parseInt(age));
        }

        if(StringUtils.isNotEmpty(classid)){
            Integer classId = Integer.parseInt(classid);
            //根据班级编号查询出对应的班级信息
            Classes classes = classesService.findById(classId);
            //根据班级信息找到对应的院系信息
            Depart depart = departService.findById(classes.getDepartId());
            student.setClassname(classes.getName());
            student.setDepartname(depart.getName());
            student.setClassid(classId);
        }

        if(StringUtils.isNotEmpty(id)){
            //更新数据
            student.setId(Integer.parseInt(id));
            Student stu = service.findById(Integer.parseInt(id));
            SysUser user = userService.findById(stu.getAccount());
            //更新为当前表单提交的数据
            user.setUsername(student.getStuno());
            user.setNickname(student.getName());
            user.setId(stu.getAccount());
            user.setImg(stu.getImg());
            userService.updateById(user); //同步更新账号信息中的信息
            student.setAccount(stu.getAccount());
            service.updateById(student); //更新学生信息
        }else {
            //添加
            //创建学生，同步创建账号信息
            SysUser user = new SysUser();
            user.setUsername(student.getStuno());
            user.setNickname(student.getName());
            user.setImg(student.getImg());
            user.setPassword("123"); //默认密码：123
            //指定默认的角色为“学生”
            SysRole role = new SysRole();
            role.setName(Constant.ROLE_STUDENT);
            List<SysRole> roles = roleService.list(role);
            if(roles != null && roles.size() > 0){
                role = roles.get(0);
                user.setRoleId(role.getId());
                user.setRolename(role.getName());
            }
            //创建账号
            userService.save(user);
            //查询出刚刚创建的账号信息
            user = userService.findByName(user.getUsername());
            student.setAccount(user.getId()); //绑定账号
            service.save(student);
        }
        //重定向 查询所有的学生信息
        resp.sendRedirect("/basic/studentServlet?action=list");
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter(Constant.PARAMETER_ID);
        service.deleteById(Integer.parseInt(id));
        //TODO 同步删除账号信息  需要现根据学生编号找到Account编号 如何删除学生和账号信息
        PrintWriter writer = resp.getWriter();
        writer.write("ok");
        writer.flush();
    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }
}
