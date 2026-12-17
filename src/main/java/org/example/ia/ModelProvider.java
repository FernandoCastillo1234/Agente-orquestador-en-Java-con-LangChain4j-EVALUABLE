package org.example.ia;

import dev.langchain4j.model.chat.ChatModel;

public interface ModelProvider {
    ChatModel getChatModel();
}
