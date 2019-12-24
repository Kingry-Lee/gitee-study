package com.vp.org.dao;

import com.vp.org.pojo.UserInfo;

import java.util.List;

@SuppressWarnings("unused")
public interface UserDao {

    // 添加
    int add(UserInfo info);

    // 修改
    int update(UserInfo info);

    // 删除
    int delete(UserInfo info);

    // 通过手机号查询是否存在
    int queryByPhone(UserInfo info);

    // 检测用户名密码是否正确
    int checkForInfo(UserInfo info);

    // 根据用户名密码查询用户信息
    UserInfo queryForInfo(UserInfo info);

    // 查询全部
    List<UserInfo> queryAll();
}
