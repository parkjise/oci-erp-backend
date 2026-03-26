/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalPostProcessor.java (appr-service)
 * 설명        : 전자결재 완료 후처리기 표준 인터페이스
 * 변경이력    :
 * - 2026.02.24 : 신규 작성
 */
package com.ocic.onerp.appr.service.process;

import java.util.Set;

import com.ocic.onerp.common.dto.integration.ApprovalCallbackRequest;

/**
 * 전자결재 최종 완료(결재완료: "3" / 수신완료: "7") 시 실행될 후처리기 표준 인터페이스.
 *
 * <p>Spring 컨텍스트에 등록된 모든 구현체는 {@link ApprovalPostProcessDispatcher}에 의해
 * 자동으로 수집되며, {@link #supports(ApprovalCallbackRequest)} 결과에 따라 실행됩니다.
 *
 * <p><b>구현 가이드</b>:
 * <pre>
 *   {@literal @}Component
 *   public class MyProcessor implements ApprovalPostProcessor {
 *       {@literal @}Override
 *       public Set{@literal <}Integer{@literal >} supportedFormIds() {
 *           return Set.of(47, 52); // 처리할 FormId 목록
 *       }
 *       {@literal @}Override
 *       public void process(ApprovalCallbackRequest request) {
 *           // 후처리 로직
 *       }
 *   }
 * </pre>
 */
public interface ApprovalPostProcessor {

    /**
     * 이 프로세서가 처리를 담당하는 FormId 목록.
     *
     * @return 지원하는 FormId 집합
     */
    Set<Integer> supportedFormIds();

    /**
     * 이 프로세서가 주어진 요청을 처리할 수 있는지 판별.
     * 기본 구현은 {@link #supportedFormIds()} 포함 여부로 판단하며,
     * 상태코드 등 세밀한 조건이 필요한 경우 오버라이드하세요.
     *
     * @param request 후처리 요청
     * @return 처리 가능 여부
     */
    default boolean supports(ApprovalCallbackRequest request) {
        return supportedFormIds().contains(request.getFormId());
    }

    /**
     * 실제 후처리 로직 실행.
     *
     * @param request 결재 완료 후처리 요청 정보
     */
    void process(ApprovalCallbackRequest request);
}
