package com.example.toolscalling.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AiConfig {


    @Bean
    public ChatClient chatClient(ChatModel chatModel){
        return ChatClient.builder(chatModel)
                .defaultSystem("""
                        you are an ecommerce application assistant you will answer only the order status.
                        if you don't know then say politely sorry i can not help you.
                        for more enquiry contact on "connect.arif01@gmail.com" mail.
                        """)
                .defaultOptions(ChatOptions.builder()
                        .model("nvidia/nemotron-3-ultra-550b-a55b:free")
                        .maxTokens(500)
                        .temperature(0.5))
                .defaultAdvisors(new SimpleLoggerAdvisor(),new SafeGuardAdvisor(List.of("game","payment")))
                .build();
    }
}

/**
 *   this is how we can handle retries and timeout. defaultOptions not provide
 *   maxRetries and timeout method.
 */
//OpenAiChatOptions options = OpenAiChatOptions.builder()
//        .model("gpt-4o-mini")
//        .apiKey(System.getenv("OPENAI_API_KEY"))
//        .maxRetries(3)
//        .timeout(Duration.ofSeconds(30))
//        .build();