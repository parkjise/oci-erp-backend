/*
 * 프로젝트 명  : ONERP
 * 파일 명     : EatKeyRequest.java (system-service)
 * 설명        : EAT_KEY 생성 요청 DTO (내부 인덱스 저장용 필드 포함)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 * - 2025.11.17 : ckkim (FileIndexInsertRequest 통합)
 */
package com.ocic.onerp.system.common.file.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "EAT_KEY 생성 요청 DTO")
public class EatKeyRequest {
  @Schema(description = "EAT_KEY", example = "1")
  private Long eatKey;
  
  @Schema(description = "EAT_PATH", example = "2025/11/17")
  private String eatPath;
  
  @Schema(description = "생성자", example = "USER001")
  private String createUser;
}

