/*
 * 프로젝트 명  : ONERP
 * 파일 명     : RemoteApprovalPostProcessor.java (appr-service)
 * 설명        : 업무 서비스의 결재 완료 콜백 API를 원격 호출하는 후처리기 구현체
 * 변경이력    :
 * - 2026.02.24 : 신규 작성
 */
package com.ocic.onerp.appr.service.process;

import java.util.Map;
import java.util.Set;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import com.ocic.onerp.common.dto.integration.ApprovalCallbackRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * application.yml에 등록된 엔드포인트로 결재 완료 콜백을 원격 POST 호출하는 후처리기.
 *
 * <p>각 formId → 업무 서비스 콜백 URL은 {@code approval.post-process.endpoints} 에서 관리합니다.
 * 새로운 업무 양식 추가 시 코드 변경 없이 YAML 설정만으로 확장 가능합니다.
 *
 * <pre>
 * approval:
 *   post-process:
 *     endpoints:
 *       47: "http://localhost:8084/com/approval/callback"  # 휴가신청 → fcm-service
 * </pre>
 */
@Slf4j
@Component
@RequiredArgsConstructor
@ConfigurationProperties(prefix = "approval.post-process")
public class RemoteApprovalPostProcessor implements ApprovalPostProcessor {

    /** formId(Integer) → 업무 서비스 콜백 URL(String) 매핑 */
    private Map<Integer, String> endpoints;

    public void setEndpoints(Map<Integer, String> endpoints) {
        this.endpoints = endpoints;
    }

    private final RestTemplate restTemplate;

    @Override
    public Set<Integer> supportedFormIds() {
        return endpoints != null ? endpoints.keySet() : Set.of();
    }

    @Override
    public void process(ApprovalCallbackRequest request) {
        String url = endpoints != null ? endpoints.get(request.getFormId()) : null;
        if (url == null || url.isBlank()) {
            log.warn("[PostProcess-Remote] formId={}에 대한 엔드포인트 URL이 없습니다.", request.getFormId());
            return;
        }

        log.info("[PostProcess-Remote] 원격 호출: formId={}, url={}, docId={}",
                request.getFormId(), url, request.getDocId());

        restTemplate.postForEntity(url, request, Void.class);

        log.info("[PostProcess-Remote] 원격 호출 성공: docId={}, formId={}", request.getDocId(), request.getFormId());
    }
}
