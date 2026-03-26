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
@Schema(description = "지출결의 등록 목록 조회 응답 DTO")
public class ExpenseRegistListResponse {

    /** 지결구분 */
    @Schema(description = "지결구분")
    private String invoiceType;

    /** 지결상태 */
    @Schema(description = "지결상태명")
    private String statusName;

    /** 전자결재 상태 */
    @Schema(description = "전자결재 상태")
    private String appStatusName;

    /** 자금승인전자결재 상태 */
    @Schema(description = "자금승인전자결재 상태")
    private String appStatusName2;

    /** 전자결재 상태 코드 */
    @Schema(description = "전자결재 상태 코드")
    private String appStatus;

    /** 작성자명 */
    @Schema(description = "작성자명")
    private String makeUserName;

    /** 작성부서명 */
    @Schema(description = "작성부서명")
    private String mkDeptName;

    /** 회계일자 */
    @Schema(description = "회계일자")
    private String glDate;

    /** 지결번호 */
    @Schema(description = "지결번호")
    private String invoiceNo;

    /** 회계전표 */
    @Schema(description = "회계전표")
    private String glSlipNo;

    /** 거래처코드 */
    @Schema(description = "거래처코드")
    private String cusCde;

    /** 거래처명 */
    @Schema(description = "거래처명")
    private String cusNme;

    /** 사업자등록번호 */
    @Schema(description = "사업자등록번호")
    private String regtno;

    /** 법인번호 */
    @Schema(description = "법인번호")
    private String binNo;

    /** 적요 */
    @Schema(description = "적요")
    private String description;

    /** 귀속부서코드 */
    @Schema(description = "귀속부서코드")
    private String pssnDept;

    /** 귀속부서명 */
    @Schema(description = "귀속부서명")
    private String pssnDeptName;

    /** 대변계정코드 */
    @Schema(description = "대변계정코드")
    private String accCode;

    /** 대변계정명 */
    @Schema(description = "대변계정명")
    private String accName;

    /** 통화 */
    @Schema(description = "통화")
    private String currUnit;

    /** 환율 */
    @Schema(description = "환율")
    private BigDecimal exRate;

    /** 신청금액 */
    @Schema(description = "신청금액")
    private BigDecimal reqAmt;

    /** 환산금액 */
    @Schema(description = "환산금액")
    private BigDecimal reqKrwAmt;

    /** 기지급액 */
    @Schema(description = "기지급액")
    private BigDecimal paidAmt;

    /** 선급정산금액 */
    @Schema(description = "선급정산금액")
    private BigDecimal appliedAmt;

    /** 정산가능금액 */
    @Schema(description = "정산가능금액")
    private BigDecimal possibleApply;

    /** 미지급금 */
    @Schema(description = "미지급금")
    private BigDecimal reqJanAmt;

    /** 지급일자 */
    @Schema(description = "지급일자")
    private String payDate;

    /** 최근지급번호 */
    @Schema(description = "최근지급번호")
    private String paySlipNo;

    /** 지급방법명 */
    @Schema(description = "지급방법명")
    private String cstPayMthdName;

    /** 지급주기 */
    @Schema(description = "지급주기")
    private String paymentTerms;

    /** 지급희망일 */
    @Schema(description = "지급희망일")
    private String payHopeDate;

    /** 지급처코드 */
    @Schema(description = "지급처코드")
    private String payCusCde;

    /** 지급처명 */
    @Schema(description = "지급처명")
    private String payCustName;

    /** 거래처은행코드 */
    @Schema(description = "거래처은행코드")
    private String custBnkCde;

    /** 거래처은행명 */
    @Schema(description = "거래처은행명")
    private String custBnkNme;

    /** 거래처계좌번호 */
    @Schema(description = "거래처계좌번호")
    private String custAcctNbr;

    /** 신용카드명 */
    @Schema(description = "신용카드명")
    private String accrdcrdMbrNme;

    /** 카드번호 */
    @Schema(description = "카드번호")
    private String mgmtNbr;

    /** 카드소지자 */
    @Schema(description = "카드소지자")
    private String depositer;

    /** 매칭 */
    @Schema(description = "매칭")
    private String matchOption;

    /** 이체원천명 */
    @Schema(description = "이체원천명")
    private String payCertExptnName;

    /** Bizplay문서번호 */
    @Schema(description = "Bizplay문서번호")
    private String docNumber;

    /** 작성일자 */
    @Schema(description = "작성일자")
    private String creationDate;

    /** 전자결재 문서ID */
    @Schema(description = "전자결재 문서ID")
    private String docId;

    /** 자금승인 문서ID */
    @Schema(description = "자금승인 문서ID")
    private String docId2;

    // 추가 내부용 필드
    /** 작성자ID */
    @Schema(description = "작성자ID")
    private String makeUserId;

    /** 작성사업장ID */
    @Schema(description = "작성사업장ID")
    private String mkOfficeId;

    /** 작성부서코드 */
    @Schema(description = "작성부서코드")
    private String mkDeptPayCertf;

    /** 작성일자코드 */
    @Schema(description = "작성일자코드")
    private String mkDatePayCertf;

    /** 일련번호 */
    @Schema(description = "일련번호")
    private String serPayCertf;

    /** 전표헤더ID */
    @Schema(description = "전표헤더ID")
    private String slpHeaderId;

    /** 구분코드 */
    @Schema(description = "구분코드")
    private String dvs;

    /** 사업장ID */
    @Schema(description = "사업장ID")
    private String orgId;

    /** 상태코드 */
    @Schema(description = "상태코드")
    private String status;

    /** 결의승인여부 */
    @Schema(description = "결의승인여부")
    private String appYn;

    /** 지급방법코드 */
    @Schema(description = "지급방법코드")
    private String cstPayMthd;

    /** 환율유형 */
    @Schema(description = "환율유형")
    private String exRateType;

    /** 지출금액 */
    @Schema(description = "지출금액")
    private BigDecimal expAmt;

    /** 송장 ID */
    @Schema(description = "송장 ID")
    private String invoiceId;

    /** 문서진행상태 클래스 */
    @Schema(description = "문서진행상태 클래스")
    private String statusClass;

    /** 전자결재 상태 코드 (ONERP) */
    @Schema(description = "전자결재 상태 코드 (ONERP)")
    private String edimStatus;

    /** 전자결재 상태명 (ONERP) */
    @Schema(description = "전자결재 상태명 (ONERP)")
    private String edimStatusName;
}
