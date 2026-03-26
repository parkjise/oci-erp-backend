/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatRegistHeaderResponse.java (fcm-service)
 * 설명        : 매출부가세 등록 헤더 응답 DTO
 * 변경이력    :
 * - 2026.02.25 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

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
@Schema(description = "매출부가세 등록 헤더 응답 DTO")
public class SalesVatRegistHeaderResponse {

    @Schema(description = "부가세번호 (PK)")
    private String vatNumber;

    @Schema(description = "회사ID")
    private String officeId;

    @Schema(description = "사업장ID")
    private String orgId;

    @Schema(description = "매입매출구분 (AR)")
    private String supbuyType;

    @Schema(description = "확정여부")
    private String confirmYn;

    @Schema(description = "전자발행여부")
    private String elecYn;

    @Schema(description = "자동발행여부")
    private String autoYn;

    @Schema(description = "ASP업체")
    private String aspCorp;

    @Schema(description = "승인번호")
    private String approveId;

    @Schema(description = "발행구분")
    private String direction;

    @Schema(description = "발행일자")
    private String dtiWdate;

    @Schema(description = "세액종류")
    private String dtiType;

    @Schema(description = "거래처코드")
    private String custno;

    @Schema(description = "거래처명 (조회용)")
    private String custname;

    @Schema(description = "부가세코드")
    private String vatCode;

    @Schema(description = "현금금액")
    private BigDecimal cashAmt;

    @Schema(description = "수표금액")
    private BigDecimal checkAmt;

    @Schema(description = "어음금액")
    private BigDecimal noteAmt;

    @Schema(description = "외상금액")
    private BigDecimal receivableAmt;

    @Schema(description = "공급가액")
    private BigDecimal supAmt;

    @Schema(description = "부가세액")
    private BigDecimal taxAmt;

    @Schema(description = "통화")
    private String currency;

    @Schema(description = "환율")
    private BigDecimal exRate;

    @Schema(description = "수정여부")
    private String amendYn;

    @Schema(description = "수정사유코드")
    private String amendCode;

    @Schema(description = "비고1")
    private String remark1;

    @Schema(description = "비고2")
    private String remark2;

    @Schema(description = "비고3")
    private String remark3;

    @Schema(description = "비고4")
    private String remark4;

    @Schema(description = "영수구분")
    private String taxDemand;

    @Schema(description = "공급자 종사업장번호")
    private String supBizplaceCode;

    @Schema(description = "공급자 사업자번호")
    private String supComRegno;

    @Schema(description = "공급자 대표자명")
    private String supRepName;

    @Schema(description = "공급자 상호")
    private String supComName;

    @Schema(description = "공급자 업태")
    private String supComType;

    @Schema(description = "공급자 종목")
    private String supComClassify;

    @Schema(description = "공급자 주소")
    private String supComAddr;

    @Schema(description = "공급자 담당부서")
    private String supDeptName;

    @Schema(description = "공급자 담당자명")
    private String supEmpName;

    @Schema(description = "공급자 전화번호")
    private String supTelNum;

    @Schema(description = "공급자 이메일")
    private String supEmail;

    @Schema(description = "공급받는자 종사업장번호")
    private String byrBizplaceCode;

    @Schema(description = "공급받는자 사업자번호")
    private String byrComRegno;

    @Schema(description = "공급받는자 대표자명")
    private String byrRepName;

    @Schema(description = "공급받는자 상호")
    private String byrComName;

    @Schema(description = "공급받는자 업태")
    private String byrComType;

    @Schema(description = "공급받는자 종목")
    private String byrComClassify;

    @Schema(description = "공급받는자 주소")
    private String byrComAddr;

    @Schema(description = "공급받는자 담당부서")
    private String byrDeptName;

    @Schema(description = "공급받는자 담당자명")
    private String byrEmpName;

    @Schema(description = "공급받는자 전화번호")
    private String byrTelNum;

    @Schema(description = "공급받는자 이메일")
    private String byrEmail;

    @Schema(description = "입력구분 (M=수동)")
    private String inputType;

    @Schema(description = "배치ID")
    private String batchId;

    @Schema(description = "발행상태코드 (조회용)")
    private String dtiStatus;

    @Schema(description = "매출번호 (조회용)")
    private String salesNo;

    @Schema(description = "매출 연결 건수 (조회용)")
    private Integer salesNoCnt;

    @Schema(description = "세금코드 전자여부 (조회용)")
    private String taxElecYn;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성일시")
    private String creationDate;

    @Schema(description = "최종수정자")
    private String lastUpdatedBy;

    @Schema(description = "최종수정일시")
    private String lastUpdateDate;

    @Schema(description = "행상태 (C/U/D)")
    private String rowStatus;
}
