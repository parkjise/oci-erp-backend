/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ReceiptAtmcApplySearchRequest.java (fcm-service)
 * 설명        : 수금 자동Apply 검색 요청 DTO
 * 변경이력    :
 * - 2026.01.20 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.dto.request;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ReceiptAtmcApplySearchRequest {
    private String officeId;
    private String dvs;
    private String receiptDateFr;
    private String receiptDateTo;
    private String receiptNo;
    private String uncreatedSlipYn;
    private String unapplyYn;
    private String onAcctUnapplyYn;
    private String receiptType;
    private String bankCode;
    private String acctNbr;
    private String noteNbr;
    private String custNo;
    private String receiptDept;
    private String salesMan;
    private String gCurr;
    private String gCurrDeci;
    private String gCurrFormat;
}
