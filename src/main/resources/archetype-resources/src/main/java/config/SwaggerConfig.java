package ${package}.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * SpringDoc OpenAPI（Swagger UI）文档配置。
 *
 * @author geek
 * @version 1.0.0
 */
@Configuration
public class SwaggerConfig {

    /**
     * OpenAPI 文档信息配置。
     *
     * @return OpenAPI 实例
     */
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("${artifactId} API")
                        .description("基于 Spring Boot 3.x 的企业级后端服务 API 文档")
                        .version("${version}")
                        .contact(new Contact()
                                .name("${company}")
                                .email("${company}@example.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")));
    }
}
