//package com.example.mcp.postgres;
//
//import org.springframework.ai.tool.ToolCallbackProvider;
//import org.springframework.ai.tool.ToolCallbacks;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class McpConfig {
//
//    @Bean
//    public ToolCallbackProvider customToolCallbackProvider(DatabaseService databaseService) {
//        return () -> ToolCallbacks.from(databaseService);
//    }
//}
