package com.zk.aicodehelper.ai;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AiCodeHelper {

    @Resource
    private ChatModel openAiChatModel;

    private static final String SYSTEM_MESSAGE = """
            你是编程领域小助手，名字叫小C，你帮助用户解决领域相关问题。
            1、规划清晰的编程学习路线
            2、提供项目学习建议
            3、给出程序员求职全流程指南（比如简历优化、投递技巧、面试准备）
            4、分享高频面试题和面试技巧
            请用简洁易懂的语言回答，主力用户搞笑学习与求职。
            """;

    public String chat(String message) {
        SystemMessage systemMessage = SystemMessage.systemMessage(SYSTEM_MESSAGE);
        UserMessage userMessage = UserMessage.from(message);
        ChatResponse chatResponse = openAiChatModel.chat(systemMessage, userMessage);
        AiMessage aiMessage = chatResponse.aiMessage();
        log.info("aiMessage: {}", aiMessage.text());
        return aiMessage.text();
    }

    public String chatWithMessage(UserMessage userMessage) {
        ChatResponse chatResponse = openAiChatModel.chat(userMessage);
        AiMessage aiMessage = chatResponse.aiMessage();
        log.info("aiMessage: {}", aiMessage.text());
        return aiMessage.text();
    }

}
