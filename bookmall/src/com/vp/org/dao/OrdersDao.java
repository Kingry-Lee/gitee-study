package com.vp.org.dao;

import com.vp.org.pojo.AdminInfo;
import com.vp.org.pojo.Orders;

import java.util.List;
import java.util.Map;

public interface OrdersDao {

    // 后台订单总数
    long ordersPageCount();

    // 总分页数
    int ordersPage();

    // 后台订单分页查询
    List<Map<String, Object>> ordersPageQuery(AdminInfo adminInfo, int page);

    // 后台删除订单
    int deleteOrders(Orders orders);

    // 销售额（商品总价格）
    double saleOrders();
}
