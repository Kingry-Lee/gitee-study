package com.vp.org.dao;

import com.vp.org.pojo.AdminInfo;
import com.vp.org.pojo.BookInfo;
import com.vp.org.pojo.UserInfo;

import java.awt.print.Book;
import java.util.List;
import java.util.Map;

public interface BookInfoDao {

    // 添加书籍

    // 模糊查询书籍 fuzzy query book（加分页）
    List<BookInfo> fuzzyQueryBook(int page, BookInfo bookInfo);

    // 模糊查询书籍页数 fuzzy query book page
    long fuzzyQueryBookPage(BookInfo bookInfo);

    // 模糊查询书籍是否存在 fuzzy query book is exist
    boolean fuzzyQueryBookIsExist(BookInfo bookInfo);

    // 书籍分页查询 book paging query
    List<BookInfo> bookPagingQuery(BookInfo bookInfo, int page, int count);

    // 分页展示页数 paging show page
    long pagingShowPage(BookInfo bookInfo);


    // 后台添加书籍 adminAddBook
    int adminAddBook(BookInfo bookInfo, AdminInfo adminInfo);

    // 后台查询书籍 adminQueryBook
     List<BookInfo> adminQueryBook(AdminInfo adminInfo,int page);

    //后台查询书籍页数 adminQueryBookPage
    long adminQueryBookPage(AdminInfo adminInfo);

    //查询书籍详情 queryBookDetails
    // 书籍默认显示（按时间倒序显示,查询所有）(可以根据实际情况，控制每页显示的条数)
     BookInfo queryBookDetails(BookInfo bookInfo);
    // 查询书籍详情
    // 模糊查询书籍
    // 模糊查询书籍页数
    // 模糊查询书籍是否存在
    // 更新书籍的收藏次数
    // 更新售卖的数量

    // 书籍分页查询
    // 分页展示页数


    // 后台添加书籍
    // 后台查询书籍
    // 后台查询书籍页数
    // 书籍综初中高宗查询查询
    // 依据折扣价依次排行

    // 后台折扣分页
    // 后台折扣分页页数

    // 前台折扣商品分页页数
    // 积分换购书籍的查询  dxp 新添加	 查出 的有书籍的积分 图片 书籍名字等信息
    // 分页查询可积分兑换商品 //pageindex表示当前页，pagesize表示每页显示的数量    dxp新添加
    // 查询所有可积分兑换商品 dxp新添加
    // 查询书籍
    //public final static String  BOOKINFOIMPLSELECTBOOKINFBOOKINFOSSELL()

}