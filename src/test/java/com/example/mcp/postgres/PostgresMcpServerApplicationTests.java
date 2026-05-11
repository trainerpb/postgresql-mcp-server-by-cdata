package com.example.mcp.postgres;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class PostgresMcpServerApplicationTests {

    @Autowired
    private ApplicationContext context;

    @Autowired
    private DatabaseService databaseService;

    @Test
    void contextLoads() {
        assertThat(context).isNotNull();
        assertThat(databaseService).isNotNull();
    }
}
