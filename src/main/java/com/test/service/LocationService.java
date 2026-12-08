package com.test.service;


import com.test.vo.LocationVO;
import com.test.vo.ResultVO;

import javax.xml.transform.Result;

public interface LocationService {
   public ResultVO geocodeSingle(String fname, String dname);
   public String[] geocode(String address);
}