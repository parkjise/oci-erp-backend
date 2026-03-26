/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalCancelRequest.java (common-lib)
 * 설명        : 승인 취소 공통 요청 DTO (여러 도메인 공통, 파라미터 최소화, 동적 테이블 조회)
 * 변경이력    :
 * - 2025.02.05 : 공통 승인 취소용 추가 (동적 WHERE 조건)
 */
package com.ocic.onerp.common.dto.integration;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 승인 취소 공통 요청 DTO.
 * 여러 도메인(전표, 지출결의 등)에서 공통 사용.
 * asTable + asWhereColumns/asWhereValues로 동적 테이블 조회·초기화.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApprovalCancelRequest {

  /** 결재 문서 ID (DOC_ID, appr-service 문서 취소 시 사용, 필수) */
  private String docId;

  /** 대상 테이블명 (예: ACACKSLPH, ACPAYCTFH) */
  private String asTable;

  /** 대표사무소 (appr-service 문서 취소 시 사용) */
  private String Office;

  /** WHERE 조건 컬럼명 (화이트리스트 허용 컬럼만, 예: SLP_HEADER_ID, BLT_DEPT_ACK_SLP, ...) */
  private String asWhereColumn;

  /** WHERE 조건 값 (asWhereColumns와 동일 순서) */
  private String asWhereValue;
}
