package com.calligraphy.config;

import com.calligraphy.interceptor.JwtInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private JwtInterceptor jwtInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns(
                        "/api/user/login",
                        "/api/user/register",
                        "/api/admin/login",
                        "/api/banner/list",
                        "/api/work/list",
                        "/api/work/detail/**",
                        "/api/calligrapher/list",
                        "/api/calligrapher/detail/**",
                        "/api/history/list",
                        "/api/forum/category/list",
                        "/api/forum/post/list",
                        "/api/forum/post/detail/**",
                        "/api/forum/comment/list/**",
                        "/api/file/**"
                );
    }
}
