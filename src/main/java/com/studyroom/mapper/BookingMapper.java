package com.studyroom.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.studyroom.entity.BookingRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;

@Mapper
public interface BookingMapper extends BaseMapper<BookingRecord> {

    @Select("SELECT COUNT(*) FROM booking_record " +
            "WHERE seat_id = #{seatId} " +
            "AND status IN (0,1,2) " +
            "AND ((start_time <= #{start} AND end_time > #{start}) " +
            "OR (start_time < #{end} AND end_time >= #{end}) " +
            "OR (start_time >= #{start} AND end_time <= #{end}))")
    int countConflictBookings(@Param("seatId") Long seatId,
                              @Param("start") LocalDateTime start,
                              @Param("end") LocalDateTime end);
}