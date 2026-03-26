package com.ocic.onerp.fcm.ap.expense.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * 선급정산내역 조회 응답 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "선급정산 헤더 조회 응답 DTO")
public class AdvancePaymentSettlementResponse {

        /** 승인여부 */
        @Schema(description = "승인여부")
        private String appYn;

        /** 작성부서명 */
        @Schema(description = "작성부서명")
        private String mkDeptName;

        /** 전표일자 */
        @Schema(description = "전표일자")
        private String glDate;

        /** 지출결의번호 */
        @Schema(description = "지출결의번호")
        private String invoiceNo;

        /** 지출결의순번 */
        @Schema(description = "지출결의순번")
        private Integer invSeq;

        /** 지출결의유형 */
        @Schema(description = "지출결의유형")
        private String invoiceType;

        /** 신청인 */
        @Schema(description = "신청인")
        private String reqPer;

        /** 신청인명 */
        @Schema(description = "신청인명")
        private String reqPerName;

        /** 원가지급방법 */
        @Schema(description = "원가지급방법")
        private String cstPayMthd;

        /** 지급조건 */
        @Schema(description = "지급조건")
        private String paymentTerms;

        /** 희망지급일 */
        @Schema(description = "희망지급일")
        private String payHopeDate;

        /** 화폐단위 */
        @Schema(description = "화폐단위")
        private String currUnit;

        /** 환율유형 */
        @Schema(description = "환율유형")
        private String exRateType;

        /** 환율 */
        @Schema(description = "환율")
        private BigDecimal exRate;

        /** 요청금액 */
        @Schema(description = "요청금액")
        private BigDecimal reqAmt;

        /** 매칭옵션 */
        @Schema(description = "매칭옵션")
        private String matchOption;

        /** 거래처코드 */
        @Schema(description = "거래처코드")
        private String cusCde;

        /** 사업자번호 */
        @Schema(description = "사업자번호")
        private String regtNo;

        /** 거래처명 */
        @Schema(description = "거래처명")
        private String cusName;

        /** 적요 */
        @Schema(description = "적요")
        private String description;

        /** GL전표번호 */
        @Schema(description = "GL전표번호")
        private String glSlipNo;

        /** 작성자ID */
        @Schema(description = "작성자ID")
        private String makeUserId;

        /** 작성자명 */
        @Schema(description = "작성자명")
        private String makeUserName;

        /** 상태 */
        @Schema(description = "상태")
        private String status;

        /** 상태명 */
        @Schema(description = "상태명")
        private String statusName;

        /** 작성사무소ID */
        @Schema(description = "작성사무소ID")
        private String mkOfficeId;

        /** 작성부서(지출결의) */
        @Schema(description = "작성부서(지출결의)")
        private String mkDeptPayCertf;

        /** 작성일자(지출결의) */
        @Schema(description = "작성일자(지출결의)")
        private String mkDatePayCertf;

        /** 일련번호(지출결의) */
        @Schema(description = "일련번호(지출결의)")
        private Integer serPayCertf;

        /** 전표헤더ID */
        @Schema(description = "전표헤더ID")
        private Long slpHeaderId;

        /** 관리번호 */
        @Schema(description = "관리번호")
        private String mgmtNbr;

        /** 지급거래처코드 */
        @Schema(description = "지급거래처코드")
        private String payCusCde;

        /** 지급거래처명 */
        @Schema(description = "지급거래처명")
        private String payCusName;

        /** 종사업장 */
        @Schema(description = "종사업장")
        private String dvs;

        /** 조직ID */
        @Schema(description = "조직ID")
        private String orgId;

        /** 계정코드 */
        @Schema(description = "계정코드")
        private String accCde;

        /** 계정명 */
        @Schema(description = "계정명")
        private String accName;

        /** 지출확정일 */
        @Schema(description = "지출확정일")
        private String payCertfAckDate;

        /** 지급일 */
        @Schema(description = "지급일")
        private String paidDate;

        /** 전표사무소ID */
        @Schema(description = "전표사무소ID")
        private String bltOfficeId;

        /** 전표작성부서 */
        @Schema(description = "전표작성부서")
        private String bltDeptAckSlp;

        /** 전표작성일자 */
        @Schema(description = "전표작성일자")
        private String bltDateAckSlp;

        /** 전표일련번호 */
        @Schema(description = "전표일련번호")
        private Integer serAckSlp;

        /** 카드번호 */
        @Schema(description = "카드번호")
        private String cardNbr;

        /** 카드회원명 */
        @Schema(description = "카드회원명")
        private String accrdcrdMbrName;

        /** 정산금액(외화) */
        @Schema(description = "정산금액(외화)")
        private BigDecimal appliedAmtFr;

        /** 정산일자 */
        @Schema(description = "정산일자")
        private String appliedDate;

        /** 요청금액(원화) */
        @Schema(description = "요청금액(원화)")
        private BigDecimal reqAmtKr;

        /** 통화포맷 */
        @Schema(description = "통화포맷")
        private String eCurrFormat;

        /** 통화정밀도 */
        @Schema(description = "통화정밀도")
        private Integer eCurrPrecision;

        /** 정산금액 */
        @Schema(description = "정산금액")
        private BigDecimal appliedAmt;

        /** 정산금액(외화) */
        @Schema(description = "정산금액(외화)")
        private BigDecimal appliedFrgnAmt;

        /** 잔액 */
        @Schema(description = "잔액")
        private BigDecimal janAmt;

        /** 잔액(외화) */
        @Schema(description = "잔액(외화)")
        private BigDecimal janFrgnAmt;

        /** 요청잔액 */
        @Schema(description = "요청잔액")
        private BigDecimal reqJanAmt;

        /** 요청잔액(외화) */
        @Schema(description = "요청잔액(외화)")
        private BigDecimal reqFrgnJanAmt;

        /** 정산적용잔액 */
        @Schema(description = "정산적용잔액")
        private BigDecimal janApplyAmt;

        /** 현재잔액 */
        @Schema(description = "현재잔액")
        private BigDecimal cBalance;

        /** 차이 */
        @Schema(description = "차이")
        private BigDecimal cDiff;

        /** 정산사무소ID */
        @Schema(description = "정산사무소ID")
        private String applyOfficeId;

        /** 정산부서(지출결의) */
        @Schema(description = "정산부서(지출결의)")
        private String applyDeptPayCertf;

        /** 정산일자(지출결의) */
        @Schema(description = "정산일자(지출결의)")
        private String applyDatePayCertf;

        /** 정산일련번호 */
        @Schema(description = "정산일련번호")
        private Integer applySerPayCertf;

        /** 정산순번 */
        @Schema(description = "정산순번")
        private Integer applySeqPayCertf;

        /** 환율(정산) */
        @Schema(description = "환율(정산)")
        private BigDecimal exchgRate;

        /** 환율 */
        @Schema(description = "환율")
        private BigDecimal exchangeRate;

        /** 정산금액(외화) */
        @Schema(description = "정산금액(외화)")
        private BigDecimal appliedFrgnAmount;

        /** 정산금액 */
        @Schema(description = "정산금액")
        private BigDecimal appliedAmount;

        /** 정산금액(To) */
        @Schema(description = "정산금액(To)")
        private BigDecimal appliedAmountTo;

        /** 환차손익 */
        @Schema(description = "환차손익")
        private BigDecimal gainLoss;

}

