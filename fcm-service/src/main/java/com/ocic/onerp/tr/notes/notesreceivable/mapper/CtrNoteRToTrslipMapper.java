/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CtrNoteRToTrslipMapper.java (fcm-service)
 * 설명        : 받을어음 전표처리용 매퍼 인터페이스
 * 변경이력    :
 * - 2026.03.24 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.tr.notes.notesreceivable.mapper;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ocic.onerp.tr.notes.notesreceivable.dto.*;

@Mapper
public interface CtrNoteRToTrslipMapper {

    /**
     * 받을어음 이력 조회 (CTR_NOTE_RECEIVABLE_HISTORY)
     * @param noteHistoryId 이력 ID
     * @return 이력 정보
     */
    NoteHistoryDto selectNoteHistory(@Param("noteHistoryId") Long noteHistoryId);

    /**
     * 받을어음 마스터 조회 (CTR_NOTE_RECEIVABLE)
     * @param noteReceivableId 어음 ID
     * @return 마스터 정보
     */
    NoteMasterDto selectNoteMaster(@Param("noteReceivableId") Long noteReceivableId);

    /**
     * 조직/부서 정보 조회 (v_org, v_dvs)
     * @param officeId 사무소 ID
     * @param pssnDept 귀속 부서
     * @return 조직 정보
     */
    NoteOrgDvsDto selectOrgDvsInfo(@Param("officeId") String officeId, @Param("pssnDept") String pssnDept);

    /**
     * 자동 계정 코드 조회 (f_get_auto_acc_cde 대응)
     * @param params (officeId, applName, acctType, glItem)
     * @return 계정 코드
     */
    String selectAutoAccCode(Map<String, Object> params);

    /**
     * 계정 정보 파라미터 조회 (acacccde 대응)
     * @param officeId 사무소 ID
     * @param accCode 계정 코드
     * @return 계정 관리 정보
     */
    AccMgmtOptionDto selectAccMgmtOption(@Param("officeId") String officeId, @Param("accCode") String accCode);

    /**
     * GL_INTERFACE 테이블 적재을 위한 Job ID 생성
     * @return Job ID (Sequence)
     */
    Long selectNextJobId();

    /**
     * AS-IS: apps.CTR_TR_BATCH_S.Nextval 을 통해 배치ID를 채번
     */
    Long selectNextTrBatchId();

    /**
     * GL_INTERFACE 적재
     * @param glInterfaceData 맵 기반의 인터페이스 필드 데이터
     */
    void insertGlInterface(@Param("glIf") Map<String, Object> glInterfaceData);

    /**
     * 이전 전표 번호 이력 업데이트 (CTR_NOTE_RECEIVABLE_HISTORY.TRANS_ID)
     * @param noteHistoryId 이력 ID
     * @param slpHeaderId 생성된 전표 헤더 ID
     */
    void updateNoteHistoryTransId(@Param("noteHistoryId") Long noteHistoryId, @Param("slpHeaderId") Long slpHeaderId);

    /**
     * 부도 처리용 이전 상태 조회 (T52, T53 구분용)
     * @param noteReceivableId 어음 ID
     * @param noteHistoryNum 현재 이력 번호
     * @return 이전 어음 상태
     */
    String selectPreNoteStatus(@Param("noteReceivableId") Long noteReceivableId, @Param("noteHistoryNum") Integer noteHistoryNum);

    /** 받을어음 부도변제 조회 (CTR_NOTE_REPAYMENT) */
    NoteRepaymentDto selectNoteRepayment(@Param("noteRepayId") Long noteRepayId);

    /** 받을어음 부도변제 전표번호 업데이트 (CTR_NOTE_REPAYMENT.TRANS_ID) */
    void updateNoteRepayTransId(@Param("noteRepayId") Long noteRepayId, @Param("slpHeaderId") Long slpHeaderId);

    /** 이력 ID 기준 전표번호 초기화 (삭제용) */
    void resetNoteHistoryTransId(@Param("noteHistoryId") Long noteHistoryId);

    /** 배치 ID 기준 이력 목록 조회 */
    List<NoteHistoryDto> selectNoteHistoryBatch(@Param("batchId") Long batchId);

    /** 전표헤더 ID 기준 이력 목록 조회 (배치 삭제용) */
    List<NoteHistoryDto> selectNoteHistoryByTransId(@Param("transId") Long transId);

    /** 어음 마스터 상태 업데이트 (배치 삭제 복원용) */
    void updateNoteMasterStatus(Map<String, Object> params);

    /** 특정 어음의 최대 이력 번호 조회 */
    Integer selectMaxHistoryNum(@Param("noteId") Long noteId);

    /** 특정 어음의 특정 순번 이력 조회 */
    NoteHistoryDto selectNoteHistoryByNum(@Param("noteId") Long noteId, @Param("num") Integer num);

    /** 어음 이력 삭제 */
    void deleteNoteHistory(@Param("noteHistoryId") Long noteHistoryId);

    /** 매출 수금 정보 조회 (SACOLMST) */
    List<NoteReceiptDto> selectReceipts(@Param("officeId") String officeId, @Param("noteNbr") String noteNbr);

    /** 고객명 조회 (CD_CUSTOMER) */
    String selectCustName(@Param("custno") String custno);

    /** 특정 Lookup 정보 조회 (CTR_LOOKUPS) */
    NoteLookupDto selectLookupInfo(@Param("officeId") String officeId, @Param("type") String type, @Param("code") String code, @Param("attr1") String attr1);

    /** 특정 Lookup 하나만 조회 (NOTE_PAY_ACCT_NBR 등) */
    NoteLookupDto selectSingleLookup(@Param("officeId") String officeId, @Param("type") String type);

    /** 은행 계정 코드 조회 (CMBANK) */
    String selectBankAccCode(@Param("accNbr") String accNbr);

    /** 특정 은행/계좌에 연결된 계정 코드 조회 (f_get_acct_nbr_acccde 대응) */
    String selectBankLinkedAccCode(@Param("officeId") String officeId, @Param("bankCode") String bankCode, @Param("accNbr") String accNbr);
}
