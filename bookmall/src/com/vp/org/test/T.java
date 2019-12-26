package com.vp.org.test;

import com.vp.org.dao.BookDao;
import com.vp.org.dao.impl.BookDaoImpl;
import com.vp.org.pojo.BookInfo;
import org.junit.jupiter.api.Test;

public class T {

    @Test
    void queryHot() {
        BookDao bookDao = new BookDaoImpl();
        System.out.println(bookDao.queryByHot());
    }

    @Test
    void queryCondition() {
        BookDao bookDao = new BookDaoImpl();
        BookInfo bookInfo = new BookInfo();
        bookInfo.setType("1");
        System.out.println(bookDao.queryByCondition(bookInfo));
    }

    @Test
    void queryDiscount() {
        BookDao bookDao = new BookDaoImpl();
        System.out.println(bookDao.queryByDiscount());
    }

    @Test
    void queryRemark() {
        BookDao bookDao = new BookDaoImpl();
        System.out.println(bookDao.queryRemarkById(12));
    }
}
