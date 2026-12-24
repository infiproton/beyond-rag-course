package com.chronicle;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.simple.JdbcClient;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
class BackendApplicationTests {

    @Autowired
    private JdbcClient jdbcClient;

    @Test
    void contextLoads() {
    }

    @Test
    void databaseConnectionWorks() {
        String database = jdbcClient.sql("SELECT current_database()")
                .query(String.class)
                .single();
        assertThat(database).isEqualTo("chronicle");
    }

}
