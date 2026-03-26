/*
 * 프로젝트 명  : ONERP
 * 파일 명     : StdFnnrTblatRegistDetailListResponse.java (fcm-service)
 * 설명        : 표준재무제표 등록 상세 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "표준재무제표 등록 상세 목록 응답 DTO")
public class StdFnnrTblatRegistDetailListResponse {

  @Schema(description = "재무제표타입(양식코드)")
  private String repType;

  @Schema(description = "코드")
  private String repCde;

  @Schema(description = "표준계정코드")
  private String accCdeN;
  
  @Schema(description = "표준계정코드명")
  private String accNmeN;
  
  @Schema(description = "출력명")
  private String accOutNme;
  
  @Schema(description = "사용여부")
  private String useYn;
  
  @Schema(description = "신규여부")
  private String newYn;
  
  @Schema(description = "계정 From")
  private String onerpAccCdeF;
  
  @Schema(description = "계정명 From")
  private String onerpAccNmeF;
  
  @Schema(description = "계정 To")
  private String onerpAccCdeT;
  
  @Schema(description = "계정명 To")
  private String onerpAccNmeT;
  
  @Schema(description = "ID")
  private Long id;
}
