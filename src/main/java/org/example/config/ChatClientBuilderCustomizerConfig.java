package org.example.config;


import org.springframework.ai.chat.client.ChatClientBuilderCustomizer;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ChatClientBuilderCustomizerConfig {

    @Bean
    public ChatClientBuilderCustomizer loggerAdvisor(){
        return builder -> builder.defaultAdvisors(new SimpleLoggerAdvisor());
    }

    @Bean
    @ConditionalOnProperty(name = "chatclient.restrict-advisor.enabled", havingValue = "true")
    public ChatClientBuilderCustomizer restrictAdvisor(){
        return builder -> builder.defaultAdvisors(new SafeGuardAdvisor(List.of("badword1", "badword2")));
    }

    //these will be injected in builder class, and wherever we are using builder class to make chatClient,
    // now don't require these advisors to be added again and again, they will be automatically added to the chatClient

    //like that we can have system prompts which are common for all.
    //tools which are common for all.
}
