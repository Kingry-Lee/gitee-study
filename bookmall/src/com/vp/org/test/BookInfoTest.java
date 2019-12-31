package com.vp.org.test;

import com.vp.org.dao.impl.BookInfoDaoImpl;
import com.vp.org.pojo.AdminInfo;
import com.vp.org.pojo.BookInfo;
import com.vp.org.pojo.UserInfo;
import org.junit.jupiter.api.Test;

import javax.sound.midi.Soundbank;
import java.util.List;
import java.util.Map;

public class BookInfoTest {

    //后台查询书籍页数 adminQueryBookPage
    @Test
    void queryAllBooks(){
        System.out.println(new BookInfoDaoImpl().queryAllBooks().toString());
    }

    //后台查询书籍页数 adminQueryBookPage
    @Test
    void queryBookDetails(){
        BookInfo bookInfo = new BookInfo();

        bookInfo.setId(1);
        System.out.println(new BookInfoDaoImpl().queryBookDetails(bookInfo).toString());
    }
    // 测试模糊查询书籍fuzzy query book（加分页）
    @Test
    void fuzzyQueryBook(){

        BookInfo bookInfo = new BookInfo();

        bookInfo.setName("读");
        List<BookInfo> bookInfos = new BookInfoDaoImpl().fuzzyQueryBook(1, bookInfo);

        for (BookInfo b1 : bookInfos) {
            System.out.println(b1);
        }
    }

    // 模糊查询书籍页数 fuzzy query book page
    @Test
    void fuzzyQueryBookPage() {

        BookInfo bookInfo = new BookInfo();

        bookInfo.setName("读");
        System.out.println(new BookInfoDaoImpl().fuzzyQueryBookPage(bookInfo));
    }

    // 书籍分页查询 book paging query
    @Test
    void bookPagingQuery() {
        BookInfo bookInfo = new BookInfo();

        bookInfo.setGrade("16");
        List<BookInfo> bookInfos = new BookInfoDaoImpl().bookPagingQuery(bookInfo, 1, 3);

        for (BookInfo b1 : bookInfos) {
            System.out.println(b1);
        }
    }

    // 分页展示页数 paging show page
    @Test
    void pagingShowPage() {
        BookInfo bookInfo = new BookInfo();

        bookInfo.setGrade("16");
        System.out.println(new BookInfoDaoImpl().pagingShowPage(bookInfo));
    }

    //后台添加书籍 adminAddBook
    @Test
    void adminAddBook(){
        BookInfo bookInfo = new BookInfo();
        AdminInfo adminInfo = new AdminInfo();

        bookInfo.setProductNum("20160726103130233933");
        bookInfo.setName("狼道");
        bookInfo.setPrice(77.7);
        bookInfo.setDiscountPrice(55.5);
        bookInfo.setImg("files/20160726103130233922/2016072610322323996914-1_u_13.jpg");
        bookInfo.setDetails("看了你就知道！");
        bookInfo.setDiscount(0.8);
        bookInfo.setStatus("审核通过");
        bookInfo.setType("哲学类");
        bookInfo.setDeadline("2019-2020");
        bookInfo.setFitSpecialty("哲学专业");
        bookInfo.setFitGrade("大一");
        bookInfo.setAuthor("罗宇");
        bookInfo.setPublishHouse("中国和平出版社");
        bookInfo.setPublishDate("2019-1-1");
        bookInfo.setIsbn("isbn");
        bookInfo.setGrade("1");
        bookInfo.setIntegral(55);
        adminInfo.setAdmin("gsh");
        bookInfo.setUploadTime("2019-1-2");
        bookInfo.setBigImg("files/20160726103130233922/2016072610322323996914-1_u_13.jpg");
        bookInfo.setExchange(10);

        System.out.println(new BookInfoDaoImpl().adminAddBook(bookInfo,adminInfo));
    }

    //后台查询书籍 adminQueryBook
    @Test
    void adminQueryBook(){
        AdminInfo adminInfo = new AdminInfo();
        adminInfo.setAdmin("gsh");
        List<BookInfo> bookInfos = new BookInfoDaoImpl().adminQueryBook(adminInfo, 1);
        for (BookInfo bookInfo1 : bookInfos) {
            System.out.println(bookInfo1);
        }
    }

    //后台查询书籍页数 adminQueryBookPage
    @Test
    void adminQueryBookPage(){
        System.out.println(new BookInfoDaoImpl().adminQueryBookPage());
    }

    // 后台书籍删除
    @Test
    void adminDeleteBook(){
        AdminInfo adminInfo = new AdminInfo();
        BookInfo bookInfo = new BookInfo();

        bookInfo.setId(63);
        adminInfo.setAdmin("admin");
        System.out.println(new BookInfoDaoImpl().adminDeleteBook(bookInfo,adminInfo));
    }


    // 后台书籍修改
    @Test
    void adminUpdateBook(){
        BookInfo bookInfo = new BookInfo();

        bookInfo.setProductNum("20160726103130233933");
        bookInfo.setName("我的世界");
        bookInfo.setPrice(77.7);
        bookInfo.setDiscountPrice(55.5);
        bookInfo.setImg("files/20160726103130233922/2016072610322323996914-1_u_13.jpg");
        bookInfo.setDiscount(0.8);
        bookInfo.setStatus("审核通过");
        bookInfo.setType("哲学类");
        bookInfo.setFitGrade("大一");
        bookInfo.setAuthor("罗宇");
        bookInfo.setPublishHouse("中国和平出版社");
        bookInfo.setPublishDate("2019-1-1");
        bookInfo.setIntegral(55);
        bookInfo.setUploadTime("2019-1-2");
        bookInfo.setId(60);

        System.out.println(new BookInfoDaoImpl().adminUpdateBook(bookInfo));
    }

    // 促销商品总数
    @Test
    void promotion(){
        System.out.println(new BookInfoDaoImpl().promotionCount());
    }

    // 促销商品总数
    @Test
    void promotionPage(){
        System.out.println(new BookInfoDaoImpl().promotionPage());
    }

    // 促销商品分页查询
    @Test
    void promotionBooks(){
        List<BookInfo> bookInfos = new BookInfoDaoImpl().promotionBooks(1);
        for (BookInfo bookInfo : bookInfos) {
            System.out.println(bookInfo);
        }
    }
}
