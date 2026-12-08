package com.test.service;

import com.test.entity.AiRecommendations;
import dev.langchain4j.service.SystemMessage;

public interface ResultService {
    @SystemMessage(fromResource = "transform-message.txt")
    public AiRecommendations recommendation(String result);

}
