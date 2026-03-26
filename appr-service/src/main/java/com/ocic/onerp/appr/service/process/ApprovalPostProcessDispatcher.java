/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalPostProcessDispatcher.java (appr-service)
 * 설명        : 결재 완료 후처리기 동적 디스패처 (switch-case 대체)
 * 변경이력    :
 * - 2026.02.24 : 신규 작성
 */
package com.ocic.onerp.appr.service.process;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.appr.dto.AppDocumentDto;
import com.ocic.onerp.common.dto.integration.ApprovalCallbackRequest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 결재 최종 완료(결재완료: "3" / 수신완료: "7") 시 등록된 후처리기를 동적으로 찾아 실행하는 디스패처.
 *
 * <p>Spring이 컨텍스트에서 {@link ApprovalPostProcessor} 구현체를 자동 수집합니다.
 * formId에 해당하는 프로세서가 없으면 로그만 남기고 정상 종료합니다.
 *
 * <p>후처리 실패는 결재 트랜잭션을 롤백하지 않으며, 실패 로그만 기록합니다.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ApprovalPostProcessDispatcher {

    /** Spring이 자동으로 수집한 모든 ApprovalPostProcessor 구현체 목록 */
    private final List<ApprovalPostProcessor> processors;

    /**
     * 결재 완료 문서에 대한 후처리를 디스패치합니다.
     *
     * @param doc         완료된 결재 문서
     * @param completedBy 최종 처리자 ID
     */
    public void dispatch(AppDocumentDto doc, String completedBy) {
        if (doc == null || doc.getFormId() == null) {
            log.warn("[PostProcess] docId 또는 formId가 null입니다. 후처리를 건너뜁니다.");
            return;
        }

        ApprovalCallbackRequest request = ApprovalCallbackRequest.builder()
                .docId(doc.getDocId())
                .formId(doc.getFormId().intValue())
                .statusCode(doc.getStatusCode())  // "3": 결재완료 / "7": 수신완료
                .completedBy(completedBy)
                .completedAt(LocalDateTime.now().toString())
                .build();

        log.info("[PostProcess] 후처리 디스패치 시작: docId={}, formId={}, status={}",
                request.getDocId(), request.getFormId(), request.getStatusCode());

        List<ApprovalPostProcessor> matched = processors.stream()
                .filter(p -> p.supports(request))
                .toList();

        if (matched.isEmpty()) {
            log.debug("[PostProcess] formId={}에 등록된 후처리기 없음. docId={}", request.getFormId(), request.getDocId());
            return;
        }

        matched.forEach(p -> {
            try {
                p.process(request);
            } catch (Exception e) {
                // 후처리 실패는 결재 트랜잭션에 영향을 주지 않음 (격리)
                log.error("[PostProcess] 후처리 오류 (결재 트랜잭션과 분리): processor={}, docId={}, error={}",
                        p.getClass().getSimpleName(), request.getDocId(), e.getMessage(), e);
            }
        });

        log.info("[PostProcess] 후처리 디스패치 완료: docId={}, 실행된 프로세서 수={}", request.getDocId(), matched.size());
    }
}
