/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WorkplaceDto.java (system-service)
 * 설명        : 사업장 정보 DTO
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.workplace.dto;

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
@Schema(description = "사업장 정보 DTO")
public class WorkplaceDto {
  @Schema(description = "오피스ID", example = "OSE", required = true)
  private String officeId;
  
  @Schema(description = "사업장코드", example = "ORG001", required = true)
  private String orgId;
  
  @Schema(description = "사업장명", example = "본사", required = true)
  private String orgNme;
  
  @Schema(description = "사업장명(영문)", example = "Head Office")
  private String orgEngNme;
  
  @Schema(description = "사업장등록번호", example = "123-45-67890")
  private String regtNo;
  
  @Schema(description = "대표자", example = "홍길동")
  private String rpsnNme;
  
  @Schema(description = "대표자(영문)", example = "Hong Gil Dong")
  private String rpsnEngNme;
  
  @Schema(description = "주민등록번호", example = "123456-1234567")
  private String rpsnIdNbr;
  
  @Schema(description = "주소", example = "서울시 강남구 테헤란로 123")
  private String addr;
  
  @Schema(description = "주소(영문)", example = "123 Teheran-ro, Gangnam-gu, Seoul")
  private String addrEng;
  
  @Schema(description = "수불사업장", example = "Y")
  private String invOrg;
  
  @Schema(description = "종사업장번호", example = "001")
  private String regtNoSeq;
  
  @Schema(description = "Sort Order", example = "1")
  private String sortOrder;
  
  @Schema(description = "사용여부", example = "Y", required = true)
  private String enabledFlag;
  
  @Schema(description = "업태", example = "제조업")
  private String uptae;
  
  @Schema(description = "업종", example = "전자부품 제조")
  private String jong;
  
  @Schema(description = "전화번호", example = "02-1234-5678")
  private String telNo;
  
  @Schema(description = "FAX번호", example = "02-1234-5679")
  private String faxNo;
  
  @Schema(description = "세무담당 부서명", example = "경영지원팀")
  private String dclDept;
  
  @Schema(description = "세무담당자", example = "김세무")
  private String dclPerNme;
  
  @Schema(description = "세무담당 전화번호", example = "02-1234-5678")
  private String dclTelNo;
  
  @Schema(description = "우편번호", example = "06234")
  private String zipCode;
  
  @Schema(description = "귀속부서", example = "DEPT001")
  private String defaultVatDept;
  
  @Schema(description = "귀속부서명", example = "경영지원팀")
  private String deptName;
  
  @Schema(description = "홈택스 아이디", example = "hometax001")
  private String homeTaxId;
  
  @Schema(description = "신고세무서코드", example = "TAX001")
  private String taxOfficeCode;
  
  @Schema(description = "사업장이미지ID", example = "12345")
  private String orgImgId;
  
  @Schema(description = "생성자", example = "SYSTEM", hidden = true)
  private String createdBy;
  
  @Schema(description = "생성일", example = "2025-11-25T00:00:00", hidden = true)
  private LocalDateTime creationDate;
  
  @Schema(description = "최종수정자", example = "SYSTEM", hidden = true)
  private String lastUpdatedBy;
  
  @Schema(description = "최종수정일", example = "2025-11-25T00:00:00", hidden = true)
  private LocalDateTime lastUpdateDate;
  
  @Schema(description = "프로그램ID", example = "SYSTEM-SERVICE", hidden = true)
  private String programId;
  
  @Schema(description = "사용자IP", example = "LOCAL", hidden = true)
  private String terminalId;
  
  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", hidden = true)
  private String rowStatus;
}

