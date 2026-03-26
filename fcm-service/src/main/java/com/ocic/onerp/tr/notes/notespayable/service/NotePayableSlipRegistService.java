/*
 * 프로젝트 명  : ONERP
 * 파일 명     : NotePayableSlipRegistService.java (fcm-service)
 * 설명        : 지급어음 전표등록 서비스
 * 변경이력    :
 * - 2026.03.19 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.notes.notespayable.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.tr.intrfc.dto.TrInterfaceDto;
import com.ocic.onerp.tr.intrfc.service.TrInterfaceLogService;
import com.ocic.onerp.tr.intrfc.service.TrInterfaceService;
import com.ocic.onerp.tr.notes.notespayable.dto.request.CmbankSelectDto;
import com.ocic.onerp.tr.notes.notespayable.dto.request.NotePayableSlipRegistSaveData;
import com.ocic.onerp.tr.notes.notespayable.dto.request.NotePayableSlipRegistSearchRequest;
import com.ocic.onerp.tr.notes.notespayable.dto.request.NotePayableSlipRegistSlipRequest;
import com.ocic.onerp.tr.notes.notespayable.dto.response.AcacccdeInfoResponse;
import com.ocic.onerp.tr.notes.notespayable.dto.response.AcpaymentInfoResponse;
import com.ocic.onerp.tr.notes.notespayable.dto.response.CtrNotePayableDto;
import com.ocic.onerp.tr.notes.notespayable.dto.response.NotePayableSlipRegistListResponse;
import com.ocic.onerp.tr.notes.notespayable.dto.response.TrAcackslphInfoResponse;
import com.ocic.onerp.tr.notes.notespayable.mapper.NotePayableSlipRegistMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotePayableSlipRegistService {

  private final NotePayableSlipRegistMapper notePayableSlipRegistMapper;
  private final SecurityContextUtils securityContextUtils;

  private final TrInterfaceLogService trInterfaceLogService;
  private final TrInterfaceService trInterfaceService;

  /**
   * 지급어음 전표등록 목록 조회
   *
   * @return 지급어음 전표등록 목록
   */
  @Transactional(readOnly = true)
  public List<NotePayableSlipRegistListResponse> selectList(
      NotePayableSlipRegistSearchRequest request) {
    if (request.getAsOfficeId() == null) {
      request.setAsOfficeId(securityContextUtils.getCurrentOfficeId().orElse("OSE"));
    }
    return notePayableSlipRegistMapper.selectList(request);
  }
  
  @Transactional(readOnly = false)
  public void proceedSlip(
      NotePayableSlipRegistSlipRequest request,
      HttpServletRequest httpServletRequest) {
    if ("C".equals(request.getType())) {
      if (request.getDateGlDate() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"glDate"});
      }
      createSlip(request, httpServletRequest);
    } else if ("D".equals(request.getType())) {
      deleteSlip(request, httpServletRequest);
    }
    return;
  }
  
  /**
   * 전표생성
   * CTR_NOTE_P_TO_TRSLIP.P_CRT_SLIP_BATCH 구현
   * ATTRIBUTE6 에 BATCH_ID 저장 후 얻어오던 전처리 없이 해당 목록 직접 바로 실행.
   */
  private void createSlip(
      NotePayableSlipRegistSlipRequest request,
      HttpServletRequest httpServletRequest) {
    final List<CtrNotePayableDto> payableList = notePayableSlipRegistMapper.selectCtrLoanPayableList(request);
    if (payableList.isEmpty()) {
      throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
    }

    final String currentUser = getCurrentUser();
    final String publicIp = IpUtil.getPublicIp(httpServletRequest);

    final Long jobSeq = notePayableSlipRegistMapper.selectTrInterfaceSequenceNextVal();
    if (jobSeq == null) {
      throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
    }
    final String jobId = String.format("TR%09d", jobSeq);


    final String hBltOfficeId = request.getOfficeId();
    final String hBltDeptAckSlp = "TR";

    final String hSlipSrc = "T57";    // TR 지급어음 결제전표
    final String hSlipType = "T";     // TR

    final String hSourceTable = "CTR_NOTE_PAYABLE";
    final String hKeyFieldNames = "NOTE_PAYABLE_ID";
    final String hKeyDataType = "NUMBER";

    final String hCurrUnit = "KRW";
    final String hReference4 = "대체";

    final HashMap<BigDecimal, AcpaymentInfoResponse> acpaymentInfoMap = new HashMap<>(payableList.size());
    final HashMap<CmbankSelectDto, String> cmbankAccCodeMap = new HashMap<>(payableList.size());
    final HashMap<String, AcacccdeInfoResponse> acacccdeInfoMap = new HashMap<>(payableList.size());
    final HashMap<String, String> makeDeptMap = new HashMap<>(payableList.size());
    final HashMap<String, String> orgMap = new HashMap<>(payableList.size());

    BigDecimal dLineNumber = BigDecimal.ONE;

    for (CtrNotePayableDto payable : payableList) {
      if (payable.getTransId() != null) {
        throw new OnerpBizException("이미 전표가 생성되어있습니다.");
      }

      AcpaymentInfoResponse acpaymentInfo = null;
      if ("N".equals(payable.getBasicUpload())) {
        if (payable.getPaymentId() != null) {
          if (acpaymentInfoMap.containsKey(payable.getPaymentId())) {
            acpaymentInfo = acpaymentInfoMap.get(payable.getPaymentId());
          } else {
            acpaymentInfo = notePayableSlipRegistMapper.getAcpaymentInfo(payable.getPaymentId());
            if (acpaymentInfo != null) {
              acpaymentInfoMap.put(payable.getPaymentId(), acpaymentInfo);
            } else {
              throw new OnerpBizException(
                  String.format(
                      "지급번호(%s)에 해당하는 데이터를 찾을 수 없습니다.",
                      payable.getPaymentId().toPlainString()
                  )
              );
            }
          }
        }
      }
      String cmbankAccCode = null;
      if (payable.getClearingBank() != null) {
        CmbankSelectDto cmbankSelectDto = CmbankSelectDto.builder()
            .officeId(payable.getOfficeId())
            .bankCode(payable.getClearingBank())
            .accNbr(
                (payable.getAttribute1() != null) ? payable.getAttribute1() : " "
            )
            .build();
        if (cmbankAccCodeMap.containsKey(cmbankSelectDto)) {
          cmbankAccCode = cmbankAccCodeMap.get(cmbankSelectDto);
        } else {
          cmbankAccCode = notePayableSlipRegistMapper.getCmbankAccCode(cmbankSelectDto);
          if (cmbankAccCode != null) {
            cmbankAccCodeMap.put(cmbankSelectDto, cmbankAccCode);
          }
        }
      } else {
        throw new OnerpBizException(String.format("지급어음(%s)에 결제은행이 비어있습니다.", payable.getNotePayableNumber()));
      }
      if (cmbankAccCode == null) {
        throw new OnerpBizException(String.format("결제은행(%s)에 해당하는 은행을 찾을 수 없습니다.", payable.getClearingBank()));
      }

//      final String rspnOffice = noteSlipRegistMapper.getRspnOffice(payable.getOfficeId());
//      final String dvs = noteSlipRegistMapper.getDvsCde(payable.getOfficeId(), makeDept);

      String makeDept = null;
      {
        if (makeDeptMap.containsKey(payable.getOfficeId())) {
          makeDept = makeDeptMap.get(payable.getOfficeId());
        } else {
          makeDept = notePayableSlipRegistMapper.getTrLookups(payable.getOfficeId(), "FINANCE_DEPT");    // 재경팀
          if (makeDept != null) {
            makeDeptMap.put(payable.getOfficeId(), makeDept);
          }
        }
      }
      String org = null;
      {
        String orgKey = String.format("%s/%s", payable.getOfficeId(), makeDept);
        if (orgMap.containsKey(orgKey)) {
          org = orgMap.get(orgKey);
        } else {
          org = notePayableSlipRegistMapper.getOrgCde(payable.getOfficeId(), makeDept);
          if (org != null) {
            orgMap.put(orgKey, org);
          }
        }
      }

      final LocalDate hBltDateAckSlp = request.getDateGlDate();
      final String hMakeDept = makeDept;
      final String hOrdId = org;
      final String hKeyValue = payable.getNotePayableId().toPlainString();
      final String hReference1 = hKeyValue;
      final String hDescription = payable.getRemark();

      final LocalDate dGlDate = request.getDateGlDate();
      final BigDecimal dAmount = payable.getIssueAmount();
      final BigDecimal dAmountFr = dAmount;
      final String dCurr = "KRW";
      final BigDecimal dExchgRate = BigDecimal.ONE;
      final String dExRateType = "User";

      final String dDvs = payable.getDvs();
      final String dOrgId = payable.getOrgId();
      final String dAccMgmtNbr3 = payable.getCustno();
      final String dDescription = String.format(
          "%s%s",
          (payable.getNotePayableNumber() != null) ?
              payable.getNotePayableNumber() :
              "",
          "결제처리"
      );
      final String dFromSource = "ACCT.CTR_NOTE_PAYABLE";
      final BigDecimal dSourceId = payable.getNotePayableId();

      final TrInterfaceDto baseTrInterface = TrInterfaceDto.builder()
          .programId("FCM-SERVICE")
          .terminalId(publicIp)
          .status("NEW")
          .userId(currentUser)
          .dateCreated(LocalDateTime.now())

          .jobId(jobId)
          .hBltOfficeId(hBltOfficeId)
          .hBltDeptAckSlp(hBltDeptAckSlp)
          .hBltDateAckSlp(hBltDateAckSlp)
          .hMakeDept(hMakeDept)
          .hSlipType(hSlipType)
          .hSlipSrc(hSlipSrc)
          .hOrgId(hOrdId)
          .hSourceTable(hSourceTable)
          .hKeyFieldNames(hKeyFieldNames)
          .hKeyDataType(hKeyDataType)
          .hKeyValue(hKeyValue)
          .hReference1(hReference1)
          .hCurrUnit(hCurrUnit)
          .hDescription(hDescription)
          .hReference4(hReference4)

          .dGlDate(dGlDate)
          .dAmount(dAmount)
          .dAmountFr(dAmountFr)
          .dCurr(dCurr)
          .dExchgRate(dExchgRate)
          .dExRateType(dExRateType)
          .dDvs(dDvs)
          .dOrgId(dOrgId)
          .dAccMgmtNbr3(dAccMgmtNbr3)
          .dDescription(dDescription)
          .dFromSource(dFromSource)
          .dSourceId(dSourceId)

          .build();

      for (int i = 0; i < 2; ++i) {
        final String dDrCrType = (i == 0) ? "D" : "C";

        final String dPssnDept = (i != 0) ?
            "901101" :
            (acpaymentInfo != null) ?
                acpaymentInfo.getMkDept() :
                "901101";

        final String dAccountCode = (i != 0) ?
            cmbankAccCode :
            (acpaymentInfo != null) ?
                acpaymentInfo.getAccCode() :
                payable.getAttribute10();

        AcacccdeInfoResponse acacccdeInfo = null;
        {
          String acacccdeKey = String.format("%s/%s", payable.getOfficeId(), dAccountCode);
          if (acacccdeInfoMap.containsKey(acacccdeKey)) {
            acacccdeInfo = acacccdeInfoMap.get(acacccdeKey);
          } else {
            acacccdeInfo = notePayableSlipRegistMapper.getAcacccdeInfo(payable.getOfficeId(), dAccountCode);
            if (acacccdeInfo != null) {
              acacccdeInfoMap.put(acacccdeKey, acacccdeInfo);
            }
          }
          if (acacccdeInfo == null) {
            acacccdeInfo = AcacccdeInfoResponse.builder()
                .accMgmtNbr1Opt(null)
                .accMgmtNbr1Type(null)
                .accMgmtNbr2Opt(null)
                .accMgmtNbr2Type(null)
                .build();
            acacccdeInfoMap.put(acacccdeKey, acacccdeInfo);
          }
        }
        String dAccMgmtNbr1Type = acacccdeInfo.getAccMgmtNbr1Type();
        String dAccMgmtNbr2Type = acacccdeInfo.getAccMgmtNbr2Type();
        String dAccMgmtNbr1 = null;
        String dAccMgmtNbr2 = null;
        if (i == 0) {
          // D
          if (!"2".equals(acacccdeInfo.getAccMgmtNbr1Opt())) {
            if ("03".equals(acacccdeInfo.getAccMgmtNbr1Type())) {
              dAccMgmtNbr1 = payable.getCustno();
            } else if ("16".equals(acacccdeInfo.getAccMgmtNbr2Type())) {
              dAccMgmtNbr2 = payable.getNotePayableNumber();
            }
          } else {
            dAccMgmtNbr2Type = null;
            dAccMgmtNbr2 = null;
          }
        } else {
          // C
          if ("01".equals(dAccMgmtNbr1Type)) {
            dAccMgmtNbr1 = payable.getClearingBank();
          } else if ("03".equals(dAccMgmtNbr1Type)) {
            dAccMgmtNbr1 = payable.getCustno();
          }
          if ("06".equals(dAccMgmtNbr2Type)) {
            dAccMgmtNbr2 = payable.getAttribute1();
          } else if ("16".equals(dAccMgmtNbr2Type)) {
            dAccMgmtNbr2 = payable.getNotePayableNumber();
          } else {
            dAccMgmtNbr2 = null;
          }
        }

        TrInterfaceDto trInterface = baseTrInterface.toBuilder()
            .dLineNumber(dLineNumber)
            .dDrCrType(dDrCrType)
            .dPssnDept(dPssnDept)
            .dAccountCode(dAccountCode)
            .dAccMgmtNbr1Type(dAccMgmtNbr1Type)
            .dAccMgmtNbr2Type(dAccMgmtNbr2Type)
            .dAccMgmtNbr1(dAccMgmtNbr1)
            .dAccMgmtNbr2(dAccMgmtNbr2)
            .build();
        trInterfaceLogService.inserTrInterface(trInterface);
        dLineNumber = dLineNumber.add(BigDecimal.ONE);
      }
    }

    BigDecimal slpHeaderId = trInterfaceService.trImport(jobId, httpServletRequest);
    request.setSlpHeaderId(slpHeaderId);

    request.setLastUpdatedBy(currentUser);
    request.setTerminalId(publicIp);
    notePayableSlipRegistMapper.updateAfterCreateSlip(request);

    return;
  }

  /**
   * 전표취소
   * CTR_NOTE_P_TO_TRSLIP.P_DEL_SLIP_BATCH 구현
   */
  private void deleteSlip(
      NotePayableSlipRegistSlipRequest request,
      HttpServletRequest httpServletRequest) {

    final String currentUser = getCurrentUser();
    final String publicIp = IpUtil.getPublicIp(httpServletRequest);

    HashMap<String, String> autoPostYnMap = new HashMap<>(request.getIdList().size());

    for (Long id : request.getIdList()) {
      BigDecimal slpHeaderId = new BigDecimal(id);
      TrAcackslphInfoResponse slipHeader = notePayableSlipRegistMapper.getTrAcackslphInfo(slpHeaderId);
      if (slipHeader == null) {
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }

      String autoPostYn = null;
      {
        if (autoPostYnMap.containsKey(slipHeader.getBltOfficeId())) {
          autoPostYn = autoPostYnMap.get(slipHeader.getBltOfficeId());
        } else {
          autoPostYn = notePayableSlipRegistMapper.getAutoPostYn(slipHeader.getBltOfficeId(), "P");
          if (autoPostYn == null) {
            autoPostYn = "N";
          }
          autoPostYnMap.put(slipHeader.getBltOfficeId(), autoPostYn);
        }
      }

      if (autoPostYn.equals("N")) {
        if (slipHeader.getExptnTgt().equals("Y")) {
          throw new OnerpBizException("전표가 Posted 되었습니다!!");
        }
      }

      notePayableSlipRegistMapper.deleteSlipDetail(slpHeaderId);
      notePayableSlipRegistMapper.deleteSlipHeader(slpHeaderId);

      NotePayableSlipRegistSaveData saveData = NotePayableSlipRegistSaveData.builder()
          .transId(slpHeaderId)
          .lastUpdatedBy(currentUser)
          .terminalId(publicIp)
          .build();
      notePayableSlipRegistMapper.updateAfterDeleteSlip(saveData);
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
