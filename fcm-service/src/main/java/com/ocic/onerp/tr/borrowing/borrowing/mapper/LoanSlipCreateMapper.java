/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoanSlipCreateMapper.java (fcm-service)
 * 설명        : 자금관리 > 차입금 > 차입금 > 차입금 전표 입력 Mapper 인터페이스
 * 변경이력    :
 * - 2026.03.16 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.borrowing.borrowing.mapper;

import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanSlipCreateSearchRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanSlipCreateSlipRequest;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CmdeptcdInfoResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CtrLoanScheduleVResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CtrLoanSlipResponse;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface LoanSlipCreateMapper {

  List<CtrLoanSlipResponse> selectCtrLoanSlipList(
      LoanSlipCreateSearchRequest request
  );

  List<CtrLoanScheduleVResponse> selectCtrLoanScheduleView(
      LoanSlipCreateSlipRequest request
  );

  CmdeptcdInfoResponse getCmdeptcdInfo(
      @Param("officeId") String officeId,
      @Param("deptCde") String deptCde
  );

  Long selectTrInterfaceSequenceNextVal();

  Long updateScheduleAfterCreateSlip(LoanSlipCreateSlipRequest request);

  Long updateScheduleAfterDeleteSlip(@Param("accSlpId") BigDecimal accSlpId);

}
