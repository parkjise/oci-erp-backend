/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CodeDto.java (system-service)
 * 설명        : 공통코드 정보 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.code.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "공통코드 정보 DTO")
public class CodeDto {
  @Schema(description = "회사코드", example = "OSE")
  private String officeId;
  
  @Schema(description = "모듈(SYS:시스템, GL:회계, AR:매출, INV:재고)", example = "SYS")
  private String module;
  
  @Schema(description = "타입, 부모코드", example = "FIXTRS")
  private String type;
  
  @Schema(description = "코드", example = "CODE001")
  private String code;
  
  @Schema(description = "코드명1", example = "코드명")
  private String name1;
  
  @Schema(description = "코드명2", example = "코드명2")
  private String name2;
  
  @Schema(description = "상세코드명", example = "상세 설명")
  private String nameDesc;
  
  @Schema(description = "코드약명", example = "약명")
  private String nameAbbrv;
  
  @Schema(description = "추가컬럼1", example = "값1")
  private String segment1;
  
  @Schema(description = "추가컬럼2", example = "값2")
  private String segment2;
  
  @Schema(description = "추가컬럼3", example = "값3")
  private String segment3;
  
  @Schema(description = "추가컬럼4", example = "값4")
  private String segment4;
  
  @Schema(description = "추가컬럼5", example = "값5")
  private String segment5;
  
  @Schema(description = "추가컬럼6", example = "값6")
  private String segment6;
  
  @Schema(description = "추가컬럼7", example = "값7")
  private String segment7;
  
  @Schema(description = "추가컬럼8", example = "값8")
  private String segment8;
  
  @Schema(description = "추가컬럼9", example = "값9")
  private String segment9;
  
  @Schema(description = "추가컬럼10", example = "값10")
  private String segment10;
  
  @Schema(description = "추가컬럼11", example = "값11")
  private String segment11;
  
  @Schema(description = "추가컬럼12", example = "값12")
  private String segment12;
  
  @Schema(description = "추가컬럼13", example = "값13")
  private String segment13;
  
  @Schema(description = "추가컬럼14", example = "값14")
  private String segment14;
  
  @Schema(description = "추가컬럼15", example = "값15")
  private String segment15;
  
  @Schema(description = "사업장", example = "MHD")
  private String orgId;
  
  @Schema(description = "사용여부", example = "Y")
  private String enabledFlag;
  
  @Schema(description = "시작일", example = "2025-01-01")
  private LocalDate startDate;
  
  @Schema(description = "종료일", example = "2999-01-01")
  private LocalDate endDate;
  
  @Schema(description = "조회순서", example = "1")
  private Integer orderSeq;
  
  @Schema(description = "디폴트여부", example = "N")
  private String defaultYn;
  
  @Schema(description = "수정자타입 A : Admin, U : User", example = "U")
  private String userType;
  
  @Schema(description = "실행코드", example = "")
  private String onerpExec;
  
  @Schema(description = "사용코드 자릿수", example = "5")
  private Integer nameAbbrvLength;
  
  @Schema(description = "생성자", example = "SYSTEM")
  private String createdBy;
  
  @Schema(description = "생성일", example = "2025-01-01T00:00:00")
  private LocalDateTime creationDate;
  
  @Schema(description = "최종수정자", example = "SYSTEM")
  private String lastUpdatedBy;
  
  @Schema(description = "최종수정일", example = "2025-01-01T00:00:00")
  private LocalDateTime lastUpdateDate;
  
  @Schema(description = "프로그램ID", example = "SYSTEM-SERVICE")
  private String programId;
  
  @Schema(description = "사용자IP", example = "LOCAL")
  private String terminalId;
  
  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", hidden = true)
  private String rowStatus;
}

