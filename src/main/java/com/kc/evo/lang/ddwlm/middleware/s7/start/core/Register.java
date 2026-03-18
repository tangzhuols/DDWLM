package com.kc.evo.lang.ddwlm.middleware.s7.start.core;

import lombok.extern.slf4j.Slf4j;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @date 2018/7/5
 * <p>
 * PLC监听的基类
 */
@Slf4j
public abstract class Register {

    private final String BOOLEAN = "java.lang.Boolean";
    private final String SHORT = "java.lang.Short";
    private final String LONG = "java.lang.Long";
    private final String FLOAT = "java.lang.Float";
    private final String INTEGER = "java.lang.Integer";
    private final String STRING = "java.lang.String";
    private final String DATE = "java.util.Date";

    private static Map<String, Object> listenerMap = new HashMap<>();


    /**
     * 注册指定的监听节点
     *
     * @param node         节点名称,自定定义名称,不重复即可
     * @param defaultValue 节点默认值
     */
    public synchronized final void registerListenner(String node, Object defaultValue) {

        if (defaultValue == null) {
            return;
        }
        Class type = defaultValue.getClass();

        //如果 Boolean 封装是Boolean
        if (BOOLEAN.equals(type.getName())) {

            Boolean value = (Boolean) defaultValue;
            if (!listenerMap.containsKey(node)) {
                listenerMap.put(node, value);
            }
            if (value != listenerMap.get(node)) {
                //监听器执行方法
                this.doWorkListener(node, defaultValue);
                listenerMap.put(node, value);
                return;
            }
        }

        //如果是 Short 封装Short
        else if (SHORT.equals(type.getName())) {
            Short value = (Short) defaultValue;
            if (!listenerMap.containsKey(node)) {
                listenerMap.put(node, value);
            }
            if (0 != (value - (Short) listenerMap.get(node))) {
                //监听器执行方法
                this.doWorkListener(node, defaultValue);
                listenerMap.put(node, value);
                return;
            }
        }

        //如果 Long 封装是Long
        else if (LONG.equals(type.getName())) {
            Long value = (Long) defaultValue;
            if (!listenerMap.containsKey(node)) {
                listenerMap.put(node, value);
            }
            if (0 != (value - (Long) listenerMap.get(node))) {
                //监听器执行方法
                this.doWorkListener(node, defaultValue);
                listenerMap.put(node, value);
                return;
            }
        }

        //如果 Integer 封装是Integer
        else if (INTEGER.equals(type.getName())) {
            Integer value = (Integer) defaultValue;
            if (!listenerMap.containsKey(node)) {
                listenerMap.put(node, value);

            }
            if (0 != (value - (Integer) listenerMap.get(node))) {
                //监听器执行方法
                log.info("{},{}", node, defaultValue);
                this.doWorkListener(node, defaultValue);
                listenerMap.put(node, value);
                return;
            }
        }

        //如果是 Float 封装Float
        else if (FLOAT.equals(type.getName())) {
            Float value = (Float) defaultValue;
            if (!listenerMap.containsKey(node)) {
                listenerMap.put(node, value);
            }
            if (0 != (value - (Float) listenerMap.get(node))) {
                //监听器执行方法
                this.doWorkListener(node, defaultValue);
                listenerMap.put(node, value);
                return;
            }
        }

        //如果是 String 封装String
        else if (STRING.equals(type.getName())) {
            String value = (String) defaultValue;

            if (!listenerMap.containsKey(node)) {
                listenerMap.put(node, value);
            }
            if (!(value.equals(listenerMap.get(node)))) {
                //监听器执行方法
                log.info("{},{}", node, defaultValue);
                this.doWorkListener(node, defaultValue);
                listenerMap.put(node, value);
            }
        }

        //如果是 Date 封装Date
        else if (DATE.equals(type.getName())) {
            Date value = (Date) defaultValue;
            if (!listenerMap.containsKey(node)) {
                listenerMap.put(node, value);
            }
            if (!(value.equals(listenerMap.get(node)))) {
                //监听器执行方法
                this.doWorkListener(node, defaultValue);
                listenerMap.put(node, value);
                return;
            }
        }
    }

    //注册对应的子节点
    protected abstract void registerNodes();


    //进行监听的方法
    protected abstract void doWorkListener(String node, Object defaultValue);

}
