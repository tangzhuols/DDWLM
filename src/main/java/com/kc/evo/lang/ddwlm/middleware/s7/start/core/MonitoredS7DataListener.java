package com.kc.evo.lang.ddwlm.middleware.s7.start.core;

/**
 * @date 2018/7/5
 * 监听的基类
 */
public interface MonitoredS7DataListener {

    /**
     * 监听执行的事件方法
     * 需要在指定的PLC中添加监听方法
     * @param node
     * @param defaultValue
     */
     void doWorkListener(String node, Object defaultValue);

}
