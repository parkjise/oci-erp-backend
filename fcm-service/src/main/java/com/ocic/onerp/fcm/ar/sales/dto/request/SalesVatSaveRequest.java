/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatSaveRequest.java (fcm-service)
 * 설명        : 매출부가세 헤더 저장 요청 DTO (C/U/D 래퍼)
 * 변경이력    :
 * - 2026.02.23 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "매출부가세 헤더 저장 요청 DTO")
public class SalesVatSaveRequest {

    @Valid
    @NotNull
    @Schema(description = "매출부가세 헤더 목록")
    private List<SalesVatHeaderRequest> headers;

    /** 매출부가세 헤더 개별 행 */
    @Getter
    @Setter
    @ToString
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "매출부가세 헤더 행 요청 DTO")
    public static class SalesVatHeaderRequest {

        @Schema(description = "행상태 (C/U/D)")
        private String rowStatus;

        @Schema(description = "부가세번호 (PK)")
        private String vatNumber;

        @Schema(description = "회사ID")
        private String officeId;

        @Schema(description = "사업장ID")
        private String orgId;

        @Schema(description = "매입매출구분")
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

        @Schema(description = "입력구분")
        private String inputType;

        @Schema(description = "배치ID")
        private String batchId;

        @Schema(description = "채널")
        private String channel;

        @Schema(description = "매출마스터ID")
        private String slsMstId;

        @Schema(description = "연계시스템")
        private String interfaceSystem;

        @Schema(description = "공급자 사업자등록번호(NO)")
        private String supComRegnoNo;

        @Schema(description = "단가표시여부")
        private String unitPriceYn;

        @Schema(description = "속성1~10")
        private String attribute1;
        private String attribute2;
        private String attribute3;
        private String attribute4;
        private String attribute5;
        private String attribute6;
        private String attribute7;
        private String attribute8;
        private String attribute9;
        private String attribute10;

        @Schema(description = "생성자")
        private String createdBy;

        @Schema(description = "최종수정자")
        private String lastUpdatedBy;

        @Schema(description = "프로그램ID")
        private String programId;

        @Schema(description = "단말기ID")
        private String terminalId;
    }
}
