/*
 * Project : ONERP
 * File Name : AcackslpdDto.java
 * Description : 회계전표 라인 DTO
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
 * 회계전표 라인 DTO (ACCT.ACACKSLPD)
 * 
 * @description 회계전표 라인 정보를 담는 DTO (차변/대변 각 라인별)
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "회계전표 라인 DTO")
public class AcackslpdDto {

    // ==================== Primary Key ====================
    
    @Schema(description = "발행사업장 ID (PK)", example = "OCI")
    private String bltOfficeId;
    
    @Schema(description = "발행부서 코드 (PK)", example = "MSD")
    private String bltDeptAckSlp;
    
    @Schema(description = "발행일자 (PK)", example = "20260114")
    private String bltDateAckSlp;
    
    @Schema(description = "일련번호 (PK)", example = "1")
    private Long serAckSlp;
    
    @Schema(description = "순번 (PK)", example = "1")
    private Long seqAckSlp;

    // ==================== Foreign Key ====================
    
    @Schema(description = "전표 헤더 ID (FK)", example = "123456")
    private Long slpHeaderId;

    // ==================== Line Fields ====================
    
    @Schema(description = "차대구분", example = "D", allowableValues = {"D", "C"})
    private String drCrType;
    
    @Schema(description = "작성부서", example = "003821")
    private String makeDept;
    
    @Schema(description = "전표유형", example = "R")
    private String slipType;
    
    @Schema(description = "계정코드", example = "1112101")
    private String accCode;
    
    @Schema(description = "예산코드")
    private String bdgtCode;
    
    @Schema(description = "발생금액(원화)", example = "1000000")
    private BigDecimal occurAmt;
    
    @Schema(description = "발생금액(외화)", example = "1000.00")
    private BigDecimal occurAmtFr;
    
    @Schema(description = "통화", example = "USD")
    private String curr;
    
    @Schema(description = "환율", example = "1200.50")
    private BigDecimal exchgRate;
    
    @Schema(description = "환율유형", example = "User")
    private String exRateType;
    
    @Schema(description = "적요", example = "매출채권")
    private String rem;
    
    @Schema(description = "사업부", example = "001")
    private String dvs;
    
    @Schema(description = "책임부서", example = "003821")
    private String pssnDept;
    
    @Schema(description = "조직 ID", example = "MHD")
    private String orgId;
    
    @Schema(description = "예외대상")
    private String exptnTgt;
    
    @Schema(description = "전표예외출처")
    private String slipExptnSrc;

    // ==================== Account Management ====================
    
    @Schema(description = "관리항목1 유형", example = "03")
    private String accMgmtNbr1Type;
    
    @Schema(description = "관리항목1 값", example = "0009505")
    private String accMgmtNbr1;
    
    @Schema(description = "관리항목2 유형", example = "10")
    private String accMgmtNbr2Type;
    
    @Schema(description = "관리항목2 값", example = "ITEM001")
    private String accMgmtNbr2;
    
    @Schema(description = "관리항목3 유형")
    private String accMgmtNbr3Type;
    
    @Schema(description = "관리항목3 값", example = "0009505")
    private String accMgmtNbr3;

    // ==================== Additional Fields ====================
    
    @Schema(description = "자금수지비용코드")
    private String fundIcmExpnCde;
    
    @Schema(description = "발생일자")
    private String occurDate;
    
    @Schema(description = "만기일자")
    private String maturDate;
    
    @Schema(description = "단위")
    private String unit;
    
    @Schema(description = "계정관련수량", example = "100")
    private BigDecimal accRelAmt;
    
    @Schema(description = "부가세원천징수유형")
    private String vatWthTaxType;
    
    @Schema(description = "접대비여부")
    private String entExpnYn;
    
    @Schema(description = "원가포함여부")
    private String cstInclsYn;
    
    @Schema(description = "원가코드")
    private String costCode;
    
    @Schema(description = "재화용역그룹코드")
    private String finGdsGrpCode;
    
    @Schema(description = "현금흐름코드")
    private String cashFlowCode;
    
    @Schema(description = "대체수취부서")
    private String trReDept;
    
    @Schema(description = "대체수취유형")
    private String trReType;
    
    @Schema(description = "전송여부")
    private String sendYn;

    // ==================== Transfer Information ====================
    
    @Schema(description = "대체발행사업장 ID")
    private String bltOfficeIdTrr;
    
    @Schema(description = "대체발행부서")
    private String bltDeptTrrSlp;
    
    @Schema(description = "대체발행일자")
    private String bltDateTrrSlp;
    
    @Schema(description = "대체일련번호")
    private Long serTrrSlp;
    
    @Schema(description = "대체순번")
    private Long seqTrrSlp;

    // ==================== Certification Information ====================
    
    @Schema(description = "증빙사업장 ID")
    private String mkOfficeId;
    
    @Schema(description = "증빙부서")
    private String mkDeptActCertf;
    
    @Schema(description = "증빙일자")
    private String mkDateActCertf;
    
    @Schema(description = "증빙일련번호")
    private Long serActCertf;
    
    @Schema(description = "증빙순번")
    private Long seqActCertf;

    // ==================== Fixed Asset ====================
    
    @Schema(description = "고정자산등록여부")
    private String fixAssRgstYn;

    // ==================== Common Fields ====================
    
    @Schema(description = "사용자 ID")
    private String userId;
    
    @Schema(description = "작업일자")
    private String wrkDate;
    
    @Schema(description = "승인순번")
    private Long ackSeq;
    
    @Schema(description = "지급적용순번")
    private Long paymentApplySeq;

    // ==================== Source Information ====================
    
    @Schema(description = "출처테이블", example = "SALE.SASLSMST")
    private String fromSource;
    
    @Schema(description = "출처 ID", example = "123456")
    private Long sourceId;

    // ==================== Project & Purchase ====================
    
    @Schema(description = "프로젝트 코드")
    private String projectCode;
    
    @Schema(description = "구매구분")
    private String poGubun;
    
    @Schema(description = "입력시트 ID")
    private Long inputSheetId;
    
    @Schema(description = "구매발주 ID")
    private Long purkpoId;

    // ==================== Channel Information ====================
    
    @Schema(description = "채널1")
    private String channel1;
    
    @Schema(description = "채널2")
    private String channel2;
    
    @Schema(description = "채널3")
    private String channel3;

    // ==================== Item Information ====================
    
    @Schema(description = "품목코드")
    private String itemCode;
    
    @Schema(description = "수량", example = "100")
    private BigDecimal quantity;
    
    @Schema(description = "품목세그먼트1")
    private String itemSegment1;
    
    @Schema(description = "품목세그먼트2")
    private String itemSegment2;
    
    @Schema(description = "품목세그먼트3")
    private String itemSegment3;

    // ==================== Tax Information ====================
    
    @Schema(description = "세금유형", example = "11")
    private String taxType;
    
    @Schema(description = "이자율")
    private BigDecimal intRate;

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
}
