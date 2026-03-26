/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DeptInqirePopupListResponse.java (fcm-service)
 * 설명        : 부서 조회 팝업 목록 응답 DTO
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
@Schema(description = "부서 조회 팝업 목록 응답 DTO")
public class DeptInqirePopupListResponse {

  @Schema(description = "부서코드", example = "DEPT001")
  private String deptCde;

  @Schema(description = "부서명", example = "재경팀")
  private String deptNme;

  @Schema(description = "상위레벨전개부서", example = "")
  private String highLvlExptnDept;

  @Schema(description = "조직ID", example = "ORG001")
  private String orgId;

  @Schema(description = "세무조직ID", example = "")
  private String taxOrgId;

  @Schema(description = "내부회계", example = "")
  private String intnlAc;
}
