package com.studyroom.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.studyroom.entity.Seat;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SeatMapper extends BaseMapper<Seat> {

    @Select("SELECT s.*, " +
            "CASE WHEN b.id IS NOT NULL AND b.status IN (0,1,2) THEN 1 ELSE 0 END as isBooked " +
            "FROM seat s " +
            "LEFT JOIN booking_record b ON s.id = b.seat_id " +
            "AND b.booking_date = #{date} " +
            "AND b.start_time <= NOW() " +
            "AND b.end_time >= NOW() " +
            "WHERE s.room_id = #{roomId}")
    List<Seat> selectSeatsWithStatus(@Param("roomId") Long roomId, @Param("date") String date);
}