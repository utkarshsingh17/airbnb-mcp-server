# Airbnb MCP Server - Frequently Used Commands

## Prerequisites

- Docker / Docker Compose
- Java 21 (optional if you only run via Docker)

## Build and Run

- Build jar locally:
  - `./mvnw clean package -DskipTests`
- Run locally (without Docker):
  - `./mvnw spring-boot:run`
- Build Docker image:
  - `docker build -t airbnb-mcp-server .`
- Run Docker container:
  - `docker run --rm -p 8090:8090 airbnb-mcp-server`

## Health and Connectivity

- Actuator health:
  - `curl -sS "http://localhost:8090/actuator/health"`
- Verify from tripmate network path (configured in compose):
  - `http://mcp-airbnb:8090`

## Logs

- If running in compose:
  - `docker logs -f tripmate-mcp-airbnb`
- If running stand-alone container:
  - `docker logs -f <container_name>`

## Quick Dev Cycle

- Clean and rebuild:
  - `./mvnw clean package`
- Restart compose services from tripmate root:
  - `docker-compose up -d --build mcp-airbnb planner`

