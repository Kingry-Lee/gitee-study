package com.vp.org.web.servlet;

import com.vp.org.pojo.BookInfo;
import com.vp.org.service.BookService;
import com.vp.org.service.impl.BookServiceImpl;
import com.vp.org.web.base.BaseServlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "book", value = "/book")
public class BookServlet extends BaseServlet {

    private BookService bookService = new BookServiceImpl();

    public String query(HttpServletRequest req, HttpServletResponse resp) {
        BookInfo book = bookService.findById(Integer.parseInt(req.getParameter("id")));

        String str = req.getContextPath() + "user/customer/";

        if (book != null) {
            req.getSession().setAttribute("book", book);

            return "r:" + str + "details.jsp";
        } else {
            return "r:" + str + "index.jsp";
        }
    }
}
