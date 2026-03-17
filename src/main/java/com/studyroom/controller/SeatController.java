package com.studyroom.controller;

import com.studyroom.common.Result;
import com.studyroom.entity.Seat;
import com.studyroom.mapper.SeatMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seat")
@CrossOrigin
public class SeatController {

    @Autowired
    private SeatMapper seatMapper;

    @GetMapping("/list/{roomId}")
    public Result<List<Seat>> listByRoom(@PathVariable Long roomId) {
        List<Seat> list = seatMapper.selectList(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Seat>()
                        .eq("room_id", roomId)
        );
        return Result.success(list);
    }

    @GetMapping("/status/{roomId}")
    public Result<List<Seat>> getStatus(@PathVariable Long roomId,
                                        @RequestParam String date) {
        List<Seat> list = seatMapper.selectSeatsWithStatus(roomId, date);
        return Result.success(list);
    }
}