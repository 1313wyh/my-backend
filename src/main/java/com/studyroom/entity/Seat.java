package com.studyroom.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("seat")
public class Seat {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long roomId;
    private String seatNumber;
    private Integer seatRow;
    private Integer seatCol;
    private Integer seatType;
    private Integer status;
    private String qrCode;
    private LocalDateTime createTime;

    @TableField(exist = false)
    private Integer isBooked;
    @TableField(exist = false)
    private Long currentBookingId;
}