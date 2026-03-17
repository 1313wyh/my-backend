package com.studyroom.controller;  // 包名要匹配你的实际路径

import com.studyroom.mapper.BookingMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Autowired
    private BookingMapper bookingMapper;  // 或任意一个你的 Mapper

    @GetMapping("/test-db")
    public String testConnection() {
        try {
            // 简单查询表记录数（测试连接）
            Long count = bookingMapper.selectCount(null);
            return "数据库连接成功！booking 表记录数：" + count;
        } catch (Exception e) {
            return "连接失败：" + e.getMessage();
        }
    }
}