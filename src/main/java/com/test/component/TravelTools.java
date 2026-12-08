package com.test.component;

import com.test.service.LocationService;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TravelTools {

    @Autowired
    private LocationService locationService;

    @Tool("查询一个地点的经纬度坐标。当需要知道某个城市、车站、机场或景点具体位置时调用")
    public String geocode(@P("要查询的地点名称") String address) {
            String[] geocode = locationService.geocode(address);
            return address + " 的坐标是：经度 " + geocode[0] + "，纬度 " + geocode[1];
    }
}