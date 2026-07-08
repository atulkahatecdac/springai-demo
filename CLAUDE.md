# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this is

A minimal Spring Boot + Spring AI demo exposing a single `/chat` endpoint that proxies prompts to OpenAI's `gpt-4o-mini` via the Spring AI `ChatClient`. Java 21, Spring Boot 4.1.0, Spring AI 2.0.0.

## Commands

Use the Maven wrapper (no local Maven install required):

```
./mvnw spring-boot:run       # run the app (port 8080 by default)
./mvnw compile                # compile only
./mvnw test                   # run all tests
./mvnw test -Dtest=SpringaiDemoApplicationTests   # run a single test class
./mvnw package                 # build the jar
```

On Windows use `mvnw.cmd` instead of `./mvnw`.

Manual smoke test once running:
```
curl "http://localhost:8080/chat?prompt=hello"
```

## Configuration

- `OPENAI_API_KEY` must be set as an environment variable; it's read via `spring.ai.openai.api-key=${OPENAI_API_KEY}` in [application.properties](src/main/resources/application.properties).
- `src/main/resources/.env` currently holds a hardcoded key for local convenience — treat this as a secret, never commit real keys here, and make sure `.env` is excluded from version control (it is **not** currently listed in `.gitignore`).
- The chat model is pinned via `spring.ai.openai.chat.options.model=gpt-4o-mini` in the same properties file.

## Architecture notes

- All classes live under `com.example.springai_demo`, matching the package `@SpringBootApplication` component-scans from. Do not put new controllers/services in the default (unnamed) package — Spring's component scan is rooted at the main application class's package and won't discover classes outside it, which silently drops their `@RequestMapping`s (requests then 404 as "no static resource" instead of hitting the controller).
- The `ChatClient` is built once per request-scope-independent singleton controller via `ChatClient.Builder` injected by Spring AI's auto-configuration — no explicit `ChatClient` bean is defined elsewhere.
- There is no persistence layer, no additional REST endpoints, and no security/auth configured — this is a bare-bones demo, not a production template.
