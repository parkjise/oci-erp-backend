/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchaseVatInterfaceService.java (fcm-service)
 * 설명        : 매입부가세 연동 서비스
 * 변경이력    :
 * - 2026.02.24 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.service;

import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AcpayctfdData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AcpayctfhData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AcvatData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.PurchaseVatInterfaceInvCrtData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.PurchaseVatInterfaceInvCrtRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.PurchaseVatInterfaceInvDelData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.PurchaseVatInterfaceInvDelRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.PurchaseVatInterfaceMoveData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.PurchaseVatInterfaceMoveRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.PurchaseVatInterfaceSrchRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.Zdtv3tApHeadData;
import com.ocic.onerp.fcm.ap.evidence.dto.response.AcpayctfhResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.CdCustomerInfoResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.PurchaseVatInterfaceListResponse;
import com.ocic.onerp.fcm.ap.evidence.mapper.ApInvElecTaxMapper;
import com.ocic.onerp.fcm.ap.evidence.mapper.PurchaseVatInterfaceMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PurchaseVatInterfaceService {

  private final PurchaseVatInterfaceMapper purchaseVatInterfaceMapper;
  private final ApInvElecTaxMapper apInvElecTaxMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 매입부가세 연동 목록 조회
   *
   * @return 매입부가세 연동 목록
   */
  @Transactional(readOnly = true)
  public List<PurchaseVatInterfaceListResponse> selectList(
      PurchaseVatInterfaceSrchRequest request) {
    return purchaseVatInterfaceMapper.selectList(request);
  }

  /**
   * 보관함 이동
   *
   * @param request 이동데이터 목록이 담긴 요청
   * @param httpServletRequest httpServletRequest
   */
  @Transactional(readOnly = false)
  public void moveList(
      PurchaseVatInterfaceMoveRequest request,
      HttpServletRequest httpServletRequest) {
    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    for (PurchaseVatInterfaceMoveData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);
      purchaseVatInterfaceMapper.moveList(data);
    }
  }

//  /**
//   * 저장
//   *
//   * @param request 저장데이터 목록이 담긴 요청
//   * @param httpServletRequest httpServletRequest
//   */
//  @Transactional(readOnly = false)
//  public void save(
//      PurchaseVatInterfaceSaveRequest request,
//      HttpServletRequest httpServletRequest) {
//    String currentUser = getCurrentUser();
//    String publicIp = IpUtil.getPublicIp(httpServletRequest);
//
//    HashMap<String, String> pssnDeptMap = new HashMap<>();
//
//    for (PurchaseVatInterfaceSaveData data : request.getList()) {
//      data.setLastUpdatedBy(currentUser);
//      data.setTerminalId(publicIp);
//
//      if ("Y".equals(data.getAssetYn()) && data.getAssetReason() == null) {
//        throw new OnerpBizException("고정자산인 경우 자산종류를 입력해야 합니다.");
//      } else if ("N".equals(data.getAssetYn())) {
//        data.setAssetReason(null);
//      }
//      if (data.getTaxOrgId() != null && data.getPssnDept() == null) {
//        String pssnDeptKey = String.format("%s/%s", data.getOfficeId(), data.getTaxOrgId());
//        String pssnDept = pssnDeptMap.get(pssnDeptKey);
//        if (pssnDept == null) {
//          pssnDept = purchaseVatInterfaceMapper.getVatDeptOrg(data.getOfficeId(), data.getTaxOrgId());
//        }
//        if (pssnDept != null) {
//          pssnDeptMap.put(pssnDeptKey, pssnDept);
//          data.setPssnDept(pssnDept);
//        }
//      }
//      purchaseVatInterfaceMapper.updateAcvat(data);
//    }
//  }

  /**
   * 지결생성
   *
   * @param request 지결생성 요청
   * @param httpServletRequest httpServletRequest
   */
  @Transactional(readOnly = false)
  public void apInvCrt(
      PurchaseVatInterfaceInvCrtRequest request,
      HttpServletRequest httpServletRequest) {
    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    for (PurchaseVatInterfaceInvCrtData data : request.getList()) {
      {
        Zdtv3tApHeadData zdtv3tApHeadData = Zdtv3tApHeadData.builder()
            .bukrs(data.getBukrs())
            .issueDate(data.getIssueDate())
            .bupla(data.getBupla())
            .invSeq(data.getInvSeq())
            .build();
        Long existCount = apInvElecTaxMapper.checkExistZdtv3tApHead(zdtv3tApHeadData);
        if (existCount > 0) {
          // 해당 데이터는 이미 지결생성이 되었으므로 패스.
          continue;
        }
      }
      if (!"Y".equals(data.getAssetYn())) {
        data.setAssetReason(null);
      }
      if (data.getPssnDept() == null) {
        String pssnDept = apInvElecTaxMapper.getVatDeptOrg(data.getOfficeId(), data.getTaxOrgId());
        data.setPssnDept(pssnDept);
      }

      String mkDate = data.getIssueDate();
      BigDecimal invoiceId = apInvElecTaxMapper.selectAcpayctfhNextVal();
      BigDecimal invoiceLineId = apInvElecTaxMapper.selectAcpayctfdNextVal();
      String mkDept = apInvElecTaxMapper.getEmpDeptCode(data.getOfficeId(), currentUser);
      BigDecimal mkSer = apInvElecTaxMapper.getApInvNextSer(mkDate);
      if (mkSer == null) {
        mkSer = BigDecimal.ZERO;
      }

      Optional<CdCustomerInfoResponse> cdCustomerOptional = apInvElecTaxMapper.getCustomerInfo(data.getOfficeId(), data.getCustno());
      CdCustomerInfoResponse cdCustomer = cdCustomerOptional.orElse(null);
      String cdCustomerStlmTerm = (cdCustomer != null) ? cdCustomer.getStlmTerm() : null;
      String cdCustomerBusiness = (cdCustomer != null) ? cdCustomer.getBusiness() : null;
      String cdCustomerMethod = (cdCustomer != null) ? cdCustomer.getMethod() : null;
      String cdCustomerAcctNum1 = (cdCustomer != null) ? cdCustomer.getAcctNum1() : null;

      AcpayctfhData acpayctfhData = AcpayctfhData.builder()
          .lastUpdatedBy(currentUser)
          .terminalId(publicIp)
          .mkOfficeId(data.getOfficeId())
          .mkDeptPayCertf(mkDept)
          .mkDatePayCertf(mkDate)
          .serPayCertf(mkSer)
          .dvs(
              apInvElecTaxMapper.getDvsCde(data.getOfficeId(), data.getPssnDept())
          )
          .reqPer(currentUser)
          .payHopeDate(
              apInvElecTaxMapper.getDueDateNew(
                  data.getDateGlDate(),
                  cdCustomerStlmTerm,
                  (cdCustomerBusiness != null) ? cdCustomerBusiness : "Y"
              )
          )
          .payHopeMthd("1")
          .cstPayMthd(
              (cdCustomerMethod != null) ? cdCustomerMethod : "02"
          )
          .remVndr("N")
          .custno(data.getCustno())
          .accCode(cdCustomerAcctNum1)
          .reqAmt(data.getVat())
          .currUnit("KRW")
          .frgnCurrAmt(BigDecimal.ZERO)
          .vndrDept("VAT MATCH")
          .orgId(data.getTaxOrgId())
          .makeUserId(currentUser)
          .userId(currentUser)
          .wrkDate(LocalDateTime.now())
          .exchangeRateType("User")
          .exchangeRate(BigDecimal.ONE)
          .exchangeDate(data.getDateGlDate())
          .description(data.getDescH())
          .taxCode(data.getTaxCode())
          .paymentTerms(
              (cdCustomerStlmTerm != null)
                  ? cdCustomerStlmTerm
                  : apInvElecTaxMapper.getCmetcName(data.getOfficeId(), "BASICD", "PAY_TERMS_AP")
          )
          .invoiceNo(
              String.format(
                  "%s-%s-%s",
                  mkDept,
                  mkDate,
                  mkSer.toPlainString()
              )
          )
          .glDate(data.getDateGlDate())
          .status("N0")
          .payCusCde(data.getCustno())
          .pssnDept(data.getPssnDept())
          .invoiceId(invoiceId)
          .vndrDept("VAT MATCH")
          .payCertExptnSrc("E99")
          .taxNo(data.getVatNumber())
          .attribute2(mkDept)
          .build();

      data.setPssnDept(apInvElecTaxMapper.getVatDeptOrg(data.getOfficeId(), data.getTaxOrgId()));

      AcpayctfdData acpayctfdData = AcpayctfdData.builder()
          .lastUpdatedBy(currentUser)
          .terminalId(publicIp)
          .mkOfficeId(data.getOfficeId())
          .mkDeptPayCertf(mkDept)
          .mkDatePayCertf(mkDate)
          .serPayCertf(mkSer)
          .seqPayCertf(BigDecimal.ONE)
          .drCrType("D")
          .accCode(data.getRelAccCode())
          .occurAmt(data.getVat())
          .rem(data.getDescH())
          .dvs(
              apInvElecTaxMapper.getDvsCde(data.getOfficeId(), data.getPssnDept())
          )
          .pssnDept(data.getPssnDept())
          .accMgmtNbr1Type(null)
          .accMgmtNbr1(null)
          .accMgmtNbr2Type(null)
          .accMgmtNbr2(null)
          .accMgmtNbr3(data.getCustno())
          .unit(null)
          .exchgRate(BigDecimal.ONE)
          .accRelAmt(null)
          .vatWthTaxType("1")
          .entExpnYn(data.getExDeductReason())
          .inCode("VAT MATCH")
          .orgId(data.getTaxOrgId())
          .makeUserId(currentUser)
          .userId(currentUser)
          .wrkDate(LocalDateTime.now())
          .glDate(data.getDateGlDate())
          .taxType(data.getTaxCode())
          .relAccCde(data.getRelAccSubCode())
          .assetYn(data.getAssetYn())
          .invoiceId(invoiceId)
          .invoiceLineId(invoiceLineId)
          .currency("KRW")
          .expEvd(
              apInvElecTaxMapper.getDtlEtcType(data.getTaxCode())
          )
          .build();

      AcvatData acvatData = AcvatData.builder()
          .lastUpdatedBy(currentUser)
          .terminalId(publicIp)
          .mkOfficeId(data.getOfficeId())
          .mkDeptPayCertf(mkDept)
          .mkDatePayCertf(mkDate)
          .serPayCertf(mkSer)
          .seqPayCertf(BigDecimal.ONE)
          .drCrType("D")
          .relAccCode(data.getRelAccCode())
          .relAccSubCode(data.getRelAccSubCode())
          .relValue(data.getAmt())
          .vat(data.getVat())
          .billPssnDept(data.getPssnDept())
          .custno(data.getCustno())
          .firmName(
              (data.getSuName() != null)
                  ? data.getSuName()
                  : apInvElecTaxMapper.getCustName(data.getOfficeId(), data.getCustno())
          )
          .cntBilIssueDate(data.getIssueDate())
          .vatType(data.getTaxCode())
          .orgId(data.getTaxOrgId())
          .userId(currentUser)
          .wrkDate(LocalDateTime.now())
          .elecYn("Y")
          .exDeductReason(data.getExDeductReason())
          .assetYn(data.getAssetYn())
          .assetReason(data.getAssetReason())
          .transYn("N")
          .invoiceId(invoiceId)
          .invoiceLineId(invoiceLineId)
          .vatNumber(data.getVatNumber())
          .coId(
              apInvElecTaxMapper.getCustRegtnoB(data.getOfficeId(), data.getCustno())
          )
          .build();

      apInvElecTaxMapper.insertAcpayctfh(acpayctfhData);
      apInvElecTaxMapper.insertAcpayctfd(acpayctfdData);
      apInvElecTaxMapper.insertAcvat(acvatData);

      Zdtv3tApHeadData zdtv3tApHeadData = Zdtv3tApHeadData.builder()
          .invoiceId(invoiceId)
          .invoiceLineId(invoiceLineId)
          .bukrs(data.getBukrs())
          .issueDate(data.getIssueDate())
          .bupla(data.getBupla())
          .invSeq(data.getInvSeq())
          .build();
      apInvElecTaxMapper.updateZdtv3tApHeadOnCrt(zdtv3tApHeadData);
    }
  }

  /**
   * 지결취소
   *
   * @param request 지결취소 요청
   */
  @Transactional(readOnly = false)
  public void apInvDel(
      PurchaseVatInterfaceInvDelRequest request) {
    for (PurchaseVatInterfaceInvDelData data : request.getList()) {
      BigDecimal invoiceId = data.getApInvId();
      Optional<AcpayctfhResponse> headerOptional = apInvElecTaxMapper.selectAcpayctfh(invoiceId);
      if (headerOptional.isEmpty()) {
        continue;
      }
      AcpayctfhResponse header = headerOptional.get();
      if (!"E99".equals(header.getPayCertExptnSrc())) {
        throw new OnerpBizException(String.format("해당 지출결의(%s)가 이체원천이 매입부가세(E99)가 아닙니다. 삭제불가합니다!", data.getApKey()));
      }

      BigDecimal serAckSlp = header.getSerAckSlp();
      if (serAckSlp == null) {
        serAckSlp = BigDecimal.ZERO;
      }
      if (serAckSlp.compareTo(BigDecimal.ZERO) != 0) {
        throw new OnerpBizException(String.format("해당 지출결의(%s)가 회계승인되었습니다. 삭제불가합니다!", data.getApKey()));
      }
      if ("N1".equals(header.getStatus())) {
        throw new OnerpBizException(String.format("해당 지출결의(%s)가 결재중입니다. 삭제불가합니다!", data.getApKey()));
      } else if ("A0".equals(header.getStatus())) {
        throw new OnerpBizException(String.format("해당 지출결의(%s)가 결재완료되었습니다. 삭제불가합니다!", data.getApKey()));
      }

      Long detailMatchCheck = apInvElecTaxMapper.checkDetailMatch(invoiceId);
      if (detailMatchCheck > 0L) {
        throw new OnerpBizException(String.format("해당 지출결의(%s)가 구매연결 되었습니다. 구매연결 취소 먼저하세요!", data.getApKey()));
      }
      Long detailApplyCheck = apInvElecTaxMapper.checkDetailApply(invoiceId);
      if (detailApplyCheck > 0L) {
        throw new OnerpBizException(String.format("해당 지출결의(%s)가 선급정산 되었습니다. 선급정산 취소 먼저하세요!", data.getApKey()));
      }

      apInvElecTaxMapper.deleteAcvat(invoiceId);
      apInvElecTaxMapper.deleteAcpayctfd(invoiceId);
      apInvElecTaxMapper.deleteAcpayctfh(invoiceId);
      apInvElecTaxMapper.updateZdtv3tApHeadOnDel(invoiceId);
    }
  }

  /**
   * 현재 사용자 조회
   *
   * @return 현재 사용자 ID
   */
  private String getCurrentUser() {
    return securityContextUtils.getCurrentEmpCode()
        .orElse("SYSTEM");
  }

}
