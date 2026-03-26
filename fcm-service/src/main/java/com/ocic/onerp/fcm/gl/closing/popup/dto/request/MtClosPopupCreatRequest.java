/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MtClosPopupCreatRequest.java (fcm-service)
 * 설명        : 월마감 팝업 생성 요청 DTO
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "월마감 팝업 생성 요청")
public class MtClosPopupCreatRequest {

  @Schema(description = "대표사업장 ID", example = "HO")
  @NotBlank(message = "대표사업장 ID는 필수입니다.")
  private String rspnOfficeId;

  @Schema(description = "사업장 ID", example = "HO")
  @NotBlank(message = "사업장 ID는 필수입니다.")
  private String officeId;

  @Schema(description = "실제 회계연월 시작", example = "202501")
  @NotBlank(message = "실제 회계연월 시작은 필수입니다.")
  private String realYmF;

  @Schema(description = "실제 회계연월 종료", example = "202512")
  @NotBlank(message = "실제 회계연월 종료는 필수입니다.")
  private String realYmT;

  @Schema(description = "사업부", example = "HO")
  @NotBlank(message = "사업부는 필수입니다.")
  private String dvs;

  @Schema(description = "담당부서", example = "")
  private String rapDept;

  @Schema(description = "사용자 ID", example = "ADMIN")
  @NotBlank(message = "사용자 ID는 필수입니다.")
  private String userId;

  @Schema(description = "프로그램 ID", example = "MtClosPopup")
  @NotBlank(message = "프로그램 ID는 필수입니다.")
  private String programId;

  @Schema(description = "터미널 ID", example = "SYSTEM")
  @NotBlank(message = "터미널 ID는 필수입니다.")
  private String terminalId;
}


