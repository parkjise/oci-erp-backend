/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PageRequest.java
 * 설명        : 클라이언트로부터 페이징 요청을 받을 때 사용되는 공통 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.page;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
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
@Schema(description = "페이징 요청 DTO")
public class PageRequest {

  @Schema(description = "현재 페이지 번호 (1부터 시작)", example = "1")
  @Min(value = 1, message = "페이지 번호는 1 이상이어야 합니다.")
  private int pageNum = 1; // <<-- PageHelper 호환을 위해 pageNum으로 변경

  @Schema(description = "페이지당 항목 수", example = "10")
  @Min(value = 1, message = "페이지당 항목 수는 1 이상이어야 합니다.")
  private int pageSize = 10; // <<-- PageHelper 호환을 위해 pageSize로 변경

}
