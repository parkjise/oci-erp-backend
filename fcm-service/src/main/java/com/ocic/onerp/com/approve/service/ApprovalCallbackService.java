/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalCallbackService.java (fcm-service)
 * 설명        : 전자결재 완료 콜백 수신 후 업무별 후처리 실행 서비스
 *               (추후 각 도메인 서비스로 분리 예정)
 * 변경이력    :
 * - 2026.02.24 : 신규 작성 (appr-service 후처리 로직 이관)
 */
package com.ocic.onerp.com.approve.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.dto.integration.ApprovalCallbackRequest;
import com.ocic.onerp.common.exception.OnerpBizException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 전자결재 완료 콜백 수신 서비스.
 *
 * <p>appr-service 가 결재 완료(statusCode: "3" 또는 "7") 시 이 서비스로 콜백을 전송합니다.
 * {@code formId} 기반으로 도메인별 후처리 메서드를 라우팅합니다.
 *
 * <p><b>분리 계획</b>: 현재 fcm-service에 통합되어 있으나,
 * 향후 도메인 서비스(hr-service, acct-service 등)로 분리될 예정입니다.
 * 분리 시 이 클래스의 메서드를 각 서비스로 이관하고 해당 서비스의 콜백 URL을
 * {@code appr-service} 의 {@code approval.post-process.endpoints} 에 업데이트하면 됩니다.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ApprovalCallbackService {

    private final ApprovalCallbackRouterService router;

    /**
     * 결재 완료 콜백 처리 진입점.
     *
     * @param request 결재 완료 콜백 요청 (formId, docId, statusCode 포함)
     * @throws OnerpBizException formId 가 null 이거나 처리 중 오류 발생 시
     */
    @Transactional(rollbackFor = Exception.class)
    public void handleCallback(ApprovalCallbackRequest request) {
        if (request.getFormId() == null) {
            throw new OnerpBizException("결재 콜백 처리 실패: formId 가 없습니다.");
        }

        log.info("[ApprovalCallback] 수신: formId={}, docId={}, statusCode={}",
                request.getFormId(), request.getDocId(), request.getStatusCode());

        router.route(request);

        log.info("[ApprovalCallback] 완료: formId={}, docId={}", request.getFormId(), request.getDocId());
    }
}
