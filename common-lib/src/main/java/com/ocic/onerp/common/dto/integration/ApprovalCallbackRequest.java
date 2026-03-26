/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalCallbackRequest.java (common-lib)
 * 설명        : 전자결재 최종 완료 시 업무 서비스로 전달되는 후처리 콜백 요청 DTO
 * 변경이력    :
 * - 2026.02.24 : 신규 작성
 */
package com.ocic.onerp.common.dto.integration;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 전자결재 최종 완료(결재완료: "3" / 수신완료: "7") 시 업무 서비스의 후처리 API로 전달되는 공통 요청 DTO.
 *
 * <p>appr-service 가 결재 완료 이벤트를 감지하면 이 DTO를 구성하여
 * 각 업무 서비스의 {@code /api/v1/.../approval/callback} 엔드포인트로 POST 합니다.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApprovalCallbackRequest {

    /** 결재 문서 ID */
    private Long docId;

    /** 양식 ID */
    private Integer formId;

    /**
     * 결재 완료 상태 코드.
     * <ul>
     *   <li>{@code "3"} - 결재완료 (COMPLETED): 수신 절차 없이 결재선 전체 승인</li>
     *   <li>{@code "7"} - 수신완료 (RECEIVER_COMPLETED): 수신처 결재까지 모두 완료</li>
     * </ul>
     */
    private String statusCode;

    /** 최종 처리자 ID (마지막으로 결재/수신 처리한 사용자) */
    private String completedBy;

    /** 완료 일시 (ISO-8601, 예: 2026-02-24T10:30:00) */
    private String completedAt;
}
