package com.vp.org.dao;

import com.vp.org.pojo.AdminInfo;

import java.util.List;

public interface AdminInfoDao {

    // 管理员登录
    AdminInfo adminLogin(AdminInfo adminInfo);

    // 删除供货商
    int deleteAdmin(AdminInfo adminInfo);

    // 修改供货商
    int updateAdmin(AdminInfo adminInfo);

    // 供货商总数
    long countAdmin();

    // 供货商总页数
    int adminPage();

    // 分页查询供货商
    List<AdminInfo> queryAdmin( int page);
}
