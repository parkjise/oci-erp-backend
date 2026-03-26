/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CustSiteInqirePopupListResponse.java (fcm-service)
 * 설명        : 거래처 SITE 조회 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2026.01.21 : HwangJunsang (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "거래처 SITE 조회 팝업 목록 응답 DTO")
public class CustSiteInqirePopupListResponse {

    @Schema(description = "사무소ID", example = "OSE")
    private String officeId;

    @Schema(description = "거래처번호", example = "C001")
    private String custno;

    @Schema(description = "거래처명", example = "삼성전자")
    private String custname;

    @Schema(description = "거래처영문명", example = "Samsung Electronics")
    private String custename;

    @Schema(description = "SHIP 거래처번호", example = "S001")
    private String shipCustno;

    @Schema(description = "SHIP 명", example = "삼성전자 본사")
    private String shipName;

    @Schema(description = "주거래처 여부", example = "Y")
    private String primaryChk;

    @Schema(description = "국가코드", example = "KR")
    private String nationalCde;

    @Schema(description = "조직ID", example = "100")
    private String orgId;

    @Schema(description = "조직명", example = "영업본부")
    private String orgName;

    @Schema(description = "영업담당자", example = "EMP001")
    private String salesMan;

    @Schema(description = "판매구분", example = "1")
    private String saleGb;

    @Schema(description = "통화", example = "KRW")
    private String currency;

    @Schema(description = "VAT 유형2", example = "10")
    private String vatType2;

    @Schema(description = "VAT 유형2 명", example = "과세")
    private String vatType2Nme;

    @Schema(description = "부서코드", example = "DEPT01")
    private String deptCde;

    @Schema(description = "부서명", example = "영업1팀")
    private String deptNme;

    @Schema(description = "사업자번호", example = "123-45-67890")
    private String regtno;

    @Schema(description = "업태", example = "제조업")
    private String uptae;

    @Schema(description = "종목", example = "전자제품")
    private String jong;

    @Schema(description = "사용여부", example = "Y")
    private String useYno;

    @Schema(description = "거래처구분", example = "A")
    private String custnoGb;

    @Schema(description = "거래처구분명", example = "일반")
    private String custnoGbNme;

    @Schema(description = "주문유형", example = "ORD01")
    private String ordType;

    @Schema(description = "SHIP ID", example = "SHIP001")
    private String shipId;

    @Schema(description = "SHIP 주소", example = "서울시 강남구")
    private String shipAddr;

    @Schema(description = "결제조건(AR)", example = "NET30")
    private String stlmTermAr;

    @Schema(description = "채널", example = "CH01")
    private String channel;

    @Schema(description = "BIN 번호", example = "BIN001")
    private String binNo;

    @Schema(description = "거래처약어", example = "삼성")
    private String custAbbrv;

    @Schema(description = "채널2", example = "CH02")
    private String channel2;

    @Schema(description = "채널3", example = "CH03")
    private String channel3;

    @Schema(description = "카테고리1", example = "CAT1")
    private String category1;

    @Schema(description = "카테고리2", example = "CAT2")
    private String category2;

    @Schema(description = "카테고리3", example = "CAT3")
    private String category3;

    @Schema(description = "카테고리4", example = "CAT4")
    private String category4;

    @Schema(description = "청구처", example = "BILL001")
    private String billToCust;

    @Schema(description = "지불처", example = "PAY001")
    private String payToCust;

    @Schema(description = "이메일", example = "contact@samsung.com")
    private String emailId;
}
