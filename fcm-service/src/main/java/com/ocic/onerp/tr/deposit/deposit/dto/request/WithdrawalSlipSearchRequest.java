/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WithdrawalSlipSearchRequest.java
 * 설명        : 출금전표 입력 목록 조회 요청 DTO
 * AS-IS Ref   : PowerBuilder W_TR_BA205E0 (d_tr_ba205e0_1.srd, d_tr_ba205e0_2.srd)
 * 변경이력    :
 * - 2026.03.13 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 출금전표 입력 목록 조회 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "출금전표 입력 목록 조회 요청")
public class WithdrawalSlipSearchRequest {

    @Schema(description = "회사ID")
    private String officeId;

    @Schema(description = "조회 시작일 (YYYYMMDD)")
    private String dateFr;

    @Schema(description = "조회 종료일 (YYYYMMDD)")
    private String dateTo;

    @Schema(description = "날짜 타입 (D:입금일, W:인출일)")
    private String dateType;

    @Schema(description = "전표생성/취소 구분 (Y:전표생성, N:전표취소)")
    private String glgu;

    @Schema(description = "은행코드 (LIKE 검색, 선택)")
    private String bankCode;

    @Schema(description = "상품구분 (LIKE 검색, 선택)")
    private String bkGubun;
}
