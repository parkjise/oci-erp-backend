/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoanScheduleCreateMapper.java (fcm-service)
 * 설명        : 자금관리 > 차입금 > 차입금 > 차입금 상세일정 입력 Mapper 인터페이스
 * 변경이력    :
 * - 2026.03.05 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.borrowing.borrowing.mapper;

import com.ocic.onerp.tr.borrowing.borrowing.dto.response.LoanBalanceResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.MaxInterestScheduleResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.MaxRefundScheduleResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanScheduleCreateSaveData;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanScheduleCreateSearchRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CtrLoanScheduleResponse;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Mapper
public interface LoanScheduleCreateMapper {

  List<CtrLoanScheduleResponse> selectCtrLoanScheduleList(LoanScheduleCreateSearchRequest request);

  Long insertCtrLoanSchedule(LoanScheduleCreateSaveData data);
  Long updateCtrLoanSchedule(LoanScheduleCreateSaveData data);
  Long deleteCtrLoanSchedule(LoanScheduleCreateSaveData data);

  BigDecimal selectMaxLoanScheduleNum(LoanScheduleCreateSaveData data);

  long deleteOldSchedules(
    @Param("loanMasterId") BigDecimal loanMasterId,
    @Param("standardDate") LocalDate standardDate
  );

  long countSchedules(
    @Param("loanMasterId") BigDecimal loanMasterId
  );

  BigDecimal selectMaxScheduleNum(
    @Param("loanMasterId") BigDecimal loanMasterId
  );

  MaxRefundScheduleResponse selectMaxRefundSchedule(
    @Param("loanMasterId") BigDecimal loanMasterId
  );

  LoanBalanceResponse selectBalance(
    @Param("loanMasterId") BigDecimal loanMasterId
  );

  MaxInterestScheduleResponse selectMaxInterestSchedule(
    @Param("loanMasterId") BigDecimal loanMasterId,
    @Param("defaultScheduleDate") LocalDate defaultScheduleDate
  );

}
