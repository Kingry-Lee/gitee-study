package com.vp.org.test;

import com.vp.org.dao.RecordDao;
import com.vp.org.dao.impl.RecordDaoImpl;
import com.vp.org.pojo.Record;
import org.junit.jupiter.api.Test;

import java.util.List;

public class RecordTest {

    // 测试删除
    @Test
    void delete(){
        Record record = new Record();
        record.setId(5);
        System.out.println(new RecordDaoImpl().deleteRecord(record));
    }

    // 测试总数
    @Test
    void cout(){
        System.out.println(new RecordDaoImpl().count());
    }

    // 测试总页数
    @Test
    void page(){
        System.out.println(new RecordDaoImpl().recordPage());
    }

    // 测试分页查询
    @Test
    void queryPage(){
        RecordDao recordDao = new RecordDaoImpl();
        List<Record> records = recordDao.queryPage(1);
        for (Record record : records) {
            System.out.println(record);
        }
    }
}
