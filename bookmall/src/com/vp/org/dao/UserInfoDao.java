package com.vp.org.dao;

import com.vp.org.pojo.AdminInfo;
import com.vp.org.pojo.UserInfo;

import java.util.List;

public interface UserInfoDao {

     // 添加用户(注册用户)
     int addUser(UserInfo userInfo);

     // 用户信息修改
     int updateUserInfo(UserInfo userInfo);

     // 登录验证 login verify
     int loginVerify(UserInfo userInfo);

     // 用户共享数据 share data
     UserInfo shareData(UserInfo userInfo);

     // 注册验证 register verify
     int registerVerify(UserInfo userInfo);

     // 管理员查询所有用户
     List<UserInfo> selectUserInfo();

}
