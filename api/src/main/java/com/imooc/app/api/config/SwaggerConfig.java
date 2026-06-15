package com.imooc.app.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("全栈开发脚手架 API")
                        .description("SpringBoot + React 全栈脚手架接口文档")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("imooc")
                                .email("admin@imooc.com")));
    }
}
