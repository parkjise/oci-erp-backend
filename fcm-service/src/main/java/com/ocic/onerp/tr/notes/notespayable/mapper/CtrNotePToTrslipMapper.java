/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CtrNotePToTrslipMapper.java (fcm-service)
 * 설명        : 지급어음 전표처리용 Mapper
 * 변경이력    :
 * - 2026.03.24 : LeeSangChan (최초 작성)
 * - 2026.03.24 : LeeSangChan (DTO 리팩토링 및 CamelCase 준수)
 */
package com.ocic.onerp.tr.notes.notespayable.mapper;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ocic.onerp.tr.notes.notespayable.dto.*;
import com.ocic.onerp.tr.notes.notesreceivable.dto.AccMgmtOptionDto;

@Mapper
public interface CtrNotePToTrslipMapper {

    /** 지급어음 마스터 조회 (CTR_NOTE_PAYABLE) */
    NotePayableDto selectNoteMaster(Long notePayableId);

    /** 배치 ID에 해당하는 지급어음 목록 조회 */
    List<NotePayableDto> selectNoteBatch(Long batchId);

    /** 지급 정보 조회 (ACPAYMENT) */
    PaymentDto selectPayment(Long paymentId);

    /** 은행 정보 조회 (CMBANK) */
    CmbankDto selectCmbank(@Param("officeId") String officeId, @Param("bankCode") String bankCode, @Param("accNbr") String accNbr);

    /** 책임 오피스 정보 조회 */
    String selectRspnOffice(String officeId);

    /** 재경팀 전용 조회 함수 대응 */
    String selectTrLookup(@Param("officeId") String officeId, @Param("lookupType") String lookupType);

    /** 조직 정보 조회 */
    String selectOrgCde(@Param("officeId") String officeId, @Param("pssnDept") String pssnDept);

    /** 부서 정보 조회 */
    String selectDvsCde(@Param("officeId") String officeId, @Param("pssnDept") String pssnDept);

    /** 계정 관리 옵션 조회 (ACACCCDE) */
    AccMgmtOptionDto selectAccMgmtOption(@Param("officeId") String officeId, @Param("accCode") String accCode);

    /** GL_INTERFACE Job ID 시퀀스 조회 */
    Long selectNextJobId();

    /** GL_INTERFACE 적재 */
    void insertGlInterface(@Param("glIf") Map<String, Object> glIf);

    /** 전표헤더 ID 연동 업데이트 */
    void updateNoteTransId(@Param("notePayableId") Long notePayableId, @Param("transId") Long transId);

    /** 배치 단위 전표헤더 ID 연동 업데이트 */
    void updateNoteBatchTransId(@Param("batchId") Long batchId, @Param("transId") Long transId);

    /** 전표헤더 ID 초기화 (삭제용) */
    void resetNoteTransId(Long transId);

    /** 배치 단위 전표헤더 ID 및 BatchId 초기화 (삭제용) */
    void resetNoteBatchTransId(Long transId);
}
