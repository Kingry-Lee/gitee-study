package com.vp.org.service;

import com.vp.org.pojo.BookInfo;

import java.util.List;

public interface BookService {

    List<BookInfo> findByHot();

    List<BookInfo> findByCondition(BookInfo info);

    List<BookInfo> findByDiscount();

    BookInfo findById(int id);
}
