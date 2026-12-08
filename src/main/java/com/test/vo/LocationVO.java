package com.test.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LocationVO {
    private String flng;
    private String flat;
    private String dlng;
    private String dlat;
}