package com.kc.evo.lang.ddwlm.middleware.emqtt;

import org.springframework.messaging.Message;

/**
 * Created by Ricardo on 2018/5/22.
 * emqtt的消息处理类
 */
public interface EmqttMessageService {
    /**
     * 接收处理直切锯的数据
     * @param
     */
    void dealWithStraightCutData(Message message);
}
