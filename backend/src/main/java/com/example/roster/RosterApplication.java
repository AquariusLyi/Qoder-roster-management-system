package com.example.roster;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 花名册管理系统后端启动类
 */
@SpringBootApplication
@MapperScan("com.example.roster.mapper")
public class RosterApplication {

    public static void main(String[] args) {
        SpringApplication.run(RosterApplication.class, args);
        System.out.println("花名册管理系统后端启动成功！");
        System.out.println("API文档地址: http://localhost:8080/api");
    }
}