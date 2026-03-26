/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosTagManageProcResponse.java (fcm-service)
 * 설명        : 마감 TAG 관리 프로시저 응답 DTO
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.dto.response;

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
@Schema(description = "마감 TAG 관리 프로시저 응답 DTO")
public class ClosTagManageProcResponse {
  
  @Schema(description = "결과", example = "S")
  private String pResult;
  
  @Schema(description = "에러메시지", example = "")
  private String pErrbuff;
}


