package com.ztc.obdemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/test")
public class TestController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/db")
    public String testConnection() {
        try {
            List<Map<String, Object>> result = jdbcTemplate.queryForList("SELECT 1 FROM DUAL");
            return "数据库连接成功！查询结果: " + result;
        } catch (Exception e) {
            return "数据库连接失败: " + e.getMessage();
        }
    }

    @GetMapping("/version")
    public String getVersion() {
        try {
            String version = jdbcTemplate.queryForObject("SELECT @@version as version", String.class);
            return "OceanBase版本: " + version;
        } catch (Exception e) {
            return "获取版本失败: " + e.getMessage();
        }
    }

    @GetMapping("/tables")
    public List<Map<String, Object>> getTables() {
        try {
            // OceanBase查询用户表的SQL
            String sql = "SELECT table_name FROM user_tables WHERE table_name = 'T_USER'";
            return jdbcTemplate.queryForList(sql);
        } catch (Exception e) {
            throw new RuntimeException("查询表失败: " + e.getMessage());
        }
    }
}