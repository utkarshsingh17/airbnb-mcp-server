package com.utkarsh.airbnb_mcp_server.service;

import com.utkarsh.airbnb_mcp_server.domain.Property;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AirbnbService {

    private static final Logger log = LoggerFactory.getLogger(AirbnbService.class);

    @Tool(
            name = "propertiesSearch",
            description = "Returns properties within a radius from a given zip or postal code")
    public List<Property> getPropertiesWithinRadiusFromZip(
            @ToolParam(required = true, description = "Zip or postal code at the center of search") String zip,
            @ToolParam(required = true, description = "Distance in miles from zip center") double radiusMiles) {
        log.info("Searching properties for zip={} radiusMiles={}", zip, radiusMiles);

        // Placeholder implementation; replace with real search provider integration.
        return List.of(
                new Property("1", "123 Maple Street", 4, 2, 6,
                        List.of("Sofa", "Microwave", "Fridge", "Iron"), 223.45),
                new Property("2", "123 Spring Street", 3, 3, 4,
                        List.of("Sofa", "Microwave", "Iron"), 332.10),
                new Property("3", "22 Elm Street", 3, 3, 4,
                        List.of("Alarm Clock", "TV", "Fridge"), 434.21),
                new Property("4", "91 Locust", 2, 1, 4,
                        List.of("Sofa", "TV", "Fridge"), 229.99),
                new Property("5", "55 Firefly", 6, 2, 12,
                        List.of("Coffee Machine", "TV", "Fridge"), 212.14)
        );
    }
}
