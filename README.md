# ENGINEER-X AI

A multi-agent AI engineering assistant built with **Spring Boot 3**, **Java 21**, and **LangChain4j 1.15.1**, powered by **Google Gemini (gemini-2.5-flash)**.

It exposes four specialized AI agents over REST, each with its own persona and its own per-session conversation memory:

| Agent | Endpoint | Purpose |
|---|---|---|
| Java Expert | `POST /api/agents/java-expert/chat` | Write, debug, and optimize Java code |
| Code Reviewer | `POST /api/agents/code-reviewer/chat` | Structured code review: bugs, security, design |
| System Design Assistant | `POST /api/agents/system-design/chat` | Architecture, scalability, design patterns |
| Interview Coach | `POST /api/agents/interview-coach/chat` | One-question-at-a-time mock interviews with scoring |

---

## 1. Prerequisites

- **JDK 21** installed (`java -version` should show 21).
- **Maven** — if you're importing into Eclipse, Eclipse's built-in Maven (m2e) handles this; you don't need to install Maven separately.
- A **Google Gemini API key** (free tier available):
  1. Go to https://aistudio.google.com/apikey
  2. Sign in with a Google account and click "Create API key".
  3. Copy the key — you'll set it as an environment variable in step 3, **not** paste it into any file.

---

## 2. Import into Eclipse

1. Unzip this project anywhere **outside** any cloud-synced folder (avoid OneDrive/Google Drive paths — they cause file-locking issues with Eclipse's build process). A plain path like `C:\Users\<you>\Projects\engineerx-ai` is ideal.
2. Open Eclipse → `File` → `Import...` → `Maven` → `Existing Maven Projects` → `Next`.
3. Browse to the unzipped `engineerx-ai` folder → select it → `Finish`.
4. Wait for Eclipse to download dependencies (bottom-right progress bar). This can take a few minutes the first time.
5. Right-click the project → `Maven` → `Update Project...` → check `Force Update of Snapshots/Releases` → `OK` if you ever see red error markers after import.

---

## 3. Set your API key (never hardcode it)

**Windows (PowerShell):**
```powershell
setx GEMINI_API_KEY "your-real-key-here"
```
Then **restart Eclipse** so it picks up the new environment variable.

**macOS/Linux (bash/zsh):**
```bash
export GEMINI_API_KEY="your-real-key-here"
```
Add this line to `~/.zshrc` or `~/.bashrc` to make it permanent, then restart your terminal/IDE.

**Alternative for Eclipse specifically:** Right-click project → `Run As` → `Run Configurations...` → select your Spring Boot run config → `Environment` tab → `Add` → Name `GEMINI_API_KEY`, Value `your-real-key-here`.

---

## 4. Run it

- Right-click `EngineerXAiApplication.java` → `Run As` → `Java Application`.
- Watch the Console view for `Started EngineerXAiApplication in X seconds`.
- Confirm it's alive: open a browser to `http://localhost:8080/api/health` — you should see `{"status":"UP","service":"ENGINEER-X AI"}`.

---

## 5. Test the agents

Using curl (or Postman with the same body):

```bash
curl -X POST http://localhost:8080/api/agents/java-expert/chat \
  -H "Content-Type: application/json" \
  -d '{"sessionId":"session-1","message":"What is the difference between HashMap and ConcurrentHashMap?"}'
```

```bash
curl -X POST http://localhost:8080/api/agents/interview-coach/chat \
  -H "Content-Type: application/json" \
  -d '{"sessionId":"mock-1","message":"Start a mock interview for a Java fresher role"}'
```

Reuse the same `sessionId` in follow-up requests to continue the same conversation — each agent remembers the last 20 messages per session.

---

## 6. Common errors & fixes

| Error | Cause | Fix |
|---|---|---|
| `Could not resolve placeholder 'GEMINI_API_KEY'` | Env variable not set / IDE not restarted | Re-check step 3, restart Eclipse |
| `401 UNAUTHENTICATED` from Gemini | Invalid or expired API key | Generate a new key at aistudio.google.com/apikey |
| Port 8080 already in use | Another app is using that port | Add `server.port=8081` in `application.properties` |
| Red errors after import, project won't build | Maven dependencies not resolved | Right-click project → Maven → Update Project |
| `.project`/`.classpath` conflicts after moving folders | Stale Eclipse metadata | Delete `.project`, `.classpath`, `.settings/`, re-import as Maven project |

---

## 7. Project structure

```
engineerx-ai/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   ├── java/com/engineerx/engineerxai/
    │   │   ├── EngineerXAiApplication.java   # main() entry point
    │   │   ├── config/
    │   │   │   ├── AiConfig.java             # Gemini ChatModel bean
    │   │   │   └── AgentConfig.java          # builds all 4 AiServices agents
    │   │   ├── memory/
    │   │   │   └── ChatMemoryConfig.java     # per-session chat memory
    │   │   ├── agent/                        # 4 agent interfaces (persona prompts)
    │   │   ├── controller/                   # 4 REST controllers + health check
    │   │   ├── dto/                          # request/response objects
    │   │   └── exception/                    # global error handling
    │   └── resources/
    │       └── application.properties
    └── test/
        ├── java/.../EngineerXAiApplicationTests.java
        └── resources/application.properties
```

---

## 8. Resume / interview talking points

- **Multi-agent architecture**: four independently-prompted LangChain4j `AiServices` sharing one underlying LLM client, each with isolated per-session memory via a custom `ChatMemoryProvider`.
- **Clean separation of concerns**: config, agent contracts, controllers, DTOs, and centralized exception handling are all in distinct packages — not one giant class.
- **Production hygiene**: no hardcoded secrets (env-var driven config), structured logging, a global `@RestControllerAdvice` so callers never see raw stack traces, and an offline-runnable test suite that verifies the whole Spring context wires correctly.
- **Natural extension points** to mention in an interview even if not yet built: swapping the in-memory `ChatMemoryProvider` for a database-backed store (true long-term memory), adding a RAG pipeline with a vector store for grounding agents in your own codebase/docs, and adding LangChain4j `@Tool` methods so agents can call real functions (e.g. running tests, hitting a GitHub API) instead of only generating text.

---

## 9. What this project intentionally does *not* include yet

To keep this buildable and 100% compiling out of the box, this version does not include RAG/vector-database ingestion, streaming responses, or the additional agents (SQL Expert, Resume Reviewer, GitHub Reviewer) from the original broader plan. The architecture here (one `AiConfig` model bean + one agent interface + one controller per capability) is deliberately built so any of those can be added later as a new agent + controller pair, following the exact same pattern as the four already here.
