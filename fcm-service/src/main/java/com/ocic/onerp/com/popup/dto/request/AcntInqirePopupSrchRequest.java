/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcntInqirePopupSrchRequest.java (fcm-service)
 * 설명        : 계정조회 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "계정조회 팝업 검색 요청 DTO")
public class AcntInqirePopupSrchRequest {
  
  @Schema(description = "대표사무소", example = "OSE")
  private String asOfficeId;
  
  @Schema(description = "계정코드", example = "")
  private String asAccCde;
  
  @Schema(description = "활성계정여부", example = "")
  private String asAccActYn;
  
  @Schema(description = "원가지급여부", example = "")
  private String asCstPayYn;
  
  @Schema(description = "사용여부", example = "Y")
  private String asUseYn;
  
  @Schema(description = "계정레벨", example = "")
  private String asAccLvl;
}

