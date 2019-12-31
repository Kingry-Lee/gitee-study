package com.vp.org.test;

import com.vp.org.dao.impl.RemarkDaoImpl;
import com.vp.org.pojo.AdminInfo;
import com.vp.org.pojo.BookInfo;
import com.vp.org.pojo.Remark;
import com.vp.org.pojo.UserInfo;
import org.junit.jupiter.api.Test;

public class RemarkTest {

    // 测试添加评论
    @Test
    void add(){
        UserInfo userInfo = new UserInfo();
        BookInfo bookInfo = new BookInfo();
        Remark remark = new Remark();

        userInfo.setUserId(2);
        bookInfo.setId(2);
        remark.setContent("真的是受益匪浅！");
        bookInfo.setName("十万个为什么");
        System.out.println(new RemarkDaoImpl().addRemark(userInfo,bookInfo,remark));
    }


    // 测试删除评论
    @Test
    void delete(){
        UserInfo userInfo = new UserInfo();
        Remark remark = new Remark();

        userInfo.setUserId(3);
        remark.setId(3);

        System.out.println(new RemarkDaoImpl().deleteRemark(userInfo,remark));
    }

    // 测试总页数评论
    @Test
    void count(){
        System.out.println(new RemarkDaoImpl().remarkCount());
    }

    // 测试分页
    @Test
    void query(){


        System.out.println(new RemarkDaoImpl().queryPageRemark(1).get(3));
    }
}
