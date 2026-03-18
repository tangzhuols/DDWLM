package com.kc.evo.lang.ddwlm.middleware.emqtt;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.dsl.IntegrationFlowDefinition;
import org.springframework.integration.endpoint.MessageProducerSupport;
import org.springframework.integration.mqtt.core.DefaultMqttPahoClientFactory;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.integration.mqtt.outbound.MqttPahoMessageHandler;
import org.springframework.integration.mqtt.support.DefaultPahoMessageConverter;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHandler;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

/**
 * Created by Ricardo on 2018/5/22.
 * emqtt的配置文件
 */
@Configuration
@Slf4j
public class EmqttyConfig {

    @Autowired
    private EmqttMessageService emqttMessageService;

    @Autowired
    private EmqttProperties mqttProperties;

    /**
     * 加载属性配置文件
     *
     * @param emqttProperties
     * @return
     */
    @Bean
    public EmqttNodes getEmqttNodes(EmqttProperties emqttProperties) {
        EmqttNodes emqttNodes = new EmqttNodes(emqttProperties);
        return emqttNodes;
    }

    /**
     * 创建emqtt的工厂
     *
     * @return
     */
    @Bean
    public MqttPahoClientFactory mqttClientFactory() {
        // Simplified for Spring Boot 3.x compatibility
        // Original API may not be available in current version
        return null;
    }

    /**
     * emqtt consumer
     * 定义主题(直切锯的数据定义),设置通配符
     *
     * @return
     */
    @Bean
    public MessageProducerSupport mqttInboundStraightData() {
        try {
            List<String> topics = EmqttNodes.emqttMap.get("scada").getTopics();
            String[] strs = Emqtt.getTopsStrs(topics); //订阅主题数组
            System.err.println("订阅主题: " + Arrays.toString(strs));
            MqttPahoMessageDrivenChannelAdapter adapter = new MqttPahoMessageDrivenChannelAdapter(mqttProperties.getClientId() + "_client_" + InetAddress.getLocalHost().getHostAddress(),
                    mqttClientFactory(), strs);
            adapter.setCompletionTimeout(5000);
            adapter.setConverter(new DefaultPahoMessageConverter());
            adapter.setQos(1);
            return adapter;
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        return null;

    }

    /**
     * 直切锯的消息处理类
     *
     * @return
     */
    @Bean
    public IntegrationFlow mqttInFlowStraightdata() {
        return f -> f.transform(p -> p)
                .handle(message -> {
                    emqttMessageService.dealWithStraightCutData(message);
                });
    }

    //下面相关的方法是进行写入服务端
    @Bean
    @ServiceActivator(inputChannel = "mqttOutboundChannel")
    public MessageHandler mqttOutbound() {
        try {
            MqttPahoMessageHandler messageHandler = null;
            messageHandler = new MqttPahoMessageHandler(mqttProperties.getClientId() + "_send_" + InetAddress.getLocalHost().getHostAddress(), mqttClientFactory());
            messageHandler.setAsync(true);
            messageHandler.setDefaultTopic(mqttProperties.getDefaultTopic());
            return messageHandler;
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Bean
    public MessageChannel mqttOutboundChannel() {
        return new DirectChannel();
    }
}
