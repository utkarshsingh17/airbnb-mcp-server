package com.utkarsh.airbnb_mcp_server.config;

import com.utkarsh.airbnb_mcp_server.service.AirbnbService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AirbnbConfig {

    @Bean
    public List<ToolCallback> airbnbTools(AirbnbService airbnbService) {
        // Exposes tool handlers through MCP protocol via Spring AI MCP server starter.
        return List.of(ToolCallbacks.from(airbnbService));
    }
}
