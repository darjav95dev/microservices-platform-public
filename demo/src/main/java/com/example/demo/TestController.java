package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
public class TestController {

    @Autowired
    private Environment env;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/test-db")
    public String testDatabaseConnection() {
        String activeProfile = env.getProperty("spring.profiles.active");
        if ("dev".equals(activeProfile)) {
            try {
                jdbcTemplate.queryForObject("SELECT 1", Integer.class);
                return "Connection to the database is successful!";
            } catch (Exception e) {
                return "Failed to connect to the database: " + e.getMessage();
            }
        }
        return "No es desarrollo";
    }

    @GetMapping("/test-post")
    public String testDatabaseConnectionPost() {
        String activeProfile = env.getProperty("spring.profiles.active");
        if ("prod".equals(activeProfile)) {
            try {
                jdbcTemplate.queryForObject("SELECT 1", Integer.class);
                return "Conexión a PostgreSQL exitosa";
            } catch (Exception e) {
                return "Error al conectar a PostgreSQL: " + e.getMessage();
            }
        }
        return "No es prod";
    }

}
