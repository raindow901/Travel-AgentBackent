package com.test.configuration;

import com.test.component.TravelTools;
import com.test.service.ResultService;
import com.test.service.TravelService;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TravelServiceFactory {

    @Autowired
    private ChatModel chatModel;
    @Autowired
    private StreamingChatModel streamingChatModel;
    @Autowired
    private TravelTools travelTools;

    @Bean
    public MessageWindowChatMemory chatMemory(){
        MessageWindowChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(11);
        return chatMemory;
    }

    @Bean
    public TravelService getTravelService(){
        MessageWindowChatMemory chatMemory = chatMemory();
        TravelService travelService = AiServices.builder(TravelService.class)
                .chatModel(chatModel)
                .chatMemory(chatMemory)
                .streamingChatModel(streamingChatModel)
                .tools(travelTools)
                .build();
        return travelService;
    }

    @Bean
    public ResultService getResultService(){
        ResultService resultService = AiServices.builder(ResultService.class)
                .chatModel(chatModel)
                .streamingChatModel(streamingChatModel)
                .build();
        return resultService;
    }
}
