/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SaveEdimRequest.java (system-service)
 * 설명        : 전자결재(EDIM) 문서 저장 요청 DTO (레거시 dma_param 호환)
 * 변경이력    :
 * - 2025.02.03 : saveEdim API용 추가
 */
package com.ocic.onerp.system.approve.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "전자결재(EDIM) 문서 저장 요청 (레거시 호환)")
public class ApprovalSaveEdimRequest {

  @JsonProperty("NO_IDX")
  @Schema(description = "문서번호(수정 시)")
  private String noIdx;

  @JsonProperty("AS_NO_FORM")
  @Schema(description = "양식번호")
  private String asNoForm;

  @JsonProperty("AS_TABLE")
  @Schema(description = "테이블명")
  private String asTable;

  @JsonProperty("AS_SET")
  @Schema(description = "세트코드")
  private String asSet;

  @JsonProperty("AS_SET_DOC_ID")
  @Schema(description = "DOC_ID 값을 넣을 컬럼명")
  private String asSetDocId;

  @JsonProperty("AS_SET_EAT_KEY")
  @Schema(description = "EAT_KEY 값을 넣을 컬럼명")
  private String asSetEatKey;
  
  @JsonProperty("AS_EAT_KEY")
  @Schema(description = "ERP 결재 연동 키")
  private String asEatKey;

  @NotBlank(message = "AS_HTML은 필수입니다.")
  @JsonProperty("AS_HTML")
  @Schema(description = "HTML 본문")
  private String asHtml;

  @NotBlank(message = "AS_USER_ID는 필수입니다.")
  @JsonProperty("AS_USER_ID")
  @Schema(description = "사용자ID")
  private String asUserId;

  @JsonProperty("AS_DOC_TITLE")
  @Schema(description = "문서제목")
  private String asDocTitle;

  @NotBlank(message = "AS_TABLE_KEY는 필수입니다.")
  @JsonProperty("AS_TABLE_KEY")
  @Schema(description = "테이블키")
  private String asTableKey;

  @NotBlank(message = "AS_TABLE_KEY_VALUE는 필수입니다.")
  @JsonProperty("AS_TABLE_KEY_VALUE")
  @Schema(description = "테이블키 값")
  private String asTableKeyValue;
  
  @JsonProperty("AS_SEQ")
  @Schema(description = "순번")
  private String asSeq;

  @JsonProperty("AS_DEPT_CODE")
  @Schema(description = "부서코드")
  private String asDeptCode;

  @JsonProperty("AS_EDMS_CODE")
  @Schema(description = "EDMS코드")
  private String asEdmsCode;

  @JsonProperty("AS_BG_ARG1")
  private String asBgArg1;

  @JsonProperty("AS_BG_ARG2")
  private String asBgArg2;

  @JsonProperty("AS_BG_ARG3")
  private String asBgArg3;

  @JsonProperty("AS_BG_ARG4")
  private String asBgArg4;

  @JsonProperty("AS_BG_ARG5")
  private String asBgArg5;

  @JsonProperty("AS_DT_PAY_PLAN")
  private String asDtPayPlan;

  @JsonProperty("AS_M_HTML")
  @Schema(description = "모바일용 HTML 본문")
  private String asMHtml;

  @JsonProperty("AS_OFFICE_ID")
  @Schema(description = "사업장ID")
  private String asOfficeId;
  
  @JsonProperty("AS_OLD_DOC_ID")
  @Schema(description = "이전 결재문서 번호")
  private String asOldDocId;
}
