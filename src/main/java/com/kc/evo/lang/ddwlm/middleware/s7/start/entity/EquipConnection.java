package com.kc.evo.lang.ddwlm.middleware.s7.start.entity;

import lombok.Data;

import java.util.Set;

/**
 * Created by：mingwang
 * Company：Kengic
 * Date：2022/12/20
 * Time：13:56
 * description:
 */
@Data
public class EquipConnection {
    //id地址
    private String address;

    //监听字地址
    private Set<ShortNode> shortListennerList;//读取String

    //监听位地址
    private Set<BitNode> bitListennerList;//读取String

    private Set<BitNode> booleanListennerList;//读取boolean

    private Set<BitNode> intListenerList;//读取int值

    //该PLC 是否建立监听连接
    private Boolean statusListener = true;

}
