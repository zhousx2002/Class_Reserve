package com.wuwu.sys.filter;

import com.wuwu.sys.utils.Constant;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * 认证过滤器：拦截所有的请求
 * 1.判断当前是否是登录状态
 * 2.请求的资源是否可以匿名访问
 * 3.都不满足就跳转回登录页面
 */
@WebFilter(filterName = "authName",urlPatterns = {"/*"})
public class AuthenticationFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        //对封装请求和响应的对象做向下转型
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        //获取拦截的请求的访问地址
        String requestURI = request.getRequestURI();
        if (checkAccssible(requestURI)) {
            //在没有登录的情况下可以访问的资源  登录页面  处理登录逻辑的Servlet 各种js css img 以及登录注册页面
            //直接放过
            filterChain.doFilter(servletRequest,servletResponse);
        }else {
            //访问的是需要登录后才能访问的资源
            HttpSession session = request.getSession(); //跟踪用户的状态信息
            Object loginUser = session.getAttribute(Constant.LOGIN_USER);
            if (loginUser != null) {
                //是登录的状态
                filterChain.doFilter(servletRequest,servletResponse);
            }else {
                //不是登录状态
                request.setAttribute("msg","请先登录！！！");
                request.getRequestDispatcher("/login.jsp").forward(request,response);
            }
        }
    }

    private boolean checkAccssible(String requestURI){
        List<String> urls = Arrays.asList("login.jsp","loginServlet",".css","/js/",".png",".jpg","forgetPassword.jsp","register.jsp","userServlet");
        for (String url : urls) {
            if(requestURI.contains(url)){
                return true;
            }
        }
        return false;
    }
}
