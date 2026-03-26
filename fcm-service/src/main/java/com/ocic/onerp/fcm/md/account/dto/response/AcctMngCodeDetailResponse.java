/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctMngCodeDetailResponse.java (fcm-service)
 * 설명        : 회계관리코드 상세 DTO
 * 변경이력    :
 * - 2025.12.10 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "회계관리코드 상세 DTO")
public class AcctMngCodeDetailResponse {

  public static final String MODULE___ACCOUNTING = "GL";
  
  @Schema(description = "회사코드")
  private String officeId;
  
  @Schema(description = "모듈(SYS:시스템, GL:회계, AR:매출, INV:재고)")
  private String module;
  
  @Schema(description = "타입, 부모코드(mcf)")
  private String type;
  
  @Schema(description = "코드, 코드(mcf)")
  private String code;
  
  @Schema(description = "코드명1")
  private String name1;
  
  @Schema(description = "상세코드명")
  private String nameDesc;

  @Schema(description = "추가컬럼1")
  private String segment1;

  @Schema(description = "추가컬럼2")
  private String segment2;

  @Schema(description = "추가컬럼3")
  private String segment3;

  @Schema(description = "추가컬럼4")
  private String segment4;

  @Schema(description = "추가컬럼5")
  private String segment5;

  @Schema(description = "추가컬럼6")
  private String segment6;

  @Schema(description = "추가컬럼7")
  private String segment7;

  @Schema(description = "추가컬럼8")
  private String segment8;

  @Schema(description = "추가컬럼9")
  private String segment9;

  @Schema(description = "추가컬럼10")
  private String segment10;

  @Schema(description = "추가컬럼11")
  private String segment11;

  @Schema(description = "사업장")
  private String orgId;

  @Schema(description = "사용여부")
  private String enabledFlag;

  @Schema(description = "조회순서")
  private Integer orderSeq;

  @Schema(description = "디폴트여부")
  private String defaultYn;

  @Schema(description = "수정자타입 A : Admin, U : User")
  private String userType;

  @Schema(description = "최종수정자")
  private String lastUpdatedBy;

  @Schema(description = "최종수정일시", example = "2025-12-01 15:32:41")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastUpdateDate;
}
