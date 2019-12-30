package com.vp.org.dao;

import com.vp.org.pojo.Orders;

import java.util.List;
import java.util.Map;

public interface OrderDao {

    // 添加订单
    int addOrders(Orders orders);

    // 根据用户id查询他的所有订单
    List<Orders> queryOrders(int id);
}
