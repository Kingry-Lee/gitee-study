package com.vp.org.dao;
import com.vp.org.pojo.Record;

import java.util.List;

public interface RecordDao {

    // 删除兑换记录
    int deleteRecord(Record record);

    // 记录总数
    long count();

    // 记录总页数
    int recordPage();

    // 分页查询兑换记录
    List<Record> queryPage(int page);
}
