package com.mx.development.jose.said;

import dev.langchain4j.model.anthropic.AnthropicChatModel;

/**
 * Example 01 - ChatModel.
 *
 * Creates a Claude chat model with LangChain4J and sends one prompt.
 * The API key is read from the ANTHROPIC_API_KEY environment variable.
 */
public class ChatModelExample {

    // Change this constant to try another Claude model.
    static final String MODEL_NAME = "claude-haiku-5-5";

    public static void main(String[] args) {
        String apiKey = System.getenv("ANTHROPIC_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("Set the ANTHROPIC_API_KEY environment variable first.");
        }

        AnthropicChatModel model = AnthropicChatModel.builder()
                .apiKey(apiKey)
                .modelName(MODEL_NAME)
                .temperature(0.2)
                .maxTokens(512)
                .build();

        String question = "In two sentences, what is a ChatModel in LangChain4J?";
        String answer = model.chat(question);

        System.out.println("Question: " + question);
        System.out.println("Answer:   " + answer);
    }
}
