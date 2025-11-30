package com.club;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 社团管理系统启动类
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@SpringBootApplication
@MapperScan("com.club.mapper")
public class ClubManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClubManagerApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("  社团管理系统启动成功！");
        System.out.println("  访问地址: http://localhost:8080");
        System.out.println("  接口文档: http://localhost:8080/doc.html");
        System.out.println("========================================\n");
    }
}
