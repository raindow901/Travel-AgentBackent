package com.test.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.test.entity.AiRecommendations;
import com.test.service.AiRecommendationsService;
import com.test.service.ResultService;
import com.test.service.TravelService;
import com.test.util.ResultVOUtil;
import com.test.vo.RecommendVO;
import com.test.vo.RecommendationsVO;
import com.test.vo.ResultVO;
import com.test.vo.RouteVO;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.service.TokenStream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * AI生成的旅行推荐结果表 前端控制器
 * </p>
 *
 * @author wjc
 * @since 2026-11-25
 */
@RestController
public class AiRecommendationsController {

    @Autowired
    private TravelService travelService;
    @Autowired
    private ChatMemory chatMemory;
    @Autowired
    private ResultService resultService;
    @Autowired
    private AiRecommendationsService aiRecommendationsService;
    private AiRecommendations aiRecommendations;
    private List<ChatMessage> result;

    @GetMapping("/recommended")
    public List<RecommendVO> recommended(String msg){
        RecommendationsVO recommendationsList = this.travelService.getRecommendation(msg);
        List<RecommendVO> recommendations = recommendationsList.getRecommendations();
        return recommendations;
    }

    @DeleteMapping("/delete")
    public ResultVO delete(String id){
        boolean removeById = this.aiRecommendationsService.removeById(id);
        return ResultVOUtil.success(removeById);
    }

    @GetMapping("/suggest")
    public SseEmitter suggest(String msg){
        TokenStream tokenStream = travelService.tokenStream(msg);
        SseEmitter sseEmitter = new SseEmitter();
        tokenStream.onPartialResponse((String partialResponse) ->{
        try {
            sseEmitter.send(SseEmitter.event().data(partialResponse));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        })
        .onCompleteResponse((ChatResponse chatResponse) ->{
            sseEmitter.complete();
            result = chatMemory.messages();
        })
        .onError((Throwable throwable) -> sseEmitter.completeWithError(throwable))
        .start();
        return sseEmitter;
    }

    @GetMapping("/collect")
    public boolean collect(Integer id){
        //通过recommendation方法将result中的数据转为json格式赋值给aiRecommendations
        aiRecommendations = this.resultService.recommendation(result.toString());
        aiRecommendations.setId(null);
        aiRecommendations.setUpId(id);
        aiRecommendations.setCreatedAt(LocalDateTime.now());
        boolean save = aiRecommendationsService.save(aiRecommendations);
        return save;
    }

    @GetMapping("/list")
    public ResultVO list(Integer id){
        QueryWrapper<AiRecommendations> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("up_id",id);
        queryWrapper.orderByDesc("created_at");
        List<AiRecommendations> recommendationsList = aiRecommendationsService.list(queryWrapper);
        return ResultVOUtil.success(recommendationsList);
    }

    @GetMapping("/route")
    public ResultVO route(String msg){
        msg = msg + ",出发日期是:"+ LocalDate.now().plusDays(1);
        RouteVO route = this.travelService.route(msg);
        LocalDateTime localDateTime = LocalDateTime.now();
        route.setCreateTime(localDateTime);
        route.setUpdateTime(localDateTime);
        return ResultVOUtil.success(route);
    }
}
