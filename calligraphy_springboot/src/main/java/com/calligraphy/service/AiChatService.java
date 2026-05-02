package com.calligraphy.service;

import com.calligraphy.entity.CalligraphyWork;
import com.calligraphy.entity.Calligrapher;
import com.calligraphy.mapper.CalligraphyWorkMapper;
import com.calligraphy.mapper.CalligrapherMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AiChatService {

    private final ChatClient.Builder chatClientBuilder;
    private final CalligraphyWorkMapper workMapper;
    private final CalligrapherMapper calligrapherMapper;

    /**
     * 与AI对话
     */
    public String chat(String userMessage) {
        // 构建系统提示词，包含书法知识背景
        String systemPrompt = buildSystemPrompt();
        
        ChatClient chatClient = chatClientBuilder.build();
        
        return chatClient.prompt()
                .system(systemPrompt)
                .user(userMessage)
                .call()
                .content();
    }

    /**
     * 构建系统提示词
     */
    private String buildSystemPrompt() {
        StringBuilder prompt = new StringBuilder();
        prompt.append("你是一位专业的书法鉴赏助手，名叫\"墨韵\"。你精通中国书法艺术，");
        prompt.append("熟悉各种书体（楷书、行书、草书、隶书、篆书）的特点，");
        prompt.append("了解历代书法名家及其代表作品。\n\n");
        prompt.append("你的职责是：\n");
        prompt.append("1. 回答用户关于书法作品、书法家、书法历史的问题\n");
        prompt.append("2. 提供书法学习建议和技巧指导\n");
        prompt.append("3. 分析和鉴赏书法作品的艺术特点\n");
        prompt.append("4. 介绍不同书体的特色和演变历史\n\n");
        prompt.append("回答要求：\n");
        prompt.append("- 回答要专业、准确、有深度\n");
        prompt.append("- 语言要优雅，体现中国传统文化韵味\n");
        prompt.append("- 适当引用书法理论和名家观点\n");
        prompt.append("- 如果涉及系统中的作品或书法家，优先使用以下数据\n\n");
        
        // 添加系统中的书法家数据
        prompt.append("【系统中的书法家信息】\n");
        prompt.append(getCalligraphersContext());
        prompt.append("\n");
        
        // 添加系统中的作品数据
        prompt.append("【系统中的书法作品信息】\n");
        prompt.append(getWorksContext());
        
        return prompt.toString();
    }

    /**
     * 获取书法家上下文信息
     */
    private String getCalligraphersContext() {
        List<Calligrapher> calligraphers = calligrapherMapper.selectList(null);
        if (calligraphers == null || calligraphers.isEmpty()) {
            return "暂无书法家数据\n";
        }
        
        return calligraphers.stream()
                .limit(10) // 限制数量避免token过多
                .map(c -> String.format("- %s（%s）：%s，擅长%s。%s",
                        c.getName(),
                        c.getDynasty(),
                        c.getTitle() != null ? c.getTitle() : "著名书法家",
                        c.getStyles() != null ? c.getStyles() : "多种书体",
                        c.getIntroduction() != null ? 
                            (c.getIntroduction().length() > 100 ? 
                                c.getIntroduction().substring(0, 100) + "..." : 
                                c.getIntroduction()) : ""))
                .collect(Collectors.joining("\n"));
    }

    /**
     * 获取书法作品上下文信息
     */
    private String getWorksContext() {
        List<CalligraphyWork> works = workMapper.selectList(null);
        if (works == null || works.isEmpty()) {
            return "暂无作品数据\n";
        }
        
        return works.stream()
                .limit(15) // 限制数量避免token过多
                .map(w -> String.format("- 《%s》：%s（%s）创作，%s，%s",
                        w.getTitle(),
                        w.getAuthor(),
                        w.getDynasty(),
                        w.getStyle() != null ? w.getStyle() : "书法作品",
                        w.getDescription() != null ? 
                            (w.getDescription().length() > 80 ? 
                                w.getDescription().substring(0, 80) + "..." : 
                                w.getDescription()) : ""))
                .collect(Collectors.joining("\n"));
    }
}
