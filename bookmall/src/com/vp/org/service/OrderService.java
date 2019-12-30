package com.vp.org.service;

import com.vp.org.pojo.Orders;

import java.util.List;

public interface OrderService {

    // 添加订单
    int addOrders(Orders orders);

    // 查询订单
    List<Orders> findOrdersByUserId(int id);
}
