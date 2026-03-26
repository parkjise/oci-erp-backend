/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SalesSlipCreatSrchRequest.java (fcm-service)
 * 설명        : 매출전표 생성 검색 조건 DTO
 * 변경이력    :
 * - 2026.01.07 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "매출전표 생성 검색 조건")
public class SalesSlipCreatSrchRequest {

  @Schema(description = "출하일자 시작", example = "20260101")
  @NotBlank(message = "출하일자 시작은 필수입니다")
  private String asShipDateFr;

  @Schema(description = "출하일자 종료", example = "20261231")
  @NotBlank(message = "출하일자 종료는 필수입니다")
  private String asShipDateTo;

  @Schema(description = "거래처 코드", example = "C001")
  private String asCustno;

  @Schema(description = "주문부서 코드", example = "D001")
  private String asOrdDept;

  @Schema(description = "영업담당자 코드", example = "E001")
  private String asSalesMan;

  @Schema(description = "주문번호", example = "ORD20260101001")
  private String asOrdNo;

  @Schema(description = "출하번호", example = "SHIP20260101001")
  private String asShipNo;

  @Schema(description = "상태", example = "%", allowableValues = {"%", "N", "Y"})
  @NotBlank(message = "상태는 필수입니다")
  private String asStatus;

  @Schema(description = "사업장 ID", example = "HO")
  @NotBlank(message = "사업장 ID는 필수입니다")
  private String asOfficeId;

  @Schema(description = "품목 코드", example = "M001")
  private String asMatcode;

  @Schema(description = "부서 코드", example = "D001")
  private String asDept;

  @Schema(description = "사용자 ID", example = "USER001")
  private String asUser;
}

