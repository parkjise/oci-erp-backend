/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CorpCardInterfaceMapper.java (fcm-service)
 * 설명        : 법인카드 연동 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.mapper;

import com.ocic.onerp.fcm.ap.evidence.dto.request.AccrdApproveHistoryRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AcpayctfdData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AcpayctfhData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AcpayctfhSrchRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.ApInvoiceInterfaceRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CorpCardHistorySaveData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CorpCardHistorySrchRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CorpCardInterfaceSaveData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CorpCardInterfaceSrchRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.response.AccMgmtInfoResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.AccrdHeaderResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.AccrdLineResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.AcpayctfhResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.CorpCardInterfaceListResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.CustomerInfoResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.PayCertfResponse;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Mapper
public interface CorpCardInterfaceMapper {

  /**
   * 법인카드 연동 목록 조회
   *
   * @param request 검색 조건
   * @return 법인카드 연동 목록
   */
  List<CorpCardInterfaceListResponse> selectCorpCardInterfaceList(CorpCardInterfaceSrchRequest request);

  /**
   * 보관함 이동
   * @param data 저장 데이터
   */
  void updateMoveGu(CorpCardInterfaceSaveData data);


  /**
   * 헤더 저장 (영수증 공유자 업데이트)
   * @param data 저장 데이터
   */
  void updateShareUser(CorpCardInterfaceSaveData data);

  /**
   * 헤더 저장 (결재상신 업데이트)
   * @param data 저장 데이터
   */
  void updateHeaderOnApprove(CorpCardInterfaceSaveData data);

  /**
   * 법인카드 연동 사용 내역 목록 조회
   *
   * @param request 검색 조건
   * @return 법인카드 영수증 사용 내역 분할 목록
   */
  List<CorpCardInterfaceListResponse> selectCorpCardHistoryList(
      CorpCardHistorySrchRequest request);

  /**
   * 법인카드 사용내역 삭제
   * @param data 저장데이터
   * @return 삭제 여부 (실패면 0)
   */
  Long deleteCorpCardHistory(CorpCardHistorySaveData data);

  /**
   * 법인카드 사용내역 수정
   * @param data 저장데이터
   * @return 수정 여부 (실패면 0)
   */
  Long updateCorpCardHistory(CorpCardHistorySaveData data);

  /**
   * 영수증 분할 여부 업데이트
   * @param accrdApvId 헤더ID
   */
  void updateDivYnCorpCardHistory(@Param("accrdApvId") BigDecimal accrdApvId);

  /**
   * 법인카드 사용내역 생성
   * @param data 저장데이터
   * @return 생성 여부 (실패면 0)
   */
  Long insertCorpCardHistory(CorpCardHistorySaveData data);

  /**
   * P_ACCRD_APPROVE: c_value 커서 조회
   */
  List<AccrdHeaderResponse> selectAccrdApproveHeaders(@Param("docId") BigDecimal docId, @Param("officeId") String officeId);

  /**
   * P_ACCRD_APPROVE: c_line 커서 조회
   */
  List<AccrdLineResponse> selectAccrdApproveLines(@Param("docId") BigDecimal docId, @Param("userId") String userId, @Param("cardNo") String cardNo);

  /**
   * P_ACCRD_APPROVE: c_pay 커서 조회
   */
  List<PayCertfResponse> selectPayCertfList(@Param("docId") BigDecimal docId);

  /**
   * 지출결의 인터페이스 시퀀스 (Job ID용)
   */
  String selectNextJobId();

  /**
   * 지출결의 시퀀스 (Invoice ID용)
   */
  BigDecimal selectNextInvoiceId();

  /**
   * 지출결의 번호 채번 (f_get_ap_inv_next_ser 호출)
   */
  BigDecimal selectApInvNextSer(@Param("mkDate") String mkDate);

  /**
   * 공통 코드 명칭 조회 (f_get_cmetc_name 호출)
   */
  String selectCmetcName(@Param("officeId") String officeId, @Param("grpCde") String grpCde, @Param("cde") String cde);

  /**
   * 결제 예정일 계산 (f_get_due_date 호출)
   */
  LocalDate selectDueDate(@Param("officeId") String officeId, @Param("issueDate") LocalDate issueDate, @Param("paymentTerms") String paymentTerms);

  String getDvsCde(@Param("officeId") String officeId, @Param("deptCde") String deptCde);

  String getEmpDeptCode(@Param("officeId") String officeId, @Param("userId") String userId);

  /**
   * 거래처 정보 조회 (지급방법, 휴일앞뒤여부 등)
   */
  CustomerInfoResponse selectCustomerInfo(@Param("officeId") String officeId, @Param("custNo") String custNo);

  /**
   * 부서 Org ID 조회
   */
  String selectDeptOrgId(@Param("officeId") String officeId, @Param("deptCode") String deptCode);

  /**
   * 계정 관리 항목 정보 조회
   */
  AccMgmtInfoResponse selectAccMgmtInfo(@Param("officeId") String officeId, @Param("accCode") String accCode);

  /**
   * AP_INVOICE_INTERFACE 삽입
   */
  void insertApInvoiceInterface(ApInvoiceInterfaceRequest params);

  /**
   * ACPAYCTFH (지출결의 헤더) 삽입
   */
  void insertAcpayctfh(AcpayctfhData params);

  /**
   * ACPAYCTFD (지출결의 라인) 삽입
   */
  void insertAcpayctfd(AcpayctfdData params);

  /**
   * ACPAYCTFH (지출결의 헤더) 업데이트 (전표 정보 등)
   */
  void updateAcpayctfh(AcpayctfhData params);

  /**
   * ACCRD_APPROVE_HISTORY 업데이트 (지결번호 반영)
   */
  void updateAccrdApproveHistory(AccrdApproveHistoryRequest params);

  /**
   * 지출결의 라인 시퀀스 (Invoice Line ID용)
   */
  BigDecimal selectNextInvoiceLineId();

  /**
   * ACPAYCTFH 모든 컬럼 조회 (AcpayctfhResponse 매핑)
   */
  List<AcpayctfhResponse> selectAcpayctfh(AcpayctfhSrchRequest request);

  Long deleteAcvat(@Param("invoiceId") BigDecimal invoiceId);
  Long deleteAcpayctfd(@Param("invoiceId") BigDecimal invoiceId);
  Long deleteAcpayctfh(@Param("invoiceId") BigDecimal invoiceId);
  Long updateZdtv3tApHeadOnApproveDel(@Param("invoiceId") BigDecimal invoiceId);
  Long updateAccrdApproveHistoryOnApproveDel(@Param("docId") BigDecimal docId);
}
