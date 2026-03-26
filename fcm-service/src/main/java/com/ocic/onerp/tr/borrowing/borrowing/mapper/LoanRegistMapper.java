/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoanRegistMapper.java (fcm-service)
 * 설명        : 자금관리 > 차입금 > 차입금 > 차입금 입력 Mapper 인터페이스
 * 변경이력    :
 * - 2026.03.05 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.borrowing.borrowing.mapper;

import com.ocic.onerp.tr.borrowing.borrowing.dto.response.CtrLoanMasterResponse;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanRegistSaveData;
import com.ocic.onerp.tr.borrowing.borrowing.dto.request.LoanRegistSearchRequest;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface LoanRegistMapper {

  List<CtrLoanMasterResponse> selectCtrLoanMasterList(LoanRegistSearchRequest request);

  Long insertCtrLoanMaster(LoanRegistSaveData data);
  Long updateCtrLoanMaster(LoanRegistSaveData data);
  Long deleteCtrLoanMaster(LoanRegistSaveData data);

  Long selectScheduleCount(LoanRegistSaveData data);
}
