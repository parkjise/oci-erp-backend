/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CtrNotePToTrslipRequest.java (fcm-service)
 * 설명        : 지급어음 전표생성 요청 DTO
 * 변경이력    :
 * - 2026.03.24 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.tr.notes.notespayable.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

/**
 * 구프로시저명 : CTR_NOTE_P_TO_TRSLIP.P_CRT_TRSLIP
 */
@Getter
@Setter
@ToString
public class CtrNotePToTrslipRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 지급어음 ID (P_NOTE_PAYABLE_ID) */
    private Long notePayableId;

    /** 배치 ID (P_BATCH_ID) */
    private Long batchId;

    /** 프로그램 ID */
    private String programId;

    /** 터미널 ID */
    private String terminalId;

    /** 사용자 ID */
    private String userId;

    /** 처리 결과 (P_RESULT) */
    private String pResult;

    /** 에러 메시지 (P_ERRBUFF) */
    private String pErrbuff;

    /** 전표 헤더 ID (P_ACC_SLP_ID) - 기존 유지 */
    private Long pAccSlpId;
    
    /** 전표 헤더 ID (P_SLP_HEADER_ID) */
    private Long pSlpHeaderId;

    /** 전표 헤더 ID (SLP_HEADER_ID) */
    private Long slpHeaderId;

}
