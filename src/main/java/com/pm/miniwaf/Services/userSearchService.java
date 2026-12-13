package com.pm.miniwaf.Services;

import com.pm.miniwaf.Domain.DemoUser;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class userSearchService {

    private final JdbcTemplate jdbcTemplate;

    public userSearchService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<DemoUser> findUserByName(String name) {

        String sql = "SELECT * FROM Demo_User WHERE name = '"
                + name + "'";

        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(DemoUser.class));
    }
}