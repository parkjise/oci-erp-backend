package com.ocic.onerp.fcm.ap.evidence.service;

import com.ocic.onerp.fcm.ap.evidence.dto.request.AcpayctfdDto;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AcvatData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CalculateTaxRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.response.ApInvoiceInterfaceVatDto;
import com.ocic.onerp.fcm.ap.evidence.dto.response.VatInitInfoDto;
import com.ocic.onerp.fcm.ap.evidence.dto.response.VatLogicInfoDto;
import com.ocic.onerp.fcm.ap.evidence.dto.response.VatProcedureResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.VatTargetDto;
import com.ocic.onerp.fcm.ap.evidence.mapper.CalculateTaxMapper;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 부가세 자동계산 서비스 (P_ACCRD_CAL_TAX 구현)
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CalculateTaxService {

  private final CalculateTaxMapper calculateTaxMapper;

  @Transactional(readOnly = false)
  public VatProcedureResponse calculateTax(
      CalculateTaxRequest request,
      String currentUserId,
      String terminalId) {
    log.info("01. P_ACCRD_CAL_TAX Procedure is Started!! request: {}", request);

    try {
      // 1. 초기 정보 조회 (v_max_seq, v_g_curr_deci, v_org_cnt)
      VatInitInfoDto initInfo = calculateTaxMapper.selectVatInitInfo(request);
      BigDecimal maxSeq = initInfo.getMaxSeq();
      Integer gCurrDeci = initInfo.getGCurrDeci();
      int orgCnt = initInfo.getOrgCnt();

      log.info("02. v_max_seq : {} , v_g_curr_deci : {}", maxSeq, gCurrDeci);

      // 2. 부가세 대상 목록 조회 (Cursor c_acpay 대응)
      List<VatTargetDto> targetList = calculateTaxMapper.selectVatTargetList(request);

      for (VatTargetDto target : targetList) {
        maxSeq = maxSeq.add(BigDecimal.ONE);

        // 3. 금액 계산 로직
        BigDecimal taxAmtFr = null;
        BigDecimal taxAmt;

        if (target.getCurrUnit().equals(request.getGCurr())) {
          taxAmtFr = null;
          taxAmt =
            target.getOccurAmt()
              .multiply(target.getTaxRate())
              .multiply(new BigDecimal("0.01"))
              .setScale(gCurrDeci, RoundingMode.DOWN);
        } else {
          taxAmtFr =
            target.getFrgnCurrAmt()
              .multiply(target.getTaxRate())
              .multiply(new BigDecimal("0.01"))
              .setScale(target.getECurrDeci(), RoundingMode.HALF_UP);
          taxAmt =
            target.getOccurAmt()
              .multiply(target.getTaxRate())
              .multiply(new BigDecimal("0.01"))
              .setScale(gCurrDeci, RoundingMode.DOWN);
        }

        // 4. 귀속부서 및 사업장 정보 처리 (DB 함수 결과 통합 조회)
        String pssnDept = (orgCnt == 1) ?
            target.getPssnDept() :
            calculateTaxMapper.getVatDeptOrg(request.getOfficeId(), target.getOrgId());

        String taxOrg = calculateTaxMapper.getOrgCde(request.getOfficeId(), pssnDept);

        // selectVatLogicInfo를 통해 필요한 모든 DB 함수 값을 한 번에 가져옴
        VatLogicInfoDto logicInfo =
            calculateTaxMapper.selectVatLogicInfo(request.getOfficeId(), taxOrg,
                target.getTaxType());

        String taxDvs = taxOrg;
        String orgName = logicInfo.getOrgName();
        String taxRemark = logicInfo.getTaxRemark();


        // 5. 추가 정보 조회 (GL_DATE, InvoiceLineID 등)
        BigDecimal invoiceLineId = calculateTaxMapper.selectAcpayctfdNextVal();
        LocalDate glDate = calculateTaxMapper.selectApInvGlDate(request);

        log.info(
          "03. v_max_seq : {} , v_tax_amt_fr : {} , v_tax_amt : {} , target.curr_unit : {} , p_g_curr : {}",
          maxSeq, taxAmtFr, taxAmt, target.getCurrUnit(), request.getGCurr()
        );

        // 6. 적요 및 계정코드 설정
        String taxAccCde;
        String rem;
        if ("Y".equals(target.getNonDeduct())) {
          taxAccCde = target.getRelAccCde();
          String accName = calculateTaxMapper.getAccName(request.getOfficeId(), taxAccCde);
          rem = String.format("%s_%s_%s", accName, orgName, taxRemark);
        } else {
          taxAccCde = target.getTaxAccCde();
          rem = String.format("%s AP TAX_%s_%s", target.getHRem(), orgName, taxRemark);
        }

        String pjCode = "05".equals(target.getAccMgmtNbr1Type()) ? target.getAccMgmtNbr1() : null;

        log.info(
          "03-1. p_mk_office_id : {} , r_acpay.org_id : {}",
          request.getOfficeId(), target.getOrgId()
        );

        // 7. 인터페이스 데이터 조회 (VAT 금액 등 덮어쓰기)
        ApInvoiceInterfaceVatDto interfaceData =
          calculateTaxMapper.selectVatInterfaceData(
            request.getOfficeId(),
            request.getDept(),
            request.getDate(),
            request.getSer(),
            target.getSeqPayCertf()
          );

        String exDeductReason = null;
        String custnm = null;
        String regtno = null;

        if (interfaceData != null) {
          taxAmt = interfaceData.getDVatItemAmt();
          exDeductReason = interfaceData.getVExDeductReason();
          custnm = interfaceData.getDTaxAffrVndr();
          regtno = interfaceData.getDVatRegtno();
        }
        if ("71".equals(target.getTaxType())) {
          exDeductReason = null;
        }

        // 8. VAT 라인 생성 (insert into acct.acpayctfd)
        AcpayctfdDto acpayctfdDto = AcpayctfdDto.builder()
            .lastUpdatedBy(currentUserId)
            .terminalId(terminalId)
            .mkOfficeId(request.getOfficeId())
            .mkDeptPayCertf(request.getDept())
            .mkDatePayCertf(request.getDate())
            .serPayCertf(request.getSer())
            .seqPayCertf(maxSeq)
            .drCrType("D")
            .optNum("Y")
            .accCode(taxAccCde)
            .exchgRate(target.getExRate())
            .frgnCurrAmt(taxAmtFr)
            .occurAmt(taxAmt)
            .rem(rem)
            .accMgmtNbr1Type(target.getAccMgmtNbr1Type())
            .accMgmtNbr1(null)
            .accMgmtNbr2Type(target.getAccMgmtNbr2Type())
            .accMgmtNbr2(target.getAccMgmtNbr2())
            .accMgmtNbr3(target.getCusCde())
            .unit(null)
            .orgId(taxOrg)
            .makeUserId(request.getUserId())
            .userId(request.getUserId())
            .wrkDate(LocalDateTime.now())
            .glDate(glDate)
            .relAccCde(target.getRelAccCde())
            .vatWthTaxType("1")
            .taxType(target.getTaxType())
            .dvs(taxDvs)
            .pssnDept(pssnDept)
            .invoiceId(target.getInvoiceId())
            .invoiceLineId(invoiceLineId)
            .currency(target.getCurrUnit())
            .costCode(target.getCostCode() != null ? target.getCostCode().trim() : null)
            .projectCode(pjCode)
            .entExpnYn(target.getEntExpnYn())
            .expEvd(target.getExpEvd())
            .build();
        calculateTaxMapper.insertAcpayctfd(acpayctfdDto);

        // 9. VAT 테이블 생성 (insert into acct.acvat)
        AcvatData acvatData =
            AcvatData.builder()
                .lastUpdatedBy(currentUserId)
                .terminalId(terminalId)
                .mkOfficeId(request.getOfficeId())
                .mkDeptPayCertf(request.getDept())
                .mkDatePayCertf(request.getDate())
                .serPayCertf(request.getSer())
                .seqPayCertf(maxSeq)
                .drCrType("D")
                .relAccCode(target.getTaxAccCde())
                .relAccSubCode(target.getRelAccCde())
                .relValue(target.getOccurAmt())
                .vat(taxAmt)
                .billPssnDept(pssnDept)
                .custno(null)
                .coId(regtno)
                .firmName(custnm)
                .cntBilIssueDate(glDate.format(DateTimeFormatter.BASIC_ISO_DATE))
                .vatType(target.getTaxType())
                .orgId(taxOrg)
                .userId(request.getUserId())
                .wrkDate(LocalDateTime.now())
                .vatNumber(null)
                .elecYn(target.getDefElecYn())
                .exDeductReason(exDeductReason)
                .assetYn(target.getAssetYn())
                .assetReason(null)
                .transYn("N")
                .invoiceId(target.getInvoiceId())
                .invoiceLineId(invoiceLineId)
                .build();
        calculateTaxMapper.insertAcvat(acvatData);

        // 10. 자동계산 Flag 갱신 (update acct.acpayctfd)
        calculateTaxMapper.updateAcpayctfdOptNum(
            request.getOfficeId(),
            request.getDept(),
            request.getDate(),
            request.getSer(),
            target.getTaxType()
        );
      }

      // 11. 지결 헤더 합계 금액 갱신
      calculateTaxMapper.updateAcpayctfhAmt(request);

      return VatProcedureResponse.builder().success(true).message("Success").build();

    } catch (Exception e) {
      log.error("Error in calculateVat: ", e);
      throw new RuntimeException(e.getMessage());
    }
  }
}
