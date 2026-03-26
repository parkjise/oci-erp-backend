/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalProxyService.java (system-service)
 * 설명        : 공통 결재 API - 도메인 서비스(FCM 등)로 프록시
 * 변경이력    :
 * - 2025.02.03 : 공통 결재(submit/cancel) 프록시 추가
 */
package com.ocic.onerp.system.approve.service;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.approve.dto.ApprovalCancelRequest;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ApprovalCancelService {

  @Value("${approval.fcm-service-url:http://localhost:8084}")
  private String fcmServiceUrl;

  private final RestTemplate restTemplate;
  private final ObjectMapper objectMapper;

  public ApprovalCancelService(RestTemplate restTemplate, ObjectMapper objectMapper) {
    this.restTemplate = restTemplate;
    this.objectMapper = objectMapper;
  }

  /**
   * 전표(GL) 승인 취소 - fcm-service로 프록시
   * FCM이 4xx 반환 시 HttpClientErrorException을 OnerpBizException으로 변환하여 handleOnerpBizException에서 처리되도록 함.
   */
  public void cancelSlipApproval(ApprovalCancelRequest request) {
    if (request == null || !StringUtils.hasText(request.getDocId())) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    String url = fcmServiceUrl + "/com/approval/cancel";
    
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    
    HttpEntity<ApprovalCancelRequest> entity = new HttpEntity<>(request, headers);
    try {
      ResponseEntity<ApiResponse<Void>> response = restTemplate.exchange(
          url,
          HttpMethod.POST,
          entity,
          new ParameterizedTypeReference<ApiResponse<Void>>() {});
      if (response.getBody() != null && !response.getBody().isSuccess()) {
        throw new OnerpBizException(response.getBody().getMessage() != null
            ? response.getBody().getMessage()
            : "승인 취소에 실패했습니다.");
      }
    } catch (HttpClientErrorException e) {
      String message = extractMessageFromResponse(e.getResponseBodyAsString());
      throw new OnerpBizException(message != null ? message : "승인 취소에 실패했습니다.");
    }
  }

  private String extractMessageFromResponse(String responseBody) {
    if (responseBody == null || responseBody.isBlank()) {
      return null;
    }
    try {
      ApiResponse<?> body = objectMapper.readValue(responseBody, new TypeReference<ApiResponse<Void>>() {});
      return body.getMessage();
    } catch (Exception ignored) {
      return null;
    }
  }
}
