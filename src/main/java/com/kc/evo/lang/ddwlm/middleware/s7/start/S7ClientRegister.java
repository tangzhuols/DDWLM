package com.kc.evo.lang.ddwlm.middleware.s7.start;

import com.kc.evo.lang.ddwlm.middleware.s7.start.core.S7MonitoredData;
import com.kc.evo.lang.ddwlm.middleware.s7.start.entity.EquipConnection;
import com.kc.evo.lang.ddwlm.middleware.s7.start.entity.S7Node;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Created by：mingwang
 * Company：Kengic
 * Date：2022/12/20
 * Time：13:49
 * description: s7的启动类
 */
@Slf4j
@Service
public class S7ClientRegister {
    @Autowired
    private S7Node s7Node;


    @PostConstruct
    public void s7ClientConnect() {
        //添加,modbus订阅的入口
        System.out.println("启动S7订阅模式------------------------");
        EquipConnection equipConnection1 = s7Node.getPlcMap().get("1#plc");
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(equipConnection1.getShortListennerList().size() + 5);

        if (equipConnection1.getStatusListener()) {
            scheduledExecutorService.scheduleAtFixedRate(new S7MonitoredData(equipConnection1, s7Node), 500, 600, TimeUnit.MILLISECONDS);
        }

    }

}
