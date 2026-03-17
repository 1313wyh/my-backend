package com.studyroom.controller;

import com.studyroom.common.Result;
import com.studyroom.entity.BookingRecord;
import com.studyroom.mapper.BookingMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/api/booking")
@CrossOrigin
public class BookingController {

    @Autowired
    private BookingMapper bookingMapper;

    @GetMapping("/my/{userId}")
    public Result<List<BookingRecord>> myBookings(@PathVariable Long userId) {
        List<BookingRecord> list = bookingMapper.selectList(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<BookingRecord>()
                        .eq("user_id", userId)
                        .orderByDesc("create_time")
        );
        return Result.success(list);
    }

    @PostMapping("/create")
    public Result<BookingRecord> create(@RequestBody BookingRecord booking) {
        int count = bookingMapper.countConflictBookings(
                booking.getSeatId(),
                booking.getStartTime(),
                booking.getEndTime()
        );

        if (count > 0) {
            return Result.error("该时段已被预约");
        }

        String bookingNo = "BK" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"))
                + String.format("%06d", new Random().nextInt(999999));

        booking.setBookingNo(bookingNo);
        booking.setStatus(0);
        booking.setCheckInCode(String.format("%06d", new Random().nextInt(999999)));
        booking.setCreateTime(LocalDateTime.now());

        bookingMapper.insert(booking);
        return Result.success(booking);
    }

    @PostMapping("/cancel/{id}")
    public Result<Void> cancel(@PathVariable Long id) {
        BookingRecord booking = new BookingRecord();
        booking.setId(id);
        booking.setStatus(4);
        bookingMapper.updateById(booking);
        return Result.success();
    }
}