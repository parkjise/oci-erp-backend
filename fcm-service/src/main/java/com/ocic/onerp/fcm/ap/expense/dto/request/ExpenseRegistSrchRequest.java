/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseRegistSrchRequest.java (fcm-service)
 * 설명        : 지출결의 등록 조회 요청 DTO
 * 변경이력    :
 * - 2026.01.21 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.request;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ExpenseRegistSrchRequest {
    private String officeId; // 사업장
    private String deptPayCertf; // 지결부서
    private String datePayCertf; // 지결일자
    private String serPayCertf; // 지결번호
    private String invoiceId; // 송장ID
    private String orgId; // 조직ID
    private String dvs; // 시산사업장
    private String userId; // 사용자ID

    // 통화 관련 파라미터 (쿼리에서 사용)
    private String gCurr; // 기준통화 (KRW)
    private Integer gCurrDeci; // 기준통화 소수점 자리수
    private String gCurrFormat; // 기준통화 포맷
    private String eCurr; // 거래통화
}
