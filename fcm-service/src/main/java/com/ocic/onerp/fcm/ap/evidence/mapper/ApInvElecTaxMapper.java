/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CalculateTaxMapper.java (fcm-service)
 * 설명        : AP_INV_ELEC_TAX Mapper 인터페이스
 * 변경이력    :
 * - 2026.03.04 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.mapper;

import com.ocic.onerp.fcm.ap.evidence.dto.request.AcpayctfdData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AcpayctfhData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AcvatData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.Zdtv3tApHeadData;
import com.ocic.onerp.fcm.ap.evidence.dto.response.AcpayctfhResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.CdCustomerInfoResponse;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

@Mapper
public interface ApInvElecTaxMapper {

  BigDecimal selectAcpayctfhNextVal();

  BigDecimal selectAcpayctfdNextVal();

  String getEmpDeptCode(
      @Param("officeId") String officeId,
      @Param("userId") String userId
  );

  BigDecimal getApInvNextSer(@Param("mkDate") String mkDate);

  String getDvsCde(
      @Param("officeId") String officeId,
      @Param("deptCde") String deptCde
  );

  LocalDate getDueDateNew(
      @Param("date") LocalDate date,
      @Param("paymentTerms") String paymentTerms,
      @Param("type") String type
  );

  String getCmetcName(
      @Param("officeId") String officeId,
      @Param("etcCdeType") String etcCdeType,
      @Param("dtlEtcType") String dtlEtcType
  );

  String getVatDeptOrg(
      @Param("officeId") String officeId,
      @Param("org") String org
  );

  String getCustName(
      @Param("officeId") String officeId,
      @Param("custno") String custno
  );

  String getCustRegtnoB(
      @Param("officeId") String officeId,
      @Param("accMgmtNbr1") String accMgmtNbr1
  );

  Optional<CdCustomerInfoResponse> getCustomerInfo(
      @Param("officeId") String officeId,
      @Param("custno") String custno
  );

  String getDtlEtcType(@Param("taxCode") String taxCode);

  Long insertAcpayctfh(AcpayctfhData data);

  Long insertAcpayctfd(AcpayctfdData data);

  Long insertAcvat(AcvatData data);

  Long checkExistZdtv3tApHead(Zdtv3tApHeadData data);

  Long updateZdtv3tApHeadOnCrt(Zdtv3tApHeadData data);

  Long updateAcpayctfhOnCrt(@Param("invoiceId") BigDecimal invoiceId);

  Optional<AcpayctfhResponse> selectAcpayctfh(@Param("invoiceId") BigDecimal invoiceId);

  Long checkDetailMatch(@Param("invoiceId") BigDecimal invoiceId);

  Long checkDetailApply(@Param("invoiceId") BigDecimal invoiceId);

  Long deleteAcvat(@Param("invoiceId") BigDecimal invoiceId);

  Long deleteAcpayctfd(@Param("invoiceId") BigDecimal invoiceId);

  Long deleteAcpayctfh(@Param("invoiceId") BigDecimal invoiceId);

  Long updateZdtv3tApHeadOnDel(@Param("invoiceId") BigDecimal invoiceId);

}
