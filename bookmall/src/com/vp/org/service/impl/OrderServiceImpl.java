package com.vp.org.service.impl;

import com.vp.org.dao.impl.OrderDaoImpl;
import com.vp.org.pojo.Orders;
import com.vp.org.service.OrderService;

import java.util.List;

public class OrderServiceImpl extends OrderDaoImpl implements OrderService {


    @Override
    public List<Orders> findOrdersByUserId(int id) {
        return queryOrders(id);
    }

}