package com.test.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RouteVO {
    private String planId;
    private String departurePlace;
    private String destination;
    private String userPriority;
    private String remark;
    private String schemes;
    private String suggestion;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
