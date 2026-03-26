/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseRegistDetailResponse.java (fcm-service)
 * 설명        : 지출결의 등록 상세 응답 DTO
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
@Schema(description = "지출결의 등록 상세 응답 DTO")
public class ExpenseRegistDetailResponse {
    @Schema(description = "송장 ID")
    private String invoiceId;

    @Schema(description = "송장 라인 ID")
    private String invoiceLineId;

    @Schema(description = "사업장 ID")
    private String mkOfficeId;

    @Schema(description = "작성부서")
    private String mkDeptPayCertf;

    @Schema(description = "작성일자")
    private String mkDatePayCertf;

    @Schema(description = "일련번호")
    private String serPayCertf;

    @Schema(description = "순번")
    private Integer seqPayCertf;

    @Schema(description = "차대구분")
    private String drCrType;

    @Schema(description = "옵션번호")
    private String optNum;

    @Schema(description = "계정코드")
    private String accCode;

    @Schema(description = "계정명")
    private String accName;

    @Schema(description = "예산코드")
    private String bdgtCode;

    @Schema(description = "발생금액")
    private BigDecimal occurAmt;

    @Schema(description = "외화금액")
    private BigDecimal frgnCurrAmt;

    @Schema(description = "적요")
    private String rem;

    @Schema(description = "사업부")
    private String dvs;

    @Schema(description = "귀속부서")
    private String pssnDept;

    @Schema(description = "귀속부서명")
    private String pssnDeptTxt;

    @Schema(description = "관리항목1유형")
    private String accMgmtNbr1Type;

    @Schema(description = "관리항목1유형명")
    private String mgmtNbr1TypeNme;

    @Schema(description = "관리항목1")
    private String accMgmtNbr1;

    @Schema(description = "관리항목1명")
    private String accMgmtNbr1Nme;

    @Schema(description = "관리항목2유형")
    private String accMgmtNbr2Type;

    @Schema(description = "관리항목2유형명")
    private String mgmtNbr2TypeNme;

    @Schema(description = "관리항목2")
    private String accMgmtNbr2;

    @Schema(description = "관리항목2명")
    private String accMgmtNbr2Nme;

    @Schema(description = "관리항목3유형")
    private String accMgmtNbr3Type;

    @Schema(description = "관리항목3")
    private String accMgmtNbr3;

    @Schema(description = "자금수지코드")
    private String fundIcmExpnCode;

    @Schema(description = "관련회사코드")
    private String relCoCode;

    @Schema(description = "발생일자")
    private String occurDate;

    @Schema(description = "만기일자")
    private String maturDate;

    @Schema(description = "단위")
    private String unit;

    @Schema(description = "환율")
    private BigDecimal exchgRate;

    @Schema(description = "계정관련금액")
    private BigDecimal accRelAmt;

    @Schema(description = "부가세원천세유형")
    private String vatWthTaxType;

    @Schema(description = "세무거래처")
    private String taxAffrVndr;

    @Schema(description = "접대비여부")
    private String entExpnYn;

    @Schema(description = "접대유형")
    private String entType;

    @Schema(description = "예산통제여부")
    private String bdgtLimitYn;

    @Schema(description = "원가코드")
    private String costCode;

    @Schema(description = "원가코드명")
    private String costCodeName;

    @Schema(description = "원가코드텍스트")
    private String cstCdeTxt;

    @Schema(description = "품목군코드")
    private String finGdsGrpCode;

    @Schema(description = "그룹명(품목군)")
    private String grpName;

    @Schema(description = "품목군명")
    private String finGdsGrpName;

    @Schema(description = "희망만기일")
    private String hopeMaturDate;

    @Schema(description = "현금흐름코드")
    private String cashFlowCode;

    @Schema(description = "이체부서")
    private String trReDept;

    @Schema(description = "이체일자")
    private String trReDate;

    @Schema(description = "승인사업장")
    private String bltOfficeId;

    @Schema(description = "승인부서")
    private String bltDeptAckSlp;

    @Schema(description = "승인일자")
    private String bltDateAckSlp;

    @Schema(description = "승인번호")
    private String serAckSlp;

    @Schema(description = "승인순번")
    private Integer seqAckSlp;

    @Schema(description = "환불사업장")
    private String bltOfficeIdRfnd;

    @Schema(description = "환불부서")
    private String bltDeptRfndSlp;

    @Schema(description = "환불일자")
    private String bltDateRfndSlp;

    @Schema(description = "환불번호")
    private String serRfndSlp;

    @Schema(description = "환불순번")
    private Integer seqRfndSlp;

    @Schema(description = "이관사업장")
    private String bltOfficeIdTrr;

    @Schema(description = "이관부서")
    private String bltDeptTrrSlp;

    @Schema(description = "이관일자")
    private String bltDateTrrSlp;

    @Schema(description = "이관번호")
    private String serTrrSlp;

    @Schema(description = "이관순번")
    private Integer seqTrrSlp;

    @Schema(description = "관리조직")
    private String orgId;

    @Schema(description = "지급처조직(사업부)")
    private String pOrg;

    @Schema(description = "세무조직ID")
    private String taxOrgId;

    @Schema(description = "작성자ID")
    private String makeUserId;

    @Schema(description = "사용자ID")
    private String userId;

    @Schema(description = "작업일자")
    private String wrkDate;

    @Schema(description = "계정관리항목1옵션")
    private String acctAccMgmtNbr1Opt;

    @Schema(description = "계정관리항목1유형(계정)")
    private String acctAccMgmtNbr1Type;

    @Schema(description = "계정관리항목2옵션")
    private String acctAccMgmtNbr2Opt;

    @Schema(description = "계정관리항목2유형(계정)")
    private String acctAccMgmtNbr2Type;

    @Schema(description = "참조옵션")
    private String acctRefOpt;

    @Schema(description = "참조유형")
    private String acctRefType;

    @Schema(description = "환율옵션")
    private String acctExchgRateOpt;

    @Schema(description = "환율유형(계정)")
    private String acctExchgRateType;

    @Schema(description = "단위옵션")
    private String acctUnitOpt;

    @Schema(description = "단위유형(계정)")
    private String acctUnitType;

    @Schema(description = "발생일자옵션")
    private String acctOccurDateOpt;

    @Schema(description = "만기일자옵션")
    private String acctMaturDateOpt;

    @Schema(description = "품목군옵션")
    private String acctFinGdsGrpOpt;

    @Schema(description = "귀속부서여부")
    private String acctPssnDeptYn;

    @Schema(description = "원가코드옵션")
    private String acctCstCdeOpt;

    @Schema(description = "접대항목여부")
    private String acctEntItemYn;

    @Schema(description = "예산통제유형")
    private String acctBdgtCntlType;

    @Schema(description = "보호여부")
    private String protectYn;

    @Schema(description = "세무여부")
    private String taxYn;

    @Schema(description = "접대여부")
    private String entYn;

    @Schema(description = "계정상세여부")
    private String accDtlYn;

    @Schema(description = "부가세여부")
    private String vatYn;

    @Schema(description = "원화여부")
    private String wonYn;

    @Schema(description = "이체부가세여부")
    private String trsVatYn;

    @Schema(description = "수입코드")
    private String inCode;

    @Schema(description = "수입전표")
    private String inSlip;

    @Schema(description = "수입일자")
    private String inDate;

    @Schema(description = "수입번호")
    private String inNo;

    @Schema(description = "수입순번")
    private Integer inSeq;

    @Schema(description = "부가세유형(코드)")
    private String taxType;

    @Schema(description = "부가세명")
    private String taxName;

    @Schema(description = "부가세액")
    private BigDecimal taxAmt;

    @Schema(description = "송장수량")
    private BigDecimal invoiceQty;

    @Schema(description = "PO번호")
    private String kpoNo;

    @Schema(description = "PO순번")
    private Integer kpoOseq;

    @Schema(description = "고정자산여부")
    private String assetYn;

    @Schema(description = "단가")
    private BigDecimal invoicePrice;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "발생금액체크")
    private BigDecimal occurAmtChk;

    @Schema(description = "외화금액체크")
    private BigDecimal frgnCurrAmtChk;

    @Schema(description = "프로젝트코드")
    private String projectCode;

    @Schema(description = "프로젝트명")
    private String projectName;

    @Schema(description = "통화")
    private String currUnit;

    @Schema(description = "지출헤더ID")
    private String expenseHeaderId;

    @Schema(description = "CC인터페이스ID")
    private String ccInterfaceId;

    @Schema(description = "관련계정코드")
    private String relAccCde;

    @Schema(description = "거래요청통화")
    private String eCurr;

    @Schema(description = "통화포맷")
    private String eCurrFormat;

    @Schema(description = "통화소수점")
    private Integer eCurrDeci;

    @Schema(description = "통화환산율")
    private BigDecimal eCurrConvRate;

    @Schema(description = "기준통화")
    private String gCurr;

    @Schema(description = "기준통화소수점")
    private Integer gCurrDeci;

    @Schema(description = "기준통화포맷")
    private String gCurrFormat;

    @Schema(description = "품목코드")
    private String itemCode;

    @Schema(description = "품목명")
    private String itemName;

    @Schema(description = "선급금액KR")
    private BigDecimal prepaidAmtKr;

    @Schema(description = "헤더환율")
    private BigDecimal exRateH;

    @Schema(description = "채널1")
    private String channel1;

    @Schema(description = "채널2")
    private String channel2;

    @Schema(description = "채널3")
    private String channel3;

    @Schema(description = "품목대분류")
    private String itemSegment1;

    @Schema(description = "품목중분류")
    private String itemSegment2;

    @Schema(description = "품목소분류")
    private String itemSegment3;

    @Schema(description = "FA인터페이스여부")
    private String faInterface;

    @Schema(description = "FA인터페이스ID")
    private String faInterfaceId;

    @Schema(description = "부가세발생액")
    private BigDecimal vatOccurAmt;

    @Schema(description = "이자율")
    private BigDecimal intRate;

    @Schema(description = "지출증빙")
    private String expEvd;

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

    @Schema(description = "결재상태")
    private String appStatus;

    @Schema(description = "부가세연결여부")
    private String vatApply;

    @Schema(description = "상위조직ID")
    private String parentOrg;

    @Schema(description = "속성1(취소여부)")
    private String attribute1;

    @Schema(description = "속성2(배부기준)")
    private String attribute2;

    @Schema(description = "속성3")
    private String attribute3;

    @Schema(description = "속성4")
    private String attribute4;

    @Schema(description = "속성5")
    private String attribute5;

    @Schema(description = "속성8")
    private String attribute8;

    @Schema(description = "속성9")
    private String attribute9;

    @Schema(description = "속성10")
    private String attribute10;

    @Schema(description = "비공제여부")
    private String nonDeduct;

    @Schema(description = "정산금액")
    private BigDecimal appliedAmt;

    @Schema(description = "정산외화금액")
    private BigDecimal appliedFrgnAmt;

    @Schema(description = "선급비용여부")
    private String prepaidExp;

    @Schema(description = "행 상태 (C:생성, U:수정, D:삭제, E:연동해제)")
    private String rowStatus;

    // 이하는 구시스템 데이터 호환용 또는 추가 필드 (필요시 제거 가능)
    @Schema(description = "적요2")
    private String storeName;

    @Schema(description = "적요3")
    private String storeBizNo;

    @Schema(description = "적요4")
    private String bizType;

    @Schema(description = "미사용더미")
    private String dummy;
}
