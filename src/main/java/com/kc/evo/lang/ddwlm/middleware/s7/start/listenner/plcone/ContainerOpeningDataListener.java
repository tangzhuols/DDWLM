package com.kc.evo.lang.ddwlm.middleware.s7.start.listenner.plcone;


import com.kc.evo.lang.ddwlm.iservices.UtilsService;
import com.kc.evo.lang.ddwlm.middleware.s7.start.core.MonitoredS7DataListener;
import com.kc.evo.lang.ddwlm.utils.ApplicationContextRegister;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @author Administrator
 * @date 2019/6/13
 * (拣选位)料箱到达信号
 */
@Component
@Slf4j
public class ContainerOpeningDataListener implements MonitoredS7DataListener {
    @Override
    public void doWorkListener(String node, Object defaultValue) {
        if ("".equals(defaultValue) || defaultValue == null) {
            log.info("取箱口允许取箱信号 {}，{}", node, defaultValue);
            return;
        }
        UtilsService utilsService = (UtilsService) ApplicationContextRegister.getBean(UtilsService.class);

        String newValue = String.valueOf(defaultValue).replaceAll("\r", "");
        log.warn("取箱口允许取箱信号 {} ==>,{}", newValue, "1".equals(newValue));
        if ("1".equals(newValue)) {//完工
            utilsService.writeBarcodeOutbound();
        }
    }
}
