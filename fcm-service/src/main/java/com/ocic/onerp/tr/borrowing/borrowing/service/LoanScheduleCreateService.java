/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoanScheduleCreateService.java (fcm-service)
 * 설명        : 차입금 상세일정 입력 서비스
 * 변경이력    :
 * - 2026.03.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.borrowing.borrowing.service;

import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.LoanBalanceResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.MaxInterestScheduleResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.MaxRefundScheduleResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanRegistSearchRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanScheduleCreateGenerateRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanScheduleCreateSaveData;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanScheduleCreateSaveRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanScheduleCreateSearchRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CtrLoanMasterResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CtrLoanScheduleResponse;
import com.ocic.onerp.tr.borrowing.borrowing.mapper.LoanRegistMapper;
import com.ocic.onerp.tr.borrowing.borrowing.mapper.LoanScheduleCreateMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoanScheduleCreateService {

  private final LoanScheduleCreateMapper loanScheduleCreateMapper;
  private final LoanRegistMapper loanRegistMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 차입금 상세일정 목록 조회
   *
   * @return 차입금 상세일정 목록
   */
  @Transactional(readOnly = true)
  public List<CtrLoanScheduleResponse> selectDetailList(
      LoanScheduleCreateSearchRequest request) {
    if (request.getAsOfficeId() == null) {
      request.setAsOfficeId(securityContextUtils.getCurrentOfficeId().orElse("OSE"));
    }
    return loanScheduleCreateMapper.selectCtrLoanScheduleList(request);
  }

  /**
   * 상세일정 저장
   *
   * @param request 저장데이터 목록이 담긴 요청
   * @param httpServletRequest httpServletRequest
   */
  @Transactional(readOnly = false)
  public void saveDetailList(
      LoanScheduleCreateSaveRequest request,
      HttpServletRequest httpServletRequest) {
    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    ArrayList<LoanScheduleCreateSaveData> deleteList = new ArrayList<>(request.getList().size());
    ArrayList<LoanScheduleCreateSaveData> updateList = new ArrayList<>(request.getList().size());
    ArrayList<LoanScheduleCreateSaveData> insertList = new ArrayList<>(request.getList().size());

    for (LoanScheduleCreateSaveData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);

      if ("C".equals(data.getRowStatus()) || "U".equals(data.getRowStatus())) {
        // 필수 컬럼들
        if (data.getScheduleDate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].scheduleDate"});
        }
        if (data.getScheduleType() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].scheduleType"});
        }
        if ("1".equals(data.getScheduleType())) {
          if (data.getInAcctNbr() == null) {
            throw new OnerpBizException("차입금 종류의 항목은 입금계좌가 필수입니다.");
          }
        } else {
          if (data.getOutAcctNbr() == null) {
            throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].outAcctNbr"});
          }
        }
      }
      if ("U".equals(data.getRowStatus()) || "D".equals(data.getRowStatus())) {
        // 수정(U), 삭제(D)는 PK 필수.
        if (data.getLoanScheduleId() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].loanScheduleId"});
        }
      }

      if ("D".equals(data.getRowStatus())) {
        deleteList.add(data);
      } else if ("U".equals(data.getRowStatus())) {
        updateList.add(data);
      } else if ("C".equals(data.getRowStatus())) {
        insertList.add(data);
      }
    }

    for (LoanScheduleCreateSaveData data : deleteList) {
      loanScheduleCreateMapper.deleteCtrLoanSchedule(data);
    }
    for (LoanScheduleCreateSaveData data : updateList) {
      loanScheduleCreateMapper.updateCtrLoanSchedule(data);
    }

    Collections.sort(insertList);
    HashMap<String, BigDecimal> scheduleNumMap = new HashMap<>();

    for (LoanScheduleCreateSaveData data : insertList) {
      String scheduleNumKey = String.format("%s/%s", data.getOfficeId(), data.getLoanMasterId().toPlainString());
      BigDecimal loanScheduleNum = scheduleNumMap.get(scheduleNumKey);
      if (loanScheduleNum == null) {
        loanScheduleNum = loanScheduleCreateMapper.selectMaxLoanScheduleNum(data);
        if (loanScheduleNum == null) {
          loanScheduleNum = BigDecimal.ZERO;
        }
      }
      loanScheduleNum = loanScheduleNum.add(BigDecimal.ONE);
      data.setLoanScheduleNum(loanScheduleNum);
      scheduleNumMap.put(scheduleNumKey, loanScheduleNum);

      loanScheduleCreateMapper.insertCtrLoanSchedule(data);
    }
    return;
  }

  /**
   * 상세일정 자동 생성
   *
   * CTRV402E0_1 프로시저의 구현.
   * 상환(3)만 생성되거나 SCHEDULE_DATE 가 처음부터 생성되는 것도 원 프로시저의 로직을 그대로 구현.
   *
   * @param request 생성 요청
   * @param httpServletRequest httpServletRequest
   */
  @Transactional(readOnly = false)
  public void generateSchedules(
      LoanScheduleCreateGenerateRequest request,
      HttpServletRequest httpServletRequest) {

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    LoanRegistSearchRequest masterSearchRequest =
        LoanRegistSearchRequest.builder()
            .asOfficeId(request.getOfficeId())
            .asLoanMasterId(request.getLoanMasterId())
            .build();
    List<CtrLoanMasterResponse> masterResponseList =
        loanRegistMapper.selectCtrLoanMasterList(masterSearchRequest);
    if (masterResponseList.size() != 1) {
      throw new OnerpBizException("01.[CTRV402E0_1] : Data Not Found in CTR_LOAN_MASTER");
    }
    CtrLoanMasterResponse master = masterResponseList.getFirst();

    if (master.getForeignCurrYn() == null || master.getForeignCurrYn().equals("N")) {
      master.setExchangeRate(BigDecimal.ONE);
    } else {
      master.setExchangeRate(round2(master.getExchangeRate()));
    }

    // 프로시저엔 존재하나, 이후에 실제로 사용하지 않음.
//    master.setLoanContractAmount(round2(master.getLoanContractAmount()));
//    master.setLoanContractAmountKrw(trunc(master.getLoanContractAmountKrw(), 0));
    master.setLoanAmount(round2(master.getLoanAmount()));
    master.setLoanAmountKrw(trunc(master.getLoanAmountKrw(), 0));

    // 기존 스케쥴 삭제 (전표 생성된 자료는 제외)
    loanScheduleCreateMapper.deleteOldSchedules(master.getLoanMasterId(), master.getLoanDate());

    long existScheduleCount = loanScheduleCreateMapper.countSchedules(master.getLoanMasterId());

    // 상환 건수 확인
    long vRefundCount = 0;
    if (master.getRefundCount() != null
        && master.getRefundCount().compareTo(BigDecimal.ZERO) > 0) {
      vRefundCount = master.getRefundCount().longValue();
    } else {
      long monthsBetween =
          ChronoUnit.MONTHS.between(
              master.getRefundBeginDate().withDayOfMonth(1),
              master.getMatureDate().plusDays(1).withDayOfMonth(1)
          );
      vRefundCount = (monthsBetween / master.getRefundCycle().longValue()) + 1;
    }

    // 이자 건수 확인
    long vPaymentCount = 0;
    if (master.getPaymentCount() != null
        && master.getPaymentCount().compareTo(BigDecimal.ZERO) > 0) {
      vPaymentCount = master.getPaymentCount().longValue();
    } else {
      long monthsBetween =
          ChronoUnit.MONTHS.between(
              master.getPaymentBeginDate().withDayOfMonth(1),
              master.getMatureDate().plusDays(1).withDayOfMonth(1)
          );
      vPaymentCount = (monthsBetween / master.getPaymentCycle().longValue()) + 1;
    }

    BigDecimal maxScheduleNum = BigDecimal.ZERO;
    long vMaxRefundCount = 0;
    BigDecimal vAmountBalance = BigDecimal.ZERO;
    BigDecimal vAmountBalanceKrw = BigDecimal.ZERO;
    long vMaxInterestCount = 0;
    LocalDate vScheduleDateInt = null;

    if (existScheduleCount > 0) {
      maxScheduleNum = loanScheduleCreateMapper.selectMaxScheduleNum(master.getLoanMasterId());
      if (maxScheduleNum == null) {
        maxScheduleNum = BigDecimal.ZERO;
      }
      // SCHEDULE_NUM 이 정수로 나오지 않은 경우에는 보다 큰 정수로.
      if (maxScheduleNum.remainder(BigDecimal.ONE).signum() != 0) {
        maxScheduleNum = trunc(maxScheduleNum.add(BigDecimal.ONE), 0);
      }

      MaxRefundScheduleResponse maxRefundResult =
          loanScheduleCreateMapper.selectMaxRefundSchedule(master.getLoanMasterId());
//      LocalDate vMaxScheduleDate = (maxRefundResult != null && maxRefundResult.getMaxScheduleDate() != null) ? maxRefundResult.getMaxScheduleDate() : master.getRefundBeginDate();
      vMaxRefundCount = (maxRefundResult != null && maxRefundResult.getMaxRefundCount() != null) ?
          maxRefundResult.getMaxRefundCount().longValue() :
          0L;

      LoanBalanceResponse balanceResult = loanScheduleCreateMapper.selectBalance(master.getLoanMasterId());
      if (balanceResult != null) {
        vAmountBalance = (balanceResult.getAmountBalance() != null) ?
            balanceResult.getAmountBalance() :
            BigDecimal.ZERO;
        vAmountBalanceKrw = (balanceResult.getAmountBalanceKrw() != null) ?
            balanceResult.getAmountBalanceKrw() :
            BigDecimal.ZERO;
      }

      LocalDate defaultScheduleDate = (master.getPaymentBeginDate() != null) ?
          master.getPaymentBeginDate().minusDays(1L) :
          null;
      MaxInterestScheduleResponse maxInterestResult =
          loanScheduleCreateMapper.selectMaxInterestSchedule(master.getLoanMasterId(), defaultScheduleDate);
      LocalDate vMaxScheduleDateInt =
          (maxInterestResult != null && maxInterestResult.getMaxScheduleDateInt() != null) ?
              maxInterestResult.getMaxScheduleDateInt() :
              defaultScheduleDate;
      vMaxInterestCount =
          (maxInterestResult != null && maxInterestResult.getMaxInterestCount() != null) ?
              maxInterestResult.getMaxInterestCount().longValue() :
              0L;

      if (vMaxInterestCount > 0) {
        vScheduleDateInt = master.getPaymentBeginDate();
        for (int j = 1; j <= vPaymentCount; ++j) {
          vScheduleDateInt = vScheduleDateInt.plusMonths(master.getPaymentCycle().longValue());
          if (vScheduleDateInt.isAfter(vMaxScheduleDateInt)) {
            break;
          }
        }
      }
    }

    if (existScheduleCount == 0) {
      maxScheduleNum = maxScheduleNum.add(BigDecimal.ONE);
      LoanScheduleCreateSaveData scheduleInsertData =
          LoanScheduleCreateSaveData.builder()
              .lastUpdatedBy(currentUser)
              .terminalId(publicIp)
              .officeId(master.getOfficeId())
              .loanMasterId(master.getLoanMasterId())
              .loanScheduleNum(maxScheduleNum)
              .scheduleDate(master.getLoanDate().format(DateTimeFormatter.ISO_LOCAL_DATE))
              .scheduleType("1").currency(master.getCurrency())
              .exchangeRate(master.getExchangeRate())
              .amountCredit(master.getLoanAmount())
              .amountCreditKrw(master.getLoanAmountKrw())
              .inAcctNbr(master.getInAccNbr())
              .build();

      loanScheduleCreateMapper.insertCtrLoanSchedule(scheduleInsertData);

      vAmountBalance =
          (master.getLoanAmount() != null) ?
              master.getLoanAmount() :
              BigDecimal.ZERO;
      vAmountBalanceKrw =
          (master.getLoanAmountKrw() != null) ?
              master.getLoanAmountKrw() :
              BigDecimal.ZERO;
    }

    if (existScheduleCount == 0 || vMaxInterestCount == 0) {
      vScheduleDateInt = master.getPaymentBeginDate();
    }

    LocalDate vScheduleDate = master.getRefundBeginDate();
    long vInterestCount = vPaymentCount;

    if (!vScheduleDateInt.isAfter(vScheduleDate)) {
      LocalDate vFromDate = null;
      LocalDate vToDate = null;

      for (int j = 1; j <= vPaymentCount; ++j) {
        LocalDate vScheduleDateIntX = vScheduleDateInt;
        if ("1".equals(master.getPaymentType())) { // 선급
          LocalDate vScheduleDateIntXx = vScheduleDateInt.plusMonths(master.getPaymentCycle().longValue());
          if (j > 1) {
            if ("2".equals(master.getPeriodType())) {
              vScheduleDateIntX = vToDate.plusDays(1);
            } else {
              vScheduleDateIntX = vToDate;
            }
          }
          if ("1".equals(master.getPeriodType())) {
            vFromDate = vScheduleDateIntX.plusDays(1);
          } else {
            vFromDate = vScheduleDateIntX;
          }
          if ("2".equals(master.getPeriodType())) {
            vToDate = vScheduleDateIntXx.minusDays(1);
          } else {
            vToDate = vScheduleDateIntXx;
          }
        } else { // 후급
          LocalDate vScheduleDateIntXx = vScheduleDateInt;
          if (j == 1 && vMaxInterestCount == 0) {
            vFromDate = master.getLoanDate();
          } else {
            if ("3".equals(master.getPeriodType())) {
              vFromDate = vToDate;
            } else {
              vFromDate = vToDate.plusDays(1);
            }
          }
          if ("2".equals(master.getPeriodType())) {
            vToDate = vScheduleDateIntXx.minusDays(1);
          } else {
            vToDate = vScheduleDateIntXx;
          }
        }

        long vNod = ChronoUnit.DAYS.between(vFromDate, vToDate) + 1;

        BigDecimal vInterestAmount = null;
        BigDecimal vInterestAmountKrw = null;
        if (!"사채".equals(master.getLender())) {
          int truncScale = "Y".equals(master.getForeignCurrYn()) ? 2 : 0;
          if ("1".equals(master.getInterestMethod())) { // 일할
            vInterestAmount = trunc(
                vAmountBalance
                    .multiply(BigDecimal.valueOf(vNod))
                    .divide(master.getDaysPerYear(), 10, RoundingMode.HALF_UP)
                    .multiply(master.getInterestRate())
                    .multiply(BigDecimal.valueOf(0.01)),
                truncScale);
            vInterestAmountKrw = trunc(vInterestAmount.multiply(master.getExchangeRate()), 0);
          } else { // 월할
            long vMonth = 0L;
            if ("2".equals(master.getPaymentType()) && j == 1) {
              vMonth = ChronoUnit.MONTHS.between(
                  master.getLoanDate().withDayOfMonth(1),
                  vScheduleDateInt.withDayOfMonth(1)
              );
            } else {
              vMonth = master.getPaymentCycle().longValue();
            }

            vInterestAmount = trunc(
                vAmountBalance
                    .multiply(BigDecimal.valueOf(vMonth))
                    .divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP)
                    .multiply(master.getInterestRate())
                    .multiply(BigDecimal.valueOf(0.01)),
                truncScale);
            vInterestAmountKrw = trunc(vInterestAmount.multiply(master.getExchangeRate()), 0);
          }
        } else { // 회사채
          vInterestAmount = trunc(
              vAmountBalance
                  .multiply(master.getInterestRate())
                  .divide(BigDecimal.valueOf(400), 10, RoundingMode.HALF_UP),
              0);
          vInterestAmountKrw = trunc(vInterestAmount.multiply(master.getExchangeRate()), 0);
        }

        BigDecimal vSettlementAmount = null;
        BigDecimal vSettlementAmountKrw = null;

        if ("2".equals(master.getPaymentType())
            && vFromDate.getYear() != vToDate.getYear()) { // 후급 & 연도변경
          LocalDate vSettlementFromDate = vFromDate;
          LocalDate vSettlementToDate = LocalDate.of(vFromDate.getYear(), 12, 31);
          long vNodSettle = ChronoUnit.DAYS.between(vSettlementFromDate, vSettlementToDate);

          if ("Y".equals(master.getForeignCurrYn())) {
            vSettlementAmount = trunc(
                vAmountBalance
                    .multiply(BigDecimal.valueOf(vNodSettle))
                    .divide(master.getDaysPerYear(), 10, RoundingMode.HALF_UP)
                    .multiply(master.getInterestRate())
                    .multiply(BigDecimal.valueOf(0.01)),
                2);
          } else {
            vSettlementAmount = trunc(
                vAmountBalance
                    .multiply(BigDecimal.valueOf(vNodSettle))
                    .divide(master.getDaysPerYear(), 10, RoundingMode.HALF_UP)
                    .multiply(master.getInterestRate())
                    .multiply(BigDecimal.valueOf(0.01)),
                0);
          }
          vSettlementAmountKrw = trunc(vSettlementAmount.multiply(master.getExchangeRate()), 0);
        }

        vInterestCount -= 1;
        maxScheduleNum = maxScheduleNum.add(BigDecimal.ONE);

        LoanScheduleCreateSaveData scheduleInsertData =
            LoanScheduleCreateSaveData.builder()
                .lastUpdatedBy(currentUser)
                .terminalId(publicIp)
                .officeId(master.getOfficeId())
                .loanMasterId(master.getLoanMasterId())
                .loanScheduleNum(maxScheduleNum)
                .scheduleDate(vScheduleDateIntX.format(DateTimeFormatter.ISO_LOCAL_DATE))
                .scheduleType("2")
                .currency(master.getCurrency())
                .exchangeRate(master.getExchangeRate())
                .interestRate(master.getInterestRate())
                .amountDebit(vInterestAmount)
                .amountDebitKrw(vInterestAmountKrw)
                .outAcctNbr(master.getOutIntAccNbr())
                .principal(vAmountBalance)
                .principalKrw(vAmountBalanceKrw)
                .beginDate(vFromDate.format(DateTimeFormatter.ISO_LOCAL_DATE))
                .endDate(vToDate.format(DateTimeFormatter.ISO_LOCAL_DATE))
                .days(BigDecimal.valueOf(vNod))
                .settlementAmount(vSettlementAmount)
                .settlementAmountKrw(vSettlementAmountKrw)
                .build();

        loanScheduleCreateMapper.insertCtrLoanSchedule(scheduleInsertData);

        vScheduleDateInt = vScheduleDateInt.plusMonths(master.getPaymentCycle().longValue());
        if (vInterestCount < 0 || vScheduleDateInt.isAfter(master.getRefundBeginDate())) {
          break;
        }
      }
    }

    if (existScheduleCount == 0 || vMaxRefundCount == 0) {
      vScheduleDate = master.getRefundBeginDate();
    }

    for (int i = 1; i <= vRefundCount; ++i) {
      maxScheduleNum = maxScheduleNum.add(BigDecimal.ONE);

      BigDecimal vUnitRefundAmount = master.getUnitRefundAmount();
      BigDecimal vUnitRefundAmountKrw = master.getUnitRefundAmountKrw();

      if (vUnitRefundAmountKrw.compareTo(vAmountBalanceKrw) > 0
          || vUnitRefundAmount.compareTo(vAmountBalance) > 0) {
        vUnitRefundAmount = vAmountBalance;
        vUnitRefundAmountKrw = vAmountBalanceKrw;
      }

      LocalDate vScheduleDateX = vScheduleDate;

      LoanScheduleCreateSaveData scheduleInsertData =
          LoanScheduleCreateSaveData.builder()
              .lastUpdatedBy(currentUser)
              .terminalId(publicIp)
              .officeId(master.getOfficeId())
              .loanMasterId(master.getLoanMasterId())
              .loanScheduleNum(maxScheduleNum)
              .scheduleDate(vScheduleDateX.format(DateTimeFormatter.ISO_LOCAL_DATE))
              .scheduleType("3")
              .currency(master.getCurrency())
              .exchangeRate(master.getExchangeRate())
              .amountDebit(vUnitRefundAmount)
              .amountDebitKrw(vUnitRefundAmountKrw)
              .outAcctNbr(master.getOutIntAccNbr())
              .build();

      loanScheduleCreateMapper.insertCtrLoanSchedule(scheduleInsertData);

      if (vUnitRefundAmount != null) {
        vAmountBalance = vAmountBalance.subtract(vUnitRefundAmount);
      }
      if (vUnitRefundAmountKrw != null) {
        vAmountBalanceKrw = vAmountBalanceKrw.subtract(vUnitRefundAmountKrw);
      }

      if (vAmountBalanceKrw.compareTo(BigDecimal.ZERO) == 0
          && vAmountBalance.compareTo(BigDecimal.ZERO) == 0) {
        break;
      }

      vScheduleDate = vScheduleDate.plusMonths(master.getRefundCycle().longValue());

      if (!vScheduleDateInt.isAfter(vScheduleDate)) {
        LocalDate vFromDate = null;
        LocalDate vToDate = null;

        for (int j = 1; j <= vInterestCount; ++j) {
          LocalDate vScheduleDateIntX = vScheduleDateInt;
          if ("1".equals(master.getPaymentType())) { // 선급
            LocalDate vScheduleDateIntXx = vScheduleDateInt.plusMonths(master.getPaymentCycle().longValue());
            if (j > 1) {
              if ("2".equals(master.getPeriodType())) {
                vScheduleDateIntX = vToDate.plusDays(1);
              } else {
                vScheduleDateIntX = vToDate;
              }
            }
            if ("1".equals(master.getPeriodType())) {
              vFromDate = vScheduleDateIntX.plusDays(1);
            } else {
              vFromDate = vScheduleDateIntX;
            }
            if ("2".equals(master.getPeriodType())) {
              vToDate = vScheduleDateIntXx.minusDays(1);
            } else {
              vToDate = vScheduleDateIntXx;
            }
          } else { // 후급
            LocalDate vScheduleDateIntXx = vScheduleDateInt;
            if ("3".equals(master.getPeriodType())) {
              vFromDate = vToDate;
            } else {
              vFromDate = vToDate.plusDays(1);
            }
            if ("2".equals(master.getPeriodType())) {
              vToDate = vScheduleDateIntXx.minusDays(1);
            } else {
              vToDate = vScheduleDateIntXx;
            }
          }

          long vNod = ChronoUnit.DAYS.between(vFromDate, vToDate) + 1;

          BigDecimal vInterestAmount = null;
          BigDecimal vInterestAmountKrw = null;

          int truncScale = "Y".equals(master.getForeignCurrYn()) ? 2 : 0;

          if ("1".equals(master.getInterestMethod())) {  // 일할
            vInterestAmount = trunc(
                vAmountBalance
                    .multiply(BigDecimal.valueOf(vNod))
                    .divide(master.getDaysPerYear(), 10, RoundingMode.HALF_UP)
                    .multiply(master.getInterestRate())
                    .multiply(BigDecimal.valueOf(0.01)),
                truncScale);
            vInterestAmountKrw = trunc(vInterestAmount.multiply(master.getExchangeRate()), 0);
          } else { // 월할
            long vMonth = 0L;
            if ("2".equals(master.getPaymentType())
                && vToDate.equals(master.getPaymentBeginDate())) {
              vMonth = ChronoUnit.MONTHS.between(
                  master.getLoanDate().withDayOfMonth(1),
                  vScheduleDateInt.withDayOfMonth(1)
              );
            } else {
              vMonth = master.getPaymentCycle().longValue();
            }
            vInterestAmount = trunc(
                vAmountBalance
                    .multiply(BigDecimal.valueOf(vMonth))
                    .divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP)
                    .multiply(master.getInterestRate())
                    .multiply(BigDecimal.valueOf(0.01)),
                truncScale);
            vInterestAmountKrw = trunc(vInterestAmount.multiply(master.getExchangeRate()), 0);
          }

          BigDecimal vSettlementAmount = null;
          BigDecimal vSettlementAmountKrw = null;

          if ("2".equals(master.getPaymentType())
              && vFromDate.getYear() != vToDate.getYear()) { // 후급 & 연도변경
            LocalDate vSettlementFromDate = vFromDate;
            LocalDate vSettlementToDate = LocalDate.of(vFromDate.getYear(), 12, 31);
            long vNodSettle = ChronoUnit.DAYS.between(vSettlementFromDate, vSettlementToDate);

            if ("Y".equals(master.getForeignCurrYn())) {
              vSettlementAmount = round2(
                  vAmountBalance
                      .multiply(BigDecimal.valueOf(vNodSettle))
                      .divide(master.getDaysPerYear(), 10, RoundingMode.HALF_UP)
                      .multiply(master.getInterestRate())
                      .multiply(BigDecimal.valueOf(0.01))
              );
            } else {
              vSettlementAmount = trunc(
                  vAmountBalance
                      .multiply(BigDecimal.valueOf(vNodSettle))
                      .divide(master.getDaysPerYear(), 10, RoundingMode.HALF_UP)
                      .multiply(master.getInterestRate())
                      .multiply(BigDecimal.valueOf(0.01)),
                  0);
            }
            vSettlementAmountKrw = trunc(
                vAmountBalanceKrw
                    .multiply(BigDecimal.valueOf(vNodSettle))
                    .divide(master.getDaysPerYear(), 10, RoundingMode.HALF_UP)
                    .multiply(master.getInterestRate())
                    .multiply(BigDecimal.valueOf(0.01)),
                0);
          }

          if (vAmountBalance.compareTo(BigDecimal.ZERO) > 0
              || vAmountBalanceKrw.compareTo(BigDecimal.ZERO) > 0) {
            maxScheduleNum = maxScheduleNum.add(BigDecimal.ONE);

            LoanScheduleCreateSaveData scheduleIntInsertData =
                LoanScheduleCreateSaveData.builder()
                    .lastUpdatedBy(currentUser)
                    .terminalId(publicIp)
                    .officeId(master.getOfficeId())
                    .loanMasterId(master.getLoanMasterId())
                    .loanScheduleNum(maxScheduleNum)
                    .scheduleDate(vScheduleDateIntX.format(DateTimeFormatter.ISO_LOCAL_DATE))
                    .scheduleType("2")
                    .currency(master.getCurrency())
                    .exchangeRate(master.getExchangeRate())
                    .interestRate(master.getInterestRate())
                    .amountDebit(vInterestAmount)
                    .amountDebitKrw(vInterestAmountKrw)
                    .outAcctNbr(master.getOutIntAccNbr())
                    .principal(vAmountBalance)
                    .principalKrw(vAmountBalanceKrw)
                    .beginDate(vFromDate.format(DateTimeFormatter.ISO_LOCAL_DATE))
                    .endDate(vToDate.format(DateTimeFormatter.ISO_LOCAL_DATE))
                    .days(BigDecimal.valueOf(vNod))
                    .settlementAmount(vSettlementAmount)
                    .settlementAmountKrw(vSettlementAmountKrw)
                    .build();

            loanScheduleCreateMapper.insertCtrLoanSchedule(scheduleIntInsertData);
          }

          vScheduleDateInt = vScheduleDateInt.plusMonths(master.getPaymentCycle().longValue());
          if (vInterestCount < 0 || !vScheduleDateInt.isBefore(master.getRefundBeginDate())) {
            break;
          }
        }
      }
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

  private BigDecimal round2(BigDecimal value) {
    if (value == null) {
      return null;
    }
    return value.setScale(2, RoundingMode.HALF_UP);
  }

  private BigDecimal trunc(BigDecimal value, int scale) {
    if (value == null) {
      return null;
    }
    return value.setScale(scale, RoundingMode.DOWN);
  }

}
