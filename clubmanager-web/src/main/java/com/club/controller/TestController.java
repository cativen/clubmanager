package com.club.controller;

import com.club.common.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 测试控制器
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Tag(name = "系统测试", description = "系统测试接口")
@RestController
@RequestMapping("/api/test")
public class TestController {

    /**
     * 健康检查
     */
    @Operation(summary = "健康检查", description = "检查系统是否正常运行")
    @GetMapping("/health")
    public Result<Map<String, Object>> health() {
        Map<String, Object> data = new HashMap<>();
        data.put("status", "UP");
        data.put("time", LocalDateTime.now());
        data.put("message", "社团管理系统运行正常");
        return Result.success(data);
    }

    /**
     * Hello World
     */
    @Operation(summary = "Hello World", description = "测试接口")
    @GetMapping("/hello")
    public Result<String> hello() {
        return Result.success("Hello, 社团管理系统!");
    }
}
