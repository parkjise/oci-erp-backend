/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SwaggerConfig.java (system-service)
 * 설명        : system-service 모듈의 Swagger 설정
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.config;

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
@SecurityScheme(
        name = "Bearer Authentication", // 이 이름을 SecurityRequirement(name = "Bearer Authentication")으로 참조합니다.
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        scheme = "bearer",
        description = "JWT 인증을 위한 토큰을 입력하세요. 예: Bearer {Access_Token}",
        in = SecuritySchemeIn.HEADER // 토큰이 HTTP 헤더에 위치함을 명시
)
public class SwaggerConfig {

  @Value("${gateway.url:http://localhost:8081}")
  private String gatewayBaseUrl;

  // Gateway에서 사용하는 API Prefix (하드코딩 또는 다른 환경변수로 관리 가능)
  private static final String API_PREFIX = "/api";

  /**
   * <pre>
   * 1. MethodName : customOpenAPI
   * 2. Description: System Service의 OpenAPI 스펙을 생성합니다.
   *                 Gateway URL을 동적으로 설정하고, JWT 인증 및 다국어 헤더를 정의합니다.
   * </pre>
   * 
   * @return OpenAPI 스펙 객체
   */
  @Bean
  public OpenAPI customOpenAPI() {
    // Gateway의 최종 호출 URL을 동적으로 생성
    String gatewayUrlWithPrefix = gatewayBaseUrl + API_PREFIX;

    // 1. Gateway URL 서버 정의
    Server gatewayServer =
        new Server().url(gatewayUrlWithPrefix).description("API Gateway Endpoint (Dynamic)");

    // 2. OpenAPI 객체 생성 및 서버 목록 설정
    return new OpenAPI().servers(List.of(gatewayServer)) // 동적으로 생성된 Gateway URL을 주입
        .info(
            new Info()
                .title("System Service API").version("1.0").description(
                    "시스템관리 및 공통API 처리를 담당하는 마이크로서비스입니다."))
        .components(new Components().addSecuritySchemes("Bearer Authentication",
            new io.swagger.v3.oas.models.security.SecurityScheme()
                .type(io.swagger.v3.oas.models.security.SecurityScheme.Type.HTTP).scheme("bearer")
                .bearerFormat("JWT").in(io.swagger.v3.oas.models.security.SecurityScheme.In.HEADER)
                .name("Authorization"))
            // X-User-Locale 헤더를 OpenAPI 스펙에 추가
            .addParameters(OnerpConstants.LOCALE_HEADER,
                new HeaderParameter().required(false)
                    .schema(new StringSchema().addEnumItem("en").addEnumItem("ko")._default("ko"))
                    .name(OnerpConstants.LOCALE_HEADER).example("en")
                    .description("다국어 언어지정 (예: ko, en)")))
        .addSecurityItem(new SecurityRequirement().addList("Bearer Authentication")); // JWT 토큰을
                                                                                      // 기본으로 적용
    // .addSecurityItem(new SecurityRequirement().addList(OnerpConstants.LOCALE_HEADER)); //
    // X-User-Locale 헤더를 기본으로 적용
  }

  /**
   * <pre>
   * 1. MethodName : globalHeaderCustomizer
   * 2. Description: 모든 API Operation에 X-User-Locale 헤더를 전역적으로 추가합니다.
   *                 paths가 null이거나 비어있으면 처리하지 않습니다.
   * </pre>
   * 
   * @return OpenApiCustomizer 인스턴스
   */
  @Bean
  public OpenApiCustomizer globalHeaderCustomizer() {
    // 이미 components에 정의된 파라미터를 참조합니다.
    // 모든 API 경로(Paths)를 순회하며 각 Operation에 해당 헤더를 추가합니다.
    return openApi -> {
      // paths가 null이거나 비어있으면 처리하지 않음
      if (openApi.getPaths() == null || openApi.getPaths().isEmpty()) {
        return;
      }

      // 모든 API 경로의 각 Operation에 헤더 추가
      openApi.getPaths().values().stream().filter(pathItem -> pathItem != null)
          .flatMap(pathItem -> {
            try {
              return pathItem.readOperations().stream();
            } catch (Exception e) {
              return java.util.stream.Stream.empty();
            }
          }).filter(operation -> operation != null).forEach(operation -> {
            // 중복 추가 방지
            boolean alreadyExists =
                operation.getParameters() != null && operation.getParameters().stream()
                    .anyMatch(p -> p != null && OnerpConstants.LOCALE_HEADER.equals(p.getName()));
            if (!alreadyExists) {
              // 각 operation마다 새로운 Parameter 인스턴스 생성 (Header 타입)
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
