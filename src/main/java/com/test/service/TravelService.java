package com.test.service;

import com.test.vo.RecommendationsVO;
import com.test.vo.RouteVO;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.TokenStream;

public interface TravelService {
    @SystemMessage(fromResource = "recommended-message.txt")
    public RecommendationsVO getRecommendation(String msg);

    @SystemMessage(fromResource = "suggest-message.txt")
    public TokenStream tokenStream(String msg);

    @SystemMessage(fromResource = "route-message.txt")
    public RouteVO route(String msg);

}
