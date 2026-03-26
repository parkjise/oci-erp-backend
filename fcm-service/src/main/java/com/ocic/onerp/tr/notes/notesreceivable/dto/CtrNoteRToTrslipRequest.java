/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CtrNoteRToTrslipRequest.java (fcm-service)
 * 설명        : 받을어음 전표생성 및 취소 요청 DTO
 * 변경이력    :
 * - 2026.03.24 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.tr.notes.notesreceivable.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

/**
 * 구프로시저명 : CTR_NOTE_R_TO_TRSLIP.P_CRT_TRSLIP
 */
@Getter
@Setter
@ToString
public class CtrNoteRToTrslipRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 받을어음 이력ID (P_NOTE_HISTORY_ID) */
    private Long noteHistoryId;

    /** 받을어음 부도변제ID (P_NOTE_REPAY_ID) */
    private Long noteRepayId;

    /** 배치 ID (P_BATCH_ID) */
    private Long batchId;

    /** 프로그램 ID (P_PROGRAM_ID) */
    private String programId;

    /** 터미널 ID (P_TERMINAL_ID) */
    private String terminalId;

    /** 사용자 ID (구 프로시저 v_user_id) */
    private String userId;

    /** 처리 결과 (P_RESULT) */
    private String pResult;

    /** 에러 대코 (P_ERRBUFF) */
    private String pErrbuff;

    /** 전표 헤더 ID (P_ACC_SLP_ID) - 기존 유지 */
    private Long pAccSlpId;

    /** 전표 헤더 ID (P_SLP_HEADER_ID) */
    private Long pSlpHeaderId;

    /** 전표 헤더 ID (SLP_HEADER_ID) */
    private Long slpHeaderId;
}
