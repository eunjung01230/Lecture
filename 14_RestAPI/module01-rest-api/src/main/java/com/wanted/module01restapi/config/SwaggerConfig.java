package com.wanted.module01restapi.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    /*
    * 프로젝트 생성 시 추가한 Spring Doc 관련 객체
    * 해당 객체를 Bean으로 등록하면 Swagger 라는 웹 UI API 테스트기가
    * 동작하게 된다.
    * 해당 Bean을 등록하게 되면
    * 인터넷 브라우저에 localhost:8080/swagger-ui/index.html
    * url로 접근하면 API 명세서가 보이게 된다.
    * */
    @Bean
    public OpenAPI OpenAPI() {
        return new OpenAPI()
                .components(new Components())
                .info(apiInfo());
    }

    private Info apiInfo() {
        return new Info()
                .title("에매 시스템 API 명세서")
                .description("기획자, QA, 프론트, 백엔드 개발자들이 확인하는 명세서")
                .version("v.1.0.0");
    }
}
