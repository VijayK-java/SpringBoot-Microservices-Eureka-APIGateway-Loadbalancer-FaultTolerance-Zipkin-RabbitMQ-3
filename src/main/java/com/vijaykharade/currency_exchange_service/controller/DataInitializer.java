package com.vijaykharade.currency_exchange_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.FileCopyUtils;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) throws Exception {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("data.sql")) {
            if (inputStream == null) {
                throw new IllegalArgumentException("data.sql not found on classpath");
            }

            byte[] sqlBytes = FileCopyUtils.copyToByteArray(inputStream);
            String sql = new String(sqlBytes, StandardCharsets.UTF_8);

            jdbcTemplate.execute(sql);
            System.out.println("data.sql script executed successfully.");
        }
    }
}