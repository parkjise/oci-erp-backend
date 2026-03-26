/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ListService.java (fcm-service)
 * 설명        : 공통 목록 조회 서비스 (FCM 전용)
 * 변경이력    :
 * - 2025.12.23 : System에서 FCM으로 이관
 */
package com.ocic.onerp.com.list.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ocic.onerp.com.list.dto.*;
import com.ocic.onerp.com.list.mapper.ListMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ListService {

    private final ListMapper listMapper;

    // ========== 회계 관련 ==========

    /**
     * 회계 지급은행번호 조회
     * 
     * @param request 조회 조건
     * @return 지급은행번호 목록
     */
    public List<ListResponse> selectAccPayBnkNbrList(AccPayBnkNbrRequest request) {
        return listMapper.selectAccPayBnkNbrList(request);
    }

    // ========== QA 관련 ==========

    /**
     * QA 조회 코드 조회 (QM 모듈)
     * 
     * @param request 조회 조건
     * @return QA 조회 코드 목록
     */
    public List<ListResponse> selectQaLookupDCodeList(QaLookupRequest request) {
        return listMapper.selectQaLookupDCodeList(request);
    }

    /**
     * QA 계획 조회 (QM 모듈)
     * 
     * @param request 조회 조건
     * @return QA 계획 목록
     */
    public List<ListResponse> selectQaPlanList(QaPlanRequest request) {
        return listMapper.selectQaPlanList(request);
    }

    // ========== 재고 관련 ==========

    /**
     * 재고 자재 종류 조회
     * 
     * @param request 조회 조건
     * @return 자재 종류 목록
     */
    public List<ListResponse> selectInvMatkindList(InvRequest request) {
        return listMapper.selectInvMatkindList(request);
    }

    /**
     * 재고 자재 코드 조회
     * 
     * @param request 조회 조건
     * @return 자재 코드 목록
     */
    public List<ListResponse> selectInvMatlcodeList(InvRequest request) {
        return listMapper.selectInvMatlcodeList(request);
    }

    /**
     * 재고 위치 조회
     * 
     * @param request 조회 조건
     * @return 위치 목록
     */
    public List<ListResponse> selectInvLocationList(InvRequest request) {
        return listMapper.selectInvLocationList(request);
    }

    /**
     * 재고 BL 번호 조회
     * 
     * @param request 조회 조건
     * @return BL 번호 목록
     */
    public List<ListResponse> selectInvBlNbrList(InvRequest request) {
        return listMapper.selectInvBlNbrList(request);
    }

    /**
     * 재고 창고 조회
     * 
     * @param request 조회 조건
     * @return 창고 목록
     */
    public List<ListResponse> selectSubinvList(InvRequest request) {
        return listMapper.selectSubinvList(request);
    }

    /**
     * 재고 재고량(FGI) 조회
     * 
     * @param request 조회 조건
     * @return 재고량(FGI) 목록
     */
    public List<ListResponse> selectOnhandFgiList(InvRequest request) {
        return listMapper.selectOnhandFgiList(request);
    }

    /**
     * 재고 재고량(LOT) 조회
     * 
     * @param request 조회 조건
     * @return 재고량(LOT) 목록
     */
    public List<ListResponse> selectOnhandLotList(InvRequest request) {
        return listMapper.selectOnhandLotList(request);
    }

    // ========== 부가세/세금 관련 ==========

    /**
     * 부가세 종류 조회
     * 
     * @param request 조회 조건
     * @return 부가세 종류 목록
     */
    public List<ListResponse> selectTaxKindList(TaxRequest request) {
        return listMapper.selectTaxKindList(request);
    }

    // ========== 공통 코드 조회 관련 ==========

    /**
     * TR 조회 코드 조회
     * 
     * @param request 조회 조건
     * @return TR 조회 코드 목록
     */
    public List<ListResponse> selectTrLookupList(LookupRequest request) {
        return listMapper.selectTrLookupList(request);
    }

    /**
     * COM 조회 코드 조회
     * 
     * @param request 조회 조건
     * @return COM 조회 코드 목록
     */
    public List<ListResponse> selectComLookupCodeList(LookupRequest request) {
        return listMapper.selectComLookupCodeList(request);
    }

    /**
     * CTD 조회 코드 조회
     * 
     * @param request 조회 조건
     * @return CTD 조회 코드 목록
     */
    public List<ListResponse> selectCtdLookupCodeList(LookupRequest request) {
        return listMapper.selectCtdLookupCodeList(request);
    }

    /**
     * DTI 상태 코드 조회
     * 
     * @param request 조회 조건
     * @return DTI 상태 코드 목록
     */
    public List<ListResponse> selectdtiStatusCodeList(CommonListRequest request) {
        return listMapper.selectdtiStatusCodeList(request);
    }

    // ========== CMMS 관련 ==========

    /**
     * CMMS 조회 코드1 조회
     * 
     * @param request 조회 조건
     * @return CMMS 조회 코드1 목록
     */
    public List<ListResponse> selectCmmLookupCodeList1(CmmLookupRequest request) {
        return listMapper.selectCmmLookupCodeList1(request);
    }

    /**
     * CMMS 조회 코드2 조회
     * 
     * @param request 조회 조건
     * @return CMMS 조회 코드2 목록
     */
    public List<ListResponse> selectCmmLookupCodeList2(CmmLookupRequest request) {
        return listMapper.selectCmmLookupCodeList2(request);
    }

    /**
     * CMMS 조회 코드3 조회
     * 
     * @param request 조회 조건
     * @return CMMS 조회 코드3 목록
     */
    public List<ListResponse> selectCmmLookupCodeList3(CmmLookupRequest request) {
        return listMapper.selectCmmLookupCodeList3(request);
    }

    /**
     * CMMS 조회 동기화 코드 조회
     * 
     * @param request 조회 조건
     * @return CMMS 조회 동기화 코드 목록
     */
    public List<ListResponse> selectCmmLookupSyncCodeList(CmmLookupRequest request) {
        return listMapper.selectCmmLookupSyncCodeList(request);
    }

    // ========== 생산(WIP) 관련 ==========

    /**
     * 생산 기준정보 조회
     * 
     * @param request 조회 조건
     * @return 생산 기준정보 목록
     */
    public List<ListResponse> selectWipLookups(WipRequest request) {
        return listMapper.selectWipLookups(request);
    }

    /**
     * 생산 트랜잭션 유형 조회
     * 
     * @param request 조회 조건
     * @return 생산 트랜잭션 유형 목록
     */
    public List<ListResponse> selectWipTType(WipRequest request) {
        return listMapper.selectWipTType(request);
    }

    // ========== 프로젝트 관련 ==========

    /**
     * 공정 라인 코드 조회
     * 
     * @param request 조회 조건
     * @return 공정 라인 코드 목록
     */
    public List<ListResponse> selectProcLineCdeList(ProjectRequest request) {
        return listMapper.selectProcLineCdeList(request);
    }

    // ========== 기타 ==========

    /**
     * 국가 조회
     * 
     * @param request 조회 조건
     * @return 국가 목록
     */
    public List<ListResponse> selectNationList(CommonListRequest request) {
        return listMapper.selectNationList(request);
    }

    /**
     * 중요도 기준 조회
     * 
     * @param request 조회 조건
     * @return 중요도 기준 목록
     */
    public List<ListResponse> selectImportanceStdList(CmmLookupRequest request) {
        return listMapper.selectImportanceStdList(request);
    }

    // ========== 2차 추가 이관 API (1/3) ==========

    // 회계
    public List<ListResponse> selectAccCstCdeList(OrgRequest request) {
        return listMapper.selectAccCstCdeList(request);
    }

    public List<ListResponse> selectAccNbrTrList(BankRequest request) {
        return listMapper.selectAccNbrTrList(request);
    }

    public List<ListResponse> selectAccountTypeList(LookupRequest request) {
        return listMapper.selectAccountTypeList(request);
    }

    public List<ListResponse> selectAcctAcaccdeInvList(AcctAcaccdeInvRequest request) {
        return listMapper.selectAcctAcaccdeInvList(request);
    }

    // 은행
    public List<ListResponse> selectBankAccountList(BankRequest request) {
        return listMapper.selectBankAccountList(request);
    }

    public List<ListResponse> selectBankCdeList(BankRequest request) {
        return listMapper.selectBankCdeList(request);
    }

    public List<ListResponse> selectBankCdeTrList(BankRequest request) {
        return listMapper.selectBankCdeTrList(request);
    }

    public List<ListResponse> selectBankOnlyList(BankRequest request) {
        return listMapper.selectBankOnlyList(request);
    }

    public List<ListResponse> selectBankRgnList(BankRequest request) {
        return listMapper.selectBankRgnList(request);
    }

    // 재고 (1/2)
    public List<ListResponse> selectInvCstCdeList(InvRequest request) {
        return listMapper.selectInvCstCdeList(request);
    }

    public List<ListResponse> selectInvOrgList(InvRequest request) {
        return listMapper.selectInvOrgList(request);
    }

    public List<ListResponse> selectInvCateg1List(InvRequest request) {
        return listMapper.selectInvCateg1List(request);
    }

    public List<ListResponse> selectInvCateg2List(InvRequest request) {
        return listMapper.selectInvCateg2List(request);
    }

    public List<ListResponse> selectInvCateg3List(InvRequest request) {
        return listMapper.selectInvCateg3List(request);
    }

    public List<ListResponse> selectInvCateg4List(InvRequest request) {
        return listMapper.selectInvCateg4List(request);
    }

    public List<ListResponse> selectInvCateg5List(InvRequest request) {
        return listMapper.selectInvCateg5List(request);
    }

    public List<ListResponse> selectInvCategArr1List(InvRequest request) {
        return listMapper.selectInvCategArr1List(request);
    }

    public List<ListResponse> selectInvCategArr2List(InvRequest request) {
        return listMapper.selectInvCategArr2List(request);
    }

    // 재고 (2/2)
    public List<ListResponse> selectInvOrgCateg1List(InvRequest request) {
        return listMapper.selectInvOrgCateg1List(request);
    }

    public List<ListResponse> selectInvOrgCateg2List(InvRequest request) {
        return listMapper.selectInvOrgCateg2List(request);
    }

    public List<ListResponse> selectItemGroupList(InvRequest request) {
        return listMapper.selectItemGroupList(request);
    }

    public List<ListResponse> selectItmgrp1List(InvRequest request) {
        return listMapper.selectItmgrp1List(request);
    }

    public List<ListResponse> selectItmgrp2List(InvRequest request) {
        return listMapper.selectItmgrp2List(request);
    }

    public List<ListResponse> selectItmgrp3List(InvRequest request) {
        return listMapper.selectItmgrp3List(request);
    }

    // 부가세/세금
    public List<ListResponse> selectTaxCodeList(TaxRequest request) {
        return listMapper.selectTaxCodeList(request);
    }

    public List<ListResponse> selectTaxCate1List(TaxRequest request) {
        return listMapper.selectTaxCate1List(request);
    }

    public List<ListResponse> selectTaxCate2List(TaxRequest request) {
        return listMapper.selectTaxCate2List(request);
    }

    public List<ListResponse> selectTaxCode3List(TaxRequest request) {
        return listMapper.selectTaxCode3List(request);
    }

    // 지급조건
    public List<ListResponse> selectTermsCodeList(PaymentTermsRequest request) {
        return listMapper.selectTermsCodeList(request);
    }

    public List<ListResponse> selectPaymentTermsList(PaymentTermsRequest request) {
        return listMapper.selectPaymentTermsList(request);
    }

    public List<ListResponse> selectPaymentTerms2List(PaymentTermsRequest request) {
        return listMapper.selectPaymentTerms2List(request);
    }

    // 공통 코드 조회 (2/2)
    public List<ListResponse> selectCacLookupsList(LookupRequest request) {
        return listMapper.selectCacLookupsList(request);
    }

    public List<ListResponse> selectCostLookupsList(LookupRequest request) {
        return listMapper.selectCostLookupsList(request);
    }

    // 원가
    public List<ListResponse> selectCdCostcodeList(CostRequest request) {
        return listMapper.selectCdCostcodeList(request);
    }

    public List<ListResponse> selectCdCostcodeWip(CostRequest request) {
        return listMapper.selectCdCostcodeWip(request);
    }

    public List<ListResponse> selectCdCostcodeCostWip(CostRequest request) {
        return listMapper.selectCdCostcodeCostWip(request);
    }

    public List<ListResponse> selectCostPartList(LookupRequest request) {
        return listMapper.selectCostPartList(request);
    }

    // 생산(WIP) (2/2)
    public List<ListResponse> selectCmdeptcdWip(WipRequest request) {
        return listMapper.selectCmdeptcdWip(request);
    }

    // 거래 유형
    public List<ListResponse> selectTransactionTypeList(TransactionRequest request) {
        return listMapper.selectTransactionTypeList(request);
    }

    public List<ListResponse> selectTransactionTypeArList(TransactionRequest request) {
        return listMapper.selectTransactionTypeArList(request);
    }

    public List<ListResponse> selectTransactionTypeOmList(TransactionRequest request) {
        return listMapper.selectTransactionTypeOmList(request);
    }

    // 프로젝트 (2/2)
    public List<ListResponse> selectProjectCodeList(ProjectRequest request) {
        return listMapper.selectProjectCodeList(request);
    }

    public List<ListResponse> selectProjectCode2List(ProjectRequest request) {
        return listMapper.selectProjectCode2List(request);
    }

    public List<ListResponse> selectProjectCode3List(ProjectRequest request) {
        return listMapper.selectProjectCode3List(request);
    }

    // SCM
    public List<ListResponse> selectItemGroupSCMList(InvRequest request) {
        return listMapper.selectItemGroupSCMList(request);
    }

    public List<ListResponse> selectItemGunSCMList(InvRequest request) {
        return listMapper.selectItemGunSCMList(request);
    }

    // ========== 주문(Order) 관련 ==========

    /**
     * 주문 타입 코드 조회
     * 
     * @param request 조회 조건
     * @return 주문 타입 코드 목록
     */
    public List<ListResponse> selectOrdTypeList(OrderRequest request) {
        return listMapper.selectOrdTypeList(request);
    }

    /**
     * 수불 트랜잭션 유형 조회
     * 
     * @param request 조회 조건
     * @return 수불 트랜잭션 유형 목록
     */
    public List<ListResponse> selectMtlTranTypeList(MtlTranTypeRequest request) {
        return listMapper.selectMtlTranTypeList(request);
    }

    // ========== 예산(Budget) 관련 ==========

    /**
     * 예산 년도 조회
     * 
     * @param request 조회 조건
     * @return 예산 년도 목록
     */
    public List<ListResponse> selectBgYearList(BudgetRequest request) {
        return listMapper.selectBgYearList(request);
    }
}
