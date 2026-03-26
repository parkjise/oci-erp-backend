/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalLinkUpdateService.java (system-service)
 * 설명        : saveEdim 완료 후 업무 테이블(AS_TABLE)에 DOC_ID 반영을 위한 공통 라우팅·호출
 * 변경이력    :
 * - 2025.02.05 : saveEdim 후 공통 업무테이블 링크 처리용 추가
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
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocic.onerp.common.dto.integration.ApprovalUpdateRequest;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.approve.dto.ApprovalSaveEdimRequest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * saveEdim으로 docId(NO_IDX) 수신 후, AS_TABLE에 따라 해당 도메인 서비스의 link-doc API를 호출한다.
 * FCM link-doc 실패(업데이트 0건 포함) 시 예외를 그대로 전파하여 상신 응답이 실패하도록 한다.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ApprovalUpdateService {

  private final ObjectMapper objectMapper;
  private final RestTemplate restTemplate;

  /** FCM 서비스 직접 호출 URL (예: http://localhost:8084) */
  @Value("${approval.fcm-service-url:http://localhost:8084}")
  private String fcmServiceUrl;

  /** FCM 공통 결재 링크 API 경로 (동적 쿼리 처리) */
  private static final String FCM_APPROVAL_LINK_PATH = "/com/approval/link-doc";

  /**
   * saveEdim 완료 후 업무 테이블 링크 반영 요청.
   * AS_TABLE이 비어 있으면 스킵, 화이트리스트에 해당하면 fcm-service 공통 link-doc 호출.
   *
   * @param request saveEdim 요청 (AS_TABLE, AS_SET, AS_EAT_KEY, AS_TABLE_KEY 등)
   * @param docId   방금 발급된 결재 문서 번호 (NO_IDX)
   */
  public void requestUpdate(ApprovalSaveEdimRequest request, String docId) {
    if (request == null || !StringUtils.hasText(docId)) {
      return;
    }
    String asTable = request.getAsTable();
    if (!StringUtils.hasText(asTable)) {
      return;
    }

    ApprovalUpdateRequest linkRequest = buildLinkRequest(request, docId);
    
    callFcmApprovalLinkDoc(linkRequest);

  }

  private ApprovalUpdateRequest buildLinkRequest(ApprovalSaveEdimRequest request, String docId) {
    return ApprovalUpdateRequest.builder()
        .docId(docId)
        .asEatKey(request.getAsEatKey())
        .asTable(request.getAsTable())
        .asSet(request.getAsSet())
        .asSetDocIdColumn(request.getAsSetDocId())
        .asSetEatKeyColumn(request.getAsSetEatKey())
        .asTableKey(request.getAsTableKey())
        .asTableKeyValue(request.getAsTableKeyValue())
        .build();
  }

  private void callFcmApprovalLinkDoc(ApprovalUpdateRequest linkRequest) {
    String url = fcmServiceUrl + FCM_APPROVAL_LINK_PATH;
    
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    
    HttpEntity<ApprovalUpdateRequest> entity = new HttpEntity<>(linkRequest, headers);
    try {
      ResponseEntity<ApiResponse<Void>> response = restTemplate.exchange(
          url,
          HttpMethod.POST,
          entity,
          new ParameterizedTypeReference<ApiResponse<Void>>() {});

      if (response.getBody() != null && !response.getBody().isSuccess()) {
        String message = response.getBody().getMessage() != null
            ? response.getBody().getMessage()
            : "결재 링크 반영 실패";
        throw new OnerpBizException(message);
      }
    } catch (HttpStatusCodeException e) {
      // FCM이 4xx/5xx 반환 시 OnerpBizException으로 변환 → handleOnerpBizException에서 처리
      String bodyMessage = extractMessageFromResponse(e.getResponseBodyAsString());
      String message = (bodyMessage != null && !bodyMessage.isBlank())
          ? bodyMessage
          : ("결재 링크 반영 실패: " + (e.getMessage() != null ? e.getMessage() : "원격 서비스 오류"));
      throw new OnerpBizException(message);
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
