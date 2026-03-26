/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UnauthorizedAuthenticationEntryPoint.java (gateway-service)
 * 설명        : Spring Security WebFlux에서 인증되지 않은 요청에 대해 401 Unauthorized JSON 응답을 반환하는 엔트리포인트
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.gateway.config;

import java.nio.charset.StandardCharsets;

import org.springframework.core.io.buffer.DataBufferFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.server.ServerAuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.message.CommonMessageService;
import com.ocic.onerp.common.response.ApiResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class UnauthorizedAuthenticationEntryPoint implements ServerAuthenticationEntryPoint {

  private final ObjectMapper objectMapper;
  private final CommonMessageService messageService;

  @Override
  public Mono<Void> commence(ServerWebExchange exchange, AuthenticationException ex) {
    log.warn("Unauthorized request to path: {}. Message: {}", exchange.getRequest().getPath(),
        ex.getMessage());

    ServerHttpResponse response = exchange.getResponse();
    response.setStatusCode(HttpStatus.UNAUTHORIZED);
    response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
    response.getHeaders().add(HttpHeaders.WWW_AUTHENTICATE, "Bearer {accesstoken}"); // Bearer 토큰 요구
                                                                                     // 명시

    // MessageService를 사용하여 로케일을 고려한 에러 메시지 가져오기
    String locale = exchange.getRequest().getHeaders().getFirst(OnerpConstants.LOCALE_HEADER);
    if (locale == null || locale.isEmpty()) {
      String accept = exchange.getRequest().getHeaders().getFirst(HttpHeaders.ACCEPT_LANGUAGE);
      if (accept != null && !accept.isEmpty()) {
        locale = accept.split(",")[0];
      }
    }
    // null이면 MessageService가 LocaleContextHolder를 사용하도록 null을 전달
    String message =
        messageService.getMessage(ErrorCode.UNAUTHORIZED.getMessageKey(), null, locale);

    // 프로젝트 표준 ApiResponse 형식으로 응답 생성
    ApiResponse<Void> apiResponse = ApiResponse.fail(ErrorCode.UNAUTHORIZED.getCode(), message);

    byte[] bytes;
    try {
      bytes = objectMapper.writeValueAsBytes(apiResponse);
    } catch (JsonProcessingException e) {
      log.error("Error writing JSON error response: {}", e.getMessage(), e);
      // 에러 발생 시에도 표준 형식으로 응답
      String fallback =
          messageService.getMessage(ErrorCode.SYSTEM_ERROR.getMessageKey(), null, locale);
      apiResponse = ApiResponse.fail(ErrorCode.SYSTEM_ERROR.getCode(), fallback);
      try {
        bytes = objectMapper.writeValueAsBytes(apiResponse);
      } catch (JsonProcessingException ex2) {
        String raw =
            String.format("{\"success\":false,\"code\":\"%s\",\"message\":\"%s\",\"data\":null}",
                ErrorCode.SYSTEM_ERROR.getCode(), fallback.replace("\"", "'"));
        bytes = raw.getBytes(StandardCharsets.UTF_8);
      }
    }

    DataBufferFactory dataBufferFactory = response.bufferFactory();
    return response.writeWith(Mono.just(dataBufferFactory.wrap(bytes)));
  }
}
