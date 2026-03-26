/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApPaymentMapper.java (backend-project)
 * 설명        : 지급 처리 매퍼
 * 변경이력    :
 * - 2026.02.25 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ApPaymentMapper {

        /**
         * <pre>
         * 1. MethodName : validateApPayForDelete
         * 2. Description: 지급처리 삭제 유효성을 검증합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 유효성 검증 결과 맵
         */
        Map<String, Object> validateApPayForDelete(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : insertAcpaymentHistory
         * 2. Description: 지급 내역 이력을 저장합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 저장 건수
         */
        int insertAcpaymentHistory(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : insertAcinvpaymentHistory
         * 2. Description: 지결 지급 내역 이력을 저장합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 저장 건수
         */
        int insertAcinvpaymentHistory(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : selectAcpaymentSummary
         * 2. Description: 지급 내역 요약 정보를 조회합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 지급 내역 요약 정보
         */
        Map<String, Object> selectAcpaymentSummary(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : selectAcinvpaymentList
         * 2. Description: 지결 지급 내역 목록을 조회합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 지결 지급 내역 목록
         */
        List<Map<String, Object>> selectAcinvpaymentList(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : selectPostYn
         * 2. Description: 전표 전기(Post) 여부를 조회합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 전기 여부 (Y/N)
         */
        String selectPostYn(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : deleteApPaySlipLines
         * 2. Description: 지급 전표 상세 내역을 삭제합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 삭제 건수
         */
        int deleteApPaySlipLines(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : deleteApPaySlipHeaders
         * 2. Description: 지급 전표 헤더 내역을 삭제합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 삭제 건수
         */
        int deleteApPaySlipHeaders(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : updateAcpaymentSlipIdNull
         * 2. Description: 지급 내역의 전표 ID를 NULL로 업데이트합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 업데이트 건수
         */
        int updateAcpaymentSlipIdNull(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : deleteAcinvpayment
         * 2. Description: 지결 지급 내역을 삭제합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 삭제 건수
         */
        int deleteAcinvpayment(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : updateAcpayctfhBalance
         * 2. Description: 지급결의서 잔액을 갱신합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 업데이트 건수
         */
        int updateAcpayctfhBalance(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : selectAcpayctfhInfo
         * 2. Description: 지급결의서 정보를 조회합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 지급결의서 정보
         */
        Map<String, Object> selectAcpayctfhInfo(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : selectApInvStatus
         * 2. Description: 지결 상태를 조회합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 지결 상태
         */
        String selectApInvStatus(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : selectAcprepayApplySumsForInv
         * 2. Description: 지결에 대한 선급 적용 합계를 조회합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 선급 적용 합계 정보
         */
        Map<String, Object> selectAcprepayApplySumsForInv(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : selectAcprepayApplySumsForPrepay
         * 2. Description: 선급에 대한 선급 적용 합계를 조회합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 선급 적용 합계 정보
         */
        Map<String, Object> selectAcprepayApplySumsForPrepay(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : updateAcpayctfhStatus
         * 2. Description: 지급결의서 상태를 갱신합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 업데이트 건수
         */
        int updateAcpayctfhStatus(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : selectNoteYn
         * 2. Description: 어음 처리 여부를 조회합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 어음 처리 여부 (Y/N)
         */
        String selectNoteYn(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : deleteCtrNotePayable
         * 2. Description: 지급 어음 내역을 삭제합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 삭제 건수
         */
        int deleteCtrNotePayable(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : deleteAcpayment
         * 2. Description: 지급 내역을 삭제합니다.
         * </pre>
         * 
         * @param params 파라미터 맵
         * @return 삭제 건수
         */
        int deleteAcpayment(Map<String, Object> params);

        /**
         * <pre>
         * 1. MethodName : checkClosingModule
         * 2. Description: 모듈 마감 여부를 체크합니다. (f_chk_closing_module)
         * </pre>
         *
         * @param officeId 사업장 아이디
         * @param module   모듈 (예: "AP")
         * @param date     기준일자 (YYYYMMDD)
         * @return 마감 여부 (Y/N)
         */
        String checkClosingModule(@Param("officeId") String officeId, @Param("module") String module,
                        @Param("date") String date);

        /**
         * <pre>
         * 1. MethodName : checkClosing
         * 2. Description: 전사 마감 여부를 체크합니다. (f_chk_closing)
         * </pre>
         *
         * @param officeId 사업장 아이디
         * @param date     기준일자 (YYYYMMDD)
         * @return 마감 여부 (Y/N)
         */
        String checkClosing(@Param("officeId") String officeId, @Param("date") String date);

        /**
         * 전표생성용 대상 지급내역 전체 컬럼 조회
         */
        Map<String, Object> selectAcpaymentForSlip(Map<String, Object> params);

        /**
         * 기초코드/공통코드 명칭 조회 (f_get_cmetc_name 등)
         */
        String selectCmetcName(@Param("officeId") String officeId, @Param("cdeType") String cdeType,
                        @Param("dtlType") String dtlType);

        /**
         * GL Interface Job ID (Sequence) 채번
         */
        long selectGlInterfaceSeq();

        /**
         * GL_INTERFACE 테이블 인서트
         */
        int insertGlInterface(Map<String, Object> params);

        /**
         * 전표생성 대상 지결내역(ACINVPAYMENT + ACPAYCTFH) 상세 리스트 조회
         */
        List<Map<String, Object>> selectAcinvpaymentForSlip(Map<String, Object> params);

        /**
         * 거래처 billToCust 조회
         */
        String selectCdCustomerBillToCust(@Param("custno") String custno);

        /**
         * 배서어음일 경우 (75) 어음정보 조회
         */
        Map<String, Object> selectCtrNoteReceivableForSlip(@Param("noteReceivableNumber") String noteReceivableNumber);

        /**
         * 계정 관리 항목 (acc_mgmt_nbr) 설정 조회
         */
        Map<String, Object> selectAcacccdeMgmtOpts(@Param("officeId") String officeId,
                        @Param("accCode") String accCode);

        /**
         * FX 외환차손익 용 자동계정 조회 (f_get_auto_acc_cde)
         */
        String selectAutoAccCde(@Param("officeId") String officeId, @Param("module") String module,
                        @Param("trsType") String trsType, @Param("accKind") String accKind,
                        @Param("acctItem") String acctItem);

        /**
         * 전표번호 업데이트
         */
        int updateAcpaymentAccSlpId(Map<String, Object> params);

        int deleteAcinvpaymentTempPast(@Param("userId") String userId);

        int deleteAcpaymentTempPast(@Param("userId") String userId);

        int deleteAckc107TempPast(@Param("userId") String userId);

        int insertAckc107Temp(Map<String, Object> params);

        List<Map<String, Object>> selectAckc107TempGrouped(Map<String, Object> params);

        long selectAcpaymentTempSeq();

        long selectAcpaymentSeq();

        Map<String, Object> selectCustomerAcctInfo(@Param("officeId") String officeId, @Param("custno") String custno,
                        @Param("curr") String curr);

        int insertAcpaymentTemp(Map<String, Object> params);

        int insertAcinvpaymentTempSelect(Map<String, Object> params);

        List<Map<String, Object>> selectAcpaymentForDelBatch(Map<String, Object> params);

        int insertAcpaymentTempForDel(Map<String, Object> params);

        int insertAcinvpaymentTempForDel(Map<String, Object> params);

        Map<String, Object> selectAcpaymentTemp(@Param("payTempId") String payTempId);

        int insertAcpaymentFromTemp(Map<String, Object> params);

        List<Map<String, Object>> selectAcinvpaymentTemp(@Param("payTempId") String payTempId);

        int insertAcinvpaymentFromTemp(Map<String, Object> params);

        // ──────────────────────────────────────────────────────────────────
        // 일괄결재(formId 61) 전표 배치 생성 - P_CRT_AP_PAY_SLIP_BATCH 포팅
        // ──────────────────────────────────────────────────────────────────

        /**
         * <pre>
         * 1. MethodName : selectAcpaymentListByDocId
         * 2. Description: doc_id 에 해당하는 ACPAYMENT 레코드 전체를 조회합니다.
         *                 (P_CRT_AP_PAY_SLIP_BATCH - CURSOR c_acpayment 포팅)
         * </pre>
         *
         * @param docId 결재 문서 ID
         * @return 지급 내역 목록 (전표 생성에 필요한 전체 컬럼)
         */
        List<Map<String, Object>> selectAcpaymentListByDocId(@Param("docId") Long docId);

        /**
         * <pre>
         * 1. MethodName : selectAcpaymentBatchHeader
         * 2. Description: doc_id 기준 배치 GL 헤더 구성에 필요한 집계 정보를 조회합니다.
         *                 MIN(pay_date), 집약된 description, MIN(payment_id) 반환.
         *                 (P_CRT_AP_PAY_SLIP_BATCH - GL 헤더 설정 쿼리 포팅)
         * </pre>
         *
         * @param docId 결재 문서 ID
         * @return 집계 정보 맵 (minPayDate, description, minPaymentId)
         */
        Map<String, Object> selectAcpaymentBatchHeader(@Param("docId") Long docId);

        /**
         * <pre>
         * 1. MethodName : updateAcpaymentAccSlpIdByDocId
         * 2. Description: doc_id 에 해당하는 모든 지급 내역의 ACC_SLP_ID를 일괄 업데이트합니다.
         *                 (P_CRT_AP_PAY_SLIP_BATCH - 전표ID 일괄 업데이트)
         * </pre>
         *
         * @param params docId, accSlpId
         * @return 업데이트 건수
         */
        int updateAcpaymentAccSlpIdByDocId(Map<String, Object> params);
}
