/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BuildApprovalHtmlRequest.java (system-service)
 * 설명        : 전자결재 HTML 조립 API 요청 DTO
 * 변경이력    :
 * - 2025.02.03 : 전자결재 HTML 조립 API용 추가
 */
package com.ocic.onerp.system.approve.dto;

import java.util.List;
import java.util.Map;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApprovalBuildHtmlRequest {

  /** 레이아웃 코드1 (서비스에서 레이아웃 조회 시 사용) */
  @NotBlank(message = "AS_MCF_CODE1은 필수입니다.")
  private String asMcfCode1;
  /** 레이아웃 코드2 (서비스에서 레이아웃 조회 시 사용) */
  @NotBlank(message = "AS_MCF_CODE2은 필수입니다.")
  private String asMcfCode2;

  /** 상세 데이터 목록 (템플릿 치환용) */
  private List<Map<String, Object>> jsonDetailData;
  /** 제목 데이터 (단건) */
  private Map<String, Object> jsonTitleData;
  /** 헤더 데이터 (단건, [KEY] 치환용) */
  private Map<String, Object> jsonHeaderData;
  /** 푸터 데이터 (단건) */
  private Map<String, Object> jsonFooterData;
  /** 서브 데이터 목록 */
  private List<Map<String, Object>> jsonSubData;
  /** 그룹1 데이터 목록 */
  private List<Map<String, Object>> jsonGroup1Data;
  /** 그룹2 데이터 목록 */
  private List<Map<String, Object>> jsonGroup2Data;
  /** 그룹 상세 데이터 목록 (GROUP_FLAG1, GROUP_FLAG2 포함 가능) */
  private List<Map<String, Object>> jsonGroupDetailData;
  /** 그룹 상세 합계 데이터 (문자열 배열, 클라이언트에서 이미 렌더링된 경우) */
  private List<String> jsonGroupDetailSumData;
  /** 그룹 상세 합계 원본 행 목록 (있으면 서버에서 GROUPDETAILSUM 템플릿으로 렌더링) */
  private List<Map<String, Object>> jsonGroupDetailSumRows;
}
