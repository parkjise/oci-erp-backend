/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalProcessMapper.java
 * 설명        : 결재 승인 프로세스 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.13 : AI Assistant (신규 작성)
 */
package com.ocic.onerp.appr.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 결재 승인 프로세스에 필요한 모든 쿼리를 정의하는 MyBatis Mapper
 */
@Mapper
public interface ApprovalProcessMapper {
    
    // ===== WIP 생산 관련 =====
    int updateWipProductHeader(Map<String, Object> param);
    int updateWipProductDetail(Map<String, Object> param);
    
    // ===== 구매요청 관련 =====
    // (메일 발송만 처리, 비즈니스 로직 없음)
    
    // ===== 권한신청 관련 =====
    Map<String, Object> selectApprovalRoleData(Long docId);
    List<Map<String, Object>> selectApprovalRoleItems(Long docId);
    int insertRoleType(Map<String, Object> item);
    int deleteRoleType(Map<String, Object> item);
    int insertUserOrg(Map<String, Object> item);
    int deleteUserOrg(Map<String, Object> item);
    int insertRoleHistory(Map<String, Object> item);
    int updateApprovalRoleStatus(@Param("docId") Long docId);
    
    // ===== KTNET 이관 =====
    Map<String, Object> selectKtnetTransferData(Long docId);
    int insertKtnetTransfer(Map<String, Object> data);
    
    // ===== 지출결의 관련 =====
    Map<String, Object> selectApPaymentInfo(Long docId);
    
    // ===== 지급처리 관련 =====
    Map<String, Object> selectPaymentInfo(Long docId);
    int updatePaymentApprovalStatus(Map<String, Object> param);
    List<Map<String, Object>> selectBatchPaymentList(Long docId);
    int insertApprovalTemp(Map<String, Object> param);
    
    // ===== HR 관련 =====
    Map<String, Object> selectVacationApprovalInfo(Long docId);
    int selectWorkTypeCount(@Param("officeId") String officeId, 
                             @Param("empyId") String empyId,
                             @Param("startDate") java.util.Date startDate,
                             @Param("endDate") java.util.Date endDate);
    int updateWorkPlanForVacation(@Param("officeId") String officeId,
                                   @Param("empyId") String empyId,
                                   @Param("workDate") java.util.Date workDate);
    
    List<Map<String, Object>> selectWorkPlanChangeList(Long docId);
    int backupWorkPlan(Map<String, Object> change);
    int updateWorkPlan(Map<String, Object> change);
    
    // ===== 매출 관련 =====
    Map<String, Object> selectSalesInfo(Long docId);
    List<Map<String, Object>> selectSalesOrderList(Long docId);
    List<Map<String, Object>> selectCreditSalesList(Long docId);
    
    // ===== 회계 관련 =====
    Map<String, Object> selectCardInfo(Long docId);
    int updateCardUseApproval(Map<String, Object> param);
    int selectCustomerCount(@Param("cardKey") String cardKey);
    int updateCustomerActive(@Param("cardKey") String cardKey);
    int insertNewCustomer(Map<String, Object> param);
    String selectMaxOffice();
    
    // ===== 담보 관련 =====
    List<Map<String, Object>> selectCollateralList(Long docId);
    List<Map<String, Object>> selectCollateralReturnList(Long docId);
    int insertCollateralHistory(Map<String, Object> collateral);
    int updateCollateralStatus(Map<String, Object> collateral);
    int updateCollateralReturnStatus(Map<String, Object> collateral);
    
    // ===== 투자계획 관련 =====
    int updateInvestPlanHeader(Map<String, Object> param);
    int updateInvestPlanDetail(Map<String, Object> param);
    
    // ===== 계좌변경 관련 =====
    Map<String, Object> selectCustomerAcctChange(Long docId);
    int updateAcctChangeApproval(Map<String, Object> param);
    int updateDefaultAcctToN(@Param("custNo") String custNo);
    int insertNewCustomerAcct(Map<String, Object> param);
    int deleteAcctChangeRequest(Long docId);
    
    // ===== 내용증명 관련 =====
    Map<String, Object> selectNotePayableInfo(Long docId);
    int updateNotePayableApproval(Map<String, Object> param);
    
    // ===== L/C 협조전 관련 =====
    Map<String, Object> selectLcCoopInfo(Long docId);
    Integer selectMaxAmendDegree(@Param("officeId") String officeId, 
                                  @Param("lcNo") String lcNo);
    int updateLcCoopAmendDegree(Map<String, Object> param);
    
    // ===== TR 슬립 관련 =====
    int updateTrSlipHeader(Map<String, Object> param);
    int updateTrSlipDetail(Map<String, Object> param);
    Long selectSlpHeaderIdByDocId(@Param("docId") Long docId);
}
