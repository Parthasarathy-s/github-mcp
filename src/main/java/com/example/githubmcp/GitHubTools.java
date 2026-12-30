package com.example.githubmcp;

import java.util.List;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class GitHubTools {

    public record Repo(String name, String description, String language, int stargazers_count) {}

    private final RestClient client = RestClient.create("https://api.github.com");

    @McpTool(description = "List the 5 most recently pushed public repositories of a GitHub user")
    public List<Repo> recentRepos(
            @McpToolParam(description = "GitHub username", required = true) String username) {
        return client.get()
                .uri("/users/{u}/repos?sort=pushed&per_page=5", username)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Repo>>() {});
    }
}
