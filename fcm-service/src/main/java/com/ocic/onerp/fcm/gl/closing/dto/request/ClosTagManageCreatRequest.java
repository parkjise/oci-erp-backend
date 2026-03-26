/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosTagManageCreatRequest.java (fcm-service)
 * 설명        : 마감 TAG 관리 생성 요청 DTO
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.dto.request;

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
@Schema(description = "마감 TAG 관리 생성 요청 DTO")
public class ClosTagManageCreatRequest {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String asOfficeId;
  
  @Schema(description = "년도", example = "2025")
  private String asYear;
  
  @Schema(description = "사용자ID", example = "ADMIN")
  private String asUser;
}


