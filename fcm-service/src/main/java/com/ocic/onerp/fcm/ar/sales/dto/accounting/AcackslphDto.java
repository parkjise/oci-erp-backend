/*
 * Project : ONERP
 * File Name : AcackslphDto.java
 * Description : 회계전표 헤더 DTO
 * History :
 * - 2026.01.14 : AI Assistant (Initial creation)
 */
package com.ocic.onerp.fcm.ar.sales.dto.accounting;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 회계전표 헤더 DTO (ACCT.ACACKSLPH)
 * 
 * @description 회계전표 헤더 정보를 담는 DTO
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "회계전표 헤더 DTO")
public class AcackslphDto {

    // ==================== Primary Key ====================
    
    @Schema(description = "발행사업장 ID (PK)", example = "OCI")
    private String bltOfficeId;
    
    @Schema(description = "발행부서 코드 (PK)", example = "MSD")
    private String bltDeptAckSlp;
    
    @Schema(description = "발행일자 (PK)", example = "20260114")
    private String bltDateAckSlp;
    
    @Schema(description = "일련번호 (PK)", example = "1")
    private Long serAckSlp;

    // ==================== Unique Key ====================
    
    @Schema(description = "전표 헤더 ID (UK)", example = "123456")
    private Long slpHeaderId;

    // ==================== Header Fields ====================
    
    @Schema(description = "작성부서", example = "003821")
    private String makeDept;
    
    @Schema(description = "전표유형", example = "R")
    private String slipType;
    
    @Schema(description = "합계금액", example = "1000000")
    private BigDecimal sumTotAmt;
    
    @Schema(description = "최초입력자", example = "admin")
    private String firstInput;
    
    @Schema(description = "차대건수", example = "5")
    private Long crDbCnt;
    
    @Schema(description = "수정횟수", example = "0")
    private Long udateFrq;
    
    @Schema(description = "승인자")
    private String ackPer;
    
    @Schema(description = "승인일자")
    private String ackDate;
    
    @Schema(description = "예외대상")
    private String exptnTgt;
    
    @Schema(description = "전표예외출처")
    private String slipExptnSrc;
    
    @Schema(description = "조직 ID", example = "MHD")
    private String orgId;
    
    @Schema(description = "사용자 ID")
    private String userId;
    
    @Schema(description = "작업일시")
    private LocalDateTime wrkDate;
    
    @Schema(description = "승인순번")
    private Long ackSeq;

    // ==================== Source Information ====================
    
    @Schema(description = "소스 테이블명", example = "SALE.SASLSMST")
    private String sourceTable;
    
    @Schema(description = "키 필드명", example = "SLS_MST_ID")
    private String keyFieldNames;
    
    @Schema(description = "키 데이터 타입", example = "NUMBER")
    private String keyDataType;
    
    @Schema(description = "키 값", example = "123456")
    private String keyValue;
    
    @Schema(description = "참조1")
    private String reference1;
    
    @Schema(description = "참조2")
    private String reference2;
    
    @Schema(description = "참조3")
    private String reference3;
    
    @Schema(description = "참조4")
    private String reference4;
    
    @Schema(description = "참조5")
    private String reference5;
    
    @Schema(description = "참조6")
    private BigDecimal reference6;
    
    @Schema(description = "참조7")
    private BigDecimal reference7;
    
    @Schema(description = "참조8")
    private BigDecimal reference8;
    
    @Schema(description = "참조9")
    private BigDecimal reference9;
    
    @Schema(description = "참조10")
    private String reference10;

    // ==================== Currency Information ====================
    
    @Schema(description = "통화단위", example = "KRW")
    private String curUnit;
    
    @Schema(description = "환율유형", example = "User")
    private String exchgRateType;
    
    @Schema(description = "환율", example = "1.0")
    private BigDecimal exchgRate;

    // ==================== Additional Information ====================
    
    @Schema(description = "적요", example = "매출전표")
    private String description;
    
    @Schema(description = "현금흐름코드")
    private String cashFlowCode;
    
    @Schema(description = "사업부", example = "001")
    private String dvs;
    
    @Schema(description = "은행코드")
    private String bankCode;
    
    @Schema(description = "은행계좌")
    private String bankAccount;
    
    @Schema(description = "관리항목2")
    private String accMgmtNbr2;
    
    @Schema(description = "관리항목2 유형")
    private String accMgmtNbr2Type;

    // ==================== Attributes ====================
    
    @Schema(description = "속성1")
    private String attribute1;
    
    @Schema(description = "속성2")
    private String attribute2;
    
    @Schema(description = "속성3")
    private String attribute3;
    
    @Schema(description = "속성4")
    private String attribute4;
    
    @Schema(description = "속성5")
    private String attribute5;
    
    @Schema(description = "속성6")
    private String attribute6;
    
    @Schema(description = "속성7")
    private String attribute7;
    
    @Schema(description = "속성8")
    private String attribute8;
    
    @Schema(description = "속성9")
    private String attribute9;
    
    @Schema(description = "속성10")
    private String attribute10;

    // ==================== Audit Fields ====================
    
    @Schema(description = "생성자")
    private String createdBy;
    
    @Schema(description = "생성일시")
    private LocalDateTime creationDate;
    
    @Schema(description = "최종수정자")
    private String lastUpdatedBy;
    
    @Schema(description = "최종수정일시")
    private LocalDateTime lastUpdateDate;
    
    @Schema(description = "프로그램 ID", example = "W_AR_AB101E0")
    private String programId;
    
    @Schema(description = "터미널 ID", example = "ERPTFT")
    private String terminalId;

    // ==================== Additional Keys ====================
    
    @Schema(description = "EAT 키")
    private Long eatKey;
    
    @Schema(description = "문서 ID")
    private Long docId;
    
    @Schema(description = "애플리케이션 순번")
    private Long appSeq;
}
