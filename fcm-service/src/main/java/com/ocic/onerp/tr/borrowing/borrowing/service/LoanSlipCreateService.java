/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoanSlipCreateService.java (fcm-service)
 * 설명        : 차입금 전표 입력 서비스
 * 변경이력    :
 * - 2026.03.16 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.borrowing.borrowing.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.tr.intrfc.dto.TrInterfaceDto;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanRegistSearchRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanSlipCreateSearchRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanSlipCreateSlipRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CmdeptcdInfoResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CtrLoanMasterResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CtrLoanScheduleVResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CtrLoanSlipResponse;
import com.ocic.onerp.tr.borrowing.borrowing.mapper.LoanRegistMapper;
import com.ocic.onerp.tr.borrowing.borrowing.mapper.LoanSlipCreateMapper;
import com.ocic.onerp.tr.intrfc.service.TrInterfaceLogService;
import com.ocic.onerp.tr.intrfc.service.TrInterfaceService;

import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoanSlipCreateService {

  private final LoanSlipCreateMapper loanSlipCreateMapper;
  private final LoanRegistMapper loanRegistMapper;
  private final SecurityContextUtils securityContextUtils;

  private final TrInterfaceLogService trInterfaceLogService;
  private final TrInterfaceService trInterfaceService;

  /**
   * 차입금 전표 목록 조회
   *
   * @return 차입금 전표 목록
   */
  @Transactional(readOnly = true)
  public List<CtrLoanSlipResponse> selectSlipList(
      LoanSlipCreateSearchRequest request) {
    if (request.getAsOfficeId() == null) {
      request.setAsOfficeId(securityContextUtils.getCurrentOfficeId().orElse("OSE"));
    }
    return loanSlipCreateMapper.selectCtrLoanSlipList(request);
  }

  @Transactional(readOnly = false)
  public void proceedSlip(
      LoanSlipCreateSlipRequest request,
      HttpServletRequest httpServletRequest) {
    if ("C".equals(request.getType())) {
      createSlip(request, httpServletRequest);
    } else if ("D".equals(request.getType())) {
      deleteSlip(request);
    }
    return;
  }

  /**
   * 전표생성
   * P_TREASURY_TRSLIP_PKG.LOAN_TRSLIP_CREATE_BATCH 구현
   * ATTRIBUTE6 에 BATCH_ID 저장 후 얻어오던 전처리 없이 해당 목록 직접 바로 실행.
   */
  private void createSlip(
      LoanSlipCreateSlipRequest request,
      HttpServletRequest httpServletRequest) {
    final List<CtrLoanScheduleVResponse> scheduleList = loanSlipCreateMapper.selectCtrLoanScheduleView(request);
    if (scheduleList.isEmpty()) {
      throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
    }

    final String currentUser = getCurrentUser();
    final String publicIp = IpUtil.getPublicIp(httpServletRequest);

    final String hBltDeptAckSlp = "TR";
    final String applName = "TR";
    final String acctType = "LOAN";

    final String hBltOfficeId = request.getOfficeId();
    final String hSlipType = "T";
    final String hSourceTable = "ACCT.CTR_LOAN_SCHEDULE";
    final String hKeyFieldNames = "LOAN_SCHEDULE_ID";
    final String hKeyDataType = "NUMBER";

    final Long jobSeq = loanSlipCreateMapper.selectTrInterfaceSequenceNextVal();
    if (jobSeq == null) {
      throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
    }
    final String jobId = String.format("TR%09d", jobSeq);

    final HashMap<String, CmdeptcdInfoResponse> cmdeptcdInfoMap = new HashMap<>(scheduleList.size());
    CmdeptcdInfoResponse defaultCmdeptcdInfo = CmdeptcdInfoResponse.builder().orgId("MHD").highLvlExptnDept("MHD").deptCde("MHD").build();
    {
      cmdeptcdInfoMap.put(
          String.format("%s/", request.getOfficeId()),
          defaultCmdeptcdInfo
      );
    }

    final HashMap<BigDecimal, CtrLoanMasterResponse> masterMap = new HashMap<>(scheduleList.size());

    BigDecimal dLineNumber = BigDecimal.ONE;

    for (CtrLoanScheduleVResponse schedule : scheduleList) {
      if (schedule.getAccSlpId() != null) {
        throw new OnerpBizException("이미 전표가 생성되어있습니다.");
      }

      CtrLoanMasterResponse master = null;
      if (masterMap.containsKey(schedule.getLoanMasterId())) {
        master = masterMap.get(schedule.getLoanMasterId());
      } else {
        LoanRegistSearchRequest masterSearchRequest = LoanRegistSearchRequest.builder()
            .asOfficeId(schedule.getOfficeId())
            .asLoanMasterId(schedule.getLoanMasterId())
            .build();
        List<CtrLoanMasterResponse> masterResponseList =
            loanRegistMapper.selectCtrLoanMasterList(masterSearchRequest);
        if (masterResponseList.size() != 1) {
          throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
        }
        master = masterResponseList.getFirst();
        masterMap.put(schedule.getLoanMasterId(), master);
      }
      CmdeptcdInfoResponse cmdeptcdInfo = null;
      {
        String masterDeptCode = master.getDeptCode();
        if (masterDeptCode == null) {
          masterDeptCode = "";
        }
        String cmdeptcdInfoKey = String.format("%s/%s", schedule.getOfficeId(), masterDeptCode);
        if (cmdeptcdInfoMap.containsKey(cmdeptcdInfoKey)) {
          cmdeptcdInfo = cmdeptcdInfoMap.get(cmdeptcdInfoKey);
        } else {
          cmdeptcdInfo = loanSlipCreateMapper.getCmdeptcdInfo(schedule.getOfficeId(), masterDeptCode);
          if (cmdeptcdInfo == null) {
            cmdeptcdInfo = defaultCmdeptcdInfo;
          }
          cmdeptcdInfoMap.put(cmdeptcdInfoKey, cmdeptcdInfo);
        }
      }

      final String hMakeDept = master.getDeptCode();
      final LocalDate hBltDateAckSlp = schedule.getScheduleDate();
      final String hKeyValue = schedule.getLoanScheduleId().toPlainString();
      final LocalDate dGlDate = schedule.getScheduleDate();
      final String dOrgId = cmdeptcdInfo.getOrgId();

      String dUnit = null;
      String dCurr = null;
      String hCurrUnit = null;
      BigDecimal dExchgRate = null;
      if (master.getForeignCurrYn() == null || master.getForeignCurrYn().equals("N")) {
        dUnit = "KRW";
        dCurr = "KRW";
        hCurrUnit = "KRW";
        dExchgRate = BigDecimal.ONE;
      } else {
        dUnit = schedule.getCurrency();
        dCurr = schedule.getCurrency();
        hCurrUnit = schedule.getCurrency();
        dExchgRate = schedule.getExchangeRate();
      }

      String trAccount = trInterfaceService.getTrAccount(
          request.getOfficeId(),
          applName,
          acctType,
          "INT",
          null
      );

      final TrInterfaceDto baseTrInterface = TrInterfaceDto.builder()
          .programId("FCM-SERVICE")
          .terminalId(publicIp)
          .status("NEW")
          .userId(currentUser)
          .dateCreated(LocalDateTime.now())
          .hBltDeptAckSlp(hBltDeptAckSlp)
          .jobId(jobId)
          .hBltOfficeId(hBltOfficeId)
          .hBltDateAckSlp(hBltDateAckSlp)
          .hMakeDept(hMakeDept)
          .hSlipType(hSlipType)
          .hSourceTable(hSourceTable)
          .hKeyFieldNames(hKeyFieldNames)
          .hKeyDataType(hKeyDataType)
          .hKeyValue(hKeyValue)
          .dGlDate(dGlDate)
          .hOrgId(cmdeptcdInfo.getOrgId())
          .dDvs(cmdeptcdInfo.getHighLvlExptnDept())
          .dPssnDept(cmdeptcdInfo.getDeptCde())
          .dOrgId(dOrgId)
          .dExRateType("User")
          .dUnit(dUnit)
          .dCurr(dCurr)
          .hCurrUnit(hCurrUnit)
          .dExchgRate(dExchgRate)
          .build();

      if ("1".equals(schedule.getScheduleType())) {
        // 차입
        final String hSlipSrc = "T81";  // 차입금
        final String hReference4 = "입금";

        final LocalDate dOccurDate = schedule.getScheduleDate();
        final LocalDate dMatureDate = null;
        final BigDecimal dIntRate = null;

        final String hDescription = String.format(
            "%s(%s)",
            (master.getLoanMasterNumber() != null) ? master.getLoanMasterNumber() : "",
            (schedule.getInAcctNbr() != null) ? schedule.getInAcctNbr() : ""
        );
        String dDescription = null;

        /*
          dAccRelAmt 을 여기에 선언하면
          D 타입에서 준 값을 C 타입에서 변경하지 않으면 그대로 들어가지만,
          AS-IS가 그렇게 사용하고 있으므로 TO-BE도 동일하게 맞춰준다.
         */
        BigDecimal dAccRelAmt = null;

        for (int i = 0; i < 2; ++i) {
          final String dDRCrType = (i == 0) ? "D" : "C";
          final String glItem = null;

          String dAccountCode = null;
          String dAccMgmtNbr1 = null;
          String dAccMgmtNbr2 = null;
          String dAccMgmtNbr3 = null;

          BigDecimal dAmount = null;
          BigDecimal dAmountFr = null;

          if (i == 0) {
            dAccountCode = schedule.getInAcctCde();

            dAccMgmtNbr1 = schedule.getInBankCde();
            dAccMgmtNbr2 = schedule.getInAcctNbr();
            dAccMgmtNbr3 = null;

            dDescription = hDescription;

            if (master.getForeignCurrYn() == null || master.getForeignCurrYn().equals("N")) {
              dAmount = schedule.getAmountCredit();
              dAmountFr = schedule.getAmountCredit();
            } else {
              dAmount = schedule.getAmountCreditKrw();
              dAmountFr = schedule.getAmountCredit();
              dAccRelAmt = schedule.getAmountCredit();
            }
          } else {
            dAccountCode = master.getMasterAcct();

            if ("사채".equals(master.getLender())) {
              dAccMgmtNbr1 = "회사채";
            } else {
              dAccMgmtNbr1 = master.getBankCode();
            }
            dAccMgmtNbr2 = master.getBankAccNbr();
            dAccMgmtNbr3 = master.getCustNo();

            dDescription = String.format(
                "%s 차입금",
                (master.getLoanMasterNumber() != null) ? master.getLoanMasterNumber() : ""
            );

            if (master.getForeignCurrYn() == null || master.getForeignCurrYn().equals("N")) {
              dAmount = schedule.getAmountCredit();
              dAmountFr = schedule.getAmountCredit();
            } else {
              dAmount = schedule.getAmountCreditKrw();
              dAmountFr = schedule.getAmountCredit();
              dAccRelAmt = schedule.getAmountCredit();
            }
          }

          TrInterfaceDto trInterface = baseTrInterface.toBuilder()
              .hSlipSrc(hSlipSrc)
              .hReference4(hReference4)
              .dLineNumber(dLineNumber)
              .dDrCrType(dDRCrType)
              .dAccountCode(dAccountCode)
              .dAccMgmtNbr1(dAccMgmtNbr1)
              .dAccMgmtNbr2(dAccMgmtNbr2)
              .dAccMgmtNbr3(dAccMgmtNbr3)
              .hDescription(hDescription)
              .dDescription(dDescription)
              .dAmount(dAmount)
              .dAmountFr(dAmountFr)
              .dAccRelAmt(dAccRelAmt)
              .dOccurDate(dOccurDate)
              .dMaturDate(dMatureDate)
              .dIntRate(dIntRate)
              .build();
          trInterfaceLogService.inserTrInterface(trInterface);
          dLineNumber = dLineNumber.add(BigDecimal.ONE);
        }

      } else if ("2".equals(schedule.getScheduleType())) {
        // 이자
        final String hSlipSrc = "T82";
        final String hReference4 = "출금";

        final LocalDate dOccurDate = schedule.getBeginDate();
        final LocalDate dMatureDate = schedule.getEndDate();
        final BigDecimal dIntRate = schedule.getInterestRate();

        final String hDescription = String.format(
            "차입금 이자_%s",
            (schedule.getScheduleDate() != null) ? schedule.getScheduleDate().format(DateTimeFormatter.BASIC_ISO_DATE) : ""
        );
        final String dDescription = String.format(
            "%s_%s 이자_%s_%s",
            (master.getLoanMasterNumber() != null) ? master.getLoanMasterNumber() : "",
            (master.getLoanName() != null) ? master.getLoanName() : "",
            (master.getCustName() != null) ? master.getCustName() : "",
            (schedule.getScheduleDate() != null) ? schedule.getScheduleDate().format(DateTimeFormatter.BASIC_ISO_DATE) : ""
        );

        /*
          dAccRelAmt 을 여기에 선언하면
          D 타입에서 준 값을 C 타입에서 변경하지 않으면 그대로 들어가지만,
          AS-IS가 그렇게 사용하고 있으므로 TO-BE도 동일하게 맞춰준다.
         */
        BigDecimal dAccRelAmt = null;

        for (int i = 0; i < 2; ++i) {
          final String dDRCrType = (i == 0) ? "D" : "C";
          final String glItem = (i == 0) ? "INT" : null;

          String dAccountCode = null;
          String dAccMgmtNbr1 = null;
          String dAccMgmtNbr2 = null;
          String dAccMgmtNbr3 = null;

          BigDecimal dAmount = null;
          BigDecimal dAmountFr = null;

          if (i == 0) {
            dAccountCode = null;    // 이자(2)의 D타입에서만 아래에서 TR_ACCOUNT 를 얻어와서 사용

            dAccMgmtNbr1 = null;    // 이자비용은 계좌정보 없음.
            if ("사채".equals(master.getLender())) {
              dAccMgmtNbr1 = "회사채";
            }
            dAccMgmtNbr2 = null;    // 이자비용은 계좌정보 없음.
            dAccMgmtNbr3 = master.getCustNo();

            if (master.getForeignCurrYn() == null || master.getForeignCurrYn().equals("N")) {
              dAmount = schedule.getAmountDebit();
              if (dAmount == null) {
                dAmount = BigDecimal.ZERO;
              }
              dAmountFr = schedule.getAmountDebit();
              if (dAmountFr == null) {
                dAmountFr = BigDecimal.ZERO;
              }
              dAccRelAmt = schedule.getPrincipalKrw();
            } else {
              dAmount = schedule.getAmountDebitKrw();
              if (dAmount == null) {
                dAmount = BigDecimal.ZERO;
              }
              dAmountFr = schedule.getAmountDebit();
              if (dAmountFr == null) {
                dAmountFr = BigDecimal.ZERO;
              }
              dAccRelAmt = schedule.getPrincipal();
              if (dAccRelAmt == null) {
                dAccRelAmt = BigDecimal.ZERO;
              }
            }
          } else {
            dAccountCode = schedule.getOutAcctCde();

            dAccMgmtNbr1 = schedule.getOutBankCde();
            dAccMgmtNbr2 = schedule.getOutAcctNbr();
            dAccMgmtNbr3 = master.getCustNo();

            if (master.getForeignCurrYn() == null || master.getForeignCurrYn().equals("N")) {
              dAmount = schedule.getAmountDebit();
              if (dAmount == null) {
                dAmount = BigDecimal.ZERO;
              }
              dAmountFr = schedule.getAmountDebit();
              if (dAmountFr == null) {
                dAmountFr = BigDecimal.ZERO;
              }
            } else {
              dAmount = schedule.getAmountDebitKrw();
              if (dAmount == null) {
                dAmount = BigDecimal.ZERO;
              }
              dAmountFr = schedule.getAmountDebit();
              if (dAmountFr == null) {
                dAmountFr = BigDecimal.ZERO;
              }
              dAccRelAmt = schedule.getAmountDebit();
              if (dAccRelAmt == null) {
                dAccRelAmt = BigDecimal.ZERO;
              }
            }
          }

          // 이자(2)의 D타입에서만 glItem이 "INT"이고, 나머지는 모두 null.
          if (glItem != null) {
            if (trAccount != null) {
              if ("2".equals(master.getMasterKind())) {
                dAccountCode = "4540101";
              } else {
                dAccountCode = trAccount;
              }
            }
          }

          if (glItem == null || trAccount != null) {
            TrInterfaceDto trInterface = baseTrInterface.toBuilder()
                .hSlipSrc(hSlipSrc)
                .hReference4(hReference4)
                .dLineNumber(dLineNumber)
                .dDrCrType(dDRCrType)
                .dAccountCode(dAccountCode)
                .dAccMgmtNbr1(dAccMgmtNbr1)
                .dAccMgmtNbr2(dAccMgmtNbr2)
                .dAccMgmtNbr3(dAccMgmtNbr3)
                .hDescription(hDescription)
                .dDescription(dDescription)
                .dAmount(dAmount)
                .dAmountFr(dAmountFr)
                .dAccRelAmt(dAccRelAmt)
                .dOccurDate(dOccurDate)
                .dMaturDate(dMatureDate)
                .dIntRate(dIntRate)
                .build();
            trInterfaceLogService.inserTrInterface(trInterface);
            dLineNumber = dLineNumber.add(BigDecimal.ONE);
          }
        }
      } else if ("3".equals(schedule.getScheduleType())) {
        // 상환
        final String hSlipSrc = "T83";
        final String hReference4 = "출금";

        final LocalDate dOccurDate = schedule.getScheduleDate();
        final LocalDate dMatureDate = null;
        final BigDecimal dIntRate = null;

        final String hDescription = String.format(
            "차입금 원금_%s",
            (schedule.getScheduleDate() != null) ? schedule.getScheduleDate().format(DateTimeFormatter.BASIC_ISO_DATE) : ""
        );
        final String dDescription = String.format(
            "%s_%s 원금_%s_%s",
            (master.getLoanMasterNumber() != null) ? master.getLoanMasterNumber() : "",
            (master.getLoanName() != null) ? master.getLoanName() : "",
            (master.getCustName() != null) ? master.getCustName() : "",
            (schedule.getScheduleDate() != null) ? schedule.getScheduleDate().format(DateTimeFormatter.BASIC_ISO_DATE) : ""
        );

        /*
          dAccRelAmt 을 여기에 선언하면
          D 타입에서 준 값을 C 타입에서 변경하지 않으면 그대로 들어가지만,
          AS-IS가 그렇게 사용하고 있으므로 TO-BE도 동일하게 맞춰준다.
         */
        BigDecimal dAccRelAmt = null;

        for (int i = 0; i < 2; ++i) {
          final String dDRCrType = (i == 0) ? "D" : "C";
          final String glItem = null;

          String dAccountCode = null;
          String dAccMgmtNbr1 = null;
          String dAccMgmtNbr2 = null;
          String dAccMgmtNbr3 = null;

          BigDecimal dAmount = null;
          BigDecimal dAmountFr = null;

          if (i == 0) {
            if ("Y".equals(master.getFloatingYn())) {
              dAccountCode = master.getMasterFloatingAcct();
            } else {
              dAccountCode = master.getMasterAcct();
            }

            dAccMgmtNbr1 = master.getBankCode();
            dAccMgmtNbr2 = master.getBankAccNbr();
            dAccMgmtNbr3 = master.getCustNo();

            if (master.getForeignCurrYn() == null || master.getForeignCurrYn().equals("N")) {
              dAmount = schedule.getAmountDebit();
              dAmountFr = schedule.getAmountDebit();
              if (dAmountFr == null) {
                dAmountFr = BigDecimal.ZERO;
              }
              dAccMgmtNbr1 = master.getBankCode();
            } else {
              dAmount = schedule.getAmountDebitKrw();
              dAmountFr = schedule.getAmountDebit();
              if (dAmountFr == null) {
                dAmountFr = BigDecimal.ZERO;
              }
              dAccRelAmt = schedule.getAmountCredit();

              if ("사채".equals(master.getLender())) {
                dAccMgmtNbr1 = "회사채";
              }
            }
          } else {
            dAccountCode = schedule.getOutAcctCde();

            dAccMgmtNbr1 = schedule.getOutBankCde();
            dAccMgmtNbr2 = schedule.getOutAcctNbr();
            dAccMgmtNbr3 = master.getCustNo();

            if (master.getForeignCurrYn() == null || master.getForeignCurrYn().equals("N")) {
              dAmount = schedule.getAmountDebit();
              dAmountFr = schedule.getAmountDebit();
              if (dAmountFr == null) {
                dAmountFr = BigDecimal.ZERO;
              }
            } else {
              dAmount = schedule.getAmountDebitKrw();
              dAmountFr = schedule.getAmountDebit();
              if (dAmountFr == null) {
                dAmountFr = BigDecimal.ZERO;
              }
              dAccRelAmt = schedule.getAmountCredit();
            }
          }

          TrInterfaceDto trInterface = baseTrInterface.toBuilder()
              .hSlipSrc(hSlipSrc)
              .hReference4(hReference4)
              .dLineNumber(dLineNumber)
              .dDrCrType(dDRCrType)
              .dAccountCode(dAccountCode)
              .dAccMgmtNbr1(dAccMgmtNbr1)
              .dAccMgmtNbr2(dAccMgmtNbr2)
              .dAccMgmtNbr3(dAccMgmtNbr3)
              .hDescription(hDescription)
              .dDescription(dDescription)
              .dAmount(dAmount)
              .dAmountFr(dAmountFr)
              .dAccRelAmt(dAccRelAmt)
              .dOccurDate(dOccurDate)
              .dMaturDate(dMatureDate)
              .dIntRate(dIntRate)
              .build();
          trInterfaceLogService.inserTrInterface(trInterface);
          dLineNumber = dLineNumber.add(BigDecimal.ONE);
        }
      }
    }

    BigDecimal slpHeaderId = trInterfaceService.trImport(jobId, httpServletRequest);
    request.setSlpHeaderId(slpHeaderId);
    loanSlipCreateMapper.updateScheduleAfterCreateSlip(request);

    return;
  }

  /**
   * 전표취소
   * P_TREASURY_TRSLIP_PKG.TR_TRSLIP_DELETE_BATCH 구현
   */
  private void deleteSlip(
      LoanSlipCreateSlipRequest request) {
    for (Long id : request.getIdList()) {
      BigDecimal slpHeaderId = new BigDecimal(id);
      trInterfaceService.deleteTrJournal(slpHeaderId);
      loanSlipCreateMapper.updateScheduleAfterDeleteSlip(slpHeaderId);
    }

    return;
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
