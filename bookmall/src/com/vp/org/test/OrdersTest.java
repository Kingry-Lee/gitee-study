package com.vp.org.test;

import com.vp.org.dao.impl.OrdersDaoImpl;
import com.vp.org.pojo.AdminInfo;
import com.vp.org.pojo.Orders;
import org.junit.jupiter.api.Test;

import java.util.Map;

public class OrdersTest {

    // 测试订单总数
    @Test
    void count() {
        System.out.println(new OrdersDaoImpl().ordersPageCount());
    }

    // 测试分页总数
    @Test
    void countPage() {
        System.out.println(new OrdersDaoImpl().ordersPage());
    }

    // 测试分页查询
    @Test
    void queryPage() {
        AdminInfo adminInfo = new AdminInfo();
        adminInfo.setAdmin("admin");
        for (Map<String, Object> map : new OrdersDaoImpl().ordersPageQuery(adminInfo, 1)) {
            System.out.println(map);

        }
    }


    // 测试销售额
    @Test
    void sale() {
        System.out.println(new OrdersDaoImpl().saleOrders());
    }
}
