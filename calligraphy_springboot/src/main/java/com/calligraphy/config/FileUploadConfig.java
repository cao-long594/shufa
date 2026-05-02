package com.calligraphy.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;

@Configuration
public class FileUploadConfig implements WebMvcConfigurer {

    @Value("${file.upload-path}")
    private String uploadPath;

    @Value("${file.access-path}")
    private String accessPath;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 获取项目根目录的绝对路径
        String absolutePath = System.getProperty("user.dir") + File.separator + uploadPath;
        
        // 确保目录存在
        File dir = new File(absolutePath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        // 配置静态资源映射
        registry.addResourceHandler(accessPath)
                .addResourceLocations("file:" + absolutePath);
    }
}
