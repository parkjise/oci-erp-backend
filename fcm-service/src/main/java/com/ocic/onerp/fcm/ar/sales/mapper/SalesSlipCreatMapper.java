/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SalesSlipCreatMapper.java (fcm-service)
 * 설명        : 매출전표 생성 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.07 :  (최초 작성)
 * - 2026.02.12 :  (P_CRT_SALES_INV 프로시저 서비스 변환)
 */
package com.ocic.onerp.fcm.ar.sales.mapper;

import com.ocic.onerp.fcm.ar.sales.dto.request.SalesSlipCreatData;
import com.ocic.onerp.fcm.ar.sales.dto.request.SalesSlipCreatSrchRequest;
import com.ocic.onerp.fcm.ar.sales.dto.response.SalesSlipCreatListResponse;
import com.ocic.onerp.fcm.ar.sales.dto.vo.SaOrdShipDetailVo;
import com.ocic.onerp.fcm.ar.sales.dto.vo.SaOrdShipVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Mapper
public interface SalesSlipCreatMapper {

  // ========================================
  // 기존 메서드
  // ========================================

  List<SalesSlipCreatListResponse> selectSalesSlipCreatList(SalesSlipCreatSrchRequest request);

  int updateShipDetail(@Param("data") SalesSlipCreatData data);

  List<SaOrdShipVo> selectSaOrdShipList(@Param("docId") Long docId);

  // ========================================
  // 시퀀스 조회
  // ========================================

  Long getNextSlsMstPreId();

  Long getNextSlsMstId();

  Long getNextSlsDtlPreId();

  Long getNextSlsDtlId();

  Long getNextApplyId();

  Long getNextGlInterfaceSeq();

  // ========================================
  // Oracle 함수 호출
  // ========================================

  String getOrdPayTerms(@Param("officeId") String officeId,
      @Param("orgId") String orgId,
      @Param("ordNo") String ordNo);

  String getCustPayTermsAr(@Param("officeId") String officeId,
      @Param("billCustno") String billCustno);

  String getDueDate(@Param("officeId") String officeId,
      @Param("shipDate") String shipDate,
      @Param("paymentTerms") String paymentTerms);

  String getCustName(@Param("officeId") String officeId,
      @Param("custno") String custno);

  String getItemItemgrp2Code(@Param("officeId") String officeId,
      @Param("orgId") String orgId,
      @Param("matcode") String matcode);

  String getDvsCde(@Param("officeId") String officeId,
      @Param("dept") String dept);

  String getRspnOffice(@Param("officeId") String officeId);

  String getVatDeptOrg(@Param("officeId") String officeId,
      @Param("disposalOrgId") String disposalOrgId);

  String getItemToAccCde(@Param("officeId") String officeId,
      @Param("orgId") String orgId,
      @Param("matcode") String matcode);

  String getCreditTransType(@Param("officeId") String officeId,
      @Param("transType") String transType);

  String getSaetcAbbrv(@Param("officeId") String officeId,
      @Param("groupItem") String groupItem,
      @Param("codeItem") String codeItem);

  String getCmetcName(@Param("officeId") String officeId,
      @Param("groupItem") String groupItem,
      @Param("codeItem") String codeItem);

  String getAutoAccCde(@Param("officeId") String officeId,
      @Param("module") String module,
      @Param("accType") String accType,
      @Param("accItem") String accItem,
      @Param("accClass") String accClass);

  // ========================================
  // 상세 데이터 조회
  // ========================================

  List<SaOrdShipDetailVo> selectSaOrdShipDetailList(Map<String, Object> params);

  Map<String, Object> selectSaslsmst(@Param("slsMstId") Long slsMstId);

  List<Map<String, Object>> selectSaslsdtlGrouped(@Param("slsMstId") Long slsMstId);

  Map<String, Object> selectSaslsmstApply(@Param("applyId") Long applyId);

  Map<String, Object> selectAccountCodeOptions(@Param("officeId") String officeId,
      @Param("accCode") String accCode);

  Map<String, Object> selectTransactionType(@Param("transactionId") Long transactionId,
      @Param("accCode") String accCode);

  String selectMaxMatcode(@Param("slsMstId") Long slsMstId);

  // ========================================
  // INSERT
  // ========================================

  void insertSaslsmstPre(Map<String, Object> params);

  void insertSaslsmst(Map<String, Object> params);

  void insertSaslsdtlPre(Map<String, Object> params);

  void insertSaslsdtl(Map<String, Object> params);

  void insertSaslsmstApply(Map<String, Object> params);

  void insertGlInterface(Map<String, Object> params);

  // ========================================
  // UPDATE
  // ========================================

  void updateSaslsmstComplete(@Param("slsMstId") Long slsMstId,
      @Param("userId") String userId);

  void updateSashipDStatus(Map<String, Object> params);

  void updateSaslsmstReceiptAmt(@Param("slsMstId") Long slsMstId);

  void updateSaslsmstSplitYn(@Param("slsMstPreId") Long slsMstPreId);

  void updateSaslsmstSlipId(@Param("slsMstId") Long slsMstId,
      @Param("slpHeaderId") Long slpHeaderId,
      @Param("userId") String userId);

  void updateSaslsmstAttribute9(@Param("slsMstId") Long slsMstId,
      @Param("applyId") Long applyId);

  void updateSaslsmstApplySlpHeaderId(@Param("applyId") Long applyId,
      @Param("slpHeaderId") Long slpHeaderId,
      @Param("glDate") String glDate);

  void updateSaslsmstAmountsFromDetail(@Param("slsMstId") Long slsMstId);

  void updateSaslsdtlItemDiff(@Param("slsDtlId") Long slsDtlId,
      @Param("itemDiff") BigDecimal itemDiff,
      @Param("funcCur") String funcCur);

  void updateSaslsdtlVatDiff(@Param("slsDtlId") Long slsDtlId,
      @Param("vatDiff") BigDecimal vatDiff,
      @Param("funcCur") String funcCur);

  void updateSashipDStatusRevert(Map<String, Object> params);

  // ========================================
  // 집계/카운트
  // ========================================

  int countSaslsmstByPreId(@Param("slsMstPreId") Long slsMstPreId);

  BigDecimal getArRevAmt(@Param("slsMstId") Long slsMstId);

  BigDecimal getArVatAmt(@Param("slsMstId") Long slsMstId);

  Map<String, Object> selectCreditDiffInfo(@Param("slsMstId") Long slsMstId);
}
