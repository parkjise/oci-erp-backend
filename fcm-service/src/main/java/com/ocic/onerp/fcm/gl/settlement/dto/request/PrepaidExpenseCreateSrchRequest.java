/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseCreateSrchRequest.java (fcm-service)
 * 설명        : 선급비용자료생성 조회 요청 DTO
 * 변경이력    :
 * - 2025.12.04 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.dto.request;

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
@Schema(description = "선급비용자료생성 조회 요청 DTO")
public class PrepaidExpenseCreateSrchRequest {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String asOfficeId;
  
  @Schema(description = "사업장ID", example = "")
  private String asOrgId;
  
  @Schema(description = "거래처코드", example = "")
  private String asCustno;
  
  @Schema(description = "귀속부서", example = "")
  private String asDept;
  
  @Schema(description = "시작일자", example = "20251201")
  private String asFrDate;
  
  @Schema(description = "종료일자", example = "20251231")
  private String asToDate;
  
  @Schema(description = "기준통화", example = "KRW")
  private String asGCurr;
  
  @Schema(description = "기준통화소수점", example = "0")
  private String asGCurrDeci;
  
  @Schema(description = "기준통화포맷", example = "###,###,###")
  private String asGCurrFormat;
}

