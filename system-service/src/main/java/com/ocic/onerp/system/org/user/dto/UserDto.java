/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UserDto.java (system-service)
 * 설명        : 사용자(사원) 정보 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 * - 2025.12.03 : ckkim (부서명, 비밀번호변경일자, 시작일자, 직위, 사원번호, 사용자약어, 종사업장, 구매요청권한, 구매결의권한, 근무장소 등 필드 추가)
 */
package com.ocic.onerp.system.org.user.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "사용자(사원) 정보 DTO")
public class UserDto {

  @NotBlank(message = "회사코드는 필수입니다.")
  @Schema(description = "회사코드", example = "OSE")
  private String officeId;

  @NotBlank(message = "사용자 코드는 필수입니다.")
  @Size(max = 20, message = "사용자 코드는 최대 20자입니다.")
  @Schema(description = "사용자 코드", example = "NEW_EMP01")
  private String empCode;

  @NotBlank(message = "사용자 이름은 필수입니다.")
  @Size(max = 100, message = "사용자 이름은 최대 100자입니다.")
  @Schema(description = "사용자 이름", example = "새로운직원")
  private String empName;

  @Size(max = 20, message = "부서 코드는 최대 20자입니다.")
  @Schema(description = "부서 코드", example = "DEV")
  private String deptCode;

  @Schema(description = "비밀번호 (등록 시 자동 설정, 조회/수정 시 제외)", example = "", hidden = true)
  private String password; // 등록 시 사번+"123!" 형태로 자동 설정 (인코딩됨)

  @Schema(description = "사용 여부 (Y/N)", example = "Y")
  private String useYn;

  @Schema(description = "이메일 ID", example = "new.emp@onerp.com")
  private String emailId;

  @Schema(description = "부서명 (조회용)", example = "개발팀")
  private String deptName;

  @Schema(description = "사용자 약어", example = "홍길")
  private String empAbbName;

  @Schema(description = "AP 전표 생성 권한 (A: Corporation, B: Department, C: Individual)", example = "C")
  private String acpayRole;

  @Schema(description = "구매 요청 권한 (C: 회사, O: 사업장, D: 부서, P: 개인)", example = "P")
  private String purreqRole;

  @Schema(description = "구매 결의 권한 (C: 회사, O: 사업장)", example = "")
  private String purkpoRole;

  @Schema(description = "전자결재 사용 여부 (YES/NO)", example = "NO")
  private String applUseYn;

  @Schema(description = "구매 담당 여부 (Y/N)", example = "N")
  private String buyerYn;

  @Schema(description = "잠김 여부 (Y/N)", example = "N")
  private String lockYn;

  @Schema(description = "비밀번호 변경 일자", example = "2025-01-01")
  private String passwordDate;

  @Schema(description = "직위 코드", example = "MGR")
  private String pstnCode;

  @Schema(description = "직위명", example = "과장")
  private String pstnName;

  @Schema(description = "이메일 수신 여부 (Y/N)", example = "N")
  private String emailReceiveYn;

  @Schema(description = "시작 일자", example = "2025-01-01")
  private String startDate;

  @Schema(description = "종료 일자", example = "2999-12-31")
  private String endDate;

  @Schema(description = "사원번호", example = "EMP001")
  private String empyId;

  @Schema(description = "영업사원 여부 (Y/N)", example = "N")
  @JsonProperty("ySale")
  private String ySale;

  @Schema(description = "부문 권한", example = "")
  private String divisionRole;

  @Schema(description = "인사 담당자 여부 (Y/N)", example = "N")
  private String insaDeptChgYn;

  @Schema(description = "소속사업장 (AS-IS: ORG_ID, 실제 DB: WORK_PLACE)", example = "OSE")
  private String orgId;

  @Schema(description = "근무 장소", example = "OSE")
  private String workPlace;

  @Schema(description = "종사업장 ID", example = "OSE")
  private String subOrgId;

  @Schema(description = "사원 이미지 ID", example = "12345")
  private String empImgId;

  // 감사 필드 (AuditFieldInterceptor에서 자동 설정)
  @Schema(description = "생성자", example = "SYSTEM", hidden = true)
  private String createdBy;

  @Schema(description = "생성일시", example = "2025-01-01", hidden = true)
  private java.util.Date creationDate;

  @Schema(description = "수정자", example = "SYSTEM", hidden = true)
  private String lastUpdatedBy;

  @Schema(description = "수정일시", example = "2025-01-01", hidden = true)
  private java.util.Date lastUpdateDate;

  @Schema(description = "프로그램 ID", example = "SYSTEM-SERVICE", hidden = true)
  private String programId;

  @Schema(description = "터미널 ID", example = "LOCAL", hidden = true)
  private String terminalId;

  @Schema(description = "언어 타입 (ko/en)", example = "ko")
  @JsonProperty("langType")
  private String langType;

  @Schema(description = "메인 타입", example = "0")
  @JsonProperty("mainType")
  private String mainType;

  @Schema(description = "테마 타입", example = "red")
  @JsonProperty("themeType")
  private String themeType;

}
