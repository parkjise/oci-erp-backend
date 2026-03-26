/*
 * Project : ONERP
 * File Name : GlInterfaceDto.java
 * Description : GL Interface 테이블 DTO (회계전표 인터페이스)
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
 * GL Interface DTO
 * 
 * @description 회계전표 생성을 위한 인터페이스 테이블 DTO
 *              전표 라인별로 INSERT되며, JOB_ID로 그룹핑
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "GL Interface DTO")
public class GlInterfaceDto {

    // ==================== Header Fields (H_) ====================
    
    @Schema(description = "작업 ID (PK)", example = "AR000001234")
    private String jobId;
    
    @Schema(description = "발행사업장 ID", example = "OCI")
    private String hBltOfficeId;
    
    @Schema(description = "발행부서 코드", example = "MSD")
    private String hBltDeptAckSlp;
    
    @Schema(description = "발행일자", example = "2026-01-14")
    private LocalDateTime hBltDateAckSlp;
    
    @Schema(description = "작성부서", example = "003821")
    private String hMakeDept;
    
    @Schema(description = "전표유형", example = "R")
    private String hSlipType;
    
    @Schema(description = "전표출처", example = "R01")
    private String hSlipSrc;
    
    @Schema(description = "조직 ID", example = "MHD")
    private String hOrgId;
    
    @Schema(description = "소스 테이블명", example = "SALE.SASLSMST")
    private String hSourceTable;
    
    @Schema(description = "키 필드명", example = "SLS_MST_ID")
    private String hKeyFieldNames;
    
    @Schema(description = "키 데이터 타입", example = "NUMBER")
    private String hKeyDataType;
    
    @Schema(description = "키 값", example = "123456")
    private String hKeyValue;
    
    @Schema(description = "참조1", example = "123456")
    private String hReference1;
    
    @Schema(description = "통화단위", example = "KRW")
    private String hCurrUnit;
    
    @Schema(description = "헤더 적요", example = "매출전표")
    private String hDescription;

    // ==================== Detail Fields (D_) ====================
    
    @Schema(description = "라인번호", example = "1")
    private Long dLineNumber;
    
    @Schema(description = "전표일자", example = "2026-01-14")
    private LocalDateTime dGlDate;
    
    @Schema(description = "차대구분", example = "D")
    private String dDrCrType;
    
    @Schema(description = "계정코드", example = "1112101")
    private String dAccountCode;
    
    @Schema(description = "금액(원화)", example = "1000000")
    private BigDecimal dAmount;
    
    @Schema(description = "금액(외화)", example = "1000.00")
    private BigDecimal dAmountFr;
    
    @Schema(description = "통화", example = "USD")
    private String dCurr;
    
    @Schema(description = "환율", example = "1200.50")
    private BigDecimal dExchgRate;
    
    @Schema(description = "환율유형", example = "User")
    private String dExRateType;
    
    @Schema(description = "라인 적요", example = "매출채권")
    private String dDescription;
    
    @Schema(description = "사업부", example = "001")
    private String dDvs;
    
    @Schema(description = "책임부서", example = "003821")
    private String dPssnDept;
    
    @Schema(description = "조직 ID", example = "MHD")
    private String dOrgId;
    
    @Schema(description = "관리항목1 유형", example = "03")
    private String dAccMgmtNbr1Type;
    
    @Schema(description = "관리항목1 값", example = "0009505")
    private String dAccMgmtNbr1;
    
    @Schema(description = "관리항목2 유형", example = "10")
    private String dAccMgmtNbr2Type;
    
    @Schema(description = "관리항목2 값", example = "ITEM001")
    private String dAccMgmtNbr2;
    
    @Schema(description = "관리항목3 값", example = "0009505")
    private String dAccMgmtNbr3;
    
    @Schema(description = "계정관련수량", example = "100")
    private BigDecimal dAccRelAmt;
    
    @Schema(description = "세금유형", example = "11")
    private String dTaxType;
    
    @Schema(description = "재화용역그룹코드")
    private String dFinGdsGrpCde;
    
    @Schema(description = "원가코드")
    private String dCstCde;
    
    @Schema(description = "출처테이블", example = "SALE.SASLSMST")
    private String dFromSource;
    
    @Schema(description = "출처 ID", example = "123456")
    private Long dSourceId;

    // ==================== Common Fields ====================
    
    @Schema(description = "상태", example = "NEW")
    private String status;
    
    @Schema(description = "사용자 ID")
    private String userId;
    
    @Schema(description = "생성일시")
    private LocalDateTime dateCreated;
    
    @Schema(description = "프로그램 ID", example = "W_AR_AB101E0")
    private String programId;
    
    @Schema(description = "터미널 ID", example = "ERPTFT")
    private String terminalId;
}
