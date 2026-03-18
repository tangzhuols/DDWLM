package com.kc.evo.lang.ddwlm.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.MultipartConfigFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.unit.DataSize;

import jakarta.servlet.MultipartConfigElement;


@Configuration
public class FileUploadConfiguration {
    /**
     * 文件上传配置
     *
     * @return MultipartConfigElement
     */
    /**
     * 文件上传配置
     * @return
     */
    @Bean
    public MultipartConfigElement multipartConfigElement(@Value("${server.multipart.maxFileSize}") String maxFileSize, @Value("${server.multipart.maxRequestSize}") String maxRequestSize) {
        MultipartConfigFactory factory = new MultipartConfigFactory();
        //文件最大
        factory.setMaxFileSize(DataSize.parse(maxFileSize)); //KB,MB
        /// 设置总上传数据总大小
        factory.setMaxRequestSize(DataSize.parse(maxRequestSize));
        return factory.createMultipartConfig();
    }
}
