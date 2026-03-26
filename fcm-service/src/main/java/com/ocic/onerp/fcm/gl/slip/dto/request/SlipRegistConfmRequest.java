/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipRegistConfmRequest.java (fcm-service)
 * 설명        : 전표 등록 승인 요청 DTO
 * 변경이력    :
 * - 2025.11.24 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.dto.request;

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
@Schema(description = "전표 등록 승인 요청 DTO")
public class SlipRegistConfmRequest {

  @Schema(description = "대표사무소", example = "OSE")
  private String asRpsnOffice;

  @Schema(description = "회계전표ID", example = "")
  private String slpHeaderId;

  @Schema(description = "건설부서회계전표", example = "")
  private String bltDeptAckSlp;

  @Schema(description = "건설일자회계전표", example = "")
  private String bltDateAckSlp;

  @Schema(description = "일련회계전표", example = "")
  private String serAckSlp;

  @Schema(description = "문서ID", example = "")
  private String docId;

  @Schema(description = "결재상태", example = "3")
  private String edimStatus;

  @Schema(description = "사용자ID", example = "admin")
  private String userId;

  @Schema(description = "문서제목")
  private String dsTitle;

  @Schema(description = "상신자명")
  private String nmWriter;

  @Schema(description = "발의부서코드")
  private String cdDept;

  @Schema(description = "발의부서명")
  private String nmDept;
}
