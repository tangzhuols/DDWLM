package com.kc.evo.lang.ddwlm.middleware.s7.start.config;


import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;


/**
 * modebus 配置连接地址
 */
@ConfigurationProperties(prefix = "s7", ignoreUnknownFields = false)
public class S7Properties {


    private List<Map<String, String>> plcList;


    public List<Map<String, String>> getPlcList() {
        return plcList;
    }

    public void setPlcList(List<Map<String, String>> plcList) {
        this.plcList = plcList;
    }

    @Override
    public String toString() {
        return "plcList= " + plcList;
    }
}
