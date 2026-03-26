/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsRequestHeaderResponse.java
 * 설명        : 구매요청등록 헤더 응답 DTO
 * 변경이력    :
 * - 2026.02.04 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.request.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 구매요청등록 헤더 응답 DTO
 */
@Getter
@Setter
@Schema(description = "구매요청등록 헤더 응답 DTO")
public class PurchsRequestHeaderResponse {
    @Schema(description = "구매요청 헤더 ID")
    private String purreqHId;

    @Schema(description = "회사 ID")
    private String officeId;

    @Schema(description = "사업장 ID")
    private String orgId;

    @Schema(description = "사업장명")
    private String orgName;

    @Schema(description = "요청번호")
    private String reqNo;

    @Schema(description = "요청일자")
    private String reqDate;

    @Schema(description = "입고예정일")
    private String inDate;

    @Schema(description = "요청부서코드")
    private String deptCode;

    @Schema(description = "요청부서명")
    private String deptName;

    @Schema(description = "용도")
    private String ussage;

    @Schema(description = "거래처코드")
    private String custno;

    @Schema(description = "거래처지정사유")
    private String custReason;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "결재상태코드")
    private String status;

    @Schema(description = "결재상태명")
    private String statusName;

    @Schema(description = "요청상태코드")
    private String reqStatus;

    @Schema(description = "요청상태명")
    private String reqStatusName;

    @Schema(description = "발주건수")
    private Integer poCount;

    @Schema(description = "다음결재자")
    private String nmSignNext;

    @Schema(description = "최종결재자")
    private String nmSignEnd;

    @Schema(description = "하위 사업장 ID")
    private String subOrgId;

    @Schema(description = "요청명")
    private String reqName;

    @Schema(description = "오라클 요청번호")
    private String oracleReqNo;

    @Schema(description = "IPS 인터페이스 여부")
    private String ipsIfYn;

    @Schema(description = "EAT KEY")
    private String eatKey;

    @Schema(description = "문서 ID")
    private String docId;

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

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성자명")
    private String createdByNme;

    @Schema(description = "생성일시")
    private String creationDate;

    @Schema(description = "최종수정자")
    private String lastUpdatedBy;

    @Schema(description = "최종수정일시")
    private String lastUpdateDate;

    @Schema(description = "프로그램 ID")
    private String programId;

    @Schema(description = "단말기 ID")
    private String terminalId;

    @Schema(description = "행 상태 (C=생성, U=수정, D=삭제)")
    private String rowStatus;
}
