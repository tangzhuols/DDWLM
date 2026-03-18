package com.kc.evo.lang.ddwlm.middleware.s7.start.entity;

import com.kc.evo.lang.ddwlm.middleware.s7.start.config.S7Properties;

import java.util.*;

/**
 * Created by：mingwang
 * Company：Kengic
 * Date：2022/12/20
 * Time：13:55
 * description:
 */
public class S7Node {
    public static Map<String, EquipConnection> plcMap;
    /**
     * 构造函数
     * @param s7Properties
     */
    public S7Node(S7Properties s7Properties) {
        List<Map<String, String>> plcList = s7Properties.getPlcList();
        Map<String, EquipConnection> map = getRealPlcNodeMap(plcList);
        plcMap = map;
    }

    /**
     * 解析yml文件，转换为需要的格式
     * @param plcList
     * @return
     */
    private Map<String, EquipConnection> getRealPlcNodeMap(List<Map<String, String>> plcList){
        Map<String, EquipConnection> map = new HashMap<>();
        for (Map<String, String> nodeMap : plcList) {
            EquipConnection equipConnection = new EquipConnection();
            //由于写入配置文件所有nodeMap的key必定存在
            //获取配置文件的值
            String key = nodeMap.get("plcName");//哪一个plc的key
            Boolean status = Boolean.valueOf(nodeMap.get("equipConnection.statusListener"));
            String address = nodeMap.get("equipConnection.address");//Ip地址
            String shorts = nodeMap.get("equipConnection.shortListennerList").trim();
            String bits = nodeMap.get("equipConnection.bitListennerList").trim();
            String bools = nodeMap.get("equipConnection.booleanListennerList").trim();
            String ints = nodeMap.get("equipConnection.intListenerList").trim();
            //解析字
            Set<ShortNode> shortListennerList = new HashSet<>();
            if(shorts.length() != 0) {
                String[] shortListner = shorts.split(",");
                if (shortListner.length != 0) {
                    for (int i = 0; i < shortListner.length; i++) {
                        ShortNode node = new ShortNode();
                        String s = shortListner[i].trim();
                        String[] shortString = s.split("#");
                        node.setListenerClzName(shortString[0]);//对应的class的类名字
                        node.setShortIndex(shortString[1]);//对应的S7的DB块的索引
                        shortListennerList.add(node);
                    }
                }
            }//解析位
                Set<BitNode> bitListennerList = new HashSet<>();
                //获取位数据（1-2、1-3）
                if( bits.length() != 0) {
                    String[] bitListner = bits.split(",");
                    if (bitListner.length > 0) {
                        for (String s : bitListner) {
                            BitNode bitNode = new BitNode();
                            s = s.trim();
                            String[] bitListen = s.split("#");

                            bitListen[0] = bitListen[0].trim();
                            bitListen[1] = bitListen[1].trim();
                            //类名
                            bitNode.setListenerClzName(bitListen[0]);//对应的class的名字
                            bitNode.setBitIndex(bitListen[1]);//对应的Db块的点位
                            bitListennerList.add(bitNode);
                        }
                    }
                }
            Set<BitNode> booleanListenerList = new HashSet<>();
            //获取位数据（1-2、1-3）
            if( bools.length() != 0) {
                String[] bitListner = bools.split(",");
                if (bitListner.length > 0) {
                    for (String s : bitListner) {
                        BitNode bitNode = new BitNode();
                        s = s.trim();
                        String[] bitListen = s.split("#");

                        bitListen[0] = bitListen[0].trim();
                        bitListen[1] = bitListen[1].trim();
                        //类名
                        bitNode.setListenerClzName(bitListen[0]);//对应的class的名字
                        bitNode.setBitIndex(bitListen[1]);//对应的Db块的点位
                        booleanListenerList.add(bitNode);
                    }
                }
            }
            Set<BitNode> intDataListenerList = new HashSet<>();
            //获取位数据（1-2、1-3）
            if( ints.length() != 0) {
                String[] bitListner = ints.split(",");
                if (bitListner.length > 0) {
                    for (String s : bitListner) {
                        BitNode bitNode = new BitNode();
                        s = s.trim();
                        String[] bitListen = s.split("#");

                        bitListen[0] = bitListen[0].trim();
                        bitListen[1] = bitListen[1].trim();
                        //类名
                        bitNode.setListenerClzName(bitListen[0]);//对应的class的名字
                        bitNode.setBitIndex(bitListen[1]);//对应的Db块的点位
                        intDataListenerList.add(bitNode);
                    }
                }
            }
            //解析位
            equipConnection.setAddress(address);
            equipConnection.setShortListennerList(shortListennerList);//String
            equipConnection.setBitListennerList(bitListennerList);//String
            equipConnection.setBooleanListennerList(booleanListenerList);//boolean
            equipConnection.setIntListenerList(intDataListenerList);//int
            equipConnection.setStatusListener(status);
            map.put(key,equipConnection);
        }
        return map;
    }




    public Map<String, EquipConnection> getPlcMap() {
        return plcMap;
    }
}
