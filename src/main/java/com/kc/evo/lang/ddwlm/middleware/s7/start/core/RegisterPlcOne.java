package com.kc.evo.lang.ddwlm.middleware.s7.start.core;

import com.kc.evo.lang.ddwlm.middleware.s7.start.entity.BitNode;
import com.kc.evo.lang.ddwlm.middleware.s7.start.entity.EquipConnection;
import com.kc.evo.lang.ddwlm.middleware.s7.start.entity.S7Node;
import com.kc.evo.lang.ddwlm.middleware.s7.start.entity.ShortNode;

import java.util.Set;

/**
 * @author 小隋
 * @date 2022/12/28 15:22
 * @description 注册对应的PLC信息
 */
public class RegisterPlcOne extends Register {

    public static String plcName = "1#plc";//plc的别名
    //1号plc监听类名
    public String packageName = "com.kc.evo.lang.ddwlm.middleware.s7.start.listenner.plcone.";

    private S7Node s7Node;
    private EquipConnection equipConnection;

    public RegisterPlcOne(S7Node s7Node) {//注入构造函数
        this.s7Node = s7Node;
        equipConnection = s7Node.getPlcMap().get(plcName);
    }

    @Override
    protected void registerNodes() {
        Set<ShortNode> shortListennerList = equipConnection.getShortListennerList();
        for (ShortNode node : shortListennerList) {
            String clzName = packageName + node.getListenerClzName();
            S7ConnectOne s7ConnectOne = new S7ConnectOne(equipConnection);
            s7ConnectOne.init();
            this.registerListenner(clzName, s7ConnectOne.readString(node.getShortIndex()));
        }
        Set<BitNode> bitListennerList = equipConnection.getBitListennerList();
        for (BitNode node : bitListennerList) {
            String clzName = packageName + node.getListenerClzName();
            S7ConnectOne s7ConnectOne = new S7ConnectOne(equipConnection);
            s7ConnectOne.init();
            this.registerListenner(clzName, s7ConnectOne.readString(node.getBitIndex()));
        }
        Set<BitNode> booleanListennerList = equipConnection.getBooleanListennerList();
        for (BitNode node : booleanListennerList) {
            String clzName = packageName + node.getListenerClzName();
            S7ConnectOne s7ConnectOne = new S7ConnectOne(equipConnection);
            s7ConnectOne.init();
            this.registerListenner(clzName, s7ConnectOne.readBoolean(node.getBitIndex()));
        }
        Set<BitNode> intListennerList = equipConnection.getIntListenerList();
        for (BitNode node : intListennerList) {
            String clzName = packageName + node.getListenerClzName();
            S7ConnectOne s7ConnectOne = new S7ConnectOne(equipConnection);
            s7ConnectOne.init();
            this.registerListenner(clzName, s7ConnectOne.readInt(node.getBitIndex()));
        }
    }

    @Override
    protected void doWorkListener(String node, Object defaultValue) {
        Set<ShortNode> shortListennerList = equipConnection.getShortListennerList();
        for (ShortNode modbusAddress : shortListennerList) {
            String clzName = packageName + modbusAddress.getListenerClzName();
            MonitoredS7DataListener v;
            Class clz;
            if (clzName.equals(node)) {
                try {
                    clz = Class.forName(clzName);
                    v = (MonitoredS7DataListener) clz.newInstance();
                    v.doWorkListener(node, defaultValue);
                } catch (Exception e) {
                    e.printStackTrace();
                    System.err.println("plc监听的节点出异常了 ,该类是:" + node);

                }
            }

        }
        Set<BitNode> bitListennerList = equipConnection.getBitListennerList();
        if (bitListennerList != null && bitListennerList.size() > 0) {
            for (BitNode modbusAddress : bitListennerList) {
                String clzName = packageName + modbusAddress.getListenerClzName();
                MonitoredS7DataListener v;
                Class clz;
                if (clzName.equals(node)) {
                    try {
                        clz = Class.forName(clzName);
                        v = (MonitoredS7DataListener) clz.newInstance();
                        v.doWorkListener(node, defaultValue);
                    } catch (Exception e) {
                        e.printStackTrace();
                        System.err.println("plc监听的节点出异常了 ,该类是:" + node);

                    }
                }

            }
        }
        Set<BitNode> booleanListennerList = equipConnection.getBooleanListennerList();
        if (booleanListennerList != null && booleanListennerList.size() > 0) {
            for (BitNode modbusAddress : booleanListennerList) {
                String clzName = packageName + modbusAddress.getListenerClzName();
                MonitoredS7DataListener v;
                Class clz;
                if (clzName.equals(node)) {
                    try {
                        clz = Class.forName(clzName);
                        v = (MonitoredS7DataListener) clz.newInstance();
                        v.doWorkListener(node, defaultValue);
                    } catch (Exception e) {
                        e.printStackTrace();
                        System.err.println("plc监听的节点出异常了 ,该类是:" + node);

                    }
                }

            }
        }
        Set<BitNode> intListennerList = equipConnection.getIntListenerList();
        if (intListennerList != null && intListennerList.size() > 0) {
            for (BitNode modbusAddress : intListennerList) {
                String clzName = packageName + modbusAddress.getListenerClzName();
                MonitoredS7DataListener v;
                Class clz;
                if (clzName.equals(node)) {
                    try {
                        clz = Class.forName(clzName);
                        v = (MonitoredS7DataListener) clz.newInstance();
                        v.doWorkListener(node, defaultValue);
                    } catch (Exception e) {
                        e.printStackTrace();
                        System.err.println("plc监听的节点出异常了 ,该类是:" + node);

                    }
                }

            }
        }


    }
}
