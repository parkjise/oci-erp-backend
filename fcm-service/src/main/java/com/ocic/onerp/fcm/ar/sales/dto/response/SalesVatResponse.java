/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatResponse.java (fcm-service)
 * 설명        : 매출부가세 목록 응답 DTO (약 90개 필드)
 * 변경이력    :
 * - 2026.02.23 : (최초 작성)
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
@Schema(description = "매출부가세 목록 응답 DTO")
public class SalesVatResponse {

    @Schema(description = "선택여부", example = "N")
    private String chk;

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

    @Schema(description = "거래처명")
    private String custName;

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

    @Schema(description = "거래처 마스터명 (CD_CUSTOMER)")
    private String custnameMaster;

    @Schema(description = "거래처 대외명")
    private String custEname;

    @Schema(description = "거래처 대표자명")
    private String custPname;

    @Schema(description = "거래처 업태")
    private String custUptae;

    @Schema(description = "거래처 업종")
    private String custJong;

    @Schema(description = "거래처 주소")
    private String custAddr;

    @Schema(description = "거래처 이메일")
    private String custEmailId;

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

    @Schema(description = "세금코드 전자여부")
    private String taxElecYn;

    @Schema(description = "발행상태코드")
    private String dtiStatus;

    @Schema(description = "발행상태명")
    private String dtiStatusName;

    @Schema(description = "거래명세서 포함여부")
    private String dttYn;

    @Schema(description = "국세청전송상태")
    private String sendRequest;

    @Schema(description = "국세청전송상태명")
    private String sendRequestDesc;

    @Schema(description = "결과요청")
    private String resultRequest;

    @Schema(description = "에러메시지")
    private String errorMsg;

    @Schema(description = "마이너스 여부")
    private String minusYn;

    @Schema(description = "인보이스 시퀀스")
    private String invSeq;

    @Schema(description = "상태")
    private String status;

    @Schema(description = "회사코드")
    private String bukrs;

    @Schema(description = "발행ID")
    private String issueId;

    @Schema(description = "ASP코드")
    private String aspCode;

    @Schema(description = "ASP 전송오류 메시지")
    private String errorText;

    @Schema(description = "작성자명")
    private String creator;

    @Schema(description = "외화 공급가액 합계")
    private BigDecimal sumSupAmtFr;

    @Schema(description = "속성1")
    private String attribute1;

    @Schema(description = "속성2")
    private String attribute2;

    @Schema(description = "속성3")
    private String attribute3;

    @Schema(description = "속성4")
    private String attribute4;

    @Schema(description = "속성5")
    private String attribute5;

    @Schema(description = "속성6")
    private String attribute6;

    @Schema(description = "속성7")
    private String attribute7;

    @Schema(description = "속성8")
    private String attribute8;

    @Schema(description = "속성9")
    private String attribute9;

    @Schema(description = "속성10")
    private String attribute10;

    @Schema(description = "단가표시여부")
    private String unitPriceYn;

    @Schema(description = "공급자 사업자등록번호(NO)")
    private String supComRegnoNo;

    @Schema(description = "품목 순번 (조회용)")
    private Integer seq;

    @Schema(description = "품목 매출일자 (조회용)")
    private String mdDate;

    @Schema(description = "품목명 (조회용)")
    private String matName;

    @Schema(description = "품목 수량 (조회용)")
    private BigDecimal itemQty;

    @Schema(description = "품목 단가 (조회용)")
    private BigDecimal unitPrice;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성일시")
    private String creationDate;

    @Schema(description = "최종수정자")
    private String lastUpdatedBy;

    @Schema(description = "최종수정일시")
    private String lastUpdateDate;

    @Schema(description = "프로그램ID")
    private String programId;

    @Schema(description = "단말기ID")
    private String terminalId;

    @Schema(description = "사업자등록번호 (PF_OFFICE.CORP_NO)")
    private String corpNo;
}
