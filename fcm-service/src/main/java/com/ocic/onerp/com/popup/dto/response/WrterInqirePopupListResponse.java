/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WrterInqirePopupListResponse.java (fcm-service)
 * 설명        : 작성자 조회 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.18 : LeeSangChan (최초 작성)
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
@Schema(description = "작성자 조회 팝업 목록 응답 DTO")
public class WrterInqirePopupListResponse {

  @Schema(description = "체크ID", example = "")
  private String checkId;

  @Schema(description = "사원코드", example = "EMP001")
  private String empCode;

  @Schema(description = "사원명", example = "홍길동")
  private String empName;

  @Schema(description = "부서코드", example = "DEPT001")
  private String deptCode;

  @Schema(description = "부서명", example = "재경팀")
  private String deptName;

  @Schema(description = "사원ID", example = "user001")
  private String empyId;

  @Schema(description = "이메일ID", example = "user001@example.com")
  private String emailId;

  @Schema(description = "직위코드", example = "P001")
  private String pstnCde;
}
