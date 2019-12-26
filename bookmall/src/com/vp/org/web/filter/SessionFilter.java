package com.vp.org.web.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.http.HttpRequest;

@WebFilter(filterName = "filter", urlPatterns = {"/user/customer/index.jsp",
        "/user/customer/details.jsp", "/user/customer/buy.jsp"})
public class SessionFilter implements Filter {

    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws ServletException, IOException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        if (request.getSession().getAttribute("user") != null)
            chain.doFilter(req, resp);
        else response.sendRedirect("/user/customer/login.jsp?msg=0");
    }

}
