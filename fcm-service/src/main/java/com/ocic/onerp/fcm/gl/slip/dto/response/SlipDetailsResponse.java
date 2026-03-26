package com.ocic.onerp.fcm.gl.slip.dto.response;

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
@Schema(description = "전표 상세 조회 응답 DTO")
public class SlipDetailsResponse {

    /** 전표번호 */
    @Schema(description = "전표번호")
    private String glNumber;

    /** 회계일자 */
    @Schema(description = "회계일자")
    private String bltDateAckSlp;

    /** 귀속부서 */
    @Schema(description = "귀속부서")
    private String pssnDeptName;

    /** 계정코드 */
    @Schema(description = "계정코드")
    private String accCode;

    /** 계정코드명 */
    @Schema(description = "계정코드명")
    private String accName;

    /** 화폐 */
    @Schema(description = "화폐")
    private String curr;

    /** 환율타입 */
    @Schema(description = "환율타입")
    private String exRateType;

    /** 환율 */
    @Schema(description = "환율")
    private String exchgRate;

    /** 차변(입력) */
    @Schema(description = "차변(입력)")
    private BigDecimal drAmtFr;

    /** 대변(입력) */
    @Schema(description = "대변(입력)")
    private BigDecimal crAmtFr;

    /** 차변(환산) */
    @Schema(description = "차변(환산)")
    private BigDecimal drAmt;

    /** 대변(환산) */
    @Schema(description = "대변(환산)")
    private BigDecimal crAmt;

    /** 거래처 */
    @Schema(description = "거래처")
    private String accMgmtNbr3;

    /** 사업자등록번호 */
    @Schema(description = "사업자등록번호")
    private String regtNo;

    /** 거래처명 */
    @Schema(description = "거래처명")
    private String custName;

    /** 적요 */
    @Schema(description = "적요")
    private String rem;

    /** 지출결의 대변 적요 */
    @Schema(description = "지출결의 대변 적요")
    private String crDesc;

    /** 관리번호(1) */
    @Schema(description = "관리번호(1)")
    private String accMgmtNbr1;

    /** 관리명(1) */
    @Schema(description = "관리명(1)")
    private String accMgmtNbr1Name;

    /** 관리번호(2) */
    @Schema(description = "관리번호(2)")
    private String accMgmtNbr2;

    /** 관리명(2) */
    @Schema(description = "관리명(2)")
    private String accMgmtNbr2Name;

    /** Match Option */
    @Schema(description = "Match Option")
    private String cstInclsYn;

    /** 공정코드 */
    @Schema(description = "공정코드")
    private String cstCode;

    /** 공정명 */
    @Schema(description = "공정명")
    private String cstCodeName;

    /** 작성부서 */
    @Schema(description = "작성부서")
    private String deptName;

    /** 발생일 */
    @Schema(description = "발생일")
    private String occurDate;

    /** 만기일 */
    @Schema(description = "만기일")
    private String maturDate;

    /** 이체모듈 */
    @Schema(description = "이체모듈")
    private String slipTypeName;

    /** 이체원천 */
    @Schema(description = "이체원천")
    private String slipExptnSrcName;

    /** 이체 Key */
    @Schema(description = "이체 Key")
    private String sourceKey;

    /** 전표 ID */
    @Schema(description = "전표 ID")
    private String slpHeaderId;

    /** 전기여부 */
    @Schema(description = "전기여부")
    private String exptnTgt;

    /** 품목군 */
    @Schema(description = "품목군")
    private String finGdsGrpCode;

    /** 품목군명 */
    @Schema(description = "품목군명")
    private String finGdsGrpName;

    /** 시산사업장 */
    @Schema(description = "시산사업장")
    private String dvsName;

    /** 품목코드 */
    @Schema(description = "품목코드")
    private String itemCode;

    /** 품목명 */
    @Schema(description = "품목명")
    private String itemName;

    /** 프로젝트 */
    @Schema(description = "프로젝트")
    private String projectCode;

    /** 프로젝트명 */
    @Schema(description = "프로젝트명")
    private String projectName;

    /** 품목 품목군 */
    @Schema(description = "품목 품목군")
    private String itemItemgrpCode;

    /** 품목 품목군명 */
    @Schema(description = "품목 품목군명")
    private String itemItemgrpName;

    /** 부가세 */
    @Schema(description = "부가세")
    private String taxType;

    /** 부가세명 */
    @Schema(description = "부가세명")
    private String taxDesc;

    /** 차입이자율 */
    @Schema(description = "차입이자율")
    private String intRate;

    /** Icons Code */
    @Schema(description = "Icons Code")
    private String iconsCode;

    /** Closed */
    @Schema(description = "Closed")
    private String attribute8;

    /** 생성자 */
    @Schema(description = "생성자")
    private String createdByName;

    /** 생성일 */
    @Schema(description = "생성일")
    private String creationDate;

    /** 최종수정자 */
    @Schema(description = "최종수정자")
    private String lastUpdatedByName;

    /** 최종수정일 */
    @Schema(description = "최종수정일")
    private String lastUpdateDate;

    /** Reverse */
    @Schema(description = "Reverse")
    private String attribute10;

    /** 전기일자 */
    @Schema(description = "전기일자")
    private String reference2;

}
