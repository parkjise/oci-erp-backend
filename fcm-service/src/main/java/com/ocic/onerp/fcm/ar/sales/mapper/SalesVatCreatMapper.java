/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatCreatMapper.java (fcm-service)
 * 설명        : 매출부가세 생성 MyBatis Mapper Interface
 * 변경이력    :
 * - 2026.02.23 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.mapper;

import com.ocic.onerp.fcm.ar.sales.dto.request.*;
import com.ocic.onerp.fcm.ar.sales.dto.response.*;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Mapper
@Repository
public interface SalesVatCreatMapper {

    // ===== 조회 =====

    /** 매출부가세 목록 조회 */
    List<SalesVatResponse> selectList(SalesVatSearchRequest request);

    /** 매출부가세 상세(품목) 조회 */
    List<SalesVatItemResponse> selectItemList(SalesVatDetailSearchRequest request);

    /** 기존 부가세 건수 조회 */
    int selectVatCount(SalesVatCountRequest request);

    /** 신규 대상 건수 조회 */
    int selectVatCount1(SalesVatCountRequest request);

    /** 마이너스 부가세 건수 조회 */
    int selectMinusVatcount(SalesVatCountRequest request);

    /** 정(+) 부가세 건수 조회 */
    int selectRelvaluecount(SalesVatCountRequest request);

    /** 부가세 생성 팝업 조회 */
    List<SalesVatPopupResponse> selectPopupList(SalesVatTempRequest request);

    // ===== CRUD =====

    /** 매출부가세 헤더 등록 */
    int insertVat(SalesVatSaveRequest.SalesVatHeaderRequest data);

    /** 매출부가세 헤더 수정 */
    int updateVat(SalesVatSaveRequest.SalesVatHeaderRequest data);

    /** 매출부가세 헤더 삭제 */
    int deleteVat(String vatNumber);

    /** 매출부가세 상세(품목) 등록 */
    int insertVatItem(SalesVatItemSaveRequest.SalesVatItemRequest data);

    /** 매출부가세 상세(품목) 수정 (MAT_NAME, REMARK만) */
    int updateVatItem(SalesVatItemSaveRequest.SalesVatItemRequest data);

    /** 매출부가세 상세(품목) 삭제 (vatNumber 기준 전체) */
    int deleteVatItem(String vatNumber);

    // ===== 임시 테이블 =====

    /** 임시 데이터 삭제 (사용자 + SLS_MST_ID 기준) */
    int deleteVatTemp(SalesVatTempRequest request);

    /** 임시 데이터 삭제 (사용자 기준 전체) */
    int deleteVatTempByUser(String userId);

    /** SASLSMST → SASLSMST_ACVAT_TEMP INSERT SELECT */
    int insertVatTempFromSaslsmst(SalesVatTempRequest request);

    // ===== 부가세 삭제 (PL/SQL 변환) =====

    /** SASLSMST.VAT_NUMBER를 NULL로 업데이트 (연결 해제) */
    int updateSaslsmstClearVatNumber(String vatNumber);

    /** ACVAT_AR_ITEM 삭제 (vatNumber 기준) */
    int deleteAcvatArItem(String vatNumber);

    /** ACVAT_AR 삭제 (vatNumber 기준) */
    int deleteAcvatAr(String vatNumber);

    // ===== 부가세 생성 - 미확정 데이터 초기화 (AS-IS P_ACCT_ACVAT_AR 초기화 단계) =====

    /** SASLSMST VAT_NUMBER 초기화 (미확정 부가세 연결 해제) */
    int clearSaslsmstVatNumberForUnconfirmed(SalesVatCreateRequest request);

    /** SASLSMST_ACVAT_TEMP VAT_NUMBER 초기화 (S타입 전용) */
    int clearTempVatNumberForUnconfirmed(SalesVatCreateRequest request);

    /** 미확정 ACVAT_AR_ITEM 삭제 */
    int deleteUnconfirmedAcvatArItem(SalesVatCreateRequest request);

    /** 미확정 ACVAT_AR 삭제 */
    int deleteUnconfirmedAcvatAr(SalesVatCreateRequest request);

    // ===== 부가세 생성 프로시저 변환용 =====

    /** SASLSMST_ACVAT_TEMP 대상 커서 조회 (S타입: 거래처별 그룹) */
    List<Map<String, Object>> selectTempTargetList(SalesVatCreateRequest request);

    /** SASLSMST 대상 커서 조회 (C타입: 거래처별 그룹) */
    List<Map<String, Object>> selectSaslsmstTargetListByCust(SalesVatCreateRequest request);

    /** SASLSMST 대상 커서 조회 (I타입: Invoice별) */
    List<Map<String, Object>> selectSaslsmstTargetListByInvoice(SalesVatCreateRequest request);

    /** CD_TAXCODE에서 dti_type, elec_yn 조회 */
    Map<String, Object> selectTaxCodeInfo(Map<String, Object> params);

    /** PF_ORG + PF_EMPLOYEE 공급자 정보 조회 */
    Map<String, Object> selectSupplierInfo(Map<String, Object> params);

    /** CD_CUSTOMER 공급받는자 정보 조회 */
    Map<String, Object> selectBuyerInfo(Map<String, Object> params);

    /** ACVAT_AR_S.NEXTVAL 채번 */
    BigDecimal selectNextVatNumber();

    /** ACVAT_AR 헤더 INSERT (부가세 생성용) */
    int insertAcvatAr(Map<String, Object> params);

    /** ACVAT_AR 헤더 INSERT (수정세금계산서 전용) */
    int insertAcvatArAmend(Map<String, Object> params);

    /** ACVAT_AR_ITEM INSERT - Invoice별 (유형 I) */
    int insertAcvatArItemByInvoice(Map<String, Object> params);

    /** ACVAT_AR_ITEM 직접 INSERT (수정세금계산서용 - 원본 아이템 복사) */
    int insertAcvatArItemDirect(Map<String, Object> params);

    /** ACVAT_AR_ITEM INSERT - 거래처별 (유형 S: TEMP 기반) */
    int insertAcvatArItemByCust(Map<String, Object> params);

    /** ACVAT_AR_ITEM INSERT - 거래처별 (유형 C: SASLSMST 직접) */
    int insertAcvatArItemByCustFromSaslsmst(Map<String, Object> params);

    /** SASLSMST에 VAT_NUMBER 업데이트 (I타입: Invoice별) */
    int updateSaslsmstVatNumber(Map<String, Object> params);

    /** SASLSMST에 VAT_NUMBER 업데이트 (C타입: 거래처별) */
    int updateSaslsmstVatNumberByCust(Map<String, Object> params);

    /** SASLSMST에 VAT_NUMBER 업데이트 (S타입: TEMP 기반) */
    int updateSaslsmstVatNumberByTemp(Map<String, Object> params);

    // ===== 수정세금계산서 프로시저 변환용 =====

    /** ACVAT_AR 조회 (batch_id 기준, 커서용) */
    List<Map<String, Object>> selectAcvatArByBatchId(BigDecimal batchId);

    /** 국세청 승인번호 조회 */
    String selectIssueId(String approveId);

    /** ACVAT_AR_ITEM 조회 (vatNumber 기준) */
    List<Map<String, Object>> selectAcvatArItemList(BigDecimal vatNumber);

    /** SASLSMST REL_VALUE 업데이트 (부(-) 수정세금계산서) */
    int updateSaslsmstRelValue(Map<String, Object> params);

    /** SASLSMST VAT_NUMBER 업데이트 (정(+) 수정세금계산서) */
    int updateSaslsmstVatNumberByRelValue(Map<String, Object> params);

    // ===== 전자발행 프로시저 변환용 =====

    /** CBOTAX 데이터 삭제 - ZDTV3T_AR_STAT */
    int deleteCbotaxArStat(BigDecimal batchId);

    /** CBOTAX 데이터 삭제 - ZDTV3T_AR_ITEM */
    int deleteCbotaxArItem(BigDecimal batchId);

    /** CBOTAX 데이터 삭제 - ZDTV3T_AR_HEAD */
    int deleteCbotaxArHead(BigDecimal batchId);

    /** CD_CUSTOMER 거래처 정보 조회 (전자발행용) */
    Map<String, Object> selectCustomerForDti(Map<String, Object> params);

    /** ACVAT_CONVERSATION_ID_S.NEXTVAL 채번 */
    BigDecimal selectNextConversationId();

    /** ZDTV3T_AR_HEAD INSERT */
    int insertCbotaxArHead(Map<String, Object> params);

    /** ACVAT_AR_ITEM 품목 집계 조회 (합산용) */
    Map<String, Object> selectAcvatArItemAgg(BigDecimal vatNumber);

    /** ZDTV3T_AR_ITEM INSERT */
    int insertCbotaxArItem(Map<String, Object> params);

    /** ZDTV3T_AR_STAT INSERT */
    int insertCbotaxArStat(Map<String, Object> params);

    /** ACVAT_AR UPDATE (elec_yn, auto_yn, asp_corp, dti_type) */
    int updateAcvatArForDti(Map<String, Object> params);

    /** CAR_VAT_EMAIL_T UPSERT (이메일 정보) */
    int upsertCarVatEmail(Map<String, Object> params);

    /** ZDTV3T_AR_HEAD 발행취소 업데이트 (AS-IS: DTI_STATUS_CHANGE - INTERFACE_NO, AEUSN, AEDAT) */
    int updateCbotaxArHeadStatus(Map<String, Object> params);

    // ===== 거래처 이메일 =====

    /** CD_CUSTOMER에서 EMAIL_ID 조회 */
    String selectCustomerEmail(String custno);

    /** CD_CUSTOMER의 EMAIL_ID 업데이트 */
    int updateCustomerEmail(Map<String, Object> params);

    // ===== 전자발행 상태 업데이트 =====

    /** 전자발행 상태(ATTRIBUTE10, AUTO_YN) 업데이트 */
    int updateAttribute(Map<String, Object> params);

    // ===== 전자발행 상태 일괄 조회용 =====

    /** 사업자등록번호 조회 (PF_OFFICE.CORP_NO) */
    String selectCorpNo(String officeId);

    /** 부가세번호 목록 → 승인번호 조회 */
    List<Map<String, Object>> selectApproveIdsByVatNumbers(List<String> vatNumbers);

    // ===== Taxbill365 전자발행용 =====

    /** ACVAT_AR 조회 (vatNumber 목록 기준, Taxbill365 전자발행 데이터 구성용) */
    List<Map<String, Object>> selectAcvatArByVatNumbers(List<String> vatNumbers);

    /** ACVAT_AR 업데이트 (Taxbill365 전자발행 결과: BATCH_ID, ATTRIBUTE10, APPROVE_ID) */
    int updateVatForTaxBill(Map<String, Object> params);

    // ===== DTT (거래명세서 포함) 전자발행용 =====

    /** DTT 품목코드별 distinct 건수 조회 */
    int selectDttMatCount(BigDecimal vatNumber);

    /** DTT 품목코드별 그룹 집계 조회 */
    List<Map<String, Object>> selectDttGroupedItems(Map<String, Object> params);

    // ===== CBOTAX 조회 (TAX_C001 발행용) =====

    /** ZDTV3T_AR_HEAD 조회 (INTERFACE_NO = batchId 기준, TAX_C001 전자발행 데이터 구성용) */
    List<Map<String, Object>> selectCbotaxHeadList(BigDecimal batchId);

    /** ZDTV3T_AR_ITEM 조회 (INV_SEQ 기준) */
    List<Map<String, Object>> selectCbotaxItemList(String invSeq);
}
