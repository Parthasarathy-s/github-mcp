# github-mcp

A small MCP server (Spring Boot 4.1, Spring AI 2.0, stdio) for learning.

| Tool | What it does |
|---|---|
| `recentRepos` | 5 most recently pushed public repos of a GitHub user |
| `currentTemperature` | Current temperature at a latitude/longitude (Open-Meteo) |

Needs Java 21 and Maven 3.9+. No API keys.

## Build

    mvn clean package

The jar is created at `target/github-mcp-0.0.1-SNAPSHOT.jar`.

## Test without an LLM (needs Node)

    npx @modelcontextprotocol/inspector java -jar target/github-mcp-0.0.1-SNAPSHOT.jar

## Connect to Claude Code

    claude mcp add github-tools -- java -jar /full/path/to/target/github-mcp-0.0.1-SNAPSHOT.jar

Run `/mcp` to check the connection, then try:

- "What has <github-username> been working on recently?"
- "What's the temperature in Chennai right now?"

## Troubleshooting

Logs are written to `github-mcp.log` in the Java temp directory.

## Exercises

1. Add `repoIssues(owner, repo)`.
2. Add `findCity(name)` and watch the model chain it with `currentTemperature`.
3. Make a tool description vague and see whether the model still picks it.
