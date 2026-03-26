/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SelngSlipInqireSrchRequest.java (fcm-service)
 * 설명        : 매출전표 조회 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.XX : 최초 작성
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "매출전표 조회 검색 요청 DTO")
public class SelngSlipInqireSrchRequest {
  
  @Schema(description = "출하확정일 시작", example = "20250101")
  private String dateFr;
  
  @Schema(description = "출하확정일 종료", example = "20251231")
  private String dateTr;
  
  @Schema(description = "거래처코드", example = "")
  private String bcncCode;
  
  @Schema(description = "거래처명", example = "")
  private String bcncName;
  
  @Schema(description = "영업부서", example = "")
  private String salesDept;
  
  @Schema(description = "영업사원", example = "")
  private String salesMan;
  
  @Schema(description = "이관여부 (Y: 이관, N: 미이관)", example = "")
  private String transferYn;
  
  @Schema(description = "주문번호", example = "")
  private String ordNo;
  
  @Schema(description = "출하번호", example = "")
  private String shipNo;
}

