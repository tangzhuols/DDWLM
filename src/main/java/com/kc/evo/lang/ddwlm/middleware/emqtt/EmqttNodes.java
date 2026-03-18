package com.kc.evo.lang.ddwlm.middleware.emqtt;


import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;



@Data
public class EmqttNodes {

    public static Map<String, Emqtt> emqttMap;

    /**
     * 构造函数
     *
     * @param emqttProperties
     */
    EmqttNodes(EmqttProperties emqttProperties) {
        String address = emqttProperties.getHostUrl().trim();
        List<Map<String, String>> mqttList = emqttProperties.getMqttList();
        this.getEmqttNodes(mqttList, address);
    }

    /**
     * 解析对应的 application-emqtt.yml
     *
     * @param mqttList
     * @return
     */
    private Map<String, Emqtt> getEmqttNodes(List<Map<String, String>> mqttList, String address) {
        Map<String, Emqtt> mqttHashMap = new HashMap<>();
        for (Map<String, String> nodeMap : mqttList) {
            Emqtt emqtt = new Emqtt();
            String mqttName = nodeMap.get("mqttName").trim();
            String toptics = nodeMap.get("qtt.toptics").trim();
            if (!StringUtils.isBlank(toptics)) {
                String[] topics = toptics.split(",");
                List<String> topset = new LinkedList<>();
                for (String topic : topics) {
                    topset.add(topic.trim());
                }
                emqtt.setTopics(topset);
            }
            emqtt.setAddress(address);
            mqttHashMap.put(mqttName, emqtt);

        }
        emqttMap = mqttHashMap;
        return mqttHashMap;
    }


}
