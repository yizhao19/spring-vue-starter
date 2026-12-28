package io.github.yizhao19.starter.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** OpenAPI 接口文档：启动后访问 /swagger-ui.html。 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI().info(new Info()
                .title("spring-vue-starter API")
                .description("Spring Boot 3 + Vue 3 全栈脚手架接口文档")
                .version("0.1.0"));
    }
}
