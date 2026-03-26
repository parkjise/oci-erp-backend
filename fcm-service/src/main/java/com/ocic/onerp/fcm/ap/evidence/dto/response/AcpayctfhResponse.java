package com.ocic.onerp.fcm.ap.evidence.dto.response;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * ACCO.ACPAYCTFH 테이블 정보 응답 DTO
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AcpayctfhResponse {
    /** 지결회사 */
    private String mkOfficeId;
    /** 지결부서 */
    private String mkDeptPayCertf;
    /** 지결년월 */
    private String mkDatePayCertf;
    /** 지결번호 */
    private BigDecimal serPayCertf;
    /** 사업부 */
    private String dvs;
    /** 신청인 */
    private String reqPer;
    /** 지급예정일 */
    private LocalDate payHopeDate;
    /** 지급예정만기일 */
    private String payHopeMatuDate;
    /** 지결유형(1:Invoice, 2:Prepayment) */
    private String payHopeMthd;
    /** 지급방법(01.현금,02.이체,03.어음,04.상계..) */
    private String cstPayMthd;
    /** 지급결의종류 */
    private String payRslnKind;
    /** 거래처비고 */
    private String remVndr;
    /** 매입거래처 */
    private String custno;
    /** 카드번호 */
    private String mgmtNbr;
    /** 환율 */
    private BigDecimal exchgRate;
    /** 계정코드 */
    private String accCode;
    /** 자금승인일자 */
    private LocalDate fundAckDate;
    /** 현금승인금액 */
    private BigDecimal cashAckAmt;
    /** 수표승인금액 */
    private BigDecimal chkgAckAmt;
    /** 어음승인금액 */
    private BigDecimal billAckAmt;
    /** 외화승인금액 */
    private BigDecimal frgncAckAmt;
    /** 자금집행일자 */
    private String fundEnfcmDate;
    /** 현금집행금액 */
    private BigDecimal cashEnfcmAmt;
    /** 수표집행금액 */
    private BigDecimal chkgEnfcmAmt;
    /** 어음집행금액 */
    private BigDecimal billEnfcmAmt;
    /** 외화집행금액 */
    private BigDecimal frgncEnfcmAmt;
    /** 공급처의 Invoice_No */
    private String chkNbr;
    /** 비고 */
    private String noteNbr;
    /** 신청금액(원화) */
    private BigDecimal reqAmt;
    /** 송금수수료 */
    private BigDecimal rmtncComis;
    /** 화폐단위 */
    private String currUnit;
    /** 신청금액(외화) */
    private BigDecimal frgnCurrAmt;
    /** 이체원천(E02:수입부대비용, E99:매입부가세스크래핑) */
    private String payCertExptnSrc;
    /** 지급처부서 */
    private String paySiteDept;
    /** 매칭옵션 */
    private String vndrDept;
    /** 공정코드 */
    private String costCode;
    /** 품목코드 */
    private String itemCode;
    /** 현금흐름코드 */
    private String cashFlowCode;
    /** 어음지급이체일자 */
    private LocalDate notePayTrsDate;
    /** 실제일자 */
    private LocalDate actDate;
    /** 지결승인일자 */
    private LocalDate payCertfAckDate;
    /** 환급전표승인일자 */
    private LocalDate rfundSlpAckDate;
    /** 기초자료('Y') */
    private String brchMatrl;
    /** 기초자료체크일자 */
    private String chkDateMatrl;
    /** 기초자료체크번호 */
    private BigDecimal chkNbrMatrl;
    /** GL전표회사 */
    private String bltOfficeId;
    /** GL전표부서 */
    private String bltDeptAckSlp;
    /** GL전표일자 */
    private String bltDateAckSlp;
    /** GL전표번호 */
    private BigDecimal serAckSlp;
    /** 환급회사 */
    private String bltOfficeIdRfnd;
    /** 환급부서 */
    private String bltDeptRfndSlp;
    /** 환급일자 */
    private String bltDateRfndSlp;
    /** 환급번호 */
    private BigDecimal serRfndSlp;
    /** 선급정산지결회사 */
    private String bltOfficeIdTrr;
    /** 선급정산지결부서 */
    private String bltDeptTrrSlp;
    /** 선급정산지결일자 */
    private String bltDateTrrSlp;
    /** 선급정산지결번호 */
    private BigDecimal serTrrSlp;
    /** 지불요청유형 */
    private String cstPayReqType;
    /** 지불생성여부 */
    private String cstPayCreaYn;
    /** 사업장 */
    private String orgId;
    /** 작성인 */
    private String makeUserId;
    /** 생성자 */
    private String userId;
    /** 생성일시 */
    private LocalDateTime wrkDate;
    /** 환율타입 */
    private String exchangeRateType;
    /** 전표번호 */
    private String slipNumber;
    /** 환율 */
    private BigDecimal exchangeRate;
    /** 총지급액(원화) */
    private BigDecimal paidAmount;
    /** 총지급액(외화) */
    private BigDecimal paidFrgnAmount;
    /** 최종지급일 */
    private LocalDate paidDate;
    /** 적요 */
    private String description;
    /** 선급정산금액(원화) */
    private BigDecimal appliedAmount;
    /** 선급정산금액(외화) */
    private BigDecimal appliedFrgnAmount;
    /** 부가세코드 */
    private String taxCode;
    /** Payment Terms */
    private String paymentTerms;
    /** Invoice NO */
    private String invoiceNo;
    /** 세금번호 */
    private String taxNo;
    /** 메모 */
    private String taxRemark;
    /** 원천세관련 전표번호 */
    private String contractNo;
    /** 문서유형 */
    private String docType;
    /** 문서번호 */
    private String docNumber;
    /** 전표일자 */
    private LocalDate glDate;
    /** 선급금정산완료여부 */
    private String prepayComplete;
    /** 관리번호2 타입 */
    private String accMgmtNbr2Type;
    /** 관리번호2 Value */
    private String accMgmtNbr2;
    /** 마감결산일자 */
    private String closeCalDate;
    /** 지결상태 */
    private String status;
    /** 그룹웨어연결Seq */
    private BigDecimal appSeq;
    /** 지급거래처 */
    private String payCusCde;
    /** 귀속부서 */
    private String pssnDept;
    /** Invoive ID */
    private BigDecimal invoiceId;
    /** 캔슬여부 */
    private String attribute1;
    /** 작성자의 부서코드 */
    private String attribute2;
    private String attribute3;
    private String attribute4;
    private String attribute5;
    private String attribute6;
    private String attribute7;
    private String attribute8;
    private String attribute9;
    private String attribute10;
    /** 생성자ID */
    private String createdBy;
    /** 생성일자 */
    private LocalDateTime creationDate;
    /** 최종변경자ID */
    private String lastUpdatedBy;
    /** 최종변경일자 */
    private LocalDateTime lastUpdateDate;
    /** 프로그램ID */
    private String programId;
    /** 작업자IP */
    private String terminalId;
    /** 첨부파일 key */
    private BigDecimal eatKey;
    /** 전자결재 key */
    private BigDecimal docId;
    /** 환율일자 */
    private LocalDate exchangeDate;
    private BigDecimal eatKey2;
    private BigDecimal docId2;
    /** 지결취소일자 */
    private LocalDate cancelDate;
    /** 지결취소환율일자 */
    private LocalDate cancelExDate;
    /** 지결취소환율타입 */
    private String cancelExType;
    /** 지결취소환율 */
    private BigDecimal cancelExRate;
    /** 지결취소 Invoice ID */
    private BigDecimal cancelInvoiceId;
    /** 지결취소 Invoice No. */
    private String cancelInvoiceNo;
    /** GL전표번호ID */
    private BigDecimal accSlpId;
}
