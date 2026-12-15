package com.zk.aicodehelper.ai;

import dev.langchain4j.model.chat.ChatModel;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AiCodeHelper {

    @Resource
    private ChatModel openAiChatModel;

    public String chat(String message) {
        String chat = openAiChatModel.chat(message);
        return chat;
    }

}
