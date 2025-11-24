package com.ztc.obdemo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@SpringBootTest
class OBdemoApplicationTests {

    @Autowired
    private DataSource dataSource;

    @Test
    void contextLoads() {
    }

    @Test
    public void testConnection() throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            System.out.println("OceanBase连接成功！");
            System.out.println("URL: " + connection.getMetaData().getURL());
            System.out.println("Database: " + connection.getMetaData().getDatabaseProductVersion());
        }
    }
}
