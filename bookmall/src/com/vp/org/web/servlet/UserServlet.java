package com.vp.org.web.servlet;

import com.vp.org.pojo.BookInfo;
import com.vp.org.pojo.UserInfo;
import com.vp.org.service.BookService;
import com.vp.org.service.UserService;
import com.vp.org.service.impl.BookServiceImpl;
import com.vp.org.service.impl.UserServiceImpl;
import com.vp.org.web.base.BaseServlet;
import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.lang.reflect.InvocationTargetException;

@WebServlet(name = "user", value = "/user")
public class UserServlet extends BaseServlet {

    private UserService userService = new UserServiceImpl();

    private BookService bookService = new BookServiceImpl();

    private UserInfo user;

    private String str;

    // 用户注册
    @SuppressWarnings({"DuplicatedCode", "unused"})
    public String reg(HttpServletRequest req, HttpServletResponse resp) {
        initForm(req, resp);

        String path = "r:" + str + "register.jsp?ok=";
        if (userService.addUser(user) > 0) {
            return path + "1";
        } else {
            return path + "0";
        }
    }

    @SuppressWarnings("unused")
    void initForm(HttpServletRequest req, HttpServletResponse resp) {
        user = new UserInfo();

        try {
            BeanUtils.populate(user, map);
        } catch (IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
        }

        str = req.getRequestURI() +"/customer/";
    }

    // 用户登入
    @SuppressWarnings({"unused", "DuplicatedCode"})
    public String login(HttpServletRequest req, HttpServletResponse resp) {
        initForm(req, resp);

        user = userService.getUserInfo(user);

        if (user != null) {

            initImg(req, resp);
            req.getSession().setAttribute("user", user);

            return "r:" + str + "index.jsp";
        } else {
            return "r:" + str + "login.jsp?ok=0";
        }
    }

    @SuppressWarnings("unused")
    void initImg(HttpServletRequest req, HttpServletResponse resp) {
        BookInfo book = new BookInfo();

        HttpSession session = req.getSession();

        // 如果用户成功登入 先初始化图片信息
        session.setAttribute("hot", bookService.findByHot());
        book.setType("1");
        session.setAttribute("condition", bookService.findByCondition(book));
        book.setType("2");
        session.setAttribute("condition2", bookService.findByCondition(book));
        book.setType("3");
        session.setAttribute("condition3", bookService.findByCondition(book));
        book.setType("4");
        session.setAttribute("condition4", bookService.findByCondition(book));
        book.setType("5");
        session.setAttribute("condition5", bookService.findByCondition(book));
        
        session.setAttribute("discount", bookService.findByDiscount());
    }
}