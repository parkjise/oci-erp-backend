/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalCallbackDto.java (fcm-service)
 * 설명        : 전자결재 완료 후처리에 사용되는 내부 DTO
 *               (추후 각 도메인 서비스로 분리 예정)
 * 변경이력    :
 * - 2026.02.24 : 신규 작성
 */
package com.ocic.onerp.com.approve.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 전자결재 완료 후처리에 필요한 내부 데이터 전달 객체.
 *
 * <p>HR 휴가 처리, TR 업무 등 여러 도메인에서 공통으로 사용되며,
 * 필요하지 않은 필드는 {@code null} 로 전달합니다.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApprovalCallbackDto {

    /** 결재 문서 ID */
    private Long docId;

    /** 사업장 ID */
    private String officeId;

    /** 사원 ID */
    private String empyId;

    /** 신청 유형 */
    private String applType;

    /** 시작일 (YYYYMMDD) */
    private String startDate;

    /** 종료일 (YYYYMMDD) */
    private String endDate;

    /** 근무 상태 변경일 (반복 처리 시 사용) */
    private String workDate;
}
