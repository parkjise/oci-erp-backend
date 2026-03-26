/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalCallbackMapper.java (fcm-service)
 * 설명        : 전자결재 완료 콜백 후처리용 MyBatis Mapper 인터페이스
 *               (추후 각 도메인 서비스로 분리 예정)
 * 변경이력    :
 * - 2026.02.24 : 신규 작성
 * - 2026.03.04 : L70-L100 범위 구현을 위한 신규 메서드 추가
 */
package com.ocic.onerp.com.approve.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.com.approve.dto.ApprovalCallbackDto;

/**
 * 전자결재 완료 후처리에 필요한 DB 작업 Mapper.
 *
 * <p>
 * 각 도메인의 후처리 쿼리는 {@code mapper/com/approve/ApprovalCallbackMapper.xml} 에 정의됩니다.
 */
@Mapper
public interface ApprovalCallbackMapper {

    /**
     * 휴가 신청 정보 조회 (HR - formId: 47, 52)
     *
     * @param docId 결재 문서 ID
     * @return 휴가 신청 정보 DTO
     */
    ApprovalCallbackDto selectHrVacationInfo(Long docId);

    /**
     * 근무 상태를 휴가로 변경 (HR - formId: 47, 52)
     *
     * @param dto 근무일자 및 사원 정보
     */
    void updateHrWorkStatus(ApprovalCallbackDto dto);

    /**
     * 승인 완료 플래그를 임시 테이블에 등록 (회계/TR/기타 공통)
     *
     * @param docId 결재 문서 ID
     */
    void insertApprovalFlag(Long docId);

    /**
     * 지급 처리 상태를 승인(A)으로 변경 (ACCT - formId: 43, 61)
     *
     * @param docId 결재 문서 ID
     */
    void updatePaymentStatus(Long docId);

    /**
     * 법인카드 거래처 사용 여부를 Y로 변경 (ACCT - formId: 31)
     *
     * @param docId 결재 문서 ID
     */
    void updateCreditCardCustYn(Long docId);

    /**
     * TR 담보 승인 상태를 "보관"으로 변경 (TR - formId: 28)
     *
     * @param docId 결재 문서 ID
     */
    void updateTrCollateralApprove(Long docId);

    /**
     * TR 담보 반환 상태를 "반환"으로 변경 (TR - formId: 29)
     *
     * @param docId 결재 문서 ID
     */
    void updateTrCollateralReturn(Long docId);

    /**
     * TR 투자계획 헤더 승인 여부를 Y로 변경 (TR - formId: 30)
     *
     * @param docId 결재 문서 ID
     */
    void updateTrInvestPlanHeaderApproval(Long docId);

    /**
     * TR 투자계획 디테일 승인 여부를 Y로 변경 (TR - formId: 30)
     *
     * @param docId 결재 문서 ID
     */
    void updateTrInvestPlanDetailApproval(Long docId);

    /**
     * TR 계좌번호 변경 승인 여부를 Y로 변경 (TR - formId: 32)
     *
     * @param docId 결재 문서 ID
     */
    void updateTrCustAcctChg(Long docId);

    /**
     * TR 슬립(출금/입금/대체) 승인 여부를 Y로 변경 (TR - formId: 35, 37, 38)
     *
     * @param docId 결재 문서 ID
     */
    void updateTrSlipApproval(Long docId);

    /**
     * 권한신청 승인 여부를 Y로 변경 (SYS - formId: 42)
     *
     * @param docId 결재 문서 ID
     */
    void updateAuthApproval(Long docId);

    // ─────────────────────────────────────────────────────────────────────
    // 구매요청 (formId: 9) - 메일 발송용 조회
    // ─────────────────────────────────────────────────────────────────────

    /**
     * 구매요청 정보 조회 (메일 본문용)
     * appr-service ApprovalEmailMapper.selectPurreqByDocId 와 동일 쿼리
     *
     * @param docId 결재 문서 ID
     * @return 구매요청 정보 (REQ_NO, REQUESTER, MAT_NAME)
     */
    Map<String, Object> selectPurreqByDocId(Long docId);

    /**
     * 구매요청 수신자 조회 (구매담당자 + 입고담당자)
     * appr-service ApprovalEmailMapper.selectPurreqRecipients 와 동일 쿼리
     *
     * @param docId 결재 문서 ID
     * @return 수신자 목록 (EMAIL_ID, EMP_NAME)
     */
    List<Map<String, Object>> selectPurreqRecipients(Long docId);

    // ─────────────────────────────────────────────────────────────────────
    // 매출전표 (formId: 16)
    // ─────────────────────────────────────────────────────────────────────

    /**
     * 매출전표 doc_id → sls_mst_id 조회 (formId: 16)
     *
     * @param docId 결재 문서 ID
     * @return 매출 마스터 ID
     */
    Long selectSlsMstIdByDocId(Long docId);

    // ─────────────────────────────────────────────────────────────────────
    // 매출확정 Credit (formId: 58)
    // ─────────────────────────────────────────────────────────────────────

    /**
     * 매출확정 Credit 대상 목록 조회 (DOC_ID2 기준) (formId: 58)
     *
     * @param docId 결재 문서 ID (SALE.SASLSMST.DOC_ID2 에 해당)
     * @return Credit 처리 대상 목록 (SLS_MST_ID 포함)
     */
    List<Map<String, Object>> selectArCreditList(Long docId);

    // ─────────────────────────────────────────────────────────────────────
    // 지급 처리 (formId: 43 건별, 61 일괄)
    // ─────────────────────────────────────────────────────────────────────

    /**
     * 지급처리 건별 - doc_id 로 단일 payment_id 조회 (formId: 43)
     *
     * @param docId 결재 문서 ID
     * @return payment_id (MAX)
     */
    Long selectPaymentIdByDocId(Long docId);

    /**
     * 지급처리 일괄 - doc_id 에 해당하는 payment_id 목록 조회 (formId: 61)
     *
     * @param docId 결재 문서 ID
     * @return payment_id 목록
     */
    List<Long> selectPaymentIdListByDocId(Long docId);

    // ─────────────────────────────────────────────────────────────────────
    // 법인카드 거래처 (formId: 31)
    // ─────────────────────────────────────────────────────────────────────

    /**
     * 법인카드 거래처(APPS.CD_CUSTOMER) 존재 여부 카운트 조회 (formId: 31)
     *
     * @param docId 결재 문서 ID
     * @return 거래처 존재 건수
     */
    Integer selectCardCustCount(Long docId);

    /**
     * 법인카드 거래처 use_yno = 'Y' 업데이트 (formId: 31)
     *
     * @param docId 결재 문서 ID
     */
    void updateCardCustUseYno(Long docId);

    // ─────────────────────────────────────────────────────────────────────
    // 법인카드 지출결의 (formId: 62, 63)
    // ─────────────────────────────────────────────────────────────────────

    /**
     * 법인카드 지출결의 approve_yn_temp 등록 (STATUS = -2000) (formId: 62, 63)
     * 구소스: INSERT INTO GRWARE.approve_yn_temp VALUES(p_doc_id, SYSDATE, -2000)
     *
     * @param docId 결재 문서 ID
     */
    void insertAccrdApproveTemp(Long docId);

    /**
     * 법인코드 조회 - APPS.PF_OFFICE 에서 MAX (formId: 62, 63)
     *
     * @return 법인코드
     */
    String selectOfficeId();

    /**
     * 법인카드 지출결의 전표 생성 프로시저 호출 - APPS.P_ACCRD_APPROVE (formId: 62, 63)
     *
     * @param docId    결재 문서 ID
     * @param officeId 법인코드
     */
    void callAccrdApprove(@Param("docId") Long docId, @Param("officeId") String officeId);
}
