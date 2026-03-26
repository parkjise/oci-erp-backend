/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MaturityDateConfirmSrchRequest.java (fcm-service)
 * 설명        : 만기일자확정 입력 검색 조건 요청 DTO
 * 변경이력    :
 * - 2026.03.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.tr.notes.notespayable.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

/**
 * 만기일자확정 입력 - 검색 조건 요청 DTO
 *
 * <pre>
 * 검색 파라미터:
 *   - asOfficeId  : 사무소 ID (필수)
 *   - asDvs       : 사업부 (org_id, 선택)
 *   - asIssuDe    : 발행일자 (yyyymmdd, 필수)
 *   - asDocument  : 매입/미지급 구분 (LIKE 검색, 선택)
 *   - asPayMth    : 지급방법 (LIKE 검색, 선택)
 *   - asChkYn     : 등록/취소 구분 (Y:미확정 조회, N:확정 조회)
 * </pre>
 */
@Getter
@Setter
public class MaturityDateConfirmSrchRequest {

    /** 사무소 ID */
    @NotBlank(message = "사무소 ID는 필수입니다.")
    private String asOfficeId;

    /** 사업부 (org_id 기반, % = 전체) */
    private String asDvs;

    /** 발행일자 (yyyymmdd) */
    @NotBlank(message = "발행일자는 필수입니다.")
    private String asIssuDe;

    /** 매입/미지급 구분 (% = 전체) */
    private String asDocument;

    /** 지급방법 (% = 전체) */
    private String asPayMth;

    /**
     * 등록/취소 구분
     * Y: 미확정 건 조회 (등록 대상)
     * N: 확정 건 조회 (취소 대상)
     */
    private String asChkYn;
}
