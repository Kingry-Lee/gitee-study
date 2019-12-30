package com.vp.org.web.servlet;

import com.vp.org.pojo.BookInfo;
import com.vp.org.pojo.Orders;
import com.vp.org.service.BookService;
import com.vp.org.service.OrderService;
import com.vp.org.service.impl.BookServiceImpl;
import com.vp.org.service.impl.OrderServiceImpl;
import com.vp.org.util.UUIDUtil;
import com.vp.org.web.base.BaseServlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SuppressWarnings("unused")
@WebServlet(name = "book", value = "/book")
public class BookServlet extends BaseServlet {

    private static List<Map<String, String>> cart = new ArrayList<>();

    private BookService bookService = new BookServiceImpl();

    private OrderService orderService = new OrderServiceImpl();

    @SuppressWarnings("FieldCanBeLocal")
    private Map<String, String> car;

    public String query(HttpServletRequest req, HttpServletResponse resp) {
        int id = Integer.parseInt(req.getParameter("id"));

        BookInfo book = bookService.findById(id);

        String str = req.getContextPath() + "user/";

        if (book != null) {
            // 如果书查到了 就查它的所有评论
            req.getSession().setAttribute("remarks", bookService.findForRemark(id));
            req.getSession().setAttribute("book", book);

            return "r:" + str + "details.jsp";
        } else {
            return "r:" + str + "index.jsp";
        }
    }

    public String name(HttpServletRequest req, HttpServletResponse resp) {
        String search = req.getParameter("search");

        BookInfo book = bookService.findByName(search);

        String str = req.getContextPath() + "user/";

        if (book != null) {
            // 如果书查到了 就查它的所有评论
            req.getSession().setAttribute("remarks", bookService.findForRemark(book.getId()));
            req.getSession().setAttribute("book", book);

            return "r:" + str + "details.jsp";
        } else {
            return "r:" + str + "index.jsp?search=0";
        }
    }

    public String cart(HttpServletRequest req, HttpServletResponse resp) {

        car = new HashMap<>();

        car.put("userId", req.getParameter("userId"));
        car.put("bookId", req.getParameter("bookId"));
        car.put("bookCount", req.getParameter("bookCount"));
        car.put("bookName", req.getParameter("bookName"));
        car.put("bookPrice", req.getParameter("bookPrice"));
        car.put("bookImg", req.getParameter("bookImg"));

        cart.add(car);

        String str = req.getContextPath() + "user/";

        req.getSession().setAttribute("cart", cart);

        return "r:" + str + "details.jsp?ok=1";
    }

    public String balance(HttpServletRequest req, HttpServletResponse resp) {

        String[] seles = req.getParameter("seles").split("-");

        Orders orders;

        boolean is = false;

        for (String sele : seles) {
            if (!"".equals(sele)) {
                orders = new Orders();
                car = cart.get(Integer.parseInt(sele));
                orders.setOrderNum(UUIDUtil.getUUID());
                orders.setUserId(Integer.parseInt(car.get("userId")));
                orders.setOrderName("此订单非彼订单");
                orders.setGoodsName(car.get("bookName"));
                orders.setStatus("0");
                orders.setPhone("17683706521");
                orders.setCount(Integer.parseInt(car.get("bookCount")));
                orders.setPrice(Double.parseDouble(car.get("bookPrice")));

                is = orderService.addOrders(orders) > 0;
            }
        }

        String str = req.getContextPath() + "user/";

        if (is)
        return "r:" + str + "buy.jsp?ok=1";
        else return "r:" + str + "buy.jsp?ok=0";
    }

    public String collect(HttpServletRequest req, HttpServletResponse resp) {
        int booKId = Integer.parseInt(req.getParameter("bookId"));
        int userId = Integer.parseInt(req.getParameter("userId"));

        bookService.collectBook(booKId, userId);

        String str = req.getContextPath() + "user/";

        return "r:" + str + "buy.jsp?collect=1";
    }
}
