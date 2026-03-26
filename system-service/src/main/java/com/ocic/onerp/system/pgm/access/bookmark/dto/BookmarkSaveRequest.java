/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BookmarkSaveRequest.java (system-service)
 * 설명        : 즐겨찾기 저장 요청 DTO
 * 변경이력    :
 * - 2026.01.20 : 김민수 (최초작성)
 */
package com.ocic.onerp.system.pgm.access.bookmark.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookmarkSaveRequest {
  @NotBlank
  private String pgmNo;

  /**
   * 미지정 시 0으로 저장
   */
  private Integer orderSeq;
}

