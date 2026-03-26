/**
 * 프로젝트 명 : ONERP
 * 파일 명 : ExpenseVatPopupDto.java
 * 설명 : 지출결의 부가세 데이터 DTO
 * 변경이력 :
 * - 2026.02.09 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Schema(description = "지출결의 부가세 데이터")
public class ExpenseVatPopupDto {

    @Schema(description = "사업장ID")
    private String mkOfficeId;

    @Schema(description = "지결부서")
    private String mkDeptPayCertf;

    @Schema(description = "지결일자")
    private String mkDatePayCertf;

    @Schema(description = "지결일련번호")
    private Integer serPayCertf;

    @Schema(description = "지결순번")
    private Integer seqPayCertf;

    @Schema(description = "차대구분")
    private String drCrType;

    @Schema(description = "계정코드")
    private String relAccCode;

    @Schema(description = "보조계정코드")
    private String relAccSubCode;

    @Schema(description = "보조계정명")
    private String relAccSubNme;

    @Schema(description = "관련금액")
    private BigDecimal relValue;

    @Schema(description = "부가세")
    private BigDecimal vat;

    @Schema(description = "세금계산서처리부서")
    private String billPssnDept;

    @Schema(description = "거래처코드")
    private String custno;

    @Schema(description = "사업자번호")
    private String coId;

    @Schema(description = "상호")
    private String firmName;

    @Schema(description = "대표자")
    private String prstName;

    @Schema(description = "주소")
    private String coAddr;

    @Schema(description = "발급일자")
    private String cntBilIssueDate;

    @Schema(description = "발급유형")
    private String cntBilType;

    @Schema(description = "부가세유형")
    private String vatType;

    @Schema(description = "단가")
    private BigDecimal prc;

    @Schema(description = "수량")
    private BigDecimal qty;

    @Schema(description = "공급가액")
    private BigDecimal amt;

    @Schema(description = "전표사업장")
    private String bltOfficeId;

    @Schema(description = "전송부서")
    private String bltDeptAckSlp;

    @Schema(description = "전송일자")
    private String bltDateAckSlp;

    @Schema(description = "전송일련")
    private Integer serAckSlp;

    @Schema(description = "전송순번")
    private Integer seqAckSlp;

    @Schema(description = "조직ID")
    private String orgId;

    @Schema(description = "사용자ID")
    private String userId;

    @Schema(description = "작업일시")
    private String wrkDate;

    @Schema(description = "부가세번호")
    private String vatNumber;

    @Schema(description = "전자여부")
    private String elecYn;

    @Schema(description = "불공제사유")
    private String exDeductReason;

    @Schema(description = "고정자산여부")
    private String assetYn;

    @Schema(description = "고정자산사유")
    private String assetReason;

    @Schema(description = "영수증제외사유")
    private String dtletcReason;

    @Schema(description = "인보이스ID")
    private Long invoiceId;

    @Schema(description = "인보이스라인ID")
    private Long invoiceLineId;

    @Schema(description = "행상태")
    private String rowStatus;

    @Schema(description = "불공제여부")
    private String nonDeduct;
}
