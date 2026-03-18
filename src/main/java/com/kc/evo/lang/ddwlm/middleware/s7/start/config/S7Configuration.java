package com.kc.evo.lang.ddwlm.middleware.s7.start.config;


import com.kc.evo.lang.ddwlm.middleware.s7.start.entity.S7Node;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class S7Configuration {


    /**
     * @param s7Properties
     * @return
     *
     *  解析制定的PLC节点信息
     */
    @Bean
    public S7Node getPlcNodes(S7Properties s7Properties) {
        return new S7Node(s7Properties);
    }
}

