package com.vp.org.constant;

public interface OrderSql {

    // 添加订单
    String ADD_ORDERS = "INSERT INTO ORDERS VALUES (DEFAULT, ?, ?, ?, '支付宝', DEFAULT, ?, ?, '1314', '0', ?, ?, '0', '李志伟', ?, '李志伟', '520')";

    // 查询订单
    String QUERY_ORDERS = "SELECT ID, GOODS_NAME, CREATE_TIME, COUNT, STATUS, PRICE FROM ORDERS WHERE USER_ID = ?";
}