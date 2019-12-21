package com.vp.org.test;

import com.vp.org.dao.impl.UserInfoDaoImpl;
import com.vp.org.pojo.AdminInfo;
import com.vp.org.pojo.UserInfo;
import com.vp.org.util.JdbcUtil;
import org.junit.jupiter.api.Test;

public class UserInfoTest {

    // 测试链接
    @Test
    void test(){
        System.out.println(JdbcUtil.template.isIgnoreWarnings());
    }
    // 添加用户(注册用户)
    @Test
    void testAdd(){
        UserInfo userInfo = new UserInfo();
        userInfo.setNickname("好难得");
        userInfo.setPassword("123456");
        userInfo.setPhone("15385625693");
        userInfo.setQq("3171361821");
        userInfo.setUsername("郭淑华");
        userInfo.setAddress("创星汇科技园");
        userInfo.setCity("武汉");
        userInfo.setDistrict("江夏区");
        userInfo.setClassname("java实训班");
        userInfo.setGrade("初级");
        userInfo.setFamilyPhone("0526-6666");
        userInfo.setPostcode("430200");
        userInfo.setProvince("湖北省");
        userInfo.setType("学生");
        userInfo.setSchool("微品致远");
        userInfo.setIntegral(0);
        userInfo.setPicture("images/gr_pic.jpg");
        userInfo.setEmail("3171371821@qq.com");
        userInfo.setHobby("读书看报打游戏！");
        userInfo.setIntroduce("谜一样的男人！");
        userInfo.setBirthday("1998-11-21");
        userInfo.setGender("男");
        System.out.println(new UserInfoDaoImpl().addUser(userInfo));
    }

    // 用户信息修改
    @Test
    void testUpdate(){
        UserInfo userInfo = new UserInfo();
        userInfo.setUserId(3);
        userInfo.setNickname("好难得");
        userInfo.setPassword("123456");
        userInfo.setPhone("15527749930");
        userInfo.setQq("317136182");
        userInfo.setUsername("郭淑华");
        userInfo.setAddress("创星汇科技园");
        userInfo.setCity("武汉");
        userInfo.setDistrict("江夏区");
        userInfo.setClassname("java实训班");
        userInfo.setGrade("初级");
        userInfo.setFamilyPhone("0526-8888");
        userInfo.setPostcode("430200");
        userInfo.setProvince("湖北省");
        userInfo.setType("学生");
        userInfo.setSchool("微品致远");
        userInfo.setIntegral(0);
        userInfo.setPicture("images/gr_pic.jpg");
        userInfo.setEmail("317137182@qq.com");
        userInfo.setHobby("读书看报打游戏！");
        userInfo.setIntroduce("谜一样的男人！");
        userInfo.setBirthday("1998-11-21");
        userInfo.setGender("男");
        System.out.println(new UserInfoDaoImpl().updateUserInfo(userInfo));
    }

    // 登录验证 login verify
    @Test
    void loginVerify(){
        UserInfo userInfo = new UserInfo();
        userInfo.setPhone("15527749930");
        userInfo.setPassword("123456");
        System.out.println(new UserInfoDaoImpl().loginVerify(userInfo));
    }

    // 用户共享数据 share data
    @Test
    void shareData(){
        UserInfo userInfo = new UserInfo();
        userInfo.setPhone("15527749930");
        userInfo.setPassword("123456");
        System.out.println(new UserInfoDaoImpl().shareData(userInfo));
    }

    // 注册验证 register verify
    @Test
    void registerVerify(){
        UserInfo userInfo = new UserInfo();
        userInfo.setPhone("15527749930");
        System.out.println(new UserInfoDaoImpl().registerVerify(userInfo));
    }

    // 管理员查询所有用户
    @Test
    void selectUserInfo(){
        System.out.println(new UserInfoDaoImpl().selectUserInfo());
    }
}
