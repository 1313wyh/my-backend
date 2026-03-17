package com.studyroom.controller;

import com.studyroom.common.Result;
import com.studyroom.entity.StudyRoom;
import com.studyroom.mapper.StudyRoomMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/room")
@CrossOrigin
public class StudyRoomController {

    @Autowired
    private StudyRoomMapper studyRoomMapper;

    @GetMapping("/list")
    public Result<List<StudyRoom>> list() {
        List<StudyRoom> list = studyRoomMapper.selectList(null);
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<StudyRoom> getById(@PathVariable Long id) {
        StudyRoom room = studyRoomMapper.selectById(id);
        return Result.success(room);
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody StudyRoom room) {
        studyRoomMapper.insert(room);
        return Result.success();
    }
}