/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseRegistHderResponse.java (fcm-service)
 * 설명        : 지출결의 등록 헤더 응답 DTO
 * 변경이력    :
 * - 2026.01.21 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.response;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "지출결의 등록 헤더 응답 DTO")
public class ExpenseRegistHderResponse {
    @Schema(description = "송장 ID")
    private String invoiceId;

    @Schema(description = "사업장 ID")
    private String mkOfficeId;

    @Schema(description = "작성부서")
    private String mkDeptPayCertf;

    @Schema(description = "작성일자")
    private String mkDatePayCertf;

    @Schema(description = "일련번호")
    private String serPayCertf;

    @Schema(description = "사업부")
    private String dvs;

    @Schema(description = "신청인")
    private String reqPer;

    @Schema(description = "신청부서명")
    private String repDeptName;

    @Schema(description = "신청인명")
    private String reqPerTxt;

    @Schema(description = "지급희망일")
    private String payHopeDate;

    @Schema(description = "지급희망만기일")
    private String payHopeMatuDate;

    @Schema(description = "지급희망방법")
    private String payHopeMthd;

    @Schema(description = "지결방법")
    private String cstPayMthd;

    @Schema(description = "지결방법명")
    private String cstPayMthdName;

    @Schema(description = "예외원천승인여부")
    private String exptnSrcApproveYn;

    @Schema(description = "예외원천수정여부")
    private String exptnSrcEditYn;

    @Schema(description = "예외원천삭제여부")
    private String exptnSrcDeleteYn;

    @Schema(description = "지급결의종류")
    private String payRslnKind;

    @Schema(description = "비고거래처")
    private String remVndr;

    @Schema(description = "거래처번호")
    private String custNo;

    @Schema(description = "거래처명")
    private String custName;

    @Schema(description = "사업자등록번호")
    private String binNo;

    @Schema(description = "관리번호")
    private String mgmtNbr;

    @Schema(description = "환율(EXCHG)")
    private BigDecimal exchgRate;

    @Schema(description = "환율유형")
    private String exchangeRateType;

    @Schema(description = "환율(EXCHANGE)")
    private BigDecimal exchangeRate;

    @Schema(description = "환율일자")
    private String exchangeDate;

    @Schema(description = "계정코드")
    private String accCode;

    @Schema(description = "자금승인일자")
    private String fundAckDate;

    @Schema(description = "현금승인금액")
    private BigDecimal cashAckAmt;

    @Schema(description = "수표승인금액")
    private BigDecimal chkgAckAmt;

    @Schema(description = "어음승인금액")
    private BigDecimal billAckAmt;

    @Schema(description = "외화승인금액")
    private BigDecimal frgncAckAmt;

    @Schema(description = "자금집행일자")
    private String fundEnfcmDate;

    @Schema(description = "현금집행금액")
    private BigDecimal cashEnfcmAmt;

    @Schema(description = "수표집행금액")
    private BigDecimal chkgEnfcmAmt;

    @Schema(description = "어음집행금액")
    private BigDecimal billEnfcmAmt;

    @Schema(description = "외화집행금액")
    private BigDecimal frgncEnfcmAmt;

    @Schema(description = "수표번호")
    private String chkNbr;

    @Schema(description = "어음번호")
    private String noteNbr;

    @Schema(description = "신청금액")
    private BigDecimal reqAmt;

    @Schema(description = "송금수수료")
    private BigDecimal rmtncComis;

    @Schema(description = "통화")
    private String currUnit;

    @Schema(description = "환율일자(rateDate)")
    private String rateDate;

    @Schema(description = "외화금액")
    private BigDecimal frgnCurrAmt;

    @Schema(description = "지급증빙예외원천")
    private String payCertExptnSrc;

    @Schema(description = "지급지점부서")
    private String paySiteDept;

    @Schema(description = "거래처부서")
    private String vndrDept;

    @Schema(description = "원가코드")
    private String costCode;

    @Schema(description = "품목코드")
    private String itemCode;

    @Schema(description = "현금흐름코드")
    private String cashFlowCode;

    @Schema(description = "어음지급양도일자")
    private String notePayTrsDate;

    @Schema(description = "실제일자")
    private String actDate;

    @Schema(description = "지급증빙승인일자")
    private String payCertfAckDate;

    @Schema(description = "환불전표승인일자")
    private String rfundSlpAckDate;

    @Schema(description = "지점자재")
    private String brchMatrl;

    @Schema(description = "수표일자자재")
    private String chkDateMatrl;

    @Schema(description = "수표번호자재")
    private String chkNbrMatrl;

    @Schema(description = "승인사업장")
    private String bltOfficeId;

    @Schema(description = "승인부서")
    private String bltDeptAckSlp;

    @Schema(description = "승인일자")
    private String bltDateAckSlp;

    @Schema(description = "승인번호")
    private String serAckSlp;

    @Schema(description = "환불사업장")
    private String bltOfficeIdRfnd;

    @Schema(description = "환불부서")
    private String bltDeptRfndSlp;

    @Schema(description = "환불일자")
    private String bltDateRfndSlp;

    @Schema(description = "환불번호")
    private String serRfndSlp;

    @Schema(description = "이관사업장")
    private String bltOfficeIdTrr;

    @Schema(description = "이관부서")
    private String bltDeptTrrSlp;

    @Schema(description = "이관일자")
    private String bltDateTrrSlp;

    @Schema(description = "이관번호")
    private String serTrrSlp;

    @Schema(description = "지급요청유형")
    private String cstPayReqType;

    @Schema(description = "지급생성여부")
    private String cstPayCreaYn;

    @Schema(description = "관리조직ID")
    private String orgId;

    @Schema(description = "작성자ID")
    private String makeUserId;

    @Schema(description = "사용자ID")
    private String userId;

    @Schema(description = "작업일자")
    private String wrkDate;

    @Schema(description = "품목코드텍스트")
    private String itemCdeTxt;

    @Schema(description = "현금흐름코드텍스트")
    private String cashFlowCdeTxt;

    @Schema(description = "회사ID(거래처)")
    private String coId;

    @Schema(description = "부가세번호(taxNo)")
    private String taxNo;

    @Schema(description = "지결구분(지급주기)")
    private String payTerm;

    @Schema(description = "차대구분")
    private String drCrType;

    @Schema(description = "지급합계금액")
    private BigDecimal cPaidAmountSum;

    @Schema(description = "지급일자")
    private String paidDate;

    @Schema(description = "적요")
    private String description;

    @Schema(description = "계정명")
    private String accName;

    @Schema(description = "카드소지자명")
    private String mbrName;

    @Schema(description = "부가세코드")
    private String taxCode;

    @Schema(description = "결제조건")
    private String paymentTerms;

    @Schema(description = "지결번호")
    private String invoiceNo;

    @Schema(description = "부가세번호(taxNo2)")
    private String taxNo2;

    @Schema(description = "부가세적요")
    private String taxRemark;

    @Schema(description = "계약번호")
    private String contractNo;

    @Schema(description = "문서유형")
    private String docType;

    @Schema(description = "문서번호")
    private String docNumber;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "부가세계정")
    private String taxAccount;

    @Schema(description = "회계전표번호")
    private String glSlipNo;

    @Schema(description = "부가세명")
    private String taxName;

    @Schema(description = "부가세율")
    private BigDecimal taxRate;

    @Schema(description = "상태")
    private String status;

    @Schema(description = "상태명")
    private String statusName;

    @Schema(description = "결재일련번호")
    private String appSeq;

    @Schema(description = "상태여부(SEGMENT5)")
    private String statusYn;

    @Schema(description = "관리항목1유형명")
    private String mgmtNbr1TypeNme;

    @Schema(description = "관리항목1유형")
    private String accMgmtNbr1Type;

    @Schema(description = "관리항목1명")
    private String accMgmtNbr1Nme;

    @Schema(description = "지급처코드")
    private String payCusCde;

    @Schema(description = "지급처사업자번호")
    private String payCustRegtno;

    @Schema(description = "지급처명")
    private String payCustNme;

    @Schema(description = "지급번호")
    private String paySlipNo;

    @Schema(description = "관계사용자여부")
    private String relCusYn;

    @Schema(description = "불공제여부")
    private String nonDeduct;

    @Schema(description = "전자여부")
    private String elecYn;

    @Schema(description = "신용카드코드")
    private String creditCardCode;

    @Schema(description = "선급정산금액")
    private BigDecimal appliedAmount;

    @Schema(description = "선급정산외화금액")
    private BigDecimal appliedFrgnAmount;

    @Schema(description = "귀속부서")
    private String pssnDept;

    @Schema(description = "귀속부서명")
    private String pssnDeptname;

    @Schema(description = "미승인취소가능여부")
    private String unapprovePossible;

    @Schema(description = "통화포맷")
    private String eCurrFormat;

    @Schema(description = "통화소수점")
    private Integer eCurrDeci;

    @Schema(description = "기준통화")
    private String gCurr;

    @Schema(description = "기준통화소수점")
    private Integer gCurrDeci;

    @Schema(description = "기준통화포맷")
    private String gCurrFormat;

    @Schema(description = "결재상태")
    private String appStatus;

    @Schema(description = "결재상태명")
    private String appStatusName;

    @Schema(description = "법인카드보안")
    private String cocardSecurity;

    @Schema(description = "부가세조직ID")
    private String vatOrgId;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성일자")
    private String creationDate;

    @Schema(description = "최종수정자")
    private String lastUpdatedBy;

    @Schema(description = "최종수정일자")
    private String lastUpdateDate;

    @Schema(description = "프로그램ID")
    private String programId;

    @Schema(description = "단말기ID")
    private String terminalId;

    @Schema(description = "EAT KEY")
    private String eatKey;

    @Schema(description = "문서 ID")
    private String docId;

    @Schema(description = "EDIM상태")
    private String edimStatus;

    @Schema(description = "EDIM상태명")
    private String edimStatusName;

    @Schema(description = "결제조건구분")
    private String termsGubun;

    @Schema(description = "카드소지자")
    private String depositer;

    @Schema(description = "회계전표 ID")
    private String accSlpId;

    @Schema(description = "예외대상")
    private String exptnTgt;

    @Schema(description = "취소여부")
    private String canceledYn;

    @Schema(description = "취소일자")
    private String cancelDate;

    @Schema(description = "취소환율일자")
    private String cancelExDate;

    @Schema(description = "취소환율유형")
    private String cancelExType;

    @Schema(description = "취소환율")
    private BigDecimal cancelExRate;

    @Schema(description = "취소지결ID")
    private String cancelInvoiceId;

    @Schema(description = "취소지결번호")
    private String cancelInvoiceNo;

    @Schema(description = "속성1")
    private String attribute1;

    @Schema(description = "속성2")
    private String attribute2;

    @Schema(description = "취소속성")
    private String canceledAttr;

    @Schema(description = "청구거래처")
    private String billToCust;

    @Schema(description = "행 상태 (C=생성, U=수정, D=삭제, E=연동해제)")
    private String rowStatus;
}
