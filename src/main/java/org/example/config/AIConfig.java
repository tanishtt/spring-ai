package org.example.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.example.tools.Tools;
import org.springframework.core.io.Resource;

@Configuration
public class AIConfig {

    @Value("classpath:/helpDeskSystemPromptTemplate.st")
    Resource systemPrompt;

    @Bean(name = "dateTimeChatClientConfig")
    public ChatClient chatClient(ChatClient.Builder builder, Tools tools) {
        return builder
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .defaultTools(tools)
                .build();
    }
    @Bean(name = "helpDeskChatClientConfig")
    public ChatClient helpDeskChatClientConfig(ChatClient.Builder builder, Tools tools, ChatMemory chatMemory){
        MessageChatMemoryAdvisor messageChatMemoryAdvisor=MessageChatMemoryAdvisor
                .builder(chatMemory)
                .build();
        return builder
                .defaultSystem(systemPrompt)
                .defaultTools(tools)
                .defaultAdvisors(messageChatMemoryAdvisor, new SimpleLoggerAdvisor())
                .build();
    }
    @Bean
    public ChatMemory chatMemory(JdbcChatMemoryRepository jdbcChatMemoryRepository){
        return MessageWindowChatMemory.builder()
                .chatMemoryRepository(jdbcChatMemoryRepository)
                .maxMessages(25)
                .build();
    }
}
