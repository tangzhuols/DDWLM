package com.kc.evo.lang.ddwlm.middleware.emqtt;

import lombok.Data;

import java.util.List;


/**
 * @date 2018/9/19
 *   emqtt节点信息
 */
@Data
public class Emqtt {

    //对应的连接地址
    String address;

    //相关的主题
    List<String> topics;

    /**
     * 将对应的集合转化为数组
     * @param topics
     * @return
     */

    public static  String []  getTopsStrs(List<String> topics){
        if(topics !=null){
         String []   strs=new String [topics.size()];
            for (int i = 0; i < topics.size(); i++) {
                strs[i]=topics.get(i);
            }
            return strs;
        }
        String[] strs =new String[]{"ly"};  //避免返回为空时候报错,任意不与主题相同的即可
        return strs;
    }
}
