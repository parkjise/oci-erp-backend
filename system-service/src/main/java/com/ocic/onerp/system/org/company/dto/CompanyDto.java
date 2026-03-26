/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CompanyDto.java (system-service)
 * 설명        : 법인(회사) 정보 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.company.dto;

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
@Schema(description = "법인(회사) 정보 DTO")
public class CompanyDto {
  @Schema(description = "회사코드", example = "OSE", required = true)
  private String officeId;
  
  @Schema(description = "회사명", example = "오씨아이씨", required = true)
  private String officeNme;
  
  @Schema(description = "회사영문명", example = "OCIC")
  private String officeEngNme;
  
  @Schema(description = "대표자성명", example = "홍길동", required = true)
  private String rpsnNme;
  
  @Schema(description = "대표자성명(영문)", example = "Hong Gil Dong")
  private String rpsnEngNme;
  
  @Schema(description = "주민등록번호", example = "123456-1234567")
  private String rpsnIdNbr;
  
  @Schema(description = "법인번호", example = "123-45-67890", required = true)
  private String corpNo;
  
  @Schema(description = "사업분류", example = "제조업", required = true)
  private String businessCategory;
  
  @Schema(description = "주소", example = "서울시 강남구 테헤란로 123")
  private String addr;
  
  @Schema(description = "주소(영문)", example = "123 Teheran-ro, Gangnam-gu, Seoul")
  private String addrEng;
  
  @Schema(description = "업태", example = "제조업", required = true)
  private String uptae;
  
  @Schema(description = "종목", example = "전자부품 제조", required = true)
  private String jong;
  
  @Schema(description = "전화번호", example = "02-1234-5678")
  private String telNo;
  
  @Schema(description = "팩스번호", example = "02-1234-5679")
  private String faxNo;
  
  @Schema(description = "회사Prefix", example = "OCIC")
  private String prefix;
  
  @Schema(description = "설립일", example = "2020-01-01")
  private LocalDate establishDate;
  
  @Schema(description = "회사이미지ID", example = "12345")
  private String officeImgId;
  
  @Schema(description = "생성자", example = "SYSTEM", hidden = true)
  private String createdBy;
  
  @Schema(description = "생성일", example = "2025-01-01T00:00:00", hidden = true)
  private LocalDateTime creationDate;
  
  @Schema(description = "최종수정자", example = "SYSTEM", hidden = true)
  private String lastUpdatedBy;
  
  @Schema(description = "최종수정일", example = "2025-01-01T00:00:00", hidden = true)
  private LocalDateTime lastUpdateDate;
  
  @Schema(description = "프로그램ID", example = "SYSTEM-SERVICE", hidden = true)
  private String programId;
  
  @Schema(description = "사용자IP", example = "LOCAL", hidden = true)
  private String terminalId;
  
  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", hidden = true)
  private String rowStatus;
}

