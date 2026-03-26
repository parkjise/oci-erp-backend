package com.ocic.onerp.fcm.ap.expense.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "지출결의 상세 조회 응답 DTO")
public class ExpenseDetailsResponse {
    /** 지결구분 */
    @Schema(description = "지결구분")
    private String payHopeMethod;

    /** 회계일자 */
    @Schema(description = "회계일자")
    private String hGlDate;

    /** 거래처 */
    @Schema(description = "거래처")
    private String custName;

    /** 사업자등록번호 */
    @Schema(description = "사업자등록번호")
    private String regtNo;

    /** Invoice 번호 */
    @Schema(description = "Invoice 번호")
    private String apKey;

    /** 통화 */
    @Schema(description = "통화")
    private String currUnit;

    /** 대변원화금액 */
    @Schema(description = "대변원화금액")
    private BigDecimal reqAmount;

    /** 대변외화금액 */
    @Schema(description = "대변외화금액")
    private BigDecimal crForeignCurrAmount;

    /** 대변계정 */
    @Schema(description = "대변계정")
    private String crAccCode;

    /** 대변계정명 */
    @Schema(description = "대변계정명")
    private String crAccName;

    /** 대변시산사업장 */
    @Schema(description = "대변시산사업장")
    private String crDvsName;

    /** 대변적요 */
    @Schema(description = "대변적요")
    private String description;

    /** 환율유형 */
    @Schema(description = "환율유형")
    private String crExRateType;

    /** 환율 */
    @Schema(description = "환율")
    private BigDecimal crExRate;

    /** 지급예정일 */
    @Schema(description = "지급예정일")
    private String payHopeDate;

    /** 지급방법 */
    @Schema(description = "지급방법")
    private String costPayMethod;

    /** 부서명 */
    @Schema(description = "부서명")
    private String mkDeptName;

    /** 신청인 */
    @Schema(description = "신청인")
    private String reqPerName;

    /** 작성자 */
    @Schema(description = "작성자")
    private String makeUserName;

    /** 상태 */
    @Schema(description = "상태")
    private String statusName;

    /** Payment Terms */
    @Schema(description = "Payment Terms")
    private String paymentTerms;

    /** 카드번호 */
    @Schema(description = "카드번호")
    private String mgmtNbr;

    /** 지급금액(원화) */
    @Schema(description = "지급금액(원화)")
    private BigDecimal paidAmount;

    /** 지급금액(외화) */
    @Schema(description = "지급금액(외화)")
    private BigDecimal paidForeignAmount;

    /** 선급금정산금액(원화) */
    @Schema(description = "선급금정산금액(원화)")
    private BigDecimal appliedAmount;

    /** 선급금정산금액(외화) */
    @Schema(description = "선급금정산금액(외화)")
    private BigDecimal appliedForeignAmount;

    /** 최종지급일 */
    @Schema(description = "최종지급일")
    private String paidDate;

    /** 이체원천 */
    @Schema(description = "이체원천")
    private String payCertExceptionName;

    /** Match Option */
    @Schema(description = "Match Option")
    private String vendorDept;

    /** 차변순번 */
    @Schema(description = "차변순번")
    private String seqPayCertf;

    /** 라인구분 */
    @Schema(description = "라인구분")
    private String vatTypeName;

    /** 차변부서 */
    @Schema(description = "차변부서")
    private String personDept;

    /** 차변부서명 */
    @Schema(description = "차변부서명")
    private String personDeptName;

    /** 차변계정 */
    @Schema(description = "차변계정")
    private String drAccCode;

    /** 차변계정명 */
    @Schema(description = "차변계정명")
    private String drAccName;

    /** 공정코드 */
    @Schema(description = "공정코드")
    private String costCode;

    /** 공정명 */
    @Schema(description = "공정명")
    private String costName;

    /** 품목군 */
    @Schema(description = "품목군")
    private String finGoodsGroupCode;

    /** 품목군명 */
    @Schema(description = "품목군명")
    private String finGoodsGroupName;

    /** 배부기준 */
    @Schema(description = "배부기준")
    private String attribute2;

    /** 사업장 */
    @Schema(description = "사업장")
    private String orgName;

    /** 차변적요 */
    @Schema(description = "차변적요")
    private String remark;

    /** 차변금액(원화) */
    @Schema(description = "차변금액(원화)")
    private BigDecimal occurAmount;

    /** 차변금액(외화) */
    @Schema(description = "차변금액(외화)")
    private BigDecimal foreignCurrAmount;

    /** 부가세유형 */
    @Schema(description = "부가세유형")
    private String taxName;

    /** 부가세연결 */
    @Schema(description = "부가세연결")
    private String vatApply;

    /** 관리항목(1) */
    @Schema(description = "관리항목(1)")
    private String accMgmtNbr1;

    /** 관리항목(1)명 */
    @Schema(description = "관리항목(1)명")
    private String accMgmtNbr1Name;

    /** 관리항목(2) */
    @Schema(description = "관리항목(2)")
    private String accMgmtNbr2;

    /** 관리항목(2)명 */
    @Schema(description = "관리항목(2)명")
    private String accMgmtNbr2Name;

    /** 구매유형 */
    @Schema(description = "구매유형")
    private String relCompanyCode;

    /** 입고번호 */
    @Schema(description = "입고번호")
    private String inNo;

    /** PO번호 */
    @Schema(description = "PO번호")
    private String kpoNo;

    /** 수량 */
    @Schema(description = "수량")
    private String invoiceQty;

    /** 단가 */
    @Schema(description = "단가")
    private BigDecimal invoicePrice;

    /** 지출증빙 */
    @Schema(description = "지출증빙")
    private String expEvd;

    /** 접대비증빙 */
    @Schema(description = "접대비증빙")
    private String entExpenseYn;

    /** 고정자산여부 */
    @Schema(description = "고정자산여부")
    private String assetYn;

    /** 회계일자 */
    @Schema(description = "회계일자")
    private String glDate;

    /** 회계전표 */
    @Schema(description = "회계전표")
    private String glKey;

    /** 최종지급일 */
    @Schema(description = "최종지급일")
    private String payDate;

    /** 거래처지급은행 */
    @Schema(description = "거래처지급은행")
    private String custBankCode;

    /** 거래처지급은행명 */
    @Schema(description = "거래처지급은행명")
    private String custBankName;

    /** 거래처지급계좌 */
    @Schema(description = "거래처지급계좌")
    private String custAccountNumber;

    /** 채널1 */
    @Schema(description = "채널1")
    private String channel1;

    /** 채널2 */
    @Schema(description = "채널2")
    private String channel2;

    /** 채널3 */
    @Schema(description = "채널3")
    private String channel3;

    /** 품목대분류 */
    @Schema(description = "품목대분류")
    private String itemSegment1;

    /** 품목중분류 */
    @Schema(description = "품목중분류")
    private String itemSegment2;

    /** 품목소분류 */
    @Schema(description = "품목소분류")
    private String itemSegment3;

    /** 품목코드 */
    @Schema(description = "품목코드")
    private String itemCode;

    /** 품목명 */
    @Schema(description = "품목명")
    private String itemName;

    /** 품목스펙 */
    @Schema(description = "품목스펙")
    private String itemSpec1;

    /** 프로젝트 */
    @Schema(description = "프로젝트")
    private String projectName;

    /** 시산사업장 */
    @Schema(description = "시산사업장")
    private String drDvsName;

    /** 전표ID */
    @Schema(description = "전표ID")
    private String slpHeaderId;
}
