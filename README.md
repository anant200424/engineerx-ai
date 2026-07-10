# 🤖 ENGINEER-X AI

**A Multi-Agent AI Engineering Assistant powered by Java, Spring Boot, and Google Gemini**

[![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.5-brightgreen?style=flat-square&logo=springboot)](https://spring.io/projects/spring-boot)
[![LangChain4j](https://img.shields.io/badge/LangChain4j-1.15.1-blue?style=flat-square)](https://github.com/langchain4j/langchain4j)
[![Gemini](https://img.shields.io/badge/Google-Gemini-4285F4?style=flat-square&logo=google)](https://ai.google.dev/)
[![Docker](https://img.shields.io/badge/Docker-Enabled-2496ED?style=flat-square&logo=docker)](https://www.docker.com/)
[![License](https://img.shields.io/badge/License-MIT-yellow?style=flat-square)](LICENSE)

ENGINEER-X AI is a production-grade, multi-agent AI system built to assist software engineers throughout their daily workflow — from writing Java code and reviewing pull requests, to designing scalable systems and preparing for technical interviews. Instead of a single general-purpose chatbot, it uses **four specialized agents**, each fine-tuned in prompt design and behavior for a specific engineering task, orchestrated through a clean REST API.

---

## 📌 Table of Contents

- [Overview](#-overview)
- [Key Features](#-key-features)
- [Architecture](#-architecture)
- [Tech Stack](#-tech-stack)
- [Getting Started](#-getting-started)
- [Configuration](#-configuration)
- [API Reference](#-api-reference)
- [Project Structure](#-project-structure)
- [Deployment](#-deployment)
- [Roadmap](#-roadmap)
- [Contributing](#-contributing)
- [Author](#-author)
- [License](#-license)

---

## 🧠 Overview

Modern engineers juggle multiple contexts throughout the day — writing code, reviewing it, designing systems, and preparing for interviews. ENGINEER-X AI consolidates these into a single backend service with **four purpose-built agents**, each exposed via its own REST endpoint, so the right assistant is always one API call away.

The system is built entirely on the Java ecosystem (Spring Boot + LangChain4j) rather than Python, making it a strong demonstration of enterprise-grade AI integration within a JVM-based stack — and a natural fit for teams already invested in Java/Spring infrastructure.

---

## ✨ Key Features

- **🧑‍💻 Java Expert Agent** — Answers Core Java, Collections, Multithreading, and JVM-internals questions with precise, example-driven explanations.
- **🔍 Code Reviewer Agent** — Analyzes submitted code snippets for bugs, code smells, performance issues, and best-practice violations.
- **🏗️ System Design Assistant** — Helps break down high-level system design problems (scalability, database choices, caching, load balancing) into structured, interview-ready answers.
- **🎯 Interview Coach Agent** — Simulates technical interview scenarios and provides structured, constructive feedback.
- **🔁 Resilient Model Fallback** — A custom `FallbackChatModel` automatically cycles through multiple Gemini model versions, ensuring uninterrupted service even when a specific model hits free-tier rate limits.
- **🐳 Containerized & Cloud-Deployed** — Fully Dockerized and deployed on Render for zero-friction, publicly accessible demos.
- **⚡ Stateless REST API** — Clean, versioned endpoints designed for easy integration with any frontend or client.

---

## 🏛️ Architecture

```
                        ┌─────────────────────────┐
                        │      Client / API       │
                        │   (Postman, Frontend)   │
                        └────────────┬────────────┘
                                     │ REST (JSON)
                        ┌────────────▼────────────┐
                        │   Spring Boot Controller │
                        │   (Agent Router Layer)   │
                        └────────────┬────────────┘
                                     │
        ┌─────────────┬─────────────┼─────────────┬─────────────┐
        ▼             ▼             ▼             ▼
 ┌─────────────┐┌─────────────┐┌─────────────┐┌─────────────────┐
 │ Java Expert ││Code Reviewer││System Design││ Interview Coach │
 │    Agent    ││    Agent    ││   Assistant ││      Agent      │
 └──────┬──────┘└──────┬──────┘└──────┬──────┘└────────┬────────┘
        └──────────────┴──────────────┴───────────────┘
                                     │
                        ┌────────────▼────────────┐
                        │   FallbackChatModel      │
                        │ (LangChain4j abstraction)│
                        │  Cycles Gemini models    │
                        │  to handle 429 / quota   │
                        └────────────┬────────────┘
                                     │
                        ┌────────────▼────────────┐
                        │     Google Gemini API    │
                        └─────────────────────────┘
```

**Design highlight:** The `FallbackChatModel` was built specifically to solve a real production constraint — Gemini's free-tier rate limits (`429` errors) interrupting live recruiter demos. It transparently retries across a prioritized list of Gemini model names, so the caller never sees a failure unless every model in the chain is exhausted.

---

## 🛠️ Tech Stack

| Layer              | Technology                          |
|--------------------|--------------------------------------|
| Language           | Java 21                              |
| Framework          | Spring Boot 3.3.5                    |
| AI Orchestration   | LangChain4j 1.15.1                   |
| LLM Provider       | Google Gemini (multi-model fallback) |
| Build Tool         | Maven                                |
| Containerization   | Docker                               |
| Deployment         | Render                               |
| API Style          | REST (JSON over HTTP)                |

---

## 🚀 Getting Started

### Prerequisites

- Java 21 (JDK)
- Maven 3.9+
- Docker (optional, for containerized run)
- A Google Gemini API key ([get one here](https://ai.google.dev/))

### 1. Clone the repository

```bash
git clone https://github.com/anant200424/engineer-x-ai.git
cd engineer-x-ai
```

### 2. Set your Gemini API key

**Never hardcode or commit your API key.** Set it as an environment variable:

**Windows (PowerShell):**
```powershell
$env:GEMINI_API_KEY="your-api-key-here"
```

**macOS / Linux:**
```bash
export GEMINI_API_KEY="your-api-key-here"
```

### 3. Build the project

```bash
mvn clean install
```

### 4. Run locally

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080` by default.

### 5. Run with Docker (alternative)

```bash
docker build -t engineer-x-ai .
docker run -p 8080:8080 -e GEMINI_API_KEY="your-api-key-here" engineer-x-ai
```

---

## ⚙️ Configuration

All configuration is managed via `application.properties` / `application.yml` and environment variables:

| Variable            | Description                             | Required |
|----------------------|------------------------------------------|----------|
| `GEMINI_API_KEY`     | Your Google Gemini API key               | ✅ Yes    |
| `SERVER_PORT`        | Port the app runs on (default: `8080`)   | ❌ No     |

---

## 📡 API Reference

> Base URL: `http://localhost:8080/api` (replace with your deployed URL in production)

### Java Expert Agent
```http
POST /api/agents/java-expert
Content-Type: application/json

{
  "query": "Explain the difference between HashMap and ConcurrentHashMap"
}
```

### Code Reviewer Agent
```http
POST /api/agents/code-review
Content-Type: application/json

{
  "code": "public class Test { public static void main(String[] a){ int x=0; } }"
}
```

### System Design Assistant
```http
POST /api/agents/system-design
Content-Type: application/json

{
  "query": "Design a URL shortening service like Bitly"
}
```

### Interview Coach Agent
```http
POST /api/agents/interview-coach
Content-Type: application/json

{
  "topic": "Core Java",
  "difficulty": "intermediate"
}
```

**Sample Response:**
```json
{
  "agent": "java-expert",
  "response": "HashMap is not thread-safe, while ConcurrentHashMap...",
  "model_used": "gemini-1.5-flash",
  "status": "success"
}
```

> 📄 Full API documentation is available in [`/docs/api.md`](docs/api.md) *(optional — add if you maintain one)*.

---

## 📁 Project Structure

```
engineer-x-ai/
├── src/
│   ├── main/
│   │   ├── java/com/anant/engineerx/
│   │   │   ├── agent/           # Agent implementations (Java Expert, Reviewer, etc.)
│   │   │   ├── config/          # LangChain4j & Gemini configuration
│   │   │   ├── controller/      # REST controllers
│   │   │   ├── model/           # FallbackChatModel and DTOs
│   │   │   └── service/         # Business logic layer
│   │   └── resources/
│   │       └── application.properties
│   └── test/                    # Unit and integration tests
├── Dockerfile
├── pom.xml
└── README.md
```

---

## ☁️ Deployment

This project is containerized and deployed on **Render** using a Docker-based build pipeline:

1. Docker image built from the included `Dockerfile`.
2. Environment variables (including `GEMINI_API_KEY`) configured securely in the Render dashboard — never committed to source control.
3. Auto-deploy triggered on every push to `main`.

**Live demo:** `https://<your-render-app>.onrender.com` *(replace with your actual deployed URL)*

---

## 🗺️ Roadmap

- [ ] Add persistent conversation history per agent
- [ ] Add authentication (JWT) for multi-user support
- [ ] Build a lightweight React frontend for interactive use
- [ ] Add unit test coverage for all agent services
- [ ] Add rate-limiting middleware at the API gateway level

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome. Feel free to check the [issues page](https://github.com/anant200424/engineer-x-ai/issues) or open a pull request.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

## 👤 Author

**Anant Kumar**
Java Full Stack Developer | AI Engineering Enthusiast

- GitHub: [@anant200424](https://github.com/anant200424)
- LinkedIn: [Anant Kumar](https://linkedin.com/in/anant-kumar-4aa732270)
- Email: anantkumar22022@gmail.com

---

## 📄 License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

---

<p align="center">Built with ☕ Java and 🤖 AI by Anant Kumar</p>
