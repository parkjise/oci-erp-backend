/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SwaggerConfig.java (appr-service)
 * 설명        : appr-service 모듈의 Swagger 설정
 * 변경이력    :
 * - 2026.01.09 : ckkim (최초 작성)
 */
package com.ocic.onerp.appr.config;

import java.util.List;

import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.ocic.onerp.common.constants.OnerpConstants;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.HeaderParameter;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
@SecurityScheme(name = "Bearer Authentication", type = SecuritySchemeType.HTTP, bearerFormat = "JWT", scheme = "bearer", description = "JWT 인증을 위한 토큰을 입력하세요. 예: Bearer {Access_Token}", in = SecuritySchemeIn.HEADER)
public class SwaggerConfig {

    @Value("${gateway.url:http://localhost:8081}")
    private String gatewayBaseUrl;

    private static final String API_PREFIX = "/api";

    @Bean
    public OpenAPI customOpenAPI() {
        String gatewayUrlWithPrefix = gatewayBaseUrl + API_PREFIX;

        Server gatewayServer = new Server().url(gatewayUrlWithPrefix).description("API Gateway Endpoint (Dynamic)");

        return new OpenAPI().servers(List.of(gatewayServer))
                .info(
                        new Info()
                                .title("Approval Service API").version("1.0").description(
                                        "전자결재 처리를 담당하는 마이크로서비스입니다."))
                .components(new Components().addSecuritySchemes("Bearer Authentication",
                        new io.swagger.v3.oas.models.security.SecurityScheme()
                                .type(io.swagger.v3.oas.models.security.SecurityScheme.Type.HTTP).scheme("bearer")
                                .bearerFormat("JWT").in(io.swagger.v3.oas.models.security.SecurityScheme.In.HEADER)
                                .name("Authorization"))
                        .addParameters(OnerpConstants.LOCALE_HEADER,
                                new HeaderParameter().required(false)
                                        .schema(new StringSchema().addEnumItem("en").addEnumItem("ko")._default("ko"))
                                        .name(OnerpConstants.LOCALE_HEADER).example("en")
                                        .description("다국어 언어지정 (예: ko, en)")))
                .addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"));
    }

    @Bean
    public OpenApiCustomizer globalHeaderCustomizer() {
        return openApi -> {
            if (openApi.getPaths() == null || openApi.getPaths().isEmpty()) {
                return;
            }

            openApi.getPaths().values().stream().filter(pathItem -> pathItem != null)
                    .flatMap(pathItem -> {
                        try {
                            return pathItem.readOperations().stream();
                        } catch (Exception e) {
                            return java.util.stream.Stream.empty();
                        }
                    }).filter(operation -> operation != null).forEach(operation -> {
                        boolean alreadyExists = operation.getParameters() != null && operation.getParameters().stream()
                                .anyMatch(p -> p != null && OnerpConstants.LOCALE_HEADER.equals(p.getName()));
                        if (!alreadyExists) {
                            Parameter localeHeader = new Parameter().in("header").required(false)
                                    .schema(new StringSchema().addEnumItem("en").addEnumItem("ko")._default("ko"))
                                    .name(OnerpConstants.LOCALE_HEADER).example("en")
                                    .description("다국어 언어지정 (예: ko, en)");
                            operation.addParametersItem(localeHeader);
                        }
                    });
        };
    }
}
