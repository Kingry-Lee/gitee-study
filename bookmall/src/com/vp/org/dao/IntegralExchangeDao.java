package com.vp.org.dao;

import com.vp.org.pojo.IntegralExchange;

import java.util.List;

public interface IntegralExchangeDao {

    // 上架可兑换商品（增加）
    int add(IntegralExchange integralExchange);

    // 下架可兑换商品（删除）
    int delete(IntegralExchange integralExchange);

    // 修改可兑换商品
    int upadte(IntegralExchange integralExchange);

    // 查询所有可兑换商品总数
    long count();

    // 所有可兑换商品总页数
    int exchangePage();

    // 分页查询可兑换商品
    List<IntegralExchange> queryPage(int page);
}
