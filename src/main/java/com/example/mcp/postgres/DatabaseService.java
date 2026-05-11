package com.example.mcp.postgres;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class DatabaseService {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @jakarta.annotation.PostConstruct
    public void init() {
        try {
            jdbcTemplate.execute("SELECT 1");
            org.slf4j.LoggerFactory.getLogger(DatabaseService.class)
                    .info("✅ Database connection established successfully!");
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(DatabaseService.class)
                    .error("❌ Failed to connect to database: " + e.getMessage(), e);
        }
    }

    @McpTool(description = "List all public tables in the PostgreSQL database")
    public List<String> listTables() {
        return jdbcTemplate.queryForList(
                "SELECT table_name FROM information_schema.tables WHERE table_schema = 'public'",
                String.class);
    }

    @McpTool(description = "Execute a read-only SQL query against the database. Only SELECT queries are allowed.")
    public List<Map<String, Object>> executeQuery(String sql) {
        // Basic safety check - strictly read-only for this demo
        if (sql == null || !sql.trim().toLowerCase().startsWith("select")) {
            throw new IllegalArgumentException("Only SELECT queries are allowed for safety.");
        }
        return jdbcTemplate.queryForList(sql);
    }
}
