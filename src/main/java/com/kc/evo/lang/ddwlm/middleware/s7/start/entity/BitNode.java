package com.kc.evo.lang.ddwlm.middleware.s7.start.entity;

/**
 * @author sj
 * @date 2018/7/8
 */

public class BitNode extends ShortNode{


    /**
     * 位地址
     */
    private String bitIndex;


    public String getBitIndex() {
        return bitIndex;
    }

    public void setBitIndex(String bitIndex) {
        this.bitIndex = bitIndex;
    }
}
