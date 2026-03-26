/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoanSlipCreateMapper.java (fcm-service)
 * 설명        : 자금관리 > 차입금 > 차입금 > 차입금 전표 입력 Mapper 인터페이스
 * 변경이력    :
 * - 2026.03.16 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.intrfc.mapper;

import com.ocic.onerp.tr.intrfc.dto.request.TrAcackslpdDto;
import com.ocic.onerp.tr.intrfc.dto.request.TrAcackslphDto;
import com.ocic.onerp.tr.intrfc.dto.TrInterfaceDto;
import com.ocic.onerp.tr.borrowing.borrowing.dto.response.AcacccdeInfoResponse;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface TrInterfaceMapper {

  String getTrAccount(
      @Param("officeId") String officeId,
      @Param("applName") String applName,
      @Param("accountingType") String accountingType,
      @Param("glItem") String glItem,
      @Param("glClass") String glClass
  );

  long countExistHeader(@Param("slpHeaderId") BigDecimal slpHeaderId);
  long countExistPostedHeader(@Param("slpHeaderId") BigDecimal slpHeaderId);
  long countExistPostedDetail(@Param("slpHeaderId") BigDecimal slpHeaderId);

  long deleteHeader(@Param("slpHeaderId") BigDecimal slpHeaderId);
  long deleteDetail(@Param("slpHeaderId") BigDecimal slpHeaderId);

  List<TrInterfaceDto> selectTrInterface(@Param("jobId") String jobId);

  long countAcacccde(@Param("accCode") String accCode);

  long updateTrInterfaceStatus(
      @Param("jobId") String jobId,
      @Param("status") String status
  );

  BigDecimal selectHeaderSequenceNextVal();

  BigDecimal selectNextSerAckSlp(
      @Param("bltOfficeId") String bltOfficeId,
      @Param("bltDeptAckSlp") String bltDeptAckSlp,
      @Param("bltDateAckSlp") String bltDateAckSlp
  );

  String getAutoPostYn(
      @Param("officeId") String officeId,
      @Param("module") String module
  );

  String getDvsCde(
      @Param("officeId") String officeId,
      @Param("deptCde") String deptCde
  );

  String getOrgCde(
      @Param("officeId") String officeId,
      @Param("deptCde") String deptCde
  );

  AcacccdeInfoResponse getAcacccdeInfo(@Param("accCode") String accCode);

  long insertTrInterface(TrInterfaceDto data);

  long insertTrAcackslph(TrAcackslphDto data);
  long insertTrAcackslpd(TrAcackslpdDto data);

}
