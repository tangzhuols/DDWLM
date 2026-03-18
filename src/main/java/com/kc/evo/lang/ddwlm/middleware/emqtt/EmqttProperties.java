package com.kc.evo.lang.ddwlm.middleware.emqtt;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;


@Data
@ConfigurationProperties("spring.mqtt")
@Component
public class EmqttProperties {

    private String username;

    private String password;

    private String hostUrl;

    private String clientId;

    private String defaultTopic;

    private List<Map<String,String>> mqttList;
}
