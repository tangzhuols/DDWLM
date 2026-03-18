package com.kc.evo.lang.ddwlm.middleware.emqtt;

import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Service;

/**
 * Created by Ricardo on 2018/5/22.
 * scada数据采集的消息处理类
 */
@Slf4j
@Service
public class EmqttMessageServiceImpl implements EmqttMessageService {


    @Override
    public void dealWithStraightCutData(Message message) {
        log.info("我是emqttd发送过来的"+message);

    }
}
