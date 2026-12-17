package org.example.ia;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

import java.time.Duration;

public class ModelProviderOllama implements ModelProvider {

    @Override
    public ChatModel getChatModel() {
        return OpenAiChatModel.builder()
                .baseUrl("http://localhost:11434/v1")
                .apiKey("ollama")
                .modelName("llama3.2")
                .timeout(Duration.ofMinutes(2))
                .build();
    }
}
