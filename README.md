# 01 - ChatModel with Anthropic (Claude)

Basic LangChain4J example: create a Claude chat model and send one prompt.

## What it demonstrates

- Building an `AnthropicChatModel` with the builder (API key, model name, temperature, max tokens).
- Calling `model.chat(String)` and reading the text answer.
- Reading the API key from the `ANTHROPIC_API_KEY` environment variable instead of hardcoding it.

## Requirements

- JDK 21
- Maven 3.9 or later
- An Anthropic API key

## Run

```bash
export ANTHROPIC_API_KEY=your-key-here
mvn -q compile exec:java
```

The main class is configured in `pom.xml`. The model name is the constant `MODEL_NAME` in `ChatModelExample.java`.

## Author

Jose Said Olano Garcia
