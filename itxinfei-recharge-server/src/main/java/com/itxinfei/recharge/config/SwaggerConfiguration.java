package com.itxinfei.recharge.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 接口文档配置（springdoc-openapi）
 */
@Configuration
@ConditionalOnProperty(prefix = "swagger", value = {"enable"}, havingValue = "true")
public class SwaggerConfiguration {

    @Bean
    public OpenAPI verificationOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("验证码服务API文档")
                .description("包含验证码、短信api")
                .version("1.0.0")
                .contact(new Contact().name("心飞")));
    }
}
