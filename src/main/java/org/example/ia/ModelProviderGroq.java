package org.example.ia;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

import java.time.Duration;

public class ModelProviderGroq implements ModelProvider {

    @Override
    public ChatModel getChatModel() {
        return OpenAiChatModel.builder()
                .baseUrl("https://api.groq.com/openai/v1")
                .apiKey(System.getenv("APIKEY"))
                .modelName("llama-3.3-70b-versatile")
                .timeout(Duration.ofMinutes(2))
                .build();
    }
}
