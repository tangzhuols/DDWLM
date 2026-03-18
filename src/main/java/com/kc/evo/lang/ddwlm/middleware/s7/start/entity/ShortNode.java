package com.kc.evo.lang.ddwlm.middleware.s7.start.entity;

import lombok.Data;

/**
 * Created by：mingwang
 * Company：Kengic
 * Date：2022/12/20
 * Time：13:58
 * description:
 */
@Data
public class ShortNode {
    /**
     * 监听类名
     */
    private String listenerClzName;
    /**
     * S7协议的DB块的地址  DB01.1
     */
    private String shortIndex;
}
