/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TrInterfaceService.java (fcm-service)
 * 설명        : TR_INTERFACE_PKG to Java 서비스
 * 변경이력    :
 * - 2026.03.17 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.intrfc.service;

import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.tr.intrfc.dto.request.TrAcackslpdDto;
import com.ocic.onerp.tr.intrfc.dto.request.TrAcackslphDto;
import com.ocic.onerp.tr.intrfc.dto.TrInterfaceDto;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.AcacccdeInfoResponse;
import com.ocic.onerp.tr.intrfc.mapper.TrInterfaceMapper;

import jakarta.annotation.Nullable;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.TreeSet;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/*
  해당 서비스의 메서드를 호출 하기 전에
  트랜잭션 안에 있으며, TR_INTERFACE 가 아직 커밋되지 않은 트랜잭션 상태라면,
  예외 발생시 TR_INTERFACE 의 상태를 ERROR 로 바꾸는 동작 역시 무시된다.
  (UPDATE 를 하려고 해도 최종적으론 데이터가 없을 것이라.)

  테이블에 상태를 남기고자 한다면 메서드 호출 전에 TR_INTERFACE 가 생성되고 커밋된 상태여야 한다.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TrInterfaceService {

  private final TrInterfaceMapper trInterfaceMapper;

  private final TrInterfaceLogService trInterfaceLogService;

  @Transactional(readOnly = true)
  public String getTrAccount(
      @NotBlank final String officeId,
      @NotBlank final String applName,
      @NotBlank final String accountingType,
      @NotBlank final String glItem,
      @Nullable String glClass) {
    if (officeId == null || officeId.isEmpty()) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"officeId"});
    }
    if (applName == null || applName.isEmpty()) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"applName"});
    }
    if (accountingType == null || accountingType.isEmpty()) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"accountingType"});
    }
    if (glItem == null || glItem.isEmpty()) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"glItem"});
    }
    if (glClass == null || glClass.isEmpty()) {
      glClass = "*DEFAULT";
    }
    return trInterfaceMapper.getTrAccount(officeId, applName, accountingType, glItem, glClass);
  }

  @Transactional(readOnly = false)
  public void deleteTrJournal(@NotNull BigDecimal slpHeaderId) {
    if (slpHeaderId == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"slpHeaderId"});
    }
    long countExistHeader = trInterfaceMapper.countExistHeader(slpHeaderId);
    if (countExistHeader == 0L) {
      throw new OnerpBizException("헤더를 찾을 수 없음.");
    }
    long countExistPostedHeader = trInterfaceMapper.countExistPostedHeader(slpHeaderId);
    long countExistPostedDetail = trInterfaceMapper.countExistPostedDetail(slpHeaderId);
    if (countExistPostedHeader + countExistPostedDetail > 0L) {
      throw new OnerpBizException("이미 승인된 전표는 삭제할 수 없음.");
    }
    trInterfaceMapper.deleteDetail(slpHeaderId);
    trInterfaceMapper.deleteHeader(slpHeaderId);
    return;
  }

  @Transactional(readOnly = false)
  public BigDecimal trImport(
      @NotEmpty String jobId,
      @Nullable HttpServletRequest httpServletRequest) {
    if (jobId == null || jobId.isEmpty()) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"jobId"});
    }

    List<TrInterfaceDto> trInterfaceList = trInterfaceMapper.selectTrInterface(jobId);
    if (trInterfaceList == null || trInterfaceList.isEmpty()) {
      throw new OnerpBizException("TR_INTERFACE를 찾을 수 없음.");
    }

//    trInterfaceLogService.setTrInterfaceStatus(jobId, "PROCESSING");

    // TR_INTERFACE 에 오류가 있다면 상태가 ERROR 로 바뀌고 OnerpBizException 발생.
    trImportValidation(trInterfaceList);

    TreeSet<String> userIdSet = new TreeSet<>();
    BigDecimal sumTotAmt = BigDecimal.ZERO;
    BigDecimal crDbCnt = new BigDecimal(trInterfaceList.size());
    for (TrInterfaceDto trInterface : trInterfaceList) {
      if (trInterface.getUserId() != null) {
        userIdSet.add(trInterface.getUserId());
      }
      if ("D".equals(trInterface.getDDrCrType())) {
        BigDecimal thisDAmount = trInterface.getDAmount();
        if (thisDAmount == null) {
          thisDAmount = BigDecimal.ZERO;
        }
        sumTotAmt = sumTotAmt.add(thisDAmount);
      }
    }
    String userId = null;
    if (!userIdSet.isEmpty()) {
      userId = userIdSet.first();
    }

    /*
      다른 전표와 달리 TR 전표는
      출처마다 헤더-디테일 쌍을 만드는 것이 아니라 (D타입/C타입에 하나씩의 헤더가 아니라)
      하나의 JOB_ID 에 하나의 헤더를 만들고 있다.
      결과적으로 TR_ACACKSLPH의 KEY_VALUE 는 여러 헤더들의 H_KEY_VALUE 중 하나만 들어가게 된다.
     */

    BigDecimal slpHeaderId = trInterfaceMapper.selectHeaderSequenceNextVal();

    TrInterfaceDto firstTrInterface = trInterfaceList.getFirst();

    BigDecimal serAckSlp = trInterfaceMapper.selectNextSerAckSlp(
        firstTrInterface.getHBltOfficeId(),
        firstTrInterface.getHBltDeptAckSlp(),
        firstTrInterface.getHBltDateAckSlp().format(DateTimeFormatter.BASIC_ISO_DATE)
    );

    String exptnTgt = trInterfaceMapper.getAutoPostYn(firstTrInterface.getHBltOfficeId(), firstTrInterface.getHSlipSrc());
    if (exptnTgt == null) {
      exptnTgt = "N";
    }

    String hDvs = trInterfaceMapper.getDvsCde(firstTrInterface.getHBltOfficeId(), firstTrInterface.getHMakeDept());

    String publicIp = null;
    if (httpServletRequest != null) {
      publicIp = IpUtil.getPublicIp(httpServletRequest);
    }

    TrAcackslphDto trAcackslph = TrAcackslphDto.builder()
        .slpHeaderId(slpHeaderId)
        .bltOfficeId(firstTrInterface.getHBltOfficeId())
        .bltDeptAckSlp(firstTrInterface.getHBltDeptAckSlp())
        .bltDateAckSlp(firstTrInterface.getHBltDateAckSlp().format(DateTimeFormatter.BASIC_ISO_DATE))
        .serAckSlp(serAckSlp)
        .makeDept(firstTrInterface.getHMakeDept())
        .slipType(firstTrInterface.getHSlipType())
        .sumTotAmt(sumTotAmt)
        .crDbCnt(crDbCnt)
        .exptnTgt(exptnTgt)
        .slipExptnSrc(firstTrInterface.getHSlipSrc())
        .orgId(firstTrInterface.getHOrgId())
        .userId(userId)
        .sourceTable(firstTrInterface.getHSourceTable())
        .keyFieldNames(firstTrInterface.getHKeyFieldNames())
        .keyDataType(firstTrInterface.getHKeyDataType())
        .keyValue(firstTrInterface.getHKeyValue())
        .reference1(firstTrInterface.getHReference1())
        .reference2(firstTrInterface.getHReference2())
        .reference3(firstTrInterface.getHReference3())
        .reference4(firstTrInterface.getHReference4())
        .reference5(firstTrInterface.getHReference5())
        .reference6(firstTrInterface.getHReference6())
        .reference7(firstTrInterface.getHReference7())
        .reference8(firstTrInterface.getHReference8())
        .reference9(firstTrInterface.getHReference9())
        .reference10(
            firstTrInterface.getHReference10() != null ?
                firstTrInterface.getHReference10().toPlainString() :
                null
        )
        .curUnit(firstTrInterface.getHCurrUnit())
        .dvs(hDvs)
        .description(firstTrInterface.getHDescription())
        .wrkDate(LocalDateTime.now())
        .createdBy(userId)
        .creationDate(LocalDateTime.now())
        .lastUpdatedBy(userId)
        .lastUpdateDate(LocalDateTime.now())
        .programId("FCM-SERVICE")
        .terminalId(publicIp)
        .build();

    trInterfaceMapper.insertTrAcackslph(trAcackslph);

    HashMap<String, AcacccdeInfoResponse> acacccdeInfoMap = new HashMap<>(trInterfaceList.size());
    BigDecimal seqAckSlp = BigDecimal.ONE;

    for (TrInterfaceDto trInterface : trInterfaceList) {
      /*
        trImportValidation 검증으로
        trInterface 에는 dAccountCode 가 null 이 아니고,
        그에 대응하는 ACACCCDE 역시 반드시 존재한다.
       */
      String accCode = trInterface.getDAccountCode();
      AcacccdeInfoResponse acacccdeInfo = null;
      if (acacccdeInfoMap.containsKey(accCode)) {
        acacccdeInfo = acacccdeInfoMap.get(accCode);
      } else {
        acacccdeInfo = trInterfaceMapper.getAcacccdeInfo(accCode);
        acacccdeInfoMap.put(accCode, acacccdeInfo);
      }

      String dDvs = null;
      String dOrgId = null;
      if ("H".equals(trAcackslph.getSlipType())) {
        dDvs = trInterface.getDDvs();
        dOrgId = trInterface.getDOrgId();
      } else {
        dDvs = trInterfaceMapper.getDvsCde(trAcackslph.getBltOfficeId(), trInterface.getDPssnDept());
        dOrgId = trInterfaceMapper.getOrgCde(trAcackslph.getBltOfficeId(), trInterface.getDPssnDept());
      }

      TrAcackslpdDto trAcackslpd = TrAcackslpdDto.builder()
          .slpHeaderId(slpHeaderId)
          .bltOfficeId(trInterface.getHBltOfficeId())
          .bltDeptAckSlp(trInterface.getHBltDeptAckSlp())
          .bltDateAckSlp(
              (trInterface.getHBltDateAckSlp() != null) ?
                  trInterface.getHBltDateAckSlp().format(DateTimeFormatter.BASIC_ISO_DATE) :
                  null
          )
          .serAckSlp(serAckSlp)
          .seqAckSlp(seqAckSlp)
          .drCrType(trInterface.getDDrCrType())
          .makeDept(trInterface.getHMakeDept())
          .slipType(trInterface.getHSlipType())
          .accCode(accCode)
          .bdgtCode(trInterface.getDBudgetCode())
          .occurAmt(trInterface.getDAmount())
          .rem(trInterface.getDDescription())
          .pssnDept(trInterface.getDPssnDept())
          .dvs(dDvs)
          .orgId(dOrgId)
          .exptnTgt("N")
          .slipExptnSrc(trInterface.getHSlipSrc())
          .accMgmtNbr1Type(acacccdeInfo.getAccMgmtNbr1Type())
          .accMgmtNbr2Type(acacccdeInfo.getAccMgmtNbr2Type())
          .accMgmtNbr1(trInterface.getDAccMgmtNbr1())
          .accMgmtNbr2(trInterface.getDAccMgmtNbr2())
          .accMgmtNbr3(trInterface.getDAccMgmtNbr3())
          .occurDate(
              (trInterface.getDOccurDate() != null) ?
                  trInterface.getDOccurDate().format(DateTimeFormatter.BASIC_ISO_DATE) :
                  null
          )
          .maturDate(
              (trInterface.getDMaturDate() != null) ?
                  trInterface.getDMaturDate().format(DateTimeFormatter.BASIC_ISO_DATE) :
                  null
          )
          .unit(trInterface.getDUnit())
          .accRelAmt(trInterface.getDAccRelAmt())
          .curr(trInterface.getDCurr())
          .exchgRate(trInterface.getDExchgRate())
          .occurAmtFr(trInterface.getDAmountFr())
          .vatWthTaxType(trInterface.getDVatWthTaxType())
          .costCode(trInterface.getDCstCde())
          .finGdsGrpCode(trInterface.getDFinGdsGrpCde())
          .exRateType(trInterface.getDExRateType())
          .fromSource(trInterface.getDFromSource())
          .sourceId(trInterface.getDSourceId())
          .poGubun(trInterface.getDPoGubun())
          .inputSheetId(trInterface.getDInputSheetId())
          .purkpoId(trInterface.getDPurkpoId())
          .channel1(trInterface.getDChannel1())
          .channel2(trInterface.getDChannel2())
          .channel3(trInterface.getDChannel3())
          .itemCode(trInterface.getDItemCode())
          .itemSegment1(trInterface.getDItemSegment1())
          .itemSegment2(trInterface.getDItemSegment2())
          .itemSegment3(trInterface.getDItemSegment3())
          .bltDeptTrrSlp(trInterface.getDBltDeptTrrSlp())
          .mkOfficeId(trInterface.getMkOfficeId())
          .mkDeptActCertf(trInterface.getMkDeptActCertf())
          .mkDateActCertf(trInterface.getMkDateActCertf())
          .serActCertf(trInterface.getSerActCertf())
          .seqActCertf(trInterface.getSeqActCertf())
          .userId(trInterface.getUserId())
          .wrkDate(LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE))
          .intRate(trInterface.getDIntRate())
          .taxType(trInterface.getDTaxType())
          .createdBy(trInterface.getUserId())
          .creationDate(LocalDateTime.now())
          .lastUpdatedBy(trInterface.getUserId())
          .lastUpdateDate(LocalDateTime.now())
          .programId(trInterface.getProgramId())
          .terminalId(trInterface.getTerminalId())
          .build();

      trInterfaceMapper.insertTrAcackslpd(trAcackslpd);

      seqAckSlp = seqAckSlp.add(BigDecimal.ONE);
    }

    trInterfaceLogService.setTrInterfaceStatus(jobId, "PROCESSED");

    return slpHeaderId;
  }

  private void trImportValidation(Collection<TrInterfaceDto> trInterfaceDtos) {
    if (trInterfaceDtos == null || trInterfaceDtos.isEmpty()) {
      return;
    }
    String jobId = null;
    BigDecimal sumDAmount = BigDecimal.ZERO;
    BigDecimal sumCAmount = BigDecimal.ZERO;
    for (TrInterfaceDto trInterface : trInterfaceDtos) {
      if (jobId == null) {
        jobId = trInterface.getJobId();
      }
      if (trInterface.getDAccountCode() == null) {
        // ERROR 로 상태 저장 후 예외발생으로 전체 중단.
        trInterfaceLogService.setTrInterfaceStatus(jobId, "ERROR");
      } else {
        long countAcaccde = trInterfaceMapper.countAcacccde(trInterface.getDAccountCode());
        if (countAcaccde == 0L) {
          // ERROR 로 상태 저장 후 예외발생으로 전체 중단.
          trInterfaceLogService.setTrInterfaceStatus(jobId, "ERROR");
        }
      }

      BigDecimal thisAmount = trInterface.getDAmount();
      if (thisAmount == null) {
        thisAmount = BigDecimal.ZERO;
      }
      if (trInterface.getDDrCrType().equals("D")) {
        sumDAmount = sumDAmount.add(thisAmount);
      } else if (trInterface.getDDrCrType().equals("C")) {
        sumCAmount = sumCAmount.add(thisAmount);
      }
    }

    if (sumDAmount.compareTo(sumCAmount) != 0) {
      // ERROR 로 상태 저장 후 예외발생으로 전체 중단.
      trInterfaceLogService.setTrInterfaceStatus(jobId, "ERROR");
    }

    return;
  }

}
