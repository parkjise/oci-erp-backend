/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SaveResponse.java (common-lib)
 * 설명        : 공통 저장 응답 DTO (등록/수정/삭제 배치 처리 결과)
 *              모든 서비스에서 재사용 가능한 공통 응답 DTO
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.common.response;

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
@Schema(description = "공통 저장 응답 DTO")
public class SaveResponse {
  @Schema(description = "결과 상태 (S: 성공, E: 실패)", example = "S")
  private String result;
  
  @Schema(description = "등록 건수", example = "2")
  private int insertCount;
  
  @Schema(description = "수정 건수", example = "3")
  private int updateCount;
  
  @Schema(description = "삭제 건수", example = "1")
  private int deleteCount;
  
  @Schema(description = "결과 메시지", example = "저장 성공")
  private String message;
}

