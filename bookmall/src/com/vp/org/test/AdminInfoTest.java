package com.vp.org.test;

import com.vp.org.dao.impl.AdminInfoDaoImpl;
import com.vp.org.pojo.AdminInfo;
import org.junit.jupiter.api.Test;

public class AdminInfoTest {

    // 测试登录
    @Test
    void adminLogin(){
        AdminInfo adminInfo = new AdminInfo();
        adminInfo.setAdmin("admin");
        adminInfo.setPassword("admin");
        System.out.println(new AdminInfoDaoImpl().adminLogin(adminInfo));
    }
    // 测试删除
    @Test
    void delete(){
        AdminInfo adminInfo = new AdminInfo();
        adminInfo.setAdmin("lalal");
        System.out.println(new AdminInfoDaoImpl().deleteAdmin(adminInfo));
    }

    // 测试修改
    @Test
    void update(){
        AdminInfo adminInfo = new AdminInfo();
        adminInfo.setId(6);
        adminInfo.setPassword("123456");
        adminInfo.setDepartment("拉了");
        adminInfo.setName("供应商");
        adminInfo.setOrganization("微品");
        adminInfo.setAddress("湖北武汉");
        adminInfo.setPhone("11111");
        adminInfo.setEmail("111111@qq.com");
        adminInfo.setQq("111111");
        adminInfo.setAdmin("lalal");
        System.out.println(new AdminInfoDaoImpl().updateAdmin(adminInfo));
    }

    // 测试总页数
    @Test
    void pageCount(){

        System.out.println(new AdminInfoDaoImpl().adminPage());
    }

    // 测试分页查询
    @Test
    void query(){
        System.out.println(new AdminInfoDaoImpl().queryAdmin(1));
    }
}
