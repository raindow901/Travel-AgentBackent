package com.test.vo;

import lombok.Data;

@Data
public class RecommendVO {
    private Integer id;
    private String image;
    private String title;
    private String description;
    private Integer duration;
    private float rating;
    private Integer groupSize;
    private Integer price;
}
