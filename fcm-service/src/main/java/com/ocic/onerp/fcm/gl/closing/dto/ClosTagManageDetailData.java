/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosTagManageDetailData.java (fcm-service)
 * 설명        : 마감 TAG 관리 상세 데이터 DTO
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
@Schema(description = "마감 TAG 관리 상세 데이터 DTO")
public class ClosTagManageDetailData {
  
  @Schema(description = "행상태", example = "U")
  private String rowStatus;
  
  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;
  
  @Schema(description = "년도", example = "2025")
  private String year;
  
  @Schema(description = "월", example = "12")
  private String mth;
  
  @Schema(description = "모듈구분", example = "AP")
  private String subModule;
  
  @Schema(description = "마감상태", example = "N")
  private String tag;
  
  @Schema(description = "생성자", example = "ADMIN")
  private String createdBy;
  
  @Schema(description = "생성일자", example = "20251212120000")
  private String creationDate;
  
  @Schema(description = "최종등록자", example = "ADMIN")
  private String lastUpdatedBy;
  
  @Schema(description = "최종등록일자", example = "20251212120000")
  private String lastUpdateDate;
  
  @Schema(description = "Program Id", example = "ClosTagManage")
  private String programId;
  
  @Schema(description = "Terminal Id", example = "SYSTEM")
  private String terminalId;
  
  @Schema(description = "최종등록자명", example = "홍길동")
  private String lastUpdatedByUser;
  
  @Schema(description = "생성자명", example = "홍길동")
  private String createdByUser;
}


