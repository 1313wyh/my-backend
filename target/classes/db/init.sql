-- 1. 用户表
CREATE TABLE sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名/学号',
    password VARCHAR(100) NOT NULL COMMENT '加密密码',
    real_name VARCHAR(50) COMMENT '真实姓名',
    phone VARCHAR(20) COMMENT '手机号',
    email VARCHAR(100) COMMENT '邮箱',
    avatar VARCHAR(255) COMMENT '头像URL',
    user_type TINYINT DEFAULT 1 COMMENT '1-学生 2-教职工 3-管理员 4-超级管理员',
    department VARCHAR(100) COMMENT '院系/部门',
    student_id VARCHAR(50) COMMENT '学号/工号',
    status TINYINT DEFAULT 1 COMMENT '0-禁用 1-正常',
    credit_score INT DEFAULT 100 COMMENT '信用分(违规扣分)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_username (username),
    INDEX idx_user_type (user_type)
) ENGINE=InnoDB COMMENT='用户表';

-- 2. 自习室表
CREATE TABLE study_room (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '自习室ID',
    room_name VARCHAR(100) NOT NULL COMMENT '自习室名称',
    room_code VARCHAR(50) UNIQUE COMMENT '自习室编号',
    building VARCHAR(100) COMMENT '楼栋',
    floor INT COMMENT '楼层',
    capacity INT NOT NULL COMMENT '总座位数',
    room_type TINYINT DEFAULT 1 COMMENT '1-普通自习室 2-静音区 3-讨论区 4-考研专区',
    has_air_condition TINYINT DEFAULT 1 COMMENT '是否有空调',
    has_wifi TINYINT DEFAULT 1 COMMENT '是否有WiFi',
    has_power TINYINT DEFAULT 1 COMMENT '是否有电源',
    open_time TIME COMMENT '开放时间',
    close_time TIME COMMENT '关闭时间',
    status TINYINT DEFAULT 1 COMMENT '0-关闭 1-开放 2-维护中',
    description TEXT COMMENT '描述',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_building (building),
    INDEX idx_room_type (room_type)
) ENGINE=InnoDB COMMENT='自习室表';

-- 3. 座位表
CREATE TABLE seat (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '座位ID',
    room_id BIGINT NOT NULL COMMENT '所属自习室ID',
    seat_number VARCHAR(20) NOT NULL COMMENT '座位号',
    seat_row INT COMMENT '行号',
    seat_col INT COMMENT '列号',
    seat_type TINYINT DEFAULT 1 COMMENT '1-普通座 2-靠窗座 3-角落座 4-双人座',
    status TINYINT DEFAULT 1 COMMENT '0-不可用 1-可用 2-维修中',
    qr_code VARCHAR(255) COMMENT '座位二维码',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_room_seat (room_id, seat_number),
    INDEX idx_room_id (room_id)
) ENGINE=InnoDB COMMENT='座位表';

-- 4. 时段规则表
CREATE TABLE time_slot (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '时段ID',
    slot_name VARCHAR(50) COMMENT '时段名称(如:上午场)',
    start_time TIME NOT NULL COMMENT '开始时间',
    end_time TIME NOT NULL COMMENT '结束时间',
    is_peak TINYINT DEFAULT 0 COMMENT '是否高峰时段',
    max_booking_hours DECIMAL(3,1) COMMENT '最大可预约时长(小时)',
    advance_booking_days INT DEFAULT 1 COMMENT '提前可预约天数',
    status TINYINT DEFAULT 1 COMMENT '0-禁用 1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB COMMENT='时段规则表';

-- 5. 预约记录表(核心表，分库分表考虑)
CREATE TABLE booking_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '预约ID',
    booking_no VARCHAR(32) UNIQUE COMMENT '预约编号(BK+年月日+6位随机)',
    user_id BIGINT NOT NULL COMMENT '预约人ID',
    seat_id BIGINT NOT NULL COMMENT '座位ID',
    room_id BIGINT NOT NULL COMMENT '自习室ID',
    booking_date DATE NOT NULL COMMENT '预约日期',
    start_time DATETIME NOT NULL COMMENT '开始时间',
    end_time DATETIME NOT NULL COMMENT '结束时间',
    status TINYINT DEFAULT 0 COMMENT '0-待签到 1-已签到 2-使用中 3-已完成 4-已取消 5-违规',
    check_in_time DATETIME COMMENT '签到时间',
    check_out_time DATETIME COMMENT '签退时间',
    check_in_code VARCHAR(10) COMMENT '签到码(随机6位)',
    cancel_reason VARCHAR(255) COMMENT '取消原因',
    violation_type TINYINT COMMENT '违规类型 1-超时未签到 2-提前离开 3-其他',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_user_id (user_id),
    INDEX idx_seat_date (seat_id, booking_date),
    INDEX idx_status (status),
    INDEX idx_booking_no (booking_no)
) ENGINE=InnoDB COMMENT='预约记录表';

-- 6. 签到记录表
CREATE TABLE check_in_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    booking_id BIGINT NOT NULL COMMENT '关联预约ID',
    user_id BIGINT NOT NULL,
    seat_id BIGINT NOT NULL,
    check_in_time DATETIME COMMENT '签到时间',
    check_out_time DATETIME COMMENT '签退时间',
    check_in_type TINYINT DEFAULT 1 COMMENT '1-扫码 2-人脸 3-手动',
    duration_minutes INT COMMENT '使用时长(分钟)',
    is_overtime TINYINT DEFAULT 0 COMMENT '是否超时',
    remark VARCHAR(255),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_booking_id (booking_id),
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB COMMENT='签到记录表';

-- 7. 黑名单/违规记录表
CREATE TABLE violation_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    booking_id BIGINT NOT NULL,
    violation_type TINYINT NOT NULL COMMENT '1-超时未签到 2-预约未到 3-提前离开 4-违反规定',
    deduct_score INT DEFAULT 5 COMMENT '扣除信用分',
    penalty_days INT DEFAULT 0 COMMENT '封禁天数',
    description VARCHAR(500),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB COMMENT='违规记录表';

-- 8. 系统日志表
CREATE TABLE sys_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT,
    username VARCHAR(50),
    operation VARCHAR(100) COMMENT '操作描述',
    method VARCHAR(200) COMMENT '请求方法',
    params TEXT COMMENT '请求参数',
    ip VARCHAR(50) COMMENT 'IP地址',
    spend_time INT COMMENT '耗时(ms)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB COMMENT='系统日志表';

-- 9. 数据字典表
CREATE TABLE sys_dict (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    dict_type VARCHAR(50) NOT NULL COMMENT '字典类型',
    dict_code VARCHAR(50) NOT NULL COMMENT '字典编码',
    dict_value VARCHAR(100) NOT NULL COMMENT '字典值',
    sort_order INT DEFAULT 0,
    remark VARCHAR(255),
    UNIQUE KEY uk_type_code (dict_type, dict_code)
) ENGINE=InnoDB COMMENT='数据字典表';

-- 插入初始化数据
INSERT INTO sys_user (username, password, real_name, user_type) VALUES 
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EO', '超级管理员', 4),
('test_student', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EO', '测试学生', 1);

INSERT INTO time_slot (slot_name, start_time, end_time, is_peak, max_booking_hours) VALUES
('上午场', '08:00:00', '12:00:00', 0, 4.0),
('下午场', '14:00:00', '18:00:00', 1, 4.0),
('晚间场', '19:00:00', '22:00:00', 1, 3.0),
('全天', '08:00:00', '22:00:00', 0, 8.0);