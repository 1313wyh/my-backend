package com.studyroom.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalTime;

@Data
@TableName("study_room")
public class StudyRoom {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String roomName;
    private String building;
    private Integer capacity;
    private Integer roomType;
    private LocalTime openTime;
    private LocalTime closeTime;
    private Integer status;
}