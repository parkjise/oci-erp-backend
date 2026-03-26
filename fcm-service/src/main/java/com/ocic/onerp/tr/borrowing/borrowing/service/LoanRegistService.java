/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoanRegistService.java (fcm-service)
 * 설명        : 차입금 입력 서비스
 * 변경이력    :
 * - 2026.03.06 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.borrowing.borrowing.service;

import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CtrLoanMasterResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanRegistSaveData;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanRegistSaveRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanRegistSearchRequest;
import com.ocic.onerp.tr.borrowing.borrowing.mapper.LoanRegistMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoanRegistService {

  private final LoanRegistMapper loanRegistMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 차입금 헤더 목록 조회
   *
   * @return 차입금 헤더 목록
   */
  @Transactional(readOnly = true)
  public List<CtrLoanMasterResponse> selectHeaderList(
      LoanRegistSearchRequest request) {
    if (request.getAsOfficeId() == null) {
      request.setAsOfficeId(securityContextUtils.getCurrentOfficeId().orElse("OSE"));
    }
    return loanRegistMapper.selectCtrLoanMasterList(request);
  }

  /**
   * 헤더 저장
   *
   * @param request 저장데이터 목록이 담긴 요청
   * @param httpServletRequest httpServletRequest
   */
  @Transactional(readOnly = false)
  public void saveHeaderList(
      LoanRegistSaveRequest request,
      HttpServletRequest httpServletRequest) {
    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    ArrayList<LoanRegistSaveData> deleteList = new ArrayList<>(request.getList().size());
    ArrayList<LoanRegistSaveData> updateList = new ArrayList<>(request.getList().size());
    ArrayList<LoanRegistSaveData> insertList = new ArrayList<>(request.getList().size());

    for (LoanRegistSaveData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);

      if ("C".equals(data.getRowStatus()) || "U".equals(data.getRowStatus())) {
        // 필수 컬럼들
        if (data.getLoanMasterNumber() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].loanMasterNumber"});
        }
        if (data.getLoanName() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].loanName"});
        }
        if (data.getCustNo() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].custNo"});
        }
        if (data.getMasterKind() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].masterKind"});
        }
        if (data.getLender() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].lender"});
        }
        if (data.getBankCode() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].bankCode"});
        }
        if (data.getDeptCode() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].deptCode"});
        }
        if (data.getLoanDate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].loanDate"});
        }
        if (data.getMatureDate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].matureDate"});
        }
        if (data.getForeignCurrYn() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].foreignCurrYn"});
        }
        if (data.getFloatingYn() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].floatingYn"});
        }
        if (data.getLoanStatus() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].loanStatus"});
        }
        if (data.getCurrency() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].currency"});
        }
        if (data.getExchangeDate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].exchangeDate"});
        }
        if (data.getExchangeRate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].exchangeRate"});
        }
        if (data.getLoanAmount() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].loanAmount"});
        }
        if (data.getLoanContractAmount() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].loanContractAmount"});
        }
        if (data.getRefundBeginDate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].refundBeginDate"});
        }
        if (data.getRefundCycle() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].refundCycle"});
        }
        if (data.getRefundCount() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].refundCount"});
        }
        if (data.getUnitRefundAmount() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].unitRefundAmount"});
        }
        if (data.getPaymentBeginDate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].paymentBeginDate"});
        }
        if (data.getPaymentCycle() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].paymentCycle"});
        }
        if (data.getPaymentCount() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].paymentCount"});
        }
        if (data.getPaymentType() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].paymentType"});
        }
        if (data.getInterestRate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].interestRate"});
        }
        if (data.getInterestType() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].interestType"});
        }
        if (data.getInterestMethod() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].interestMethod"});
        }
        if (data.getPeriodType() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].periodType"});
        }
        if (data.getDaysPerYearString() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].daysPerYearString"});
        }
        if (data.getMasterAcct() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].masterAcct"});
        }
        if (data.getFloatingYn().equals("Y") && data.getMasterFloatingAcct() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].masterFloatingAcct"});
        }
        if (data.getInAccNbr() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].inAccNbr"});
        }
        if (data.getOutIntAccNbr() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].outIntAccNbr"});
        }
        if (data.getOutEndAccNbr() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].outEndAccNbr"});
        }
      }
      if ("U".equals(data.getRowStatus()) || "D".equals(data.getRowStatus())) {
        // 수정(U), 삭제(D)는 PK 필수.
        if (data.getLoanMasterId() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].loanMasterId"});
        }
      }

      if ("D".equals(data.getRowStatus())) {
        Long scheduleCount = loanRegistMapper.selectScheduleCount(data);
        if (scheduleCount > 0L) {
          throw new OnerpBizException(String.format("%s: 이미 스케쥴이 생성되어 있습니다. 상세일정에서 스케쥴들을 먼저 삭제해주세요.", data.getLoanMasterNumber()));
        }

        deleteList.add(data);
      } else if ("U".equals(data.getRowStatus())) {
        updateList.add(data);
      } else if ("C".equals(data.getRowStatus())) {
        insertList.add(data);
      }
    }

    for (LoanRegistSaveData data : deleteList) {
      loanRegistMapper.deleteCtrLoanMaster(data);
    }
    for (LoanRegistSaveData data : updateList) {
      // LOAN_MASTER_NUMBER 의 유니크 조건으로 수정 실패할 수 있음. 그러면 예외로 전체 롤백.
      loanRegistMapper.updateCtrLoanMaster(data);
    }
    for (LoanRegistSaveData data : insertList) {
      // LOAN_MASTER_NUMBER 의 유니크 조건으로 생성 실패할 수 있음. 그러면 예외로 전체 롤백.
      loanRegistMapper.insertCtrLoanMaster(data);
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
