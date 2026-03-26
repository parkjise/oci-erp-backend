/*
 * 프로젝트 명  : ONERP
 * 파일 명     : NotePayableSlipRegistMapper.java (fcm-service)
 * 설명        : 자금관리 > 어음 > 지급어음 > 지급어음 전표등록 Mapper 인터페이스
 * 변경이력    :
 * - 2026.03.18 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.notes.notespayable.mapper;

import com.ocic.onerp.tr.notes.notespayable.dto.request.CmbankSelectDto;
import com.ocic.onerp.tr.notes.notespayable.dto.request.NotePayableSlipRegistSaveData;
import com.ocic.onerp.tr.notes.notespayable.dto.request.NotePayableSlipRegistSearchRequest;
import com.ocic.onerp.tr.notes.notespayable.dto.request.NotePayableSlipRegistSlipRequest;
import com.ocic.onerp.tr.notes.notespayable.dto.response.AcacccdeInfoResponse;
import com.ocic.onerp.tr.notes.notespayable.dto.response.AcpaymentInfoResponse;
import com.ocic.onerp.tr.notes.notespayable.dto.response.CtrNotePayableDto;
import com.ocic.onerp.tr.notes.notespayable.dto.response.NotePayableSlipRegistListResponse;
import com.ocic.onerp.tr.notes.notespayable.dto.response.TrAcackslphInfoResponse;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface NotePayableSlipRegistMapper {

  List<NotePayableSlipRegistListResponse> selectList(NotePayableSlipRegistSearchRequest request);

  List<CtrNotePayableDto> selectCtrLoanPayableList(NotePayableSlipRegistSlipRequest request);

  Long selectTrInterfaceSequenceNextVal();

  AcpaymentInfoResponse getAcpaymentInfo(@Param("paymentId") BigDecimal paymentId);

  String getCmbankAccCode(CmbankSelectDto condition);

  String getRspnOffice(@Param("officeId") String officeId);

  String getTrLookups(
      @Param("officeId") String officeId,
      @Param("lookupType") String lookupType
  );

  String getOrgCde(
      @Param("officeId") String officeId,
      @Param("deptCde") String deptCde
  );

  String getDvsCde(
      @Param("officeId") String officeId,
      @Param("deptCde") String deptCde
  );

  AcacccdeInfoResponse getAcacccdeInfo(
      @Param("officeId") String officeId,
      @Param("accCode") String accCode
  );

  long updateAfterCreateSlip(NotePayableSlipRegistSlipRequest request);
  long updateAfterDeleteSlip(NotePayableSlipRegistSaveData saveData);

  TrAcackslphInfoResponse getTrAcackslphInfo(@Param("slpHeaderId") BigDecimal slpHeaderId);

  String getAutoPostYn(
      @Param("officeId") String officeId,
      @Param("module") String module
  );

  long deleteSlipHeader(@Param("slpHeaderId") BigDecimal slpHeaderId);
  long deleteSlipDetail(@Param("slpHeaderId") BigDecimal slpHeaderId);

}
