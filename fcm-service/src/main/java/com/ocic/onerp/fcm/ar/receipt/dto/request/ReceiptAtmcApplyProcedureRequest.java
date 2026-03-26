/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ReceiptAtmcApplyProcedureRequest.java (fcm-service)
 * 설명        : 수금 자동Apply 프로시저 요청 DTO
 * 변경이력    :
 * - 2026.01.20 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.dto.request;

import java.util.List;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ReceiptAtmcApplyProcedureRequest {
    private String officeId;
    private List<String> receiptIds;
    private String userId;
}
