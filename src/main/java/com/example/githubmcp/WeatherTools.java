package com.example.githubmcp;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WeatherTools {

    private final RestClient client = RestClient.create("https://api.open-meteo.com");

    @McpTool(description = "Get the current temperature in Celsius at a latitude and longitude")
    public String currentTemperature(
            @McpToolParam(description = "Latitude", required = true) double latitude,
            @McpToolParam(description = "Longitude", required = true) double longitude) {
        return client.get()
                .uri("/v1/forecast?latitude={lat}&longitude={lon}&current=temperature_2m",
                        latitude, longitude)
                .retrieve()
                .body(String.class);
    }
}
