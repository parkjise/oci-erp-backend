/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CrrncyKndPopupListResponse.java (fcm-service)
 * 설명        : 화폐종류 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.response;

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
@Schema(description = "화폐종류 팝업 목록 응답 DTO")
public class CrrncyKndPopupListResponse {
  
  @Schema(description = "대표사무소", example = "OSE")
  private String officeId;
  
  @Schema(description = "타입", example = "CURR")
  private String type;
  
  @Schema(description = "화폐코드", example = "KRW")
  private String currCode;
  
  @Schema(description = "화폐명", example = "원")
  private String currName;
  
  @Schema(description = "명칭설명", example = "대한민국 원")
  private String nameDesc;
  
  @Schema(description = "정렬순서", example = "1")
  private String orderSeq;
}

