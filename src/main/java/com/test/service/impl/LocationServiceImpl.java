package com.test.service.impl;

import com.test.service.LocationService;
import com.test.util.ResultVOUtil;
import com.test.vo.LocationVO;
import com.test.vo.ResultVO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Map;

@Service
public class LocationServiceImpl implements LocationService {

    private static final String BASE_URL = "https://restapi.amap.com";

    @Value("${amap.key}")
    private String key;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public ResultVO geocodeSingle(String fname, String dname) {
        try {
            LocationVO vo = new LocationVO();
        //获得起始点的经纬度
            String[] from = doGeocode(fname);
            vo.setFlng(from[0]);
            vo.setFlat(from[1]);
        //获得目的地的经纬度
            String[] to = doGeocode(dname);
            vo.setDlng(to[0]);
            vo.setDlat(to[1]);

            return ResultVOUtil.success(vo);

        } catch (Exception e) {
            return ResultVOUtil.fail(e.getMessage());
        }
    }

    @Override
    public String[] geocode(String address) {
        String[] geocode = this.doGeocode(address);
        return geocode;
    }

    private String[] doGeocode(String address) {
        // Builder 负责编码中文 → 得到已编码好的 URI 对象
        URI uri = UriComponentsBuilder.fromHttpUrl(BASE_URL + "/v3/geocode/geo")
                .queryParam("key", key)
                .queryParam("address", address)
                .build()
                .toUri();
        //获取第一层数据也就是通过uri获得的最初数据.并封装成Map类型的对象
        Map<String, Object> resp = restTemplate.getForObject(uri, Map.class);

        if (resp == null || !"1".equals(resp.get("status"))) {
            throw new RuntimeException("高德API失败: " + resp);
        }
        //获取高德地图传来的第二层数据geocode数据
        List<Map<String, Object>> geocodes = (List<Map<String, Object>>) resp.get("geocodes");
        if (geocodes == null || geocodes.isEmpty()) {
            throw new RuntimeException("没找到地名: " + address);
        }
        //从geocode中获取location数据，并封装成数组
        String location = (String) geocodes.get(0).get("location");
        return location.split(",");
    }

}