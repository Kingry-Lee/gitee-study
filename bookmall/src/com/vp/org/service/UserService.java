package com.vp.org.service;

import com.vp.org.pojo.UserInfo;

@SuppressWarnings("unused")
public interface UserService {

    // 添加用户
    int addUser(UserInfo info);

    // 修改用户
    int update(UserInfo info);

    // 通过phone和password检查是否存在
    int checkPhone(UserInfo info);

    // 通过电话号码获取user全部信息
    UserInfo getUserInfo(UserInfo info);
}
