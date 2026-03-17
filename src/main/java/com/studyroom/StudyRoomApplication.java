package com.studyroom;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
@MapperScan("com.studyroom.mapper")
public class StudyRoomApplication {

    public static void main(String[] args) {
        // 启动 Spring Boot
        ConfigurableApplicationContext context = SpringApplication.run(StudyRoomApplication.class, args);

        // 临时验证配置文件是否被正确加载
        String datasourceUrl = context.getEnvironment().getProperty("spring.datasource.url");
        String datasourceUsername = context.getEnvironment().getProperty("spring.datasource.username");
        String datasourcePassword = context.getEnvironment().getProperty("spring.datasource.password");

        System.out.println("\n================ 配置读取验证 ================");
        System.out.println("spring.datasource.url      = " + datasourceUrl);
        System.out.println("spring.datasource.username = " + datasourceUsername);
        System.out.println("spring.datasource.password = " + datasourcePassword);
        System.out.println("================ 配置读取验证 ================\n");
    }
}