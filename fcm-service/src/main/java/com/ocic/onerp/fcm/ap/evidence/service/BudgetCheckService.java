/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCheckService.java (fcm-service)
 * 설명        : 예산 체크 서비스
 * 변경이력    :
 * - 2026.03.03 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.service;

import com.ocic.onerp.fcm.ap.evidence.dto.request.BudgetCheckRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.BudgetCodeRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.BudgetHistorySumRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.BudgetPeriodHierRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.response.BudgetCheckResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.BudgetCodeResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.BudgetHistorySumResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.BudgetPeriodHierResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.BudgetSummaryResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.ProjectPeriodResponse;
import com.ocic.onerp.fcm.ap.evidence.mapper.BudgetCheckMapper;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 예산 체크 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BudgetCheckService {

  private final BudgetCheckMapper budgetCheckMapper;

  private static final DecimalFormat AMOUNT_FORMAT = new DecimalFormat("#,###,###,###,###,###,##0");

  /**
   * 예산 가능 여부 체크 (P_CHK_BG_AMT 구현)
   *
   * @param request 예산 체크 요청 정보
   * @return 예산 체크 결과 정보
   */
  @Transactional(readOnly = true)
  public BudgetCheckResponse checkBudgetAmount(BudgetCheckRequest request) {
    BudgetCheckResponse response = BudgetCheckResponse.builder()
        .result("NOT OK!")
        .pass("N")
        .budgetAmt(BigDecimal.ZERO)
        .actualAmt(BigDecimal.ZERO)
        .remainAmt(BigDecimal.ZERO)
        .build();
    String errBuffInfo = String.format(
      "( child_dept : %s, child_acc_code : %s, gl_date : %s )",
      request.getDept(),
      request.getAccCode(),
      request.getGlDate().toString()
    );

    List<BudgetSummaryResponse> budgetSummaryList = budgetCheckMapper.selectBudgetSummary(request);
    if (budgetSummaryList.isEmpty()) {
      response.setResult("OK!");
      response.setPass("Y");
      return response;
    } else if (budgetSummaryList.size() > 1) {
      response.setErrBuff(
        String.format(
          "예산 Summary에 중복 데이터가 존재합니다. %s",
          errBuffInfo
        )
      );
      return response;
    }

    BudgetSummaryResponse budgetSummary = budgetSummaryList.getFirst();

    BudgetCodeRequest bgCodeReq = BudgetCodeRequest.builder()
        .officeId(request.getOfficeId())
        .bgCodeId(budgetSummary.getBgCodeId())
        .bgYear(budgetSummary.getBgYear())
        .expenseYn(budgetSummary.getExpenseYn())
        .build();

    BudgetCodeResponse budgetCode = budgetCheckMapper.selectBudgetCode(bgCodeReq);
    if (budgetCode == null) {
      response.setResult("OK!");
      response.setPass("Y");
      return response;
    }

    if (!"A".equals(budgetCode.getBgControl())) {
      response.setResult("OK!");
      response.setPass("Y");
      return response;
    }

    String status = budgetCode.getStatus();
    if (!"Completed".equals(status)) {
      String errBuff = "";
      if ("New".equals(status)) {
        errBuff = String.format(
          "예산집행이 실행되지 않았습니다. %s",
          errBuffInfo
        );
      } else if ("Processing".equals(status)) {
        errBuff = String.format(
          "예산집행이 실행중입니다. %s",
          errBuffInfo
        );
      } else if ("Saved".equals(status)) {
        errBuff = String.format(
          "예산통제 하지 않는 부서 계정. %s",
          errBuffInfo
        );
      }
      response.setResult("OK!");
      response.setPass("Y");
      response.setErrBuff(errBuff);
      return response;
    }

    // Completed 일 때 아래 계속 진행.

    String bgPeriod = budgetCode.getBgPeriod();

    BudgetPeriodHierRequest bphReq = BudgetPeriodHierRequest.builder()
        .officeId(request.getOfficeId())
        .bgCtlName(budgetCode.getBgPeriod())
        .bgYear(budgetCode.getBgYear())
        .glDateMonth(request.getGlDateMonth())
        .expenseYn(budgetCode.getExpenseYn())
        .investYn(budgetCode.getInvestYn())
        .bgPeriod(bgPeriod)
        .build();
    BudgetPeriodHierResponse budgetPeriodHier = budgetCheckMapper.selectBudgetPeriodHier(bphReq);

    String parentPeriodCode = budgetPeriodHier != null ? budgetPeriodHier.getParentCode() : "None";

    BigDecimal totalBudgetAmt = BigDecimal.ZERO;
    BigDecimal totalActualAmt = BigDecimal.ZERO;
    BigDecimal totalRemainAmt = BigDecimal.ZERO;
    boolean projPeriodChk = true;
    String errBuff = null;

    if ("Y".equals(budgetCode.getExpenseYn()) || "Y".equals(budgetCode.getInvestYn())) {
      BudgetHistorySumRequest bhsReq = BudgetHistorySumRequest.builder()
          .officeId(request.getOfficeId())
          .bgCode(budgetCode.getBgCode())
          .bgDept(budgetCode.getBgDept())
          .bgAcct(budgetCode.getBgAcct())
          .bgProject(budgetCode.getBgProject())
          .bgYear(budgetCode.getBgYear())
          .bgPeriod(budgetCode.getBgPeriod())
          .parentPeriodCode(parentPeriodCode)
          .forwardYn(budgetCode.getForwardYn())
          .dept(request.getDept())
          .accCode(request.getAccCode())
          .projCde(request.getProjCde())
          .bgDeptP(budgetSummary.getBgDeptP())
          .bgAcctP(budgetSummary.getBgAcctP())
          .bgProjP(budgetSummary.getBgProjP())
          .build();
      BudgetHistorySumResponse historySum = budgetCheckMapper.selectBudgetHistorySum(bhsReq);

      if (historySum != null) {
        totalBudgetAmt = historySum.getBudgetAmt() != null ? historySum.getBudgetAmt() : BigDecimal.ZERO;
        BigDecimal encumAmt = historySum.getEncumAmt() != null ? historySum.getEncumAmt() : BigDecimal.ZERO;
        BigDecimal actualAmt = historySum.getActualAmt() != null ? historySum.getActualAmt() : BigDecimal.ZERO;
        totalActualAmt = encumAmt.add(actualAmt);
        totalRemainAmt = totalBudgetAmt.subtract(totalActualAmt);
      }
    }

    // 프로젝트 기간 (Investment only)
    if ("Y".equals(budgetCode.getInvestYn())) {
      ProjectPeriodResponse projPeriod = budgetCheckMapper.selectProjectPeriod(request.getProjCde());
      if (projPeriod != null) {
        if (projPeriod.getEndDate() != null && projPeriod.getEndDate().isBefore(LocalDate.now())) {
          errBuff = String.format(
            "프로젝트 투자 기간이 종료되었습니다. 종료일자 : %s",
            projPeriod.getEndDate().format(DateTimeFormatter.ISO_LOCAL_DATE)
          );
          projPeriodChk = false;
          totalRemainAmt = BigDecimal.ZERO;
        } else if (projPeriod.getStartDate() != null && projPeriod.getStartDate().isAfter(LocalDate.now())) {
          errBuff = String.format(
            "프로젝트 투자 기간이 시작되지 않았습니다. 시작일자 : %s",
            projPeriod.getStartDate().format(DateTimeFormatter.ISO_LOCAL_DATE)
          );
          projPeriodChk = false;
          totalRemainAmt = BigDecimal.ZERO;
        }
      }
    }

    response.setBudgetAmt(totalBudgetAmt);
    response.setActualAmt(totalActualAmt);
    response.setRemainAmt(totalRemainAmt);

    BigDecimal requestAmount = request.getAmount() != null ? request.getAmount() : BigDecimal.ZERO;

    if (totalRemainAmt.compareTo(requestAmount) >= 0) {
      response.setPass("Y");
      response.setResult("OK!");
    } else {
      if (totalBudgetAmt.compareTo(BigDecimal.ZERO) == 0) {
        if ("A".equals(budgetCode.getBgControl())) {
          response.setPass("N");
          response.setResult("NOT OK!");
          if (projPeriodChk) {
            response.setErrBuff(buildExceedMessage(totalBudgetAmt, totalActualAmt, totalRemainAmt, requestAmount));
          } else {
            response.setErrBuff(errBuff);
          }
        } else {
          response.setPass("Y");
          response.setResult("OK!");
        }
      } else {
        response.setPass("N");
        response.setResult("NOT OK!");
        if (projPeriodChk) {
          response.setErrBuff(buildExceedMessage(totalBudgetAmt, totalActualAmt, totalRemainAmt, requestAmount));
        } else {
          response.setErrBuff(errBuff);
        }
      }
    }

    return response;
  }

  private String buildExceedMessage(BigDecimal budget, BigDecimal actual, BigDecimal remain, BigDecimal request) {
    if (budget == null) budget = BigDecimal.ZERO;
    if (actual == null) actual = BigDecimal.ZERO;
    if (remain == null) remain = BigDecimal.ZERO;
    if (request == null) request = BigDecimal.ZERO;
    return String.format(
      "예산잔액이 초과되어 진행할 수 없습니다! ( 예산 : %s , 실적 : %s , 현재잔액 : %s , 신청금액 : %s )",
      AMOUNT_FORMAT.format(budget),
      AMOUNT_FORMAT.format(actual),
      AMOUNT_FORMAT.format(remain),
      AMOUNT_FORMAT.format(request)
    );
  }
}
