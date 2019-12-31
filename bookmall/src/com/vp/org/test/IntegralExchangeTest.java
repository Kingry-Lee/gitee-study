package com.vp.org.test;


import com.vp.org.dao.IntegralExchangeDao;
import com.vp.org.dao.impl.IntegralExchangeDaoImpl;
import com.vp.org.pojo.IntegralExchange;
import org.junit.jupiter.api.Test;

public class IntegralExchangeTest {

    // 测试增加
    @Test
    void add(){
        IntegralExchange i = new IntegralExchange();
        i.setIntegral("200");
        i.setAdmin("admin");
        i.setGoodsName("金瓶梅");
        i.setGoodsType("小说");

        System.out.println(new IntegralExchangeDaoImpl().add(i));
    }

    // 测试删除
    @Test
    void delete(){

        IntegralExchange i = new IntegralExchange();
        i.setId(7);
        System.out.println(new IntegralExchangeDaoImpl().delete(i));
    }

    // 测试修改
    @Test
    void update(){

        IntegralExchange i = new IntegralExchange();
        i.setId(7);
        i.setIntegral("200");
        i.setAdmin("admin");
        i.setGoodsName("金瓶梅");
        i.setGoodsType("必修课");

        System.out.println(new IntegralExchangeDaoImpl().upadte(i));
    }

    // 测试总数
    @Test
    void cout(){
        System.out.println(new IntegralExchangeDaoImpl().count());
    }

    // 测试总页数
    @Test
    void page() {
        System.out.println(new IntegralExchangeDaoImpl().exchangePage());
    }

    // 测试分页查询
    @Test
    void queryPage(){
        IntegralExchangeDao ie = new IntegralExchangeDaoImpl();
        for (IntegralExchange integralExchange : ie.queryPage(1)) {
            System.out.println(integralExchange);
        }
    }
}
