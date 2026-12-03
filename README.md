# AI Log Analyzer

An AI-powered log analysis application built using Java, Spring Boot, and Ollama. It uses locally hosted Large Language Models (LLMs) to analyze application logs and generate meaningful explanations and insights.

The project focuses on building a production-style backend application while exploring practical LLM integration, distributed systems, and AI engineering concepts.

## Features

- **Local LLM Integration:** Integrates with Ollama to run locally hosted language models.
- **AI-Powered Analysis:** Uses Qwen 2.5 (3B) to interpret application logs and generate insights.
- **REST API:** Exposes backend endpoints for submitting logs for analysis.
- **Configurable LLM Client:** Externalized model, endpoint, and timeout configuration.
- **Error Handling:** Handles communication failures and unsuccessful responses from the LLM service.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend development |
| Spring Boot | REST API and application framework |
| Spring RestClient | HTTP communication with Ollama |
| Ollama | Local LLM runtime |
| Qwen 2.5 (3B) | Language model |
| Gradle | Build and dependency management |

## Architecture

```text
             Client
                |
                v
        Spring Boot API
                |
                v
       Log Analysis Service
                |
                v
          OllamaClient
                |
          HTTP POST
                |
                v
          Ollama Server
                |
                v
          Qwen 2.5 (3B)
                |
                v
        Generated Analysis
                |
                v
          API Response
```

## Prerequisites

- Java 21+
- Gradle
- Ollama installed
- Qwen 2.5 (3B) model downloaded

## Getting Started

### 1. Clone the repository

```bash
git clone <repository-url>
cd ai-log-analyzer
```

### 2. Download the Ollama model

Install Ollama from [ollama.com](https://ollama.com).

Download the model:

```bash
ollama pull qwen2.5:3b
```

### 3. Start Ollama

```bash
ollama serve
```

Ollama API runs by default at:

```text
http://localhost:11434
```

### 4. Configure the application

Update `application.yml`:

```yaml
ollama:
  base-url: http://127.0.0.1:11434
  model: qwen2.5:3b
  connect-timeout: 10s
  read-timeout: 3m
```

### 5. Run the application

```bash
./gradlew bootRun
```

## Example Usage

Submit application logs to the analysis endpoint.

```bash
curl -X POST http://localhost:8080/api/logs/analyze \
  -H "Content-Type: text/plain" \
  -d 'ERROR: Connection timeout while connecting to PostgreSQL'
```

*Note: Update the endpoint and request format to match your implemented controller.*

## Project Structure

```text
src/main/java/com/ai/log/analyzer/
│
├── client/
│   └── OllamaClient.java
│
├── config/
│   ├── OllamaConfig.java
│   └── OllamaProperties.java
│
├── controller/
│
├── service/
│
└── AiLogAnalyzerApplication.java
```

## Engineering Goals

This project is being developed incrementally with a focus on backend engineering best practices:

- Separation of concerns and clean architecture.
- Configurable external service integrations.
- Reliable communication with external dependencies.
- Unit and integration testing.
- Resilience patterns and failure handling.
- Observability and performance monitoring.
- Scalable asynchronous processing.

## Future Enhancements

- Structured log parsing and normalization.
- Log severity classification.
- Root cause analysis using LLMs.
- Kafka-based asynchronous log ingestion.
- Distributed log processing.
- Circuit breaker and retry mechanisms.
- Redis-based caching.
- Persistent analysis history using PostgreSQL.
- Metrics and monitoring with Micrometer and Prometheus.
- Docker-based deployment.

## Learning Objectives

The goal is to evolve this project from a simple LLM integration into a production-style distributed AI backend system, demonstrating practical Java backend engineering and AI integration skills.

