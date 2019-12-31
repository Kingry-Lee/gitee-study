package com.vp.org.web.servlet;

import com.vp.org.dao.RemarkDao;
import com.vp.org.dao.impl.RemarkDaoImpl;
import com.vp.org.pojo.AdminInfo;
import com.vp.org.pojo.BookInfo;
import com.vp.org.pojo.Remark;
import com.vp.org.pojo.UserInfo;
import com.vp.org.web.base.BaseServlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@SuppressWarnings("FieldCanBeLocal")
@WebServlet("/remark")
public class RemarkServlet extends BaseServlet {

    private UserInfo userInfo = null;
    private Remark remark = null;
    private RemarkDao remarkDao = null;
    private AdminInfo adminInfo = null;
    private BookInfo bookInfo = null;


    public void addRemark(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        remark = new Remark();
        userInfo = new UserInfo();
        bookInfo = new BookInfo();
        remarkDao = new RemarkDaoImpl();

        String userId = request.getParameter("userId");
        String bookId = request.getParameter("bookId");
        String bookName = request.getParameter("bookName");
        String content = request.getParameter("content");

        userInfo.setUserId(Integer.parseInt(userId));
        bookInfo.setId(Integer.parseInt(bookId));
        bookInfo.setName(bookName);
        remark.setContent(content);

        if (remarkDao.addRemark(userInfo,bookInfo,remark) > 0) {
            // 添加成功
            request.setAttribute("addSuccess",1);
            request.getRequestDispatcher("/admin/remarkAdd.jsp").forward(request,response);
//            response.sendRedirect("/admin/remarkAdd.jsp");
        } else {
            // 添加失败
            response.sendRedirect("/admin/error.jsp");
        }

    }

    public void deleteRemark(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        remark = new Remark();
        userInfo = new UserInfo();
        remarkDao = new RemarkDaoImpl();

        String id = request.getParameter("id");
        String user_id = request.getParameter("user_id");

        remark.setId(Integer.parseInt(id));
        userInfo.setUserId(Integer.parseInt(user_id));

        if (remarkDao.deleteRemark(userInfo,remark) > 0) {
            // 删除成功
            // 重定向
            response.sendRedirect("http://localhost:8080/remark?method=findByPage&pageIndex2=1");
        } else {
            // 删除失败
            response.sendRedirect("/admin/error.jsp");
        }

    }

    public void findByPage(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //接收用户点击的上一页，下一页或者是指定的页数
        int pageIndex2 = Integer.parseInt(request.getParameter("pageIndex2"));

        remarkDao = new RemarkDaoImpl();

        adminInfo = new AdminInfo();
        adminInfo.setAdmin("admin");

        // 评论分页查询,默认第一页
        request.getSession().setAttribute("remarks", remarkDao.queryPageRemark(pageIndex2));
        // 评论分页总页数
        request.getSession().setAttribute("remarkPage", remarkDao.remarkPages());
        // 评论存储是第几页
        request.getSession().setAttribute("currentPage2",pageIndex2);

        // 地址重定向
        response.sendRedirect("admin/remarkQuery.jsp");

    }
}
