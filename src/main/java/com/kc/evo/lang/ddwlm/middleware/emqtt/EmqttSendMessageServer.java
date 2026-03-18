package com.kc.evo.lang.ddwlm.middleware.emqtt;

import org.springframework.integration.annotation.MessagingGateway;
import org.springframework.integration.mqtt.support.MqttHeaders;
import org.springframework.messaging.handler.annotation.Header;

/**
 * Created by：mingwang
 * Company：Kengic
 * Date：2020/2/14
 * Time：11:59
 * Annotation:
 */
@MessagingGateway(defaultRequestChannel = "mqttOutboundChannel")
public interface EmqttSendMessageServer {
    void sendToMqtt(String data, @Header(MqttHeaders.TOPIC)String topic);
}
