/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosTagManageHderData.java (fcm-service)
 * 설명        : 마감 TAG 관리 헤더 데이터 DTO
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.dto;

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
@Schema(description = "마감 TAG 관리 헤더 데이터 DTO")
public class ClosTagManageHderData {
  
  @Schema(description = "행상태", example = "U")
  private String rowStatus;
  
  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;
  
  @Schema(description = "년도", example = "2025")
  private String year;
  
  @Schema(description = "월", example = "12")
  private String mth;
  
  @Schema(description = "마감상태", example = "N")
  private String tag;
  
  @Schema(description = "손익마감", example = "N")
  private String plTag;
  
  @Schema(description = "서브모듈", example = "Not Completed!")
  private String subModule;
  
  @Schema(description = "최초마감여부", example = "N")
  private String attribute1;
  
  @Schema(description = "최종등록자", example = "ADMIN")
  private String lastUpdatedBy;
  
  @Schema(description = "최종등록일자", example = "20251212120000")
  private String lastUpdateDate;
  
  @Schema(description = "생성자", example = "ADMIN")
  private String createdBy;
  
  @Schema(description = "생성일자", example = "20251212120000")
  private String creationDate;
  
  @Schema(description = "Program Id", example = "ClosTagManage")
  private String programId;
  
  @Schema(description = "Terminal Id", example = "SYSTEM")
  private String terminalId;
  
  @Schema(description = "직원명", example = "홍길동")
  private String empName;
  
  @Schema(description = "수정태그", example = "")
  private String amendTag;
  
  @Schema(description = "전체플래그", example = "")
  private String allFlag;
  
  @Schema(description = "미전기건수", example = "0")
  private Integer cnt;
  
  @Schema(description = "년월", example = "202512")
  private String yymm;
}

