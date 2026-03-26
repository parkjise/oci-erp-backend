/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ListMapper.java (fcm-service)
 * 설명        : 공통 목록 조회 매퍼 (FCM 전용)
 * 변경이력    :
 * - 2025.12.23 : System에서 FCM으로 이관
 */
package com.ocic.onerp.com.list.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.com.list.dto.*;

@Mapper
public interface ListMapper {

    // ========== 회계 관련 ==========
    List<ListResponse> selectAccPayBnkNbrList(AccPayBnkNbrRequest request);

    // ========== QA 관련 ==========
    List<ListResponse> selectQaLookupDCodeList(QaLookupRequest request);

    List<ListResponse> selectQaPlanList(QaPlanRequest request);

    // ========== 재고 관련 ==========
    List<ListResponse> selectInvMatkindList(InvRequest request);

    List<ListResponse> selectInvMatlcodeList(InvRequest request);

    List<ListResponse> selectInvLocationList(InvRequest request);

    List<ListResponse> selectInvBlNbrList(InvRequest request);

    List<ListResponse> selectSubinvList(InvRequest request);

    List<ListResponse> selectOnhandFgiList(InvRequest request);

    List<ListResponse> selectOnhandLotList(InvRequest request);

    // ========== 부가세/세금 관련 ==========
    List<ListResponse> selectTaxKindList(TaxRequest request);

    // ========== 공통 코드 조회 관련 ==========
    List<ListResponse> selectTrLookupList(LookupRequest request);

    List<ListResponse> selectComLookupCodeList(LookupRequest request);

    List<ListResponse> selectCtdLookupCodeList(LookupRequest request);

    List<ListResponse> selectdtiStatusCodeList(CommonListRequest request);

    // ========== CMMS 관련 ==========
    List<ListResponse> selectCmmLookupCodeList1(CmmLookupRequest request);

    List<ListResponse> selectCmmLookupCodeList2(CmmLookupRequest request);

    List<ListResponse> selectCmmLookupCodeList3(CmmLookupRequest request);

    List<ListResponse> selectCmmLookupSyncCodeList(CmmLookupRequest request);

    // ========== 생산(WIP) 관련 ==========
    List<ListResponse> selectWipLookups(WipRequest request);

    List<ListResponse> selectWipTType(WipRequest request);

    // ========== 프로젝트 관련 ==========
    List<ListResponse> selectProcLineCdeList(ProjectRequest request);

    // ========== 기타 ==========
    List<ListResponse> selectNationList(CommonListRequest request);

    List<ListResponse> selectImportanceStdList(CmmLookupRequest request);

    // ========== 2차 추가 이관 API ==========

    // 회계
    List<ListResponse> selectAccCstCdeList(OrgRequest request);

    List<ListResponse> selectAccNbrTrList(BankRequest request);

    List<ListResponse> selectAccountTypeList(LookupRequest request);

    List<ListResponse> selectAcctAcaccdeInvList(AcctAcaccdeInvRequest request);

    // 은행
    List<ListResponse> selectBankAccountList(BankRequest request);

    List<ListResponse> selectBankCdeList(BankRequest request);

    List<ListResponse> selectBankCdeTrList(BankRequest request);

    List<ListResponse> selectBankOnlyList(BankRequest request);

    List<ListResponse> selectBankRgnList(BankRequest request);

    // 재고
    List<ListResponse> selectInvCstCdeList(InvRequest request);

    List<ListResponse> selectInvOrgList(InvRequest request);

    List<ListResponse> selectInvCateg1List(InvRequest request);

    List<ListResponse> selectInvCateg2List(InvRequest request);

    List<ListResponse> selectInvCateg3List(InvRequest request);

    List<ListResponse> selectInvCateg4List(InvRequest request);

    List<ListResponse> selectInvCateg5List(InvRequest request);

    List<ListResponse> selectInvCategArr1List(InvRequest request);

    List<ListResponse> selectInvCategArr2List(InvRequest request);

    List<ListResponse> selectInvOrgCateg1List(InvRequest request);

    List<ListResponse> selectInvOrgCateg2List(InvRequest request);

    List<ListResponse> selectItemGroupList(InvRequest request);

    List<ListResponse> selectItmgrp1List(InvRequest request);

    List<ListResponse> selectItmgrp2List(InvRequest request);

    List<ListResponse> selectItmgrp3List(InvRequest request);

    List<ListResponse> selectItemGroupSCMList(InvRequest request);

    List<ListResponse> selectItemGunSCMList(InvRequest request);

    // 부가세/세금
    List<ListResponse> selectTaxCodeList(TaxRequest request);

    List<ListResponse> selectTaxCate1List(TaxRequest request);

    List<ListResponse> selectTaxCate2List(TaxRequest request);

    List<ListResponse> selectTaxCode3List(TaxRequest request);

    // 지급조건
    List<ListResponse> selectTermsCodeList(PaymentTermsRequest request);

    List<ListResponse> selectPaymentTermsList(PaymentTermsRequest request);

    List<ListResponse> selectPaymentTerms2List(PaymentTermsRequest request);

    // 공통 코드
    List<ListResponse> selectCacLookupsList(LookupRequest request);

    List<ListResponse> selectCostLookupsList(LookupRequest request);

    // 원가
    List<ListResponse> selectCdCostcodeList(CostRequest request);

    List<ListResponse> selectCdCostcodeWip(CostRequest request);

    List<ListResponse> selectCdCostcodeCostWip(CostRequest request);

    List<ListResponse> selectCostPartList(LookupRequest request);

    // 생산(WIP)
    List<ListResponse> selectCmdeptcdWip(WipRequest request);

    // 거래 유형
    List<ListResponse> selectTransactionTypeList(TransactionRequest request);

    List<ListResponse> selectTransactionTypeArList(TransactionRequest request);

    List<ListResponse> selectTransactionTypeOmList(TransactionRequest request);

    // 프로젝트
    List<ListResponse> selectProjectCodeList(ProjectRequest request);

    List<ListResponse> selectProjectCode2List(ProjectRequest request);

    List<ListResponse> selectProjectCode3List(ProjectRequest request);

    // ========== 주문(Order) 관련 ==========
    List<ListResponse> selectOrdTypeList(OrderRequest request);

    // ========== 수불 트랜잭션 관련 ==========
    List<ListResponse> selectMtlTranTypeList(MtlTranTypeRequest request);

    // ========== 예산(Budget) 관련 ==========
    List<ListResponse> selectBgYearList(BudgetRequest request);
}
