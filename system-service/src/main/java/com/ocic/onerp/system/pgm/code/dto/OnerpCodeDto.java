/*
 * 프로젝트 명  : ONERP
 * 파일 명     : OnerpCodeDto.java (system-service)
 * 설명        : ONERP_CODE 테이블 정보 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.code.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "ONERP_CODE 정보 DTO")
public class OnerpCodeDto {
  @Schema(description = "코드", example = "CODE001")
  private String code;
  
  @Schema(description = "부모코드", example = "PARENT001")
  private String parentCode;
  
  @Schema(description = "사용코드", example = "CODE_ID")
  private String codeId;
  
  @Schema(description = "사용코드 자릿수", example = "5")
  private Integer codeIdLength;
  
  @Schema(description = "코드명", example = "코드명")
  private String codeName;
  
  @Schema(description = "코드순서", example = "1")
  private Integer codeSort;
  
  @Schema(description = "실행코드", example = "")
  private String onerpExec;
  
  @Schema(description = "사용여부", example = "Y")
  private String useYn;
}

