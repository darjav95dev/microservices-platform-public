package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/test-db")
    public String testDatabaseConnection() {
        try {
            jdbcTemplate.queryForObject("SELECT 1", Integer.class);
            return "Connection to the database is successful!";
        } catch (Exception e) {
            return "Failed to connect to the database: " + e.getMessage();
        }
    }

    @GetMapping("/test-post")
    public String testDatabaseConnectionPost() {
        try {
            jdbcTemplate.queryForObject("SELECT 1", Integer.class);
            return "Conexión a PostgreSQL exitosa";
        } catch (Exception e) {
            return "Error al conectar a PostgreSQL: " + e.getMessage();
        }
    }
}