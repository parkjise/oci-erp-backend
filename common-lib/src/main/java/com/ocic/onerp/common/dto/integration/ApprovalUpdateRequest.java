/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalLinkUpdateRequest.java (common-lib)
 * 설명        : saveEdim 완료 후 업무 테이블에 DOC_ID 반영 시 공통 요청 DTO
 * 변경이력    :
 * - 2025.02.05 : saveEdim 후 공통 업무테이블 링크 처리용 추가
 */
package com.ocic.onerp.common.dto.integration;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 전자결재 문서 저장(saveEdim) 완료 후, 업무 테이블(AS_TABLE)에 DOC_ID(NO_IDX) 등을 반영하기 위한 공통 요청 DTO.
 * system-service가 docId 수신 후 AS_TABLE에 따라 도메인 서비스(fcm 등)의 link-doc API로 전달한다.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApprovalUpdateRequest {

  /** 결재 문서 번호 (docId) */
  private String docId;

  /** ERP 결재 연동 키 (AS_EAT_KEY) */
  private String asEatKey;

  /** 대상 테이블명 (AS_TABLE, 예: ACACKSLPH, ACCT.ACACKSLPH) */
  private String asTable;

  /** SET 절 템플릿 (AS_SET, 플레이스홀더 #{NO_IDX}, #{AS_EAT_KEY}, #{EAT_KEY} 등) */
  private String asSet;

  /** DOC_ID 값을 넣을 컬럼명 (AS_SET_DOC_ID, 역할 명시) */
  private String asSetDocIdColumn;

  /** EAT_KEY 값을 넣을 컬럼명 (AS_SET_EAT_KEY, 역할 명시) */
  private String asSetEatKeyColumn;

  /** 테이블 키 컬럼/식 (AS_TABLE_KEY, 예: NVL(SLP_HEADER_ID,'')) */
  private String asTableKey;

  /** 테이블 키 값 (WHERE 조건에 사용, 예: slpHeaderId 또는 eatKey) */
  private String asTableKeyValue;
}
