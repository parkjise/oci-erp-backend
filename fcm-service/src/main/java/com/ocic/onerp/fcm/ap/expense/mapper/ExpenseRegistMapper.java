/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseRegistMapper.java (fcm-service)
 * 설명        : 지출결의 등록 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.21 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseRegistSrchRequest;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseRegistSummaryRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseRegistHderResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseRegistDetailResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseRegistVatResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseRegistListResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseCheckCancelResponse;

@Mapper
public interface ExpenseRegistMapper {

    /**
     * 지출결의 등록 목록 조회
     */
    List<ExpenseRegistListResponse> selectExpenseRegistList(ExpenseRegistSummaryRequest request);

    /**
     * 지출결의 등록 헤더 조회
     */
    ExpenseRegistHderResponse selectExpenseRegistHder(ExpenseRegistSrchRequest request);

    /**
     * 지출결의 등록 상세 목록 조회
     */
    List<ExpenseRegistDetailResponse> selectExpenseRegistDetailList(ExpenseRegistSrchRequest request);

    /**
     * 지출결의 등록 부가세 목록 조회
     */
    List<ExpenseRegistVatResponse> selectExpenseRegistVatList(ExpenseRegistSrchRequest request);

    /**
     * 지출결의 등록 헤더 저장
     */
    int insertExpenseRegistHder(ExpenseRegistHderResponse header);

    /**
     * 지출결의 등록 헤더 수정
     */
    int updateExpenseRegistHder(ExpenseRegistHderResponse header);

    /**
     * 지출결의 등록 헤더 히스토리 저장 (삭제 전 백업)
     */
    int insertExpenseRegistHderHistory(ExpenseRegistSrchRequest request);

    /**
     * 지출결의 등록 헤더 삭제
     */
    int deleteExpenseRegistHder(ExpenseRegistSrchRequest request);

    /**
     * 지출결의 등록 상세 저장
     */
    int insertExpenseRegistDetail(ExpenseRegistDetailResponse detail);

    /**
     * 지출결의 등록 상세 수정
     */
    int updateExpenseRegistDetail(ExpenseRegistDetailResponse detail);

    /**
     * 지출결의 등록 상세 히스토리 저장 (삭제 전 백업)
     */
    int insertExpenseRegistDetailHistory(ExpenseRegistSrchRequest request);

    /**
     * 지출결의 등록 상세 삭제 (전체)
     */
    int deleteExpenseRegistDetail(ExpenseRegistSrchRequest request);

    /**
     * 세금계산 라인 삭제 시 OPT_NUM 업데이트
     * <p>
     * 세금계산 라인이 삭제되면 관련된 상세 라인의 OPT_NUM을 'N'으로 변경하여
     * 세금계산이 다시 필요함을 표시합니다.
     * 
     * @param detail 삭제된 상세 정보 (ACC_CODE, TAX_TYPE 등 포함)
     */
    int updateTaxCalcOptNum(ExpenseRegistDetailResponse detail);

    /**
     * 지출결의 등록 상세 개별 히스토리 저장 (개별 삭제 전 백업)
     */
    int insertExpenseRegistDetailSingleHistory(ExpenseRegistDetailResponse detail);

    /**
     * 지출결의 등록 상세 개별 삭제
     * <p>
     * 특정 상세 라인 하나를 삭제합니다.
     * 
     * @param detail 삭제할 상세 정보
     */
    int deleteExpenseRegistDetailSingle(ExpenseRegistDetailResponse detail);

    /**
     * 지출결의 등록 부가세 저장
     */
    int insertExpenseRegistVat(ExpenseRegistVatResponse vat);

    /**
     * 지출결의 등록 부가세 삭제
     */
    int deleteExpenseRegistVat(ExpenseRegistSrchRequest request);

    /**
     * 송장 ID 조회
     */
    int selectInvoiceId();

    /**
     * 송장 라인 ID 조회
     */
    int selectInvoiceLineId();

    /**
     * 세금 계산 대상 조회
     */
    List<java.util.Map<String, Object>> selectTaxCalcTargets(ExpenseRegistSrchRequest request);

    /**
     * Max Seq 및 통화 정보 조회
     */
    java.util.Map<String, Object> selectMaxSeqAndCurrInfo(ExpenseRegistSrchRequest request);

    /**
     * 세금 계산 Flag 갱신
     */
    int updateTaxCalcFlag(java.util.Map<String, Object> params);

    /**
     * 다음 지출결의 일련번호 조회 (SER_PAY_CERTF)
     */
    String selectNextSerPayCertf(java.util.Map<String, Object> params);

    /**
     * 지출결의 등록 헤더 금액 갱신
     */
    int updateExpenseRegistHderAmt(ExpenseRegistSrchRequest request);

    /**
     * 부가세 부서 조회 (Org ID 기준)
     */
    String selectVatDeptByOrg(java.util.Map<String, Object> params);

    /**
     * 세금 계산 정보 조회
     */
    java.util.Map<String, Object> selectTaxCalcInfo(java.util.Map<String, Object> params);

    /**
     * 계정명 조회
     */
    String selectAccName(java.util.Map<String, Object> params);

    // ==================== 매칭 옵션 처리 메서드 ====================

    /**
     * 지출결의 등록 상세 개별 삭제 (rowStatus = 'D')
     * <p>
     * 특정 상세 라인 하나를 삭제합니다.
     * 
     * @param detail 삭제할 상세 정보
     */
    int deleteExpenseRegistDetailByLine(ExpenseRegistDetailResponse detail);

    /**
     * 지출결의 등록 부가세 수정
     */
    int updateExpenseRegistVat(ExpenseRegistVatResponse vat);

    /**
     * 지출결의 등록 부가세 개별 삭제
     */
    int deleteExpenseRegistVatByLine(ExpenseRegistVatResponse vat);

    /**
     * 입고 데이터 연결 (PO MATCH - rowStatus = 'C')
     * <p>
     * LOAD_SHIP_D 테이블에 지출결의 정보 기록 및 MATCH_QTY 증가
     */
    int updateLoadShipDCreate(java.util.Map<String, Object> params);

    /**
     * 입고 데이터 연동 해제 (PO MATCH - rowStatus = 'E')
     * <p>
     * LOAD_SHIP_D 테이블에서 지출결의 정보 제거 및 MATCH_QTY 감소
     */
    int updateLoadShipDUnlink(java.util.Map<String, Object> params);

    /**
     * 입고전표 연결 (RC MATCH - rowStatus = 'C')
     * <p>
     * INPUT_SHEET_D 테이블에 지출결의 정보 기록 및 MATCH_QTY 증가
     */
    int updateInputSheetDCreate(java.util.Map<String, Object> params);

    /**
     * 입고전표 연동 해제 (RC MATCH - rowStatus = 'E')
     * <p>
     * INPUT_SHEET_D 테이블에서 지출결의 정보 제거 및 MATCH_QTY 감소
     */
    int updateInputSheetDUnlink(java.util.Map<String, Object> params);

    /**
     * 발주 연결 (CN MATCH, RC MATCH - rowStatus = 'C')
     * <p>
     * PURKPO_D 테이블에 지출결의 정보 기록 및 MATCH_QTY 증가
     */
    int updatePurkpoDCreate(java.util.Map<String, Object> params);

    /**
     * 발주 연동 해제 (CN MATCH, RC MATCH - rowStatus = 'E')
     * <p>
     * PURKPO_D 테이블에서 지출결의 정보 제거 및 MATCH_QTY 감소
     */
    int updatePurkpoDUnlink(java.util.Map<String, Object> params);

    /**
     * 경비발주 연결 (POEXPENSE - rowStatus = 'C')
     * <p>
     * EXPENSE_HEADERS 테이블에 지출결의 정보 기록
     */
    int updateExpenseHeadersCreate(java.util.Map<String, Object> params);

    /**
     * 경비발주 연동 해제 (POEXPENSE - rowStatus = 'E')
     * <p>
     * EXPENSE_HEADERS 테이블에서 지출결의 정보 제거 (NULL 처리)
     */
    int updateExpenseHeadersUnlink(java.util.Map<String, Object> params);

    /**
     * 법인카드 연결 (CC MATCH - rowStatus = 'C')
     * <p>
     * CARD_AQ_TMP 테이블에 지출결의 정보 기록
     */
    int updateCocardAqTempCreate(java.util.Map<String, Object> params);

    /**
     * 법인카드 연동 해제 (CC MATCH - rowStatus = 'E')
     * <p>
     * CARD_AQ_TMP 테이블에서 지출결의 정보 제거
     */
    int updateCocardAqTempUnlink(java.util.Map<String, Object> params);

    /**
     * 지출결의 헤더 매칭 옵션 업데이트
     * <p>
     * ACPAYCTFH 테이블의 VNDR_DEPT에 매칭 옵션 기록
     */
    int updateAcPayCtFhMatchOption(java.util.Map<String, Object> params);

    // ==================== 선급금 정산 처리 메서드 ====================

    /**
     * 선급금 정산 일련번호 조회
     * <p>
     * 선급금에 대한 정산 일련번호를 조회합니다.
     */
    int selectPrePayApplySeq(java.util.Map<String, Object> params);

    /**
     * 선급금 정산 내역 INSERT
     * <p>
     * ACPREPAY_APPLY 테이블에 정산 내역을 저장합니다.
     */
    int insertPrePayApply(java.util.Map<String, Object> params);

    /**
     * 선급금 정산 내역 DELETE
     * <p>
     * ACPREPAY_APPLY 테이블에서 정산 내역을 삭제합니다.
     */
    int deletePrePayApply(java.util.Map<String, Object> params);

    /**
     * 선급금 헤더 총 정산 금액 조회
     * <p>
     * 선급금 헤더의 총 정산 금액 및 관련 정보를 조회합니다.
     */
    java.util.Map<String, Object> selectPrePayTotalApplied(java.util.Map<String, Object> params);

    /**
     * 선급금 헤더 정산 금액 업데이트
     * <p>
     * ACPAYCTFH 테이블의 APPLIED_AMOUNT, PREPAY_COMPLETE 업데이트
     */
    int updatePrePayHderApplied(java.util.Map<String, Object> params);

    /**
     * 선급금 라인 정산 금액 조회
     * <p>
     * 선급금 라인의 정산 금액을 조회합니다.
     */
    java.util.Map<String, Object> selectPrePayDetailApplied(java.util.Map<String, Object> params);

    /**
     * 선급금 라인 정산 금액 업데이트
     * <p>
     * ACPAYCTFD 테이블의 APPLIED_AMT 업데이트
     */
    int updatePrePayDetailApplied(java.util.Map<String, Object> params);

    /**
     * 지출결의 헤더 총 정산 금액 조회
     * <p>
     * 지출결의 헤더의 총 정산 금액을 조회합니다.
     */
    java.util.Map<String, Object> selectInvoiceTotalApplied(java.util.Map<String, Object> params);

    /**
     * 지출결의 헤더 정산 금액 업데이트
     * <p>
     * ACPAYCTFH 테이블의 APPLIED_AMOUNT 업데이트
     */
    int updateInvoiceHderApplied(java.util.Map<String, Object> params);

    /**
     * 지출결의 승인 상태 업데이트 (시뮬레이션)
     */
    int updateExpenseApproval(java.util.Map<String, Object> params);

    /**
     * 지출결의 승인 취소 상태 업데이트 (시뮬레이션)
     */
    int updateExpenseCancelApproval(java.util.Map<String, Object> params);

    /**
     * 전자결재 상태 업데이트 (EDIM200T MERGE)
     */
    int mergeEdimStatus(java.util.Map<String, Object> params);

    /**
     * 지출결의 승인 상태 업데이트 (통합)
     * <p>
     * 승인 및 승인 취소 시 사용되는 통합 메서드입니다.
     * appStatus와 status를 동시에 업데이트합니다.
     */
    int updateExpenseApprovalStatus(java.util.Map<String, Object> params);

    /**
     * 거래처 계좌 등록 개수 확인
     * <p>
     * 거래처에 등록된 계좌 개수를 조회합니다.
     * 
     * @param params officeId, custNo 포함
     * @return 계좌 등록 개수
     */
    int selectCustomerAccountCount(java.util.Map<String, Object> params);

    /**
     * IFRS 계정 유형 조회
     * <p>
     * 지정된 계정 코드의 IFRS 계정 유형을 조회합니다.
     * 
     * @param params officeId, crAccount 포함
     * @return IFRS 계정 유형 (Map 형태, LS_ACC_TYPE)
     */
    java.util.Map<String, Object> selectGetIfrsAcntType(java.util.Map<String, Object> params);

    /**
     * 지출결의 취소 정보 체크
     * 
     * @param params AS_INVOICE_ID 포함
     * @return 취소 가능 여부 플래그
     */
    ExpenseCheckCancelResponse selectCheckCancelData(java.util.Map<String, Object> params);
}
