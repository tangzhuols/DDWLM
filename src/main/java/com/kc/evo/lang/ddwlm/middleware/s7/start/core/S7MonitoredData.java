package com.kc.evo.lang.ddwlm.middleware.s7.start.core;

import com.kc.evo.lang.ddwlm.middleware.s7.start.entity.EquipConnection;
import com.kc.evo.lang.ddwlm.middleware.s7.start.entity.S7Node;

/**
 * @author 小隋
 * @date 2022/12/28 15:32
 * @description
 */
public class S7MonitoredData implements Runnable{
    public static Object object =new Object();

    private EquipConnection equip;

    private S7Node s7Node;

    public S7MonitoredData(EquipConnection equip) {
        this.equip = equip;
    }

    public S7MonitoredData(EquipConnection equip, S7Node s7Node) {
        this.equip = equip;
        this.s7Node = s7Node;
    }
    /**
     * 每一个PLC启动监听机制就会创建一个对应的类
     */
    @Override
    public void run() {
        synchronized (object) {
            try {
                //判断是是哪一个PLC
                if (equip.getAddress().equals(s7Node.getPlcMap().get(RegisterPlcOne.plcName).getAddress())) {
                    RegisterPlcOne plcOne = new RegisterPlcOne(s7Node);
                    plcOne.registerNodes();
                }
            } catch (Exception e) {
                System.err.println(Thread.currentThread().getName());
                System.err.println("通讯超时,有异常了...........");
            }
        }

    }
}
