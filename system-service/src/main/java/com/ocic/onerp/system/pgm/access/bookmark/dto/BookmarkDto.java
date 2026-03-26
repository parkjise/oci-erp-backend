/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BookmarkDto.java (system-service)
 * 설명        : ONERP_BOOKMARK 즐겨찾기 DTO
 * 변경이력    :
 * - 2026.01.20 : 김민수 (최초작성)
 */
package com.ocic.onerp.system.pgm.access.bookmark.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookmarkDto {
  private String officeId;   // OFFICE_ID
  private String userId;     // USER_ID
  private String pgmNo;      // PGM_NO
  private Integer orderSeq;  // ORDER_SEQ
  private String groupId;    // GROUP_ID
  private String groupName;  // GROUP_NAME
  private String createdBy;  // CREATED_BY
}

