/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SalesSlipCreatService.java (fcm-service)
 * 설명        : 매출전표 생성 서비스
 *              P_CRT_SALES_INV 프로시저를 Java 서비스로 변환
 * 변경이력    :
 * - 2026.01.07 :  (최초 작성)
 * - 2026.02.12 :  (P_CRT_SALES_INV 프로시저 서비스 변환)
 */
package com.ocic.onerp.fcm.ar.sales.service;

import com.ocic.onerp.fcm.ar.sales.dto.request.SalesSlipCreatData;
import com.ocic.onerp.fcm.ar.sales.dto.request.SalesSlipCreatSaveRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.SalesSlipCreatSrchRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.SalesSlipTransferRequest;
import com.ocic.onerp.fcm.ar.sales.dto.response.SalesSlipCreatListResponse;
import com.ocic.onerp.fcm.ar.sales.dto.response.SalesSlipTransferResponse;
import com.ocic.onerp.fcm.ar.sales.dto.vo.SaOrdShipDetailVo;
import com.ocic.onerp.fcm.ar.sales.dto.vo.SaOrdShipVo;
import com.ocic.onerp.fcm.ar.sales.mapper.SalesSlipCreatMapper;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceDeleteRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceImportRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.response.GlInterfaceResultResponse;
import com.ocic.onerp.fcm.gl.intrfc.service.GlInterfaceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class SalesSlipCreatService {

  private static final String FUNC_CUR = "KRW";
  private static final String PGM_ID = "W_AR_AB101E0";
  private static final String TERMINAL_ID = "1";

  private final SalesSlipCreatMapper salesSlipCreatMapper;
  private final GlInterfaceService glInterfaceService;

  /**
   * 매출전표 생성 목록 조회
   */
  @Transactional(readOnly = true)
  public List<SalesSlipCreatListResponse> selectSalesSlipCreatList(
      SalesSlipCreatSrchRequest request) {
    log.debug("매출전표 생성 목록 조회 - 검색 조건: {}", request);
    return salesSlipCreatMapper.selectSalesSlipCreatList(request);
  }

  /**
   * 매출전표 생성 데이터 저장
   */
  @Transactional(readOnly = false)
  public int saveSalesSlipCreat(SalesSlipCreatSaveRequest request) {
    log.debug("매출전표 생성 데이터 저장 - 데이터 건수: {}", request.getList().size());

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    String userId = authentication.getName();

    int updatedCount = 0;

    for (SalesSlipCreatData data : request.getList()) {
      data.setLastUpdatedBy(userId);

      if ("U".equals(data.getRowStatus())) {
        int result = salesSlipCreatMapper.updateShipDetail(data);
        updatedCount += result;
        log.debug("출하 상세 수정 완료 - SHIP_SEQ_ID: {}, 결과: {}", data.getShipSeqId(), result);
      }
    }

    log.info("매출전표 생성 데이터 저장 완료 - 총 {}건 수정", updatedCount);
    return updatedCount;
  }

  /**
   * 매출이관 처리
   * P_CRT_SALES_INV 프로시저를 Java로 변환한 메인 메서드
   */
  @Transactional(readOnly = false)
  public SalesSlipTransferResponse transferSalesSlip(SalesSlipTransferRequest request) {
    log.debug("매출이관 처리 시작 - 문서 ID: {}", request.getDocId());

    try {
      // 1. saordshp_v 뷰에서 Master 레코드 목록 조회 (c_shp_m 커서)
      List<SaOrdShipVo> orderList = salesSlipCreatMapper.selectSaOrdShipList(request.getDocId());

      if (orderList == null || orderList.isEmpty()) {
        log.warn("매출이관 대상 데이터가 없습니다. - 문서 ID: {}", request.getDocId());
        return new SalesSlipTransferResponse("E", "매출이관 대상 데이터가 없습니다.", 0);
      }

      log.info("매출이관 대상 데이터 조회 완료 - 건수: {}", orderList.size());

      int processedCount = 0;
      Long slsMstPreId = null;

      // 2. Master 루프 (OPEN c_shp_m; LOOP)
      for (SaOrdShipVo master : orderList) {
        String userId = master.getUserId();

        // 2-1. 결제조건 조회
        String paymentTerms = salesSlipCreatMapper.getOrdPayTerms(
            master.getOfficeId(), master.getOrgId(), master.getOrdNo());
        if (paymentTerms == null || paymentTerms.isEmpty()) {
          paymentTerms = salesSlipCreatMapper.getCustPayTermsAr(
              master.getOfficeId(), master.getBillCustno());
        }

        // 2-2. 만기일 계산
        String dueDate = salesSlipCreatMapper.getDueDate(
            master.getOfficeId(), master.getSalesDate(), paymentTerms);

        // 2-3. Invoice/Credit 결정
        String invoiceType = "R".equals(master.getTransGroupType()) ? "Credit" : "Invoice";

        // 2-4. Pre Sales Master 생성 (sale_rem='1.General'일 때만)
        if ("1.General".equals(master.getSaleRem())) {
          slsMstPreId = salesSlipCreatMapper.getNextSlsMstPreId();
          log.debug("slsMstPreId: {}", slsMstPreId);

          BigDecimal revAmtF = nvl(master.getRevAmtF());
          BigDecimal vatAmtF = nvl(master.getVatAmtF());
          BigDecimal revAmt = nvl(master.getRevAmt());
          BigDecimal vatAmt = nvl(master.getVatAmt());

          Map<String, Object> preParams = new HashMap<>();
          preParams.put("slsMstPreId", slsMstPreId);
          preParams.put("officeId", master.getOfficeId());
          preParams.put("orgId", master.getOrgId());
          preParams.put("salesNo", null);
          preParams.put("invoiceType", invoiceType);
          preParams.put("salesDate", master.getSalesDate());
          preParams.put("custno", master.getCustno());
          preParams.put("billCustno", master.getBillCustno());
          preParams.put("shipCustno", master.getShipCustno());
          preParams.put("salesPerson", master.getSalesPerson());
          preParams.put("salesDept", master.getRecDept());
          preParams.put("dvs", master.getDvs());
          preParams.put("curUnit", master.getCurUnit());
          preParams.put("exchgType", master.getExchgType());
          preParams.put("exchgRate", master.getExchgRate());
          preParams.put("revenueAmt", revAmtF);
          preParams.put("vatAmt", vatAmtF);
          preParams.put("receivableAmt", revAmtF.add(vatAmtF));
          preParams.put("revenueAmtKr", revAmt);
          preParams.put("vatAmtKr", vatAmt);
          preParams.put("receivableAmtKr", revAmt.add(vatAmt));
          preParams.put("ordType", master.getOrdType());
          preParams.put("ordKind", master.getOrdKind());
          preParams.put("userId", userId);
          preParams.put("dueDate", dueDate);
          preParams.put("paymentTerms", paymentTerms);
          preParams.put("description", null);
          preParams.put("channel", master.getChannel());
          preParams.put("channel2", master.getChannel2());
          preParams.put("channel3", master.getChannel3());
          preParams.put("vatType", master.getVatType());
          preParams.put("subOrgId", master.getSubOrgId());
          preParams.put("ordNo", master.getOrdNo());
          preParams.put("transType", master.getTransType());
          preParams.put("recAccCde", master.getRecAccCde());
          preParams.put("vatKind", master.getVatKind());
          preParams.put("contractNo", master.getContractNo());
          preParams.put("ciNo", master.getCiNo());
          preParams.put("custPoNo", master.getCustPoNo());
          preParams.put("inputGubun", master.getInputGubun());
          preParams.put("contractNo2", master.getContractNo());
          preParams.put("onBoardDate", master.getOnBoardDate());

          salesSlipCreatMapper.insertSaslsmstPre(preParams);
        }

        // 2-5. Sales Master 생성
        Long slsMstId = salesSlipCreatMapper.getNextSlsMstId();
        String salesNo = String.format("%010d", slsMstId);

        // description 생성
        String custnm = master.getCustnm();
        String matname = master.getMatname();
        BigDecimal ordQty = master.getOrdQty();
        BigDecimal ordPrice = master.getOrdPrice();
        String description = formatSalesDate(master.getSalesDate()) + "_" + nvlStr(matname) + "_" + nvlStr(custnm)
            + "_" + formatQty(ordQty) + " * " + formatPrice(ordPrice);

        // item_type 결정
        String itemType;
        switch (nvlStr(master.getSaleRem())) {
          case "2.판촉비":
            itemType = "Save/Coupon";
            break;
          case "4.택배비":
            itemType = "Delivery";
            break;
          case "3.상품권정산":
            itemType = "Point";
            break;
          default:
            itemType = "Item";
            break;
        }

        BigDecimal revAmtF = nvl(master.getRevAmtF());
        BigDecimal vatAmtF = nvl(master.getVatAmtF());
        BigDecimal revAmt = nvl(master.getRevAmt());
        BigDecimal vatAmt = nvl(master.getVatAmt());

        Map<String, Object> mstParams = new HashMap<>();
        mstParams.put("slsMstId", slsMstId);
        mstParams.put("slsMstPreId", slsMstPreId);
        mstParams.put("officeId", master.getOfficeId());
        mstParams.put("orgId", master.getOrgId());
        mstParams.put("salesNo", salesNo);
        mstParams.put("invoiceType", invoiceType);
        mstParams.put("salesDate", master.getSalesDate());
        mstParams.put("custno", master.getCustno());
        mstParams.put("billCustno", master.getBillCustno());
        mstParams.put("shipCustno", master.getShipCustno());
        mstParams.put("salesPerson", master.getSalesPerson());
        mstParams.put("salesDept", master.getRecDept());
        mstParams.put("dvs", master.getDvs());
        mstParams.put("curUnit", master.getCurUnit());
        mstParams.put("exchgType", master.getExchgType());
        mstParams.put("exchgRate", master.getExchgRate());
        mstParams.put("revenueAmt", revAmtF);
        mstParams.put("vatAmt", vatAmtF);
        mstParams.put("receivableAmt", revAmtF.add(vatAmtF));
        mstParams.put("revenueAmtKr", revAmt);
        mstParams.put("vatAmtKr", vatAmt);
        mstParams.put("receivableAmtKr", revAmt.add(vatAmt));
        mstParams.put("ordType", master.getOrdType());
        mstParams.put("ordKind", master.getOrdKind());
        mstParams.put("userId", userId);
        mstParams.put("dueDate", dueDate);
        mstParams.put("paymentTerms", paymentTerms);
        mstParams.put("description", description);
        mstParams.put("channel", master.getChannel());
        mstParams.put("channel2", master.getChannel2());
        mstParams.put("channel3", master.getChannel3());
        mstParams.put("vatType", master.getVatType());
        mstParams.put("subOrgId", master.getSubOrgId());
        mstParams.put("transType", master.getTransType());
        mstParams.put("recAccCde", master.getRecAccCde());
        mstParams.put("vatKind", master.getVatKind());
        mstParams.put("contractNo", master.getContractNo());
        mstParams.put("ciNo", master.getCiNo());
        mstParams.put("custPoNo", master.getCustPoNo());
        mstParams.put("inputGubun", master.getInputGubun());
        mstParams.put("onBoardDate", master.getOnBoardDate());
        mstParams.put("itemType", itemType);
        mstParams.put("ordNo", master.getOrdNo());
        mstParams.put("docId", request.getDocId());

        salesSlipCreatMapper.insertSaslsmst(mstParams);

        // 2-6. Detail 루프 (OPEN c_shp_d; LOOP)
        Map<String, Object> detailParams = new HashMap<>();
        detailParams.put("officeId", master.getOfficeId());
        detailParams.put("orgId", master.getOrgId());
        detailParams.put("custno", master.getCustno());
        detailParams.put("dateF", master.getSalesDate());
        detailParams.put("dateT", master.getSalesDate());
        detailParams.put("ordType", master.getOrdType());
        detailParams.put("ordKind", master.getOrdKind());
        detailParams.put("docId", request.getDocId());
        detailParams.put("saleRem", master.getSaleRem());

        List<SaOrdShipDetailVo> detailList = salesSlipCreatMapper.selectSaOrdShipDetailList(detailParams);

        for (SaOrdShipDetailVo detail : detailList) {
          // 2-6-1. Pre Sales Detail INSERT (sale_rem='1.General'일 때)
          if ("1.General".equals(master.getSaleRem())) {
            Long slsDtlPreId = salesSlipCreatMapper.getNextSlsDtlPreId();
            BigDecimal detailOrdQty = nvl(detail.getOrdQty()).subtract(nvl(detail.getFgQty()));
            String itemGrp2Code = salesSlipCreatMapper.getItemItemgrp2Code(
                master.getOfficeId(), master.getOrgId(), detail.getMatcode());

            String preDesc = nvlStr(detail.getMatname()) + " "
                + formatIntPrice(detail.getShipPrice()) + " X "
                + formatDetailQty(detail.getOrdQty())
                + " " + nvlStr(master.getInputGubunAbbrv());

            Map<String, Object> dtlPreParams = new HashMap<>();
            dtlPreParams.put("slsDtlPreId", slsDtlPreId);
            dtlPreParams.put("slsMstPreId", slsMstPreId);
            dtlPreParams.put("matcode", detail.getMatcode());
            dtlPreParams.put("ordUnit", detail.getOrdUnit());
            dtlPreParams.put("itemQty", detailOrdQty);
            dtlPreParams.put("curUnit", detail.getCurUnit());
            dtlPreParams.put("exchgType", detail.getExchgType());
            dtlPreParams.put("exchgRate", detail.getExchgRate());
            dtlPreParams.put("shipPrice", detail.getShipPrice());
            dtlPreParams.put("revAmtF", detail.getRevAmtF());
            dtlPreParams.put("vatType", detail.getVatType());
            dtlPreParams.put("vatAmtF", detail.getVatAmtF());
            dtlPreParams.put("revAmt", detail.getRevAmt());
            dtlPreParams.put("vatAmt", detail.getVatAmt());
            dtlPreParams.put("userId", userId);
            dtlPreParams.put("revAccCde", detail.getRevAccCde());
            dtlPreParams.put("vatAccCde", detail.getVatAccCde());
            dtlPreParams.put("description", preDesc);
            dtlPreParams.put("rem1", detail.getRem1());
            dtlPreParams.put("warehCd", detail.getWarehCd());
            dtlPreParams.put("itemGrp2Code", itemGrp2Code);
            dtlPreParams.put("contractNo", master.getContractNo());
            dtlPreParams.put("ordNo", detail.getOrdNo());
            dtlPreParams.put("ordSeq", detail.getOrdSeq());
            dtlPreParams.put("endUser", detail.getEndUser());

            salesSlipCreatMapper.insertSaslsdtlPre(dtlPreParams);
          }

          // 2-6-2. Sales Detail INSERT (ordQty != 0일 때)
          BigDecimal vOrdQty = nvl(detail.getOrdQty()).subtract(nvl(detail.getFgQty()));
          BigDecimal vUnitPrice = detail.getShipPrice();

          String vRem = nvlStr(detail.getMatname()) + " "
              + formatIntPrice(vUnitPrice) + " X " + formatDetailQty(vOrdQty)
              + " " + nvlStr(master.getInputGubunAbbrv());

          if (vOrdQty.compareTo(BigDecimal.ZERO) != 0) {
            Long slsDtlId = salesSlipCreatMapper.getNextSlsDtlId();
            String itemGrp2Code = salesSlipCreatMapper.getItemItemgrp2Code(
                master.getOfficeId(), master.getOrgId(), detail.getMatcode());

            Map<String, Object> dtlParams = new HashMap<>();
            dtlParams.put("slsDtlId", slsDtlId);
            dtlParams.put("slsMstId", slsMstId);
            dtlParams.put("matcode", detail.getMatcode());
            dtlParams.put("ordUnit", detail.getOrdUnit());
            dtlParams.put("itemQty", vOrdQty);
            dtlParams.put("curUnit", detail.getCurUnit());
            dtlParams.put("exchgType", detail.getExchgType());
            dtlParams.put("exchgRate", detail.getExchgRate());
            dtlParams.put("itemPrice", vUnitPrice);
            dtlParams.put("itemAmt", detail.getRevAmtF());
            dtlParams.put("vatCode", detail.getVatType());
            dtlParams.put("vatAmt", detail.getVatAmtF());
            dtlParams.put("itemAmtKr", detail.getRevAmt());
            dtlParams.put("vatAmtKr", detail.getVatAmt());
            dtlParams.put("userId", userId);
            dtlParams.put("revAccCde", detail.getRevAccCde());
            dtlParams.put("vatAccCde", detail.getVatAccCde());
            dtlParams.put("description", vRem);
            dtlParams.put("attribute1", detail.getRem1());
            dtlParams.put("attribute2", "");
            dtlParams.put("attribute3", detail.getWarehCd());
            dtlParams.put("attribute4", itemGrp2Code);
            dtlParams.put("attribute5", null);
            dtlParams.put("attribute6", " ".equals(master.getOnBoardDate()) ? null : master.getOnBoardDate());
            dtlParams.put("attribute7", " ".equals(master.getContractNo()) ? null : master.getContractNo());
            dtlParams.put("attribute8", master.getRecDept());
            dtlParams.put("attribute9", null);
            dtlParams.put("attribute10", master.getCustPoNo());
            dtlParams.put("ordNo", detail.getOrdNo());
            dtlParams.put("ordSeq", detail.getOrdSeq());
            dtlParams.put("shipId", detail.getShipId());
            dtlParams.put("endUser", detail.getEndUser());

            salesSlipCreatMapper.insertSaslsdtl(dtlParams);
          }

          // 2-6-3. revQty='Y'일 때 수량-1 행 추가
          if ("Y".equals(master.getRevQty())) {
            Long slsDtlIdRev = salesSlipCreatMapper.getNextSlsDtlId();
            String revQtyRem = nvlStr(detail.getMatname());
            String itemGrp2Code = salesSlipCreatMapper.getItemItemgrp2Code(
                master.getOfficeId(), master.getOrgId(), detail.getMatcode());

            Map<String, Object> revQtyParams = new HashMap<>();
            revQtyParams.put("slsDtlId", slsDtlIdRev);
            revQtyParams.put("slsMstId", slsMstId);
            revQtyParams.put("matcode", detail.getMatcode());
            revQtyParams.put("ordUnit", detail.getOrdUnit());
            revQtyParams.put("itemQty", BigDecimal.valueOf(-1));
            revQtyParams.put("curUnit", detail.getCurUnit());
            revQtyParams.put("exchgType", detail.getExchgType());
            revQtyParams.put("exchgRate", detail.getExchgRate());
            revQtyParams.put("itemPrice", BigDecimal.ZERO);
            revQtyParams.put("itemAmt", BigDecimal.ZERO);
            revQtyParams.put("vatCode", detail.getVatType());
            revQtyParams.put("vatAmt", BigDecimal.ZERO);
            revQtyParams.put("itemAmtKr", BigDecimal.ZERO);
            revQtyParams.put("vatAmtKr", BigDecimal.ZERO);
            revQtyParams.put("userId", userId);
            revQtyParams.put("revAccCde", detail.getRevAccCde());
            revQtyParams.put("vatAccCde", detail.getVatAccCde());
            revQtyParams.put("description", revQtyRem);
            revQtyParams.put("attribute1", detail.getRem1());
            revQtyParams.put("attribute2", "");
            revQtyParams.put("attribute3", detail.getWarehCd());
            revQtyParams.put("attribute4", itemGrp2Code);
            revQtyParams.put("attribute5", null);
            revQtyParams.put("attribute6", null);
            revQtyParams.put("attribute7", detail.getContractNo());
            revQtyParams.put("attribute8", null);
            revQtyParams.put("attribute9", null);
            revQtyParams.put("attribute10", null);
            revQtyParams.put("ordNo", detail.getOrdNo());
            revQtyParams.put("ordSeq", detail.getOrdSeq());
            revQtyParams.put("shipId", detail.getShipId());
            revQtyParams.put("endUser", null);

            salesSlipCreatMapper.insertSaslsdtl(revQtyParams);
          }

          // 2-6-4. Free Goods (fgQty != 0) 행 추가
          if (detail.getFgQty() != null && detail.getFgQty().compareTo(BigDecimal.ZERO) != 0) {
            Long slsDtlIdFg = salesSlipCreatMapper.getNextSlsDtlId();
            String fgRem = nvlStr(detail.getMatname());
            String itemGrp2Code = salesSlipCreatMapper.getItemItemgrp2Code(
                master.getOfficeId(), master.getOrgId(), detail.getMatcode());

            Map<String, Object> fgParams = new HashMap<>();
            fgParams.put("slsDtlId", slsDtlIdFg);
            fgParams.put("slsMstId", slsMstId);
            fgParams.put("matcode", detail.getMatcode());
            fgParams.put("ordUnit", detail.getOrdUnit());
            fgParams.put("itemQty", detail.getFgQty());
            fgParams.put("curUnit", detail.getCurUnit());
            fgParams.put("exchgType", detail.getExchgType());
            fgParams.put("exchgRate", detail.getExchgRate());
            fgParams.put("itemPrice", BigDecimal.ZERO);
            fgParams.put("itemAmt", BigDecimal.ZERO);
            fgParams.put("vatCode", detail.getVatType());
            fgParams.put("vatAmt", BigDecimal.ZERO);
            fgParams.put("itemAmtKr", BigDecimal.ZERO);
            fgParams.put("vatAmtKr", BigDecimal.ZERO);
            fgParams.put("userId", userId);
            fgParams.put("revAccCde", detail.getRevAccCde());
            fgParams.put("vatAccCde", detail.getVatAccCde());
            fgParams.put("description", fgRem);
            fgParams.put("attribute1", detail.getRem1());
            fgParams.put("attribute2", "");
            fgParams.put("attribute3", detail.getWarehCd());
            fgParams.put("attribute4", itemGrp2Code);
            fgParams.put("attribute5", null);
            fgParams.put("attribute6", null);
            fgParams.put("attribute7", detail.getContractNo());
            fgParams.put("attribute8", null);
            fgParams.put("attribute9", null);
            fgParams.put("attribute10", null);
            fgParams.put("ordNo", detail.getOrdNo());
            fgParams.put("ordSeq", detail.getOrdSeq());
            fgParams.put("shipId", detail.getShipId());
            fgParams.put("endUser", null);

            salesSlipCreatMapper.insertSaslsdtl(fgParams);
          }
        }

        // 2-7. 회계전표 생성 (channel2 != '03'일 때)
        if (!" ".equals(nvlStr(master.getChannel2())) && !"03".equals(master.getChannel2())
            || " ".equals(nvlStr(master.getChannel2()))) {

          String slipResult = createSalesSlip(slsMstId, FUNC_CUR, userId);

          if (!"OK".equals(slipResult)) {
            throw new RuntimeException("회계전표생성 오류: " + slipResult);
          }

          // 매출확정
          salesSlipCreatMapper.updateSaslsmstComplete(slsMstId, userId);

          // saship_d 상태 갱신 (status = '21')
          Map<String, Object> shipParams = new HashMap<>();
          shipParams.put("slsMstPreId", slsMstPreId);
          shipParams.put("officeId", master.getOfficeId());
          shipParams.put("orgId", master.getOrgId());
          shipParams.put("custno", master.getCustno());
          shipParams.put("dateF", master.getSalesDate());
          shipParams.put("dateT", master.getSalesDate());
          shipParams.put("ordType", master.getOrdType());
          shipParams.put("ordKind", master.getOrdKind());
          shipParams.put("docId", request.getDocId());

          salesSlipCreatMapper.updateSashipDStatus(shipParams);
        }

        // 2-8. 쇼핑몰 적립금/쿠폰 Adjustment (channel2='01', sale_rem='2.판촉비')
        if ("01".equals(master.getChannel2()) && "2.판촉비".equals(master.getSaleRem())) {
          processShoppingMallAdjustment(master, slsMstId, salesNo, userId);
        }

        // 2-9. 상품권정산 Credit Invoice (channel2='01', sale_rem='3.상품권정산')
        if ("01".equals(master.getChannel2()) && "3.상품권정산".equals(master.getSaleRem())) {
          BigDecimal arRevAmt = salesSlipCreatMapper.getArRevAmt(slsMstId);
          BigDecimal arVatAmt = salesSlipCreatMapper.getArVatAmt(slsMstId);
          creditSalesInv(slsMstId, master.getSalesDate(), 100,
              arRevAmt.negate(), 100, arVatAmt.negate(),
              "OM", master.getSaleRem(), userId, "N",
              request.getDocId(), null, master.getOfficeId(), master.getOrgId());
        }

        // 2-10. split_yn 체크 및 갱신
        if (slsMstPreId != null) {
          int slsMstCnt = salesSlipCreatMapper.countSaslsmstByPreId(slsMstPreId);
          if (slsMstCnt > 1) {
            salesSlipCreatMapper.updateSaslsmstSplitYn(slsMstPreId);
          }
        }

        processedCount++;
        log.debug("매출 전표 생성 완료 - 주문번호: {}, 거래처: {}", master.getOrdNo(), master.getCustno());
      }

      log.info("매출이관 처리 완료 - 문서 ID: {}, 처리 건수: {}", request.getDocId(), processedCount);
      return new SalesSlipTransferResponse("S", "성공", processedCount);

    } catch (Exception e) {
      log.error("매출이관 처리 중 오류 발생 - 문서 ID: {}, 에러: {}", request.getDocId(), e.getMessage(), e);
      throw new RuntimeException("매출이관 처리 중 오류가 발생했습니다: " + e.getMessage(), e);
    }
  }

  /**
   * 회계전표 생성 (P_CRT_SALES_SLIP 변환)
   */
  private String createSalesSlip(Long slsMstId, String funcCur, String userId) {
    log.debug("회계전표 생성 시작 - slsMstId: {}", slsMstId);

    // 1. saslsmst 조회
    Map<String, Object> mst = salesSlipCreatMapper.selectSaslsmst(slsMstId);
    String salesDept = (String) mst.get("salesDept");
    if ("901923".equals(salesDept)) {
      salesDept = "003821";
    }

    String officeId = (String) mst.get("officeId");
    String orgId = (String) mst.get("orgId");
    String glDate = (String) mst.get("glDate");
    String curr = (String) mst.get("curr");
    String billCustno = (String) mst.get("billCustno");
    String description = (String) mst.get("description");
    String dvs = (String) mst.get("dvs");
    String recAccCode = (String) mst.get("recAccCode");
    String disposalOrgId = (String) mst.get("disposalOrgId");
    Long transType = mst.get("transType") != null ? Long.valueOf(mst.get("transType").toString()) : null;
    BigDecimal receivableAmtKr = toBigDecimal(mst.get("receivableAmtKr"));
    BigDecimal receivableAmt = toBigDecimal(mst.get("receivableAmt"));
    BigDecimal exRate = toBigDecimal(mst.get("exRate"));
    String exRateType = (String) mst.get("exRateType");
    String createdBy = (String) mst.get("createdBy");

    // 2. 최대 matcode 조회
    String maxMatcode = salesSlipCreatMapper.selectMaxMatcode(slsMstId);

    // 3. Job ID 생성
    Long glSeq = salesSlipCreatMapper.getNextGlInterfaceSeq();
    String jobId = "AR" + String.format("%09d", glSeq);

    // 4. 기존 전표 삭제
    Long accSlpId = mst.get("accSlpId") != null ? Long.valueOf(mst.get("accSlpId").toString()) : null;
    if (accSlpId != null) {
      GlInterfaceResultResponse delResult = glInterfaceService.deleteGlJournal(
          GlInterfaceDeleteRequest.builder().slpHeaderId(accSlpId).commit("Y").build());
      if (!"S".equals(delResult.getPResult())) {
        return delResult.getPErrbuff();
      }
    }

    // 5. saslsdtl 집계 조회
    List<Map<String, Object>> dtlList = salesSlipCreatMapper.selectSaslsdtlGrouped(slsMstId);

    int lineCnt = 0;

    // ---------------------------------------------------------------
    // 6. DR: 채권계정 INSERT
    // ---------------------------------------------------------------
    lineCnt++;
    BigDecimal drExchgRate;
    String drExRateType;
    if ("KRW".equals(curr)) {
      drExchgRate = BigDecimal.ONE;
      drExRateType = "User";
    } else {
      drExchgRate = exRate;
      drExRateType = exRateType != null ? exRateType : "User";
    }

    // 채권 계정코드 관리항목 조회
    Map<String, Object> recAccOpt = salesSlipCreatMapper.selectAccountCodeOptions(officeId, recAccCode);
    String recNbr1Type = "03";
    String recNbr1 = billCustno;
    String recNbr2Type = "";
    String recNbr2 = "";
    if (recAccOpt != null) {
      String recNbr2Opt = (String) recAccOpt.get("accMgmtNbr2Opt");
      if (!"2".equals(recNbr2Opt)) {
        recNbr2Type = (String) recAccOpt.get("accMgmtNbr2Type");
        recNbr2 = maxMatcode;
      }
    }

    Map<String, Object> drParams = buildGlInterfaceParams(
        jobId, officeId, "MSD", glDate, salesDept, orgId,
        slsMstId, description, curr, createdBy);
    drParams.put("dLineNumber", lineCnt);
    drParams.put("dGlDate", glDate);
    drParams.put("dDrCrType", "D");
    drParams.put("dAccountCode", recAccCode);
    drParams.put("dAmount", receivableAmtKr.setScale(0, RoundingMode.HALF_UP));
    drParams.put("dAmountFr", receivableAmt);
    drParams.put("dExchgRate", drExchgRate);
    drParams.put("dExRateType", drExRateType);
    drParams.put("dCurr", curr);
    drParams.put("dPssnDept", salesDept);
    drParams.put("dDvs", dvs);
    drParams.put("dOrgId", orgId);
    drParams.put("dAccMgmtNbr1Type", recNbr1Type);
    drParams.put("dAccMgmtNbr1", recNbr1);
    drParams.put("dAccMgmtNbr2Type", recNbr2Type);
    drParams.put("dAccMgmtNbr2", recNbr2);
    drParams.put("dAccMgmtNbr3", billCustno);
    drParams.put("dDescription", description);
    drParams.put("dFromSource", "SALE.SASLSMST");
    drParams.put("dSourceId", slsMstId);
    drParams.put("dAccRelAmt", null);
    drParams.put("dTaxType", null);
    drParams.put("dFinGdsGrpCde", null);
    drParams.put("dCstCde", null);

    salesSlipCreatMapper.insertGlInterface(drParams);

    // ---------------------------------------------------------------
    // 7. CR: 매출항목별 + 부가세 INSERT
    // ---------------------------------------------------------------
    for (Map<String, Object> dtl : dtlList) {
      String itemAcctCode = (String) dtl.get("itemAcctCode");
      String matcode = (String) dtl.get("matcode");
      BigDecimal itemAmtKr = toBigDecimal(dtl.get("itemAmtKr"));
      BigDecimal itemAmt = toBigDecimal(dtl.get("itemAmt"));
      BigDecimal vatAmtKr = toBigDecimal(dtl.get("vatAmtKr"));
      BigDecimal vatAmt2 = toBigDecimal(dtl.get("vatAmt"));
      String vatCode = (String) dtl.get("vatCode");
      String vatAcctCode = (String) dtl.get("vatAcctCode");
      BigDecimal dtlExRate = toBigDecimal(dtl.get("exRate"));
      String dtlExRateType = (String) dtl.get("exRateType");
      String dtlAttribute4 = (String) dtl.get("attribute4");
      String dtlAttribute8 = (String) dtl.get("attribute8");
      BigDecimal itemQty = toBigDecimal(dtl.get("itemQty"));

      // transaction_type에서 차대구분 조회
      Map<String, Object> trxInfo = salesSlipCreatMapper.selectTransactionType(transType, itemAcctCode);
      String revenueDrCr = trxInfo != null ? (String) trxInfo.get("revenueDrCr") : "C";

      // 매출아이템 (CR)
      lineCnt++;
      BigDecimal crExchgRate;
      String crExRateType;
      if ("KRW".equals(curr)) {
        crExchgRate = BigDecimal.ONE;
        crExRateType = "User";
      } else {
        crExchgRate = dtlExRate;
        crExRateType = dtlExRateType != null ? dtlExRateType : "User";
      }

      BigDecimal crAmount;
      BigDecimal crAmountFr;
      if ("C".equals(revenueDrCr)) {
        crAmount = itemAmtKr.setScale(0, RoundingMode.HALF_UP);
        crAmountFr = itemAmt;
      } else {
        crAmount = itemAmtKr.negate().setScale(0, RoundingMode.HALF_UP);
        crAmountFr = itemAmt.negate();
      }

      String itemPssnDept = dtlAttribute8 != null ? dtlAttribute8 : salesDept;
      String itemDvs = salesSlipCreatMapper.getDvsCde(officeId, itemPssnDept);

      // 계정코드 관리항목 조회
      Map<String, Object> itemAccOpt = salesSlipCreatMapper.selectAccountCodeOptions(officeId, itemAcctCode);
      String itemNbr1Type = "";
      String itemNbr1 = "";
      String itemNbr2Type = "";
      String itemNbr2 = "";
      String finGdsGrpOpt = "2";
      if (itemAccOpt != null) {
        String nbr1Opt = (String) itemAccOpt.get("accMgmtNbr1Opt");
        if (!"2".equals(nbr1Opt)) {
          itemNbr1Type = (String) itemAccOpt.get("accMgmtNbr1Type");
          itemNbr1 = billCustno;
        }
        String nbr2Opt = (String) itemAccOpt.get("accMgmtNbr2Opt");
        if (!"2".equals(nbr2Opt)) {
          itemNbr2Type = (String) itemAccOpt.get("accMgmtNbr2Type");
          itemNbr2 = matcode;
        }
        finGdsGrpOpt = (String) itemAccOpt.get("finGdsGrpOpt");
      }

      String cstCde = null;
      // 지역자원시설세 공정코드 (transactionId=545, accCode='5130809')
      if (transType != null && transType == 545 && "5130809".equals(itemAcctCode)) {
        cstCde = "180900";
      }

      Map<String, Object> crParams = buildGlInterfaceParams(
          jobId, officeId, "MSD", glDate, salesDept, orgId,
          slsMstId, description, curr, createdBy);
      crParams.put("dLineNumber", lineCnt);
      crParams.put("dGlDate", glDate);
      crParams.put("dDrCrType", revenueDrCr);
      crParams.put("dAccountCode", itemAcctCode);
      crParams.put("dAmount", crAmount);
      crParams.put("dAmountFr", crAmountFr);
      crParams.put("dExchgRate", crExchgRate);
      crParams.put("dExRateType", crExRateType);
      crParams.put("dCurr", curr);
      crParams.put("dPssnDept", itemPssnDept);
      crParams.put("dDvs", itemDvs);
      crParams.put("dOrgId", orgId);
      crParams.put("dAccMgmtNbr1Type", itemNbr1Type);
      crParams.put("dAccMgmtNbr1", itemNbr1);
      crParams.put("dAccMgmtNbr2Type", itemNbr2Type);
      crParams.put("dAccMgmtNbr2", itemNbr2);
      crParams.put("dAccMgmtNbr3", billCustno);
      crParams.put("dDescription", description);
      crParams.put("dFromSource", "SALE.SASLSMST");
      crParams.put("dSourceId", slsMstId);
      crParams.put("dAccRelAmt", itemQty);
      crParams.put("dTaxType", vatCode);
      crParams.put("dFinGdsGrpCde", !"2".equals(finGdsGrpOpt) ? dtlAttribute4 : null);
      crParams.put("dCstCde", cstCde);

      salesSlipCreatMapper.insertGlInterface(crParams);

      // 부가세 (CR) - vatCode NOT IN ('31','33','34','16')
      if (vatCode != null && !"31".equals(vatCode) && !"33".equals(vatCode)
          && !"34".equals(vatCode) && !"16".equals(vatCode)) {

        lineCnt++;
        BigDecimal vatExchgRate;
        String vatExRateType;
        if ("KRW".equals(curr)) {
          vatExchgRate = BigDecimal.ONE;
          vatExRateType = "User";
        } else {
          vatExchgRate = dtlExRate;
          vatExRateType = dtlExRateType != null ? dtlExRateType : "User";
        }

        // 부가세 부서는 사업장의 공통부서로
        String vatDeptOrg = salesSlipCreatMapper.getVatDeptOrg(officeId, disposalOrgId);
        String vatPssnDept = (vatDeptOrg != null && !vatDeptOrg.isEmpty()) ? vatDeptOrg : salesDept;
        String vatDvs = salesSlipCreatMapper.getDvsCde(officeId, vatPssnDept);

        // 부가세 계정코드 관리항목 조회
        Map<String, Object> vatAccOpt = salesSlipCreatMapper.selectAccountCodeOptions(officeId, vatAcctCode);
        String vatNbr1Type = "";
        String vatNbr1 = "";
        String vatNbr2Type = "";
        String vatNbr2 = "";
        String vatFinGdsGrpOpt = "2";
        if (vatAccOpt != null) {
          vatNbr1Type = (String) vatAccOpt.get("accMgmtNbr1Type");
          vatNbr1 = billCustno;
          vatNbr2Type = (String) vatAccOpt.get("accMgmtNbr2Type");
          vatNbr2 = "";
          vatFinGdsGrpOpt = (String) vatAccOpt.get("finGdsGrpOpt");
        }

        Map<String, Object> vatParams = buildGlInterfaceParams(
            jobId, officeId, "MSD", glDate, salesDept, orgId,
            slsMstId, description, curr, createdBy);
        vatParams.put("dLineNumber", lineCnt);
        vatParams.put("dGlDate", glDate);
        vatParams.put("dDrCrType", "C");
        vatParams.put("dAccountCode", vatAcctCode);
        vatParams.put("dAmount", vatAmtKr.setScale(0, RoundingMode.HALF_UP));
        vatParams.put("dAmountFr", vatAmt2);
        vatParams.put("dExchgRate", vatExchgRate);
        vatParams.put("dExRateType", vatExRateType);
        vatParams.put("dCurr", curr);
        vatParams.put("dPssnDept", vatPssnDept);
        vatParams.put("dDvs", vatDvs);
        vatParams.put("dOrgId", disposalOrgId);
        vatParams.put("dAccMgmtNbr1Type", vatNbr1Type);
        vatParams.put("dAccMgmtNbr1", vatNbr1);
        vatParams.put("dAccMgmtNbr2Type", vatNbr2Type);
        vatParams.put("dAccMgmtNbr2", vatNbr2);
        vatParams.put("dAccMgmtNbr3", billCustno);
        vatParams.put("dDescription", description);
        vatParams.put("dFromSource", "SALE.SASLSMST");
        vatParams.put("dSourceId", slsMstId);
        vatParams.put("dAccRelAmt", null);
        vatParams.put("dTaxType", vatCode);
        vatParams.put("dFinGdsGrpCde", !"2".equals(vatFinGdsGrpOpt) ? dtlAttribute4 : null);
        vatParams.put("dCstCde", null);

        salesSlipCreatMapper.insertGlInterface(vatParams);
      }
    }

    // 8. GL Import 호출
    GlInterfaceResultResponse importResult = glInterfaceService.importGlInterface(
        GlInterfaceImportRequest.builder().jobId(jobId).delIfTable("N").commit("N").build());

    if ("S".equals(importResult.getPResult())) {
      // saslsmst.acc_slp_id UPDATE
      salesSlipCreatMapper.updateSaslsmstSlipId(slsMstId, importResult.getSlpHeaderId(), userId);
      return "OK";
    } else {
      return importResult.getPErrbuff();
    }
  }

  /**
   * 쇼핑몰 적립금/쿠폰 Adjustment 처리
   */
  private void processShoppingMallAdjustment(SaOrdShipVo master, Long slsMstId,
      String salesNo, String userId) {

    String officeId = master.getOfficeId();

    // 적립금
    if (master.getItemSaveMoney() != null && master.getItemSaveMoney().compareTo(BigDecimal.ZERO) != 0) {
      Long applyId = salesSlipCreatMapper.getNextApplyId();
      String custName = salesSlipCreatMapper.getCustName(officeId, master.getBillCustno());

      Map<String, Object> applyParams = new HashMap<>();
      applyParams.put("applyId", applyId);
      applyParams.put("slsMstId", slsMstId);
      applyParams.put("salesNo", salesNo);
      applyParams.put("receiptId", 0);
      applyParams.put("applyType", "Adjust");
      applyParams.put("saleDate", master.getSalesDate());
      applyParams.put("saleCurr", master.getCurUnit());
      applyParams.put("saleExType", master.getExchgType() != null ? master.getExchgType() : "User");
      applyParams.put("saleExRate", master.getExchgRate());
      applyParams.put("receiptDate", master.getSalesDate());
      applyParams.put("receiptCurr", master.getCurUnit());
      applyParams.put("receiptExType", master.getExchgType() != null ? master.getExchgType() : "User");
      applyParams.put("receiptExRate", master.getExchgRate());
      applyParams.put("applyAmt", master.getItemSaveMoney());
      applyParams.put("applyAmtKr", master.getItemSaveMoney());
      applyParams.put("gainLossAmt", BigDecimal.ZERO);
      applyParams.put("billCustno", master.getBillCustno());
      applyParams.put("payCustno", master.getBillCustno());
      applyParams.put("userId", userId);
      applyParams.put("attribute1", "적립금");
      applyParams.put("glDate", master.getSalesDate());
      applyParams.put("salesApplyAmtKr", master.getItemSaveMoney());
      applyParams.put("attribute2", custName + " 적립금");
      applyParams.put("crossCurrRate", null);
      applyParams.put("allocatedReceiptAmt", null);
      applyParams.put("allocatedReceiptAmtKr", null);
      applyParams.put("applyEvaluAmtKr", null);
      applyParams.put("evaluGainLossAmt", null);
      applyParams.put("evaluExRate", null);

      salesSlipCreatMapper.insertSaslsmstApply(applyParams);

      Long accSlpId = createAdjustSlip(applyId, FUNC_CUR, userId);
      if (accSlpId != null && accSlpId > 1) {
        salesSlipCreatMapper.updateSaslsmstApplySlpHeaderId(applyId, accSlpId, master.getSalesDate());
        // receipt_amt 갱신
        salesSlipCreatMapper.updateSaslsmstReceiptAmt(slsMstId);
      }
    }

    // 쿠폰
    if (master.getItemCoupon() != null && master.getItemCoupon().compareTo(BigDecimal.ZERO) != 0) {
      Long applyId = salesSlipCreatMapper.getNextApplyId();
      String custName = salesSlipCreatMapper.getCustName(officeId, master.getBillCustno());

      Map<String, Object> applyParams = new HashMap<>();
      applyParams.put("applyId", applyId);
      applyParams.put("slsMstId", slsMstId);
      applyParams.put("salesNo", salesNo);
      applyParams.put("receiptId", 0);
      applyParams.put("applyType", "Adjust");
      applyParams.put("saleDate", master.getSalesDate());
      applyParams.put("saleCurr", master.getCurUnit());
      applyParams.put("saleExType", master.getExchgType() != null ? master.getExchgType() : "User");
      applyParams.put("saleExRate", master.getExchgRate());
      applyParams.put("receiptDate", master.getSalesDate());
      applyParams.put("receiptCurr", master.getCurUnit());
      applyParams.put("receiptExType", master.getExchgType() != null ? master.getExchgType() : "User");
      applyParams.put("receiptExRate", master.getExchgRate());
      applyParams.put("applyAmt", master.getItemCoupon());
      applyParams.put("applyAmtKr", master.getItemCoupon());
      applyParams.put("gainLossAmt", BigDecimal.ZERO);
      applyParams.put("billCustno", master.getBillCustno());
      applyParams.put("payCustno", master.getBillCustno());
      applyParams.put("userId", userId);
      applyParams.put("attribute1", "쿠폰");
      applyParams.put("glDate", master.getSalesDate());
      applyParams.put("salesApplyAmtKr", master.getItemCoupon());
      applyParams.put("attribute2", custName + " 쿠폰");
      applyParams.put("crossCurrRate", null);
      applyParams.put("allocatedReceiptAmt", null);
      applyParams.put("allocatedReceiptAmtKr", null);
      applyParams.put("applyEvaluAmtKr", null);
      applyParams.put("evaluGainLossAmt", null);
      applyParams.put("evaluExRate", null);

      salesSlipCreatMapper.insertSaslsmstApply(applyParams);

      Long accSlpId = createAdjustSlip(applyId, FUNC_CUR, userId);
      if (accSlpId != null && accSlpId > 1) {
        salesSlipCreatMapper.updateSaslsmstApplySlpHeaderId(applyId, accSlpId, master.getSalesDate());
        salesSlipCreatMapper.updateSaslsmstReceiptAmt(slsMstId);
      }
    }
  }

  /**
   * Adjust 전표 생성 (P_CRT_ADJUST_SLIP 변환)
   *
   * @return slpHeaderId (성공 시) 또는 -1 (실패 시)
   */
  private Long createAdjustSlip(Long applyId, String funcCur, String userId) {
    log.debug("Adjust 전표 생성 시작 - applyId: {}", applyId);

    // 1. saslsmst_apply 조회
    Map<String, Object> apply = salesSlipCreatMapper.selectSaslsmstApply(applyId);
    Long existingSlpId = apply.get("slpHeaderId") != null ? Long.valueOf(apply.get("slpHeaderId").toString()) : null;
    if (existingSlpId != null && existingSlpId > 0) {
      return existingSlpId;
    }

    Long applySlsMstId = Long.valueOf(apply.get("slsMstId").toString());

    // 2. saslsmst 조회
    Map<String, Object> mst = salesSlipCreatMapper.selectSaslsmst(applySlsMstId);
    String salesDept = (String) mst.get("salesDept");
    if ("901923".equals(salesDept)) {
      salesDept = "003821";
    }
    String officeId = (String) mst.get("officeId");
    String orgId = (String) mst.get("orgId");
    String billCustno = (String) mst.get("billCustno");
    String mstDescription = (String) mst.get("description");
    String recAccCode = (String) mst.get("recAccCode");
    String applyGlDate = (String) apply.get("glDate");
    String receiptCurr = (String) apply.get("receiptCurr");
    String applyAttribute1 = (String) apply.get("attribute1");
    String applyAttribute2 = (String) apply.get("attribute2");
    String applyBillCustno = (String) apply.get("billCustno");
    String applyCreatedBy = (String) apply.get("createdBy");
    BigDecimal applyAmtKr = toBigDecimal(apply.get("applyAmtKr"));
    BigDecimal applyAmt = toBigDecimal(apply.get("applyAmt"));
    BigDecimal receiptExRate = toBigDecimal(apply.get("receiptExRate"));
    String receiptExType = (String) apply.get("receiptExType");
    BigDecimal salesApplyAmtKr = toBigDecimal(apply.get("salesApplyAmtKr"));
    BigDecimal gainLossAmt = toBigDecimal(apply.get("gainLossAmt"));

    // AR_APPLY_TYPE 조회
    String arApplyType = salesSlipCreatMapper.getCmetcName(officeId, "BASICD", "AR_APPLY_TYPE");

    // 환차손익 계정코드 조회
    String exGainAccCde = salesSlipCreatMapper.getAutoAccCde(officeId, "AR", "PAYMENT", "FXG", "*DEFAULT");
    String exLossAccCde = salesSlipCreatMapper.getAutoAccCde(officeId, "AR", "PAYMENT", "FXL", "*DEFAULT");

    // 3. Job ID 생성
    Long glSeq = salesSlipCreatMapper.getNextGlInterfaceSeq();
    String jobId = "AR" + String.format("%09d", glSeq);

    // 4. 기존 전표 삭제
    if (existingSlpId != null) {
      GlInterfaceResultResponse delResult = glInterfaceService.deleteGlJournal(
          GlInterfaceDeleteRequest.builder().slpHeaderId(existingSlpId).commit("Y").build());
      if (!"S".equals(delResult.getPResult())) {
        return -1L;
      }
    }

    int lineCnt = 0;

    // 5. DR: 조정계정 INSERT
    lineCnt++;
    // 조정 계정코드 조회
    String adjustAccCode = salesSlipCreatMapper.getSaetcAbbrv(officeId, "ADJTYP", applyAttribute1);

    BigDecimal adjExchgRate;
    String adjExRateType;
    if (funcCur.equals(receiptCurr)) {
      adjExchgRate = BigDecimal.ONE;
      adjExRateType = "User";
    } else {
      adjExchgRate = receiptExRate;
      adjExRateType = receiptExType != null ? receiptExType : "User";
    }

    String adjDvs = salesSlipCreatMapper.getDvsCde(officeId, salesDept);

    // 계정코드 관리항목 조회
    Map<String, Object> adjAccOpt = salesSlipCreatMapper.selectAccountCodeOptions(officeId, adjustAccCode);
    String adjNbr1Type = "";
    String adjNbr2Type = "";
    if (adjAccOpt != null) {
      adjNbr1Type = (String) adjAccOpt.get("accMgmtNbr1Type");
      adjNbr2Type = (String) adjAccOpt.get("accMgmtNbr2Type");
    }

    Map<String, Object> adjDrParams = buildGlInterfaceParams(
        jobId, officeId, "MSD", applyGlDate, salesDept, orgId,
        applySlsMstId, applyAttribute1, receiptCurr, applyCreatedBy);
    adjDrParams.put("dLineNumber", lineCnt);
    adjDrParams.put("dGlDate", applyGlDate);
    adjDrParams.put("dDrCrType", "D");
    adjDrParams.put("dAccountCode", adjustAccCode);
    adjDrParams.put("dAmount", applyAmtKr.setScale(0, RoundingMode.HALF_UP));
    adjDrParams.put("dAmountFr", applyAmt);
    adjDrParams.put("dExchgRate", adjExchgRate);
    adjDrParams.put("dExRateType", adjExRateType);
    adjDrParams.put("dCurr", receiptCurr);
    adjDrParams.put("dPssnDept", salesDept);
    adjDrParams.put("dDvs", adjDvs);
    adjDrParams.put("dOrgId", orgId);
    adjDrParams.put("dAccMgmtNbr1Type", adjNbr1Type);
    adjDrParams.put("dAccMgmtNbr1", applyBillCustno);
    adjDrParams.put("dAccMgmtNbr2Type", adjNbr2Type);
    adjDrParams.put("dAccMgmtNbr2", "");
    adjDrParams.put("dAccMgmtNbr3", applyBillCustno);
    adjDrParams.put("dDescription", applyAttribute2);
    adjDrParams.put("dFromSource", "SALE.SASLSMST");
    adjDrParams.put("dSourceId", applySlsMstId);
    adjDrParams.put("dAccRelAmt", null);
    adjDrParams.put("dTaxType", null);
    adjDrParams.put("dFinGdsGrpCde", null);
    adjDrParams.put("dCstCde", null);

    salesSlipCreatMapper.insertGlInterface(adjDrParams);

    // 6. CR: 채권계정 INSERT
    lineCnt++;
    BigDecimal crAmount;
    if ("E".equals(arApplyType)) {
      crAmount = toBigDecimal(apply.get("applyEvaluAmtKr")).setScale(0, RoundingMode.HALF_UP);
    } else {
      crAmount = salesApplyAmtKr;
    }

    BigDecimal crExchgRate;
    String crExRateType;
    if (funcCur.equals(receiptCurr)) {
      crExchgRate = BigDecimal.ONE;
      crExRateType = "User";
    } else {
      BigDecimal saleExRate = toBigDecimal(apply.get("saleExRate"));
      String saleExType = (String) apply.get("saleExType");
      if ("E".equals(arApplyType)) {
        crExchgRate = toBigDecimal(apply.get("evaluExRate"));
        crExRateType = saleExType != null ? saleExType : "User";
      } else {
        crExchgRate = saleExRate;
        crExRateType = saleExType != null ? saleExType : "User";
      }
    }

    // 채권 계정코드 관리항목 조회
    Map<String, Object> recAccOpt2 = salesSlipCreatMapper.selectAccountCodeOptions(officeId, recAccCode);
    String recNbr1Type2 = "";
    String recNbr2Type2 = "";
    if (recAccOpt2 != null) {
      recNbr1Type2 = (String) recAccOpt2.get("accMgmtNbr1Type");
      recNbr2Type2 = (String) recAccOpt2.get("accMgmtNbr2Type");
    }

    String receiptDate = (String) apply.get("receiptDate");
    String crDvs = salesSlipCreatMapper.getDvsCde(officeId, salesDept);

    Map<String, Object> adjCrParams = buildGlInterfaceParams(
        jobId, officeId, "MSD", applyGlDate, salesDept, orgId,
        applySlsMstId, applyAttribute1, receiptCurr, applyCreatedBy);
    adjCrParams.put("dLineNumber", lineCnt);
    adjCrParams.put("dGlDate", receiptDate);
    adjCrParams.put("dDrCrType", "C");
    adjCrParams.put("dAccountCode", recAccCode);
    adjCrParams.put("dAmount", crAmount);
    adjCrParams.put("dAmountFr", applyAmt);
    adjCrParams.put("dExchgRate", crExchgRate);
    adjCrParams.put("dExRateType", crExRateType);
    adjCrParams.put("dCurr", (String) apply.get("saleCurr"));
    adjCrParams.put("dPssnDept", salesDept);
    adjCrParams.put("dDvs", crDvs);
    adjCrParams.put("dOrgId", orgId);
    adjCrParams.put("dAccMgmtNbr1Type", recNbr1Type2);
    adjCrParams.put("dAccMgmtNbr1", applyBillCustno);
    adjCrParams.put("dAccMgmtNbr2Type", recNbr2Type2);
    adjCrParams.put("dAccMgmtNbr2", "");
    adjCrParams.put("dAccMgmtNbr3", applyBillCustno);
    adjCrParams.put("dDescription", mstDescription);
    adjCrParams.put("dFromSource", "SALE.SASLSMST");
    adjCrParams.put("dSourceId", applySlsMstId);
    adjCrParams.put("dAccRelAmt", null);
    adjCrParams.put("dTaxType", null);
    adjCrParams.put("dFinGdsGrpCde", null);
    adjCrParams.put("dCstCde", null);

    salesSlipCreatMapper.insertGlInterface(adjCrParams);

    // 7. 환차손익 INSERT (gain_loss_amt != 0)
    if (gainLossAmt != null && gainLossAmt.compareTo(BigDecimal.ZERO) != 0) {
      lineCnt++;
      BigDecimal glGainLossAmt = "E".equals(arApplyType)
          ? toBigDecimal(apply.get("evaluGainLossAmt"))
          : gainLossAmt;

      String glDrCrType = gainLossAmt.compareTo(BigDecimal.ZERO) < 0 ? "D" : "C";
      String glAccCode = gainLossAmt.compareTo(BigDecimal.ZERO) > 0 ? exGainAccCde : exLossAccCde;
      String glDvs = salesSlipCreatMapper.getDvsCde(officeId, salesDept);

      Map<String, Object> glAccOpt = salesSlipCreatMapper.selectAccountCodeOptions(officeId, glAccCode);
      String glNbr1Type = "";
      String glNbr2Type = "";
      if (glAccOpt != null) {
        glNbr1Type = (String) glAccOpt.get("accMgmtNbr1Type");
        glNbr2Type = (String) glAccOpt.get("accMgmtNbr2Type");
      }

      Map<String, Object> glParams = buildGlInterfaceParams(
          jobId, officeId, "MSD", applyGlDate, salesDept, orgId,
          applySlsMstId, applyAttribute1, receiptCurr, applyCreatedBy);
      glParams.put("dLineNumber", lineCnt);
      glParams.put("dGlDate", receiptDate);
      glParams.put("dDrCrType", glDrCrType);
      glParams.put("dAccountCode", glAccCode);
      glParams.put("dAmount", glGainLossAmt.abs());
      glParams.put("dAmountFr", glGainLossAmt.abs());
      glParams.put("dExchgRate", BigDecimal.ONE);
      glParams.put("dExRateType", "User");
      glParams.put("dCurr", funcCur);
      glParams.put("dPssnDept", salesDept);
      glParams.put("dDvs", glDvs);
      glParams.put("dOrgId", orgId);
      glParams.put("dAccMgmtNbr1Type", glNbr1Type);
      glParams.put("dAccMgmtNbr1", "");
      glParams.put("dAccMgmtNbr2Type", glNbr2Type);
      glParams.put("dAccMgmtNbr2", "");
      glParams.put("dAccMgmtNbr3", applyBillCustno);
      glParams.put("dDescription", "Gain/Loss");
      glParams.put("dFromSource", "SALE.SASLSMST");
      glParams.put("dSourceId", applySlsMstId);
      glParams.put("dAccRelAmt", null);
      glParams.put("dTaxType", null);
      glParams.put("dFinGdsGrpCde", null);
      glParams.put("dCstCde", null);

      salesSlipCreatMapper.insertGlInterface(glParams);
    }

    // 8. GL Import 호출
    GlInterfaceResultResponse importResult = glInterfaceService.importGlInterface(
        GlInterfaceImportRequest.builder().jobId(jobId).delIfTable("N").commit("N").build());

    if ("S".equals(importResult.getPResult())) {
      salesSlipCreatMapper.updateSaslsmstApplySlpHeaderId(applyId, importResult.getSlpHeaderId(), applyGlDate);
      return importResult.getSlpHeaderId();
    } else {
      return -1L;
    }
  }

  /**
   * Credit Invoice 생성 (P_CREDIT_SALES_INV 변환)
   */
  private Long creditSalesInv(Long slsMstId, String glDate, int creditLinePer, BigDecimal creditLine,
      int creditTaxPer, BigDecimal creditTax, String salesType, String salesRem,
      String userId, String aryn, Long docId, Long oldDocId,
      String officeId, String orgId) {
    log.debug("Credit Invoice 생성 시작 - slsMstId: {}, salesRem: {}", slsMstId, salesRem);

    // 1. 상품권계정 확정
    String giftItemRevAccCde = salesSlipCreatMapper.getItemToAccCde("OCI", "MHD", "GIFT");
    String giftItemVatAccCde = "2112605";

    // 2. 신규 sls_mst_id 생성
    Long newSlsMstId = salesSlipCreatMapper.getNextSlsMstId();

    // 3. saslsmst INSERT (Credit 타입) - selectInsert 패턴
    Map<String, Object> mst = salesSlipCreatMapper.selectSaslsmst(slsMstId);
    String curr = (String) mst.get("curr");
    BigDecimal exRate = toBigDecimal(mst.get("exRate"));
    String salesNo = String.format("%010d", newSlsMstId);
    String mstDescription = (String) mst.get("description") + "(" + mst.get("salesNo") + ") Credit";
    String mstSalesDept = (String) mst.get("salesDept");
    String paymentTerms = (String) mst.get("paymentTerms") != null ? (String) mst.get("paymentTerms") : "";
    String mstDueDate = salesSlipCreatMapper.getDueDate((String) mst.get("officeId"), glDate, paymentTerms);

    // credit trans_type 결정
    String creditTransType;
    if ("3.상품권정산".equals(salesRem)) {
      creditTransType = "반품내수-비용";
    } else {
      String transType = (String) mst.get("transType");
      creditTransType = salesSlipCreatMapper.getCreditTransType((String) mst.get("officeId"), transType);
      if (creditTransType == null) {
        creditTransType = transType;
      }
    }

    // revenue_amt_kr 계산
    BigDecimal revenueAmtKr;
    BigDecimal vatAmtKr;
    BigDecimal receivableAmtKr;
    if (FUNC_CUR.equals(curr)) {
      revenueAmtKr = creditLine;
      vatAmtKr = creditTax;
      receivableAmtKr = creditLine.add(creditTax);
    } else {
      revenueAmtKr = roundUp(creditLine.multiply(exRate), 0);
      vatAmtKr = roundUp(creditTax.multiply(exRate), 0);
      receivableAmtKr = revenueAmtKr.add(vatAmtKr);
    }

    String creditOrdNo = "3.상품권정산".equals(salesRem) ? "" : (String) mst.get("ordNo");

    Map<String, Object> creditMstParams = new HashMap<>();
    creditMstParams.put("slsMstId", newSlsMstId);
    creditMstParams.put("slsMstPreId", mst.get("slsMstPreId"));
    creditMstParams.put("officeId", mst.get("officeId"));
    creditMstParams.put("orgId", mst.get("orgId"));
    creditMstParams.put("salesNo", salesNo);
    creditMstParams.put("invoiceType", "Credit");
    creditMstParams.put("salesDate", glDate);
    creditMstParams.put("custno", mst.get("custno"));
    creditMstParams.put("billCustno", mst.get("billCustno"));
    creditMstParams.put("shipCustno", mst.get("shipCustno"));
    creditMstParams.put("salesPerson", mst.get("salesPerson"));
    creditMstParams.put("salesDept", mstSalesDept);
    creditMstParams.put("dvs", mst.get("dvs"));
    creditMstParams.put("curUnit", curr);
    creditMstParams.put("exchgType", mst.get("exRateType"));
    creditMstParams.put("exchgRate", exRate);
    creditMstParams.put("revenueAmt", creditLine);
    creditMstParams.put("vatAmt", creditTax);
    creditMstParams.put("receivableAmt", creditLine.add(creditTax));
    creditMstParams.put("revenueAmtKr", revenueAmtKr);
    creditMstParams.put("vatAmtKr", vatAmtKr);
    creditMstParams.put("receivableAmtKr", receivableAmtKr);
    creditMstParams.put("ordType", mst.get("ordType"));
    creditMstParams.put("ordKind", mst.get("ordKind"));
    creditMstParams.put("userId", userId);
    creditMstParams.put("dueDate", mstDueDate);
    creditMstParams.put("paymentTerms", paymentTerms);
    creditMstParams.put("description", mstDescription);
    creditMstParams.put("channel", mst.get("channel1"));
    creditMstParams.put("channel2", mst.get("channel2"));
    creditMstParams.put("channel3", mst.get("channel3"));
    creditMstParams.put("vatType", mst.get("vatCode"));
    creditMstParams.put("subOrgId", mst.get("disposalOrgId"));
    creditMstParams.put("transType", creditTransType);
    creditMstParams.put("recAccCde", mst.get("recAccCode"));
    creditMstParams.put("vatKind", mst.get("attribute1"));
    creditMstParams.put("contractNo", mst.get("attribute2"));
    creditMstParams.put("ciNo", mst.get("attribute3"));
    creditMstParams.put("custPoNo", mst.get("attribute4"));
    creditMstParams.put("inputGubun", mst.get("attribute5"));
    creditMstParams.put("onBoardDate", mst.get("attribute6"));
    creditMstParams.put("itemType", mst.get("attribute7"));
    creditMstParams.put("ordNo", creditOrdNo);
    creditMstParams.put("docId", docId);

    // Custom insert for Credit (with receipt_amt)
    // 이 insert는 saslsmst의 일반 insert를 재활용하되, receipt_amt 값을 별도 설정
    salesSlipCreatMapper.insertSaslsmst(creditMstParams);

    // 4. saslsdtl INSERT
    if (!"3.상품권정산".equals(salesRem)) {
      // 일반: 원본에서 비율 적용하여 복사
      // 이 로직은 직접 SQL로 처리하는 것이 더 효율적이나,
      // 기존 프로시저 패턴을 따라 서비스에서 처리
      List<Map<String, Object>> origDtlList = salesSlipCreatMapper.selectSaslsdtlGrouped(slsMstId);
      for (Map<String, Object> origDtl : origDtlList) {
        Long newSlsDtlId = salesSlipCreatMapper.getNextSlsDtlId();
        BigDecimal origItemAmt = toBigDecimal(origDtl.get("itemAmt"));
        BigDecimal origVatAmt = toBigDecimal(origDtl.get("vatAmt"));
        BigDecimal origItemAmtKr = toBigDecimal(origDtl.get("itemAmtKr"));
        BigDecimal origVatAmtKr = toBigDecimal(origDtl.get("vatAmtKr"));
        BigDecimal origItemQty = toBigDecimal(origDtl.get("itemQty"));
        BigDecimal origItemPrice = toBigDecimal(origDtl.get("itemPrice"));

        Map<String, Object> creditDtlParams = new HashMap<>();
        creditDtlParams.put("slsDtlId", newSlsDtlId);
        creditDtlParams.put("slsMstId", newSlsMstId);
        creditDtlParams.put("matcode", origDtl.get("matcode"));
        creditDtlParams.put("ordUnit", origDtl.get("itemUnit"));
        creditDtlParams.put("itemQty", origItemQty.multiply(BigDecimal.valueOf(creditLinePer)).divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP).negate());
        creditDtlParams.put("curUnit", origDtl.get("curr"));
        creditDtlParams.put("exchgType", origDtl.get("exRateType"));
        creditDtlParams.put("exchgRate", origDtl.get("exRate"));
        creditDtlParams.put("itemPrice", origItemPrice);
        creditDtlParams.put("itemAmt", origItemAmt.multiply(BigDecimal.valueOf(creditLinePer)).divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP).negate());
        creditDtlParams.put("vatCode", origDtl.get("vatCode"));
        creditDtlParams.put("vatAmt", origVatAmt.multiply(BigDecimal.valueOf(creditTaxPer)).divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP).negate());
        creditDtlParams.put("itemAmtKr", origItemAmtKr.multiply(BigDecimal.valueOf(creditLinePer)).divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP).negate());
        creditDtlParams.put("vatAmtKr", origVatAmtKr.multiply(BigDecimal.valueOf(creditTaxPer)).divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP).negate());
        creditDtlParams.put("userId", userId);
        creditDtlParams.put("revAccCde", origDtl.get("itemAcctCode"));
        creditDtlParams.put("vatAccCde", origDtl.get("vatAcctCode"));
        creditDtlParams.put("description", origDtl.get("description"));
        creditDtlParams.put("attribute1", origDtl.get("attribute1"));
        creditDtlParams.put("attribute2", origDtl.get("attribute2"));
        creditDtlParams.put("attribute3", origDtl.get("attribute3"));
        creditDtlParams.put("attribute4", origDtl.get("attribute4"));
        creditDtlParams.put("attribute5", origDtl.get("attribute5"));
        creditDtlParams.put("attribute6", origDtl.get("attribute6"));
        creditDtlParams.put("attribute7", origDtl.get("attribute7"));
        creditDtlParams.put("attribute8", origDtl.get("attribute8"));
        creditDtlParams.put("attribute9", origDtl.get("attribute9"));
        creditDtlParams.put("attribute10", origDtl.get("attribute10"));
        creditDtlParams.put("ordNo", origDtl.get("ordNo"));
        creditDtlParams.put("ordSeq", origDtl.get("ordSeq"));
        creditDtlParams.put("shipId", null);
        creditDtlParams.put("endUser", null);

        salesSlipCreatMapper.insertSaslsdtl(creditDtlParams);
      }
    } else {
      // 상품권정산: GIFT 품목으로 생성
      Long newSlsDtlId = salesSlipCreatMapper.getNextSlsDtlId();
      BigDecimal creditItemAmtKr = FUNC_CUR.equals(curr) ? creditLine : creditLine.multiply(exRate);
      BigDecimal creditVatAmtKr = FUNC_CUR.equals(curr) ? creditTax : creditTax.multiply(exRate);

      Map<String, Object> giftDtlParams = new HashMap<>();
      giftDtlParams.put("slsDtlId", newSlsDtlId);
      giftDtlParams.put("slsMstId", newSlsMstId);
      giftDtlParams.put("matcode", "GIFT");
      giftDtlParams.put("ordUnit", null);
      giftDtlParams.put("itemQty", BigDecimal.valueOf(-1));
      giftDtlParams.put("curUnit", curr);
      giftDtlParams.put("exchgType", mst.get("exRateType"));
      giftDtlParams.put("exchgRate", exRate);
      giftDtlParams.put("itemPrice", creditLine.negate());
      giftDtlParams.put("itemAmt", creditLine);
      giftDtlParams.put("vatCode", "31");
      giftDtlParams.put("vatAmt", creditTax);
      giftDtlParams.put("itemAmtKr", creditItemAmtKr);
      giftDtlParams.put("vatAmtKr", creditVatAmtKr);
      giftDtlParams.put("userId", userId);
      giftDtlParams.put("revAccCde", giftItemRevAccCde);
      giftDtlParams.put("vatAccCde", giftItemVatAccCde);
      giftDtlParams.put("description", salesRem);
      for (int i = 1; i <= 10; i++) {
        giftDtlParams.put("attribute" + i, null);
      }
      giftDtlParams.put("ordNo", null);
      giftDtlParams.put("ordSeq", null);
      giftDtlParams.put("shipId", null);
      giftDtlParams.put("endUser", null);

      salesSlipCreatMapper.insertSaslsdtl(giftDtlParams);
    }

    // 5. 차이 보정
    Map<String, Object> diffInfo = salesSlipCreatMapper.selectCreditDiffInfo(newSlsMstId);
    BigDecimal sumItemAmt = toBigDecimal(diffInfo.get("sumItemAmt"));
    BigDecimal sumVatAmt = toBigDecimal(diffInfo.get("sumVatAmt"));
    Long minSlsDtlId = diffInfo.get("minSlsDtlId") != null ? Long.valueOf(diffInfo.get("minSlsDtlId").toString()) : null;

    BigDecimal itemDiff = creditLine.subtract(sumItemAmt);
    BigDecimal taxDiff = creditTax.subtract(sumVatAmt);

    if (itemDiff.compareTo(BigDecimal.ZERO) != 0 && minSlsDtlId != null) {
      salesSlipCreatMapper.updateSaslsdtlItemDiff(minSlsDtlId, itemDiff, FUNC_CUR);
    }
    if (taxDiff.compareTo(BigDecimal.ZERO) != 0 && minSlsDtlId != null) {
      salesSlipCreatMapper.updateSaslsdtlVatDiff(minSlsDtlId, taxDiff, FUNC_CUR);
    }

    // 6. saslsmst 금액 재계산
    salesSlipCreatMapper.updateSaslsmstAmountsFromDetail(newSlsMstId);

    // 7. saslsmst_apply INSERT
    Long applyId = salesSlipCreatMapper.getNextApplyId();
    // Credit에서의 apply는 원본 + 신규 saslsmst 조인이 필요하므로 값을 직접 계산
    Map<String, Object> newMst = salesSlipCreatMapper.selectSaslsmst(newSlsMstId);
    BigDecimal newExRate = toBigDecimal(newMst.get("exRate"));
    BigDecimal applyAmtVal = creditLine.add(creditTax).negate();
    BigDecimal applyAmtKrVal;
    if (FUNC_CUR.equals(curr)) {
      applyAmtKrVal = applyAmtVal;
    } else {
      applyAmtKrVal = roundUp(creditLine.multiply(newExRate), 0).add(roundUp(creditTax.multiply(newExRate), 0)).negate();
    }
    BigDecimal origReceivableAmtKr = toBigDecimal(mst.get("receivableAmtKr"));
    BigDecimal gainLossAmtVal = origReceivableAmtKr.subtract(applyAmtKrVal);

    Map<String, Object> creditApplyParams = new HashMap<>();
    creditApplyParams.put("applyId", applyId);
    creditApplyParams.put("slsMstId", slsMstId);
    creditApplyParams.put("salesNo", (String) mst.get("salesNo"));
    creditApplyParams.put("receiptId", 0);
    creditApplyParams.put("applyType", "Credit");
    creditApplyParams.put("saleDate", (String) mst.get("salesDate"));
    creditApplyParams.put("saleCurr", curr);
    creditApplyParams.put("saleExType", (String) mst.get("exRateType"));
    creditApplyParams.put("saleExRate", exRate);
    creditApplyParams.put("receiptDate", glDate);
    creditApplyParams.put("receiptCurr", (String) newMst.get("curr"));
    creditApplyParams.put("receiptExType", (String) newMst.get("exRateType"));
    creditApplyParams.put("receiptExRate", newExRate);
    creditApplyParams.put("applyAmt", applyAmtVal);
    creditApplyParams.put("applyAmtKr", applyAmtKrVal);
    creditApplyParams.put("gainLossAmt", gainLossAmtVal);
    creditApplyParams.put("billCustno", mst.get("billCustno"));
    creditApplyParams.put("payCustno", mst.get("payCustno"));
    creditApplyParams.put("userId", userId);
    creditApplyParams.put("attribute1", null);
    creditApplyParams.put("glDate", glDate);
    creditApplyParams.put("salesApplyAmtKr", origReceivableAmtKr);
    creditApplyParams.put("attribute2", null);
    creditApplyParams.put("crossCurrRate", BigDecimal.ONE);
    creditApplyParams.put("allocatedReceiptAmt", applyAmtVal);
    creditApplyParams.put("allocatedReceiptAmtKr", applyAmtKrVal);
    creditApplyParams.put("applyEvaluAmtKr", applyAmtKrVal);
    creditApplyParams.put("evaluGainLossAmt", gainLossAmtVal);
    creditApplyParams.put("evaluExRate", newExRate);

    salesSlipCreatMapper.insertSaslsmstApply(creditApplyParams);

    // 8. attribute9 UPDATE
    salesSlipCreatMapper.updateSaslsmstAttribute9(newSlsMstId, applyId);

    // 9. 원본 receipt_amt 갱신
    salesSlipCreatMapper.updateSaslsmstReceiptAmt(slsMstId);

    // 10. 회계전표 생성 (aryn='Y')
    if ("Y".equals(aryn)) {
      createSalesSlip(newSlsMstId, FUNC_CUR, userId);
    }

    // 11. 확정 (aryn='Y')
    if ("Y".equals(aryn)) {
      salesSlipCreatMapper.updateSaslsmstComplete(newSlsMstId, userId);

      // 12. 반품이관 취소 (saship_d 상태 복원)
      if (oldDocId != null) {
        Map<String, Object> revertParams = new HashMap<>();
        revertParams.put("officeId", officeId);
        revertParams.put("orgId", orgId);
        revertParams.put("oldDocId", oldDocId);
        salesSlipCreatMapper.updateSashipDStatusRevert(revertParams);
      }
    }

    return newSlsMstId;
  }

  // ========================================
  // GL Interface 공통 파라미터 빌드
  // ========================================

  private Map<String, Object> buildGlInterfaceParams(String jobId, String officeId,
      String bltDeptAckSlp, String glDate, String salesDept, String orgId,
      Long slsMstId, String description, String currUnit, String createdBy) {
    Map<String, Object> params = new HashMap<>();
    params.put("jobId", jobId);
    params.put("userId", createdBy);
    params.put("programId", PGM_ID);
    params.put("terminalId", TERMINAL_ID);
    params.put("hBltOfficeId", officeId);
    params.put("hBltDeptAckSlp", bltDeptAckSlp);
    params.put("hBltDateAckSlp", glDate);
    params.put("hMakeDept", salesDept);
    params.put("hSlipType", "R");
    params.put("hSlipSrc", "R01");
    params.put("hOrgId", orgId);
    params.put("hSourceTable", "SALE.SASLSMST");
    params.put("hKeyFieldNames", "SLS_MST_ID");
    params.put("hKeyDataType", "NUMBER");
    params.put("hKeyValue", String.valueOf(slsMstId));
    params.put("hReference1", String.valueOf(slsMstId));
    params.put("hCurrUnit", currUnit);
    params.put("hDescription", description);
    return params;
  }

  // ========================================
  // 유틸리티 메서드
  // ========================================

  private BigDecimal nvl(BigDecimal value) {
    return value != null ? value : BigDecimal.ZERO;
  }

  private String nvlStr(String value) {
    return value != null ? value : "";
  }

  private BigDecimal toBigDecimal(Object value) {
    if (value == null) return BigDecimal.ZERO;
    if (value instanceof BigDecimal) return (BigDecimal) value;
    return new BigDecimal(value.toString());
  }

  private BigDecimal roundUp(BigDecimal value, int scale) {
    return value.setScale(scale, RoundingMode.CEILING);
  }

  private String formatSalesDate(String salesDate) {
    if (salesDate == null || salesDate.length() != 8) return salesDate;
    return salesDate.substring(0, 4) + "-" + salesDate.substring(4, 6) + "-" + salesDate.substring(6, 8);
  }

  private String formatQty(BigDecimal qty) {
    if (qty == null) return "0.0000";
    return String.format("%,.4f", qty);
  }

  private String formatPrice(BigDecimal price) {
    if (price == null) return "0";
    return String.format("%,.0f", price);
  }

  private String formatIntPrice(BigDecimal price) {
    if (price == null) return "0";
    return String.format("%,d", price.longValue());
  }

  private String formatDetailQty(BigDecimal qty) {
    if (qty == null) return "0";
    return qty.stripTrailingZeros().toPlainString();
  }
}
