/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CorpCardInterfaceService.java (fcm-service)
 * 설명        : 법인카드 연동 서비스
 * 변경이력    :
 * - 2026.02.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.service;

import com.ocic.onerp.com.popup.dto.request.EvidenceAccountsPopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.EvidenceAccountsPopupListResponse;
import com.ocic.onerp.com.popup.mapper.EvidenceAccountsPopupMapper;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AccrdApproveHistoryRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AccrdApproveRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AcpayctfdData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AcpayctfhData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AcpayctfhSrchRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.ApInvoiceInterfaceRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CalculateTaxRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CorpCardHistorySaveData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CorpCardHistorySaveRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CorpCardHistorySrchRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CorpCardInterfaceSaveData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CorpCardInterfaceSaveRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CorpCardInterfaceSrchRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.response.AccMgmtInfoResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.AccrdHeaderResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.AccrdLineResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.AcpayctfhResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.CorpCardInterfaceListResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.CustomerInfoResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.PayCertfResponse;
import com.ocic.onerp.fcm.ap.evidence.mapper.CorpCardInterfaceMapper;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseSlipRequest;
import com.ocic.onerp.fcm.ap.expense.service.ApInvApprovePkgService;

import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CorpCardInterfaceService {

  private final CorpCardInterfaceMapper corpCardInterfaceMapper;
  private final EvidenceAccountsPopupMapper evidenceAccountsPopupMapper;
  private final SecurityContextUtils securityContextUtils;

  private final CalculateTaxService calculateTaxService;
  private final ApInvApprovePkgService apInvApprovePkgService;

  /**
   * 법인카드 연동 목록 조회
   *
   * @return 법인카드 연동 목록
   */
  @Transactional(readOnly = true)
  public List<CorpCardInterfaceListResponse> selectCorpCardInterfaceList(
      CorpCardInterfaceSrchRequest request) {
    if (!"Y".equals(request.getAsGu())) {
      if (request.getAsDateFr() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"asDateFr"});
      } else if (request.getAsDateTo() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"asDateTo"});
      }
    }
    String currentUser = securityContextUtils.getCurrentEmpCode().orElse(null);
    String currentUserOfficeId = securityContextUtils.getCurrentOfficeId().orElse(null);
    if (currentUser == null || currentUserOfficeId == null) {
      throw new OnerpBizException("유저 정보 조회 불가능!");
    }
    request.setCurrentUser(currentUser);
    request.setCurrentUserOfficeId(currentUserOfficeId);
    return corpCardInterfaceMapper.selectCorpCardInterfaceList(request);
  }

  /**
   * 보관함 이동
   *
   * @param request 저장데이터 목록이 담긴 요청
   * @param httpServletRequest httpServletRequest
   */
  @Transactional(readOnly = false)
  public void updateMoveGu(
      CorpCardInterfaceSaveRequest request,
      HttpServletRequest httpServletRequest) {
    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    for (CorpCardInterfaceSaveData data : request.getList()) {
      if (data.getReceiptMoveGu() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].receiptMoveGu"});
      }
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);
      corpCardInterfaceMapper.updateMoveGu(data);
    }
  }

  /**
   * 헤더 저장
   *
   * @param request 저장데이터 목록이 담긴 요청
   * @param httpServletRequest httpServletRequest
   */
  @Transactional(readOnly = false)
  public void saveHeader(
      CorpCardInterfaceSaveRequest request,
      HttpServletRequest httpServletRequest) {
    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    for (CorpCardInterfaceSaveData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);
      corpCardInterfaceMapper.updateShareUser(data);
    }
  }

  /**
   * 결재상신 헤더 저장
   *
   * @param request 저장데이터 목록이 담긴 요청
   * @param httpServletRequest httpServletRequest
   */
  @Transactional(readOnly = false)
  public void updateHeaderOnApprove(
      CorpCardInterfaceSaveRequest request,
      HttpServletRequest httpServletRequest) {
    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    for (CorpCardInterfaceSaveData data : request.getList()) {
      if (data.getDescription() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].description"});
      }
      if (data.getGlDate() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].glDate"});
      }
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);
      corpCardInterfaceMapper.updateHeaderOnApprove(data);
    }
  }

  /**
   * 법인카드 영수증 사용 내역 목록 조회
   *
   * @return 법인카드 영수증 사용 내역 목록
   */
  @Transactional(readOnly = true)
  public List<CorpCardInterfaceListResponse> selectCorpCardHistoryList(
      CorpCardHistorySrchRequest request) {
    return corpCardInterfaceMapper.selectCorpCardHistoryList(request);
  }

  /**
   * 사용 내역 저장
   *
   * @param request 저장데이터 목록이 담긴 요청
   * @param httpServletRequest httpServletRequest
   */
  @Transactional(readOnly = false)
  public void saveHistory(
      CorpCardHistorySaveRequest request,
      HttpServletRequest httpServletRequest) {
    String currentUser = securityContextUtils.getCurrentEmpCode().orElse(null);
    String currentUserOfficeId = securityContextUtils.getCurrentOfficeId().orElse(null);
    if (currentUser == null || currentUserOfficeId == null) {
      throw new OnerpBizException("유저 정보 조회 불가능!");
    }
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    HashMap<BigDecimal, CorpCardInterfaceListResponse> headerMap = new HashMap<>();
    HashMap<String, EvidenceAccountsPopupListResponse> accountMap = new HashMap<>();

    ArrayList<CorpCardHistorySaveData> deleteDataList = new ArrayList<>();
    ArrayList<CorpCardHistorySaveData> updateDataList = new ArrayList<>();
    ArrayList<CorpCardHistorySaveData> createDataList = new ArrayList<>();

    for (CorpCardHistorySaveData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);

      if ("U".equals(data.getRowStatus()) || "D".equals(data.getRowStatus())) {
        if (data.getAccrdApvLineId() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].accrdApvLineId"});
        }
      }
      if ("C".equals(data.getRowStatus()) || "U".equals(data.getRowStatus())) {
        if (data.getAccCode() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].accCode"});
        }
        if (data.getRemark() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].remark"});
        }
        if (data.getPssnDept() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].pssnDept"});
        }
        if (data.getUseEmployeeId() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].useEmployeeId"});
        }
      }

      if ("D".equals(data.getRowStatus())) {
        deleteDataList.add(data);
      }
      if ("U".equals(data.getRowStatus())) {
        updateDataList.add(data);
      }
      if ("C".equals(data.getRowStatus())) {
        createDataList.add(data);
      }
    }

    for (CorpCardHistorySaveData data : deleteDataList) {
      {
        CorpCardHistorySrchRequest srchRequest = CorpCardHistorySrchRequest.builder()
            .asAccrdApvId(data.getAccrdApvId())
            .asAccrdApvLineId(data.getAccrdApvLineId())
            .build();
        List<CorpCardInterfaceListResponse> lines = corpCardInterfaceMapper.selectCorpCardHistoryList(srchRequest);
        if (!lines.isEmpty()) {
          CorpCardInterfaceListResponse line = lines.getFirst();
          if (line.getSeq().compareTo(BigDecimal.ONE) == 0) {
            throw new OnerpBizException("첫번째 항목은 삭제할 수 없습니다.");
          }
        }
      }
      corpCardInterfaceMapper.deleteCorpCardHistory(data);
    }

    for (CorpCardHistorySaveData data : updateDataList) {
      setAttributes(data, headerMap, accountMap, currentUser, currentUserOfficeId);
      corpCardInterfaceMapper.updateCorpCardHistory(data);
    }

    for (CorpCardHistorySaveData data : createDataList) {
      setAttributes(data, headerMap, accountMap, currentUser, currentUserOfficeId);
      corpCardInterfaceMapper.insertCorpCardHistory(data);
    }

    for (CorpCardInterfaceListResponse header : headerMap.values()) {
      BigDecimal accrdApvId = header.getAccrdApvId();
      CorpCardHistorySrchRequest srchRequest = CorpCardHistorySrchRequest.builder()
          .asAccrdApvId(accrdApvId)
          .build();
      List<CorpCardInterfaceListResponse> lines = corpCardInterfaceMapper.selectCorpCardHistoryList(srchRequest);
      BigDecimal sum = BigDecimal.ZERO;
      for (CorpCardInterfaceListResponse line : lines) {
        BigDecimal thisSpplyAmt = line.getSpplyAmount();
        if (thisSpplyAmt == null) {
          thisSpplyAmt = BigDecimal.ZERO;
        }
        BigDecimal thisVatAmt = line.getVatAmount();
        if (thisVatAmt == null) {
          thisVatAmt = BigDecimal.ZERO;
        }
        sum = sum.add(thisSpplyAmt);
        sum = sum.add(thisVatAmt);
      }
      BigDecimal approveAmount = header.getApproveAmount();
      if (approveAmount == null) {
        approveAmount = BigDecimal.ZERO;
      }
      if (approveAmount.compareTo(sum) != 0) {
        throw new OnerpBizException("금액 합이 맞지 않음!");
      }

      corpCardInterfaceMapper.updateDivYnCorpCardHistory(accrdApvId);
    }

    return;
  }

  private void setAttributes(
      CorpCardHistorySaveData data,
      HashMap<BigDecimal, CorpCardInterfaceListResponse> headerMap,
      HashMap<String, EvidenceAccountsPopupListResponse> accountMap,
      String currentUser,
      String currentUserOfficeId) {
    CorpCardInterfaceListResponse header = headerMap.get(data.getAccrdApvId());
    if (header == null) {
      CorpCardInterfaceSrchRequest srchRequest = CorpCardInterfaceSrchRequest.builder()
          .currentUser(currentUser)
          .currentUserOfficeId(currentUserOfficeId)
          .asGu("N")
          .asAccrdApvId(data.getAccrdApvId())
          .build();
      List<CorpCardInterfaceListResponse> headerList = corpCardInterfaceMapper.selectCorpCardInterfaceList(srchRequest);
      if (headerList.size() != 1) {
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }
      header = headerList.getFirst();
      headerMap.put(header.getAccrdApvId(), header);
    }
    EvidenceAccountsPopupListResponse account = accountMap.get(data.getAccCode());
    if (account == null) {
      EvidenceAccountsPopupSrchRequest srchRequest = EvidenceAccountsPopupSrchRequest.builder()
          .asOfficeId(data.getOfficeId())
          .asAccountCode(data.getAccCode())
          .build();
      List<EvidenceAccountsPopupListResponse> accountList = evidenceAccountsPopupMapper.selectEvidenceAccountsList(srchRequest);
      if (accountList.size() != 1) {
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }
      account = accountList.getFirst();
      accountMap.put(account.getCode(), account);
    }
    data.setAttribute1(account.getProjectYn());
    data.setAttribute2(account.getTreatYn());
    data.setAttribute3(account.getCostCodeYn());
    data.setAttribute4(account.getAttendeeYn());
    data.setAttribute5(account.getItemGroupYn());
    data.setAttribute6(account.getReasonYn());
    data.setAttribute7(account.getNonDeductionYn());
    data.setAttribute8(account.getCarnoYn());
    data.setAttribute10(header.getBusinessType());
    data.setOriApproveAmt(header.getApproveAmount());
    data.setOriSpplyAmt(header.getSpplyAmount());
    data.setOriVatAmt(header.getVatAmount());
    if ("2".equals(account.getProjectYn())) {
      data.setProjectCode(null);
    }
    if ("2".equals(account.getTreatYn())) {
      data.setEntertainEvidence(null);
    }
    if ("2".equals(account.getCostCodeYn())) {
      data.setCostCode(null);
    }
    if ("2".equals(account.getAttendeeYn())) {
      data.setParticipant(null);
    }
    if ("2".equals(account.getItemGroupYn())) {
      data.setItemGroup(null);
    }
    if ("2".equals(account.getReasonYn())) {
      data.setReason(null);
    }
    if ("2".equals(account.getCarnoYn())) {
      data.setCarNo(null);
    }
    if ("N".equals(data.getNonDeducYn())) {
      data.setNonDeducReason(null);
    }
    return;
  }

  /**
   * 지결생성
   *
   * @param request 지결생성 요청
   * @param httpServletRequest httpServletRequest
   */
  @Transactional(readOnly = false, rollbackFor = Exception.class)
  public void approve(
      AccrdApproveRequest request,
      HttpServletRequest httpServletRequest) {
    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    BigDecimal docId = request.getDocId();
    String officeId = request.getOfficeId();

    List<AccrdHeaderResponse> headers = corpCardInterfaceMapper.selectAccrdApproveHeaders(docId, officeId);
    if (headers.isEmpty()) {
      return;
    }
    HashSet<BigDecimal> insertedHeaderSet = new HashSet<>();
    for (AccrdHeaderResponse header : headers) {
      ApInvoiceInterfaceRequest apInvInterfaceHeader = new ApInvoiceInterfaceRequest();

      apInvInterfaceHeader.setLastUpdatedBy(currentUser);
      apInvInterfaceHeader.setTerminalId(publicIp);

      apInvInterfaceHeader.setHMkOfficeId(header.getOfficeId());
      apInvInterfaceHeader.setHMkDeptPayCertf(header.getPssnDept());
      apInvInterfaceHeader.setHMkDatePayCertf(header.getMkDatePayCertf());
      apInvInterfaceHeader.setHPssnDept(header.getPssnDept());

      apInvInterfaceHeader.setHSerPayCertf(
        corpCardInterfaceMapper.selectApInvNextSer(apInvInterfaceHeader.getHMkDatePayCertf())
      );
      apInvInterfaceHeader.setHInvoiceId(
        corpCardInterfaceMapper.selectNextInvoiceId()
      );

      // 거래처
      apInvInterfaceHeader.setHCusCde(header.getCustno());
      apInvInterfaceHeader.setHPayCusCde(
        header.getPayCustno() != null
          ? header.getPayCustno()
          : apInvInterfaceHeader.getHCusCde()
      );

      // 대변계정코드(미지급금)
      apInvInterfaceHeader.setHAccCde(header.getLsAcctNum1());

      // 신청금액
      apInvInterfaceHeader.setHReqAmt(header.getReqAmt());

      // 결제조건
      apInvInterfaceHeader.setHPaymentTerms(
        header.getPayTerms() != null
          ? header.getPayTerms()
          : corpCardInterfaceMapper.selectCmetcName(officeId, "BASICD", "PAY_TERMS_AP")
      );

      // 지급방법
      apInvInterfaceHeader.setHCstPayMthd(header.getPayMethod());

      if (apInvInterfaceHeader.getHCstPayMthd() == null) {
        CustomerInfoResponse custInfo = corpCardInterfaceMapper.selectCustomerInfo(
            officeId, apInvInterfaceHeader.getHCusCde()
        );
        if (custInfo != null) {
          apInvInterfaceHeader.setHCstPayMthd(custInfo.getMethod());
        } else {
          apInvInterfaceHeader.setHCstPayMthd(
            corpCardInterfaceMapper.selectCmetcName(officeId, "BASICD", "PAY_TERMS_AP")
          );
        }
      }

      // 결제희망일
      if (header.getPayHopeDate() == null) {
        apInvInterfaceHeader.setHPayHopeDate(
          corpCardInterfaceMapper.selectDueDate(officeId, header.getIssueDate(), apInvInterfaceHeader.getHPaymentTerms())
        );
      } else {
        apInvInterfaceHeader.setHPayHopeDate(header.getPayHopeDate());
      }

      // 부가세
      apInvInterfaceHeader.setHTaxCode(header.getLsVatType());

      String fymd = header.getFymd();
      String tymd = header.getTymd();
      if (fymd == null) {
        fymd = "";
      } else {
        fymd = String.format(
            "%s-%s-%s",
            fymd.substring(0, 4),
            fymd.substring(4, 6),
            fymd.substring(6, 8)
        );
      }
      if (tymd == null) {
        tymd = "";
      } else {
        tymd = String.format(
            "%s-%s-%s",
            tymd.substring(0, 4),
            tymd.substring(4, 6),
            tymd.substring(6, 8)
        );
      }

      if ("100".equals(header.getReceiptKind())) {
        String cardNo = header.getCardNo();
        String cardNoLast = "";
        int length = cardNo.length();
        if (length >= 13) {
          if (length > 16) {
            length = 16;
          }
          cardNoLast = cardNo.substring(12, length);
        }

        if (fymd.equals(tymd)) {
          apInvInterfaceHeader.setHDescription(
            String.format(
              "%s %s 법인카드 %s",
              fymd,
              header.getDepositerName() != null ? header.getDepositerName() : "",
              cardNoLast
            )
          );
        } else {
          apInvInterfaceHeader.setHDescription(
            String.format(
              "%s~%s %s 법인카드 %s",
              fymd,
              tymd,
              header.getDepositerName() != null ? header.getDepositerName() : "",
              cardNoLast
            )
          );
        }
      } else {
        if (fymd.equals(tymd)) {
          apInvInterfaceHeader.setHDescription(
            String.format(
              "%s %s 영수증",
              fymd,
              header.getDepositerName() != null ? header.getDepositerName() : ""
            )
          );
        } else {
          apInvInterfaceHeader.setHDescription(
            String.format(
              "%s~%s %s 영수증",
              fymd,
              tymd,
              header.getDepositerName() != null ? header.getDepositerName() : ""
            )
          );
        }
      }

      // 카드번호
      apInvInterfaceHeader.setHMgmtNbr(header.getCardNbr());

      apInvInterfaceHeader.setHReqPer(header.getPUserId());
      apInvInterfaceHeader.setHGlDate(
        LocalDate.parse(
          apInvInterfaceHeader.getHMkDatePayCertf(),
          DateTimeFormatter.BASIC_ISO_DATE
        )
      );

      // 통화단위, 환율
      apInvInterfaceHeader.setHCurrUnit("KRW");
      apInvInterfaceHeader.setHExchangeRateType("User");
      apInvInterfaceHeader.setHExchangeRate(BigDecimal.ONE);
      apInvInterfaceHeader.setHExchangeDate(apInvInterfaceHeader.getHGlDate());

      // 지결구분
      // Invoice: 1, PrePayment: 2
      apInvInterfaceHeader.setHPayHopeMthd("1");

      // 상위부서 및 Org ID (시산사업장은 Line에서 다시 설정)
      apInvInterfaceHeader.setHOrgId(
        corpCardInterfaceMapper.selectDeptOrgId(officeId, apInvInterfaceHeader.getHMkDeptPayCertf())
      );

      apInvInterfaceHeader.setHRemVndr("N");
      apInvInterfaceHeader.setHMakeUserId(header.getPUserId());
      apInvInterfaceHeader.setHUserId(header.getPUserId());

      apInvInterfaceHeader.setHPayCertExptnSrc("E12");

      apInvInterfaceHeader.setJobId(
        corpCardInterfaceMapper.selectNextJobId()
      );

      BigDecimal seqPayCertf = BigDecimal.ZERO;

      List<AccrdLineResponse> lines = corpCardInterfaceMapper.selectAccrdApproveLines(
        docId, header.getPUserId(), header.getCardNo()
      );
      if (lines.isEmpty()) {
        continue;
      }

      ArrayList<ApInvoiceInterfaceRequest> interfaceDataList = new ArrayList<>(lines.size());

      for (AccrdLineResponse line : lines) {
        // 헤더의 항목들을 그대로 복제
        ApInvoiceInterfaceRequest apInvInterfaceDetail = apInvInterfaceHeader.toBuilder().build();

        apInvInterfaceDetail.setDInvoiceLineId(
          corpCardInterfaceMapper.selectNextInvoiceLineId()
        );

        seqPayCertf = seqPayCertf.add(BigDecimal.ONE);
        apInvInterfaceDetail.setDSeqPayCertf(seqPayCertf);

        apInvInterfaceDetail.setDAccCde(line.getAccCode());

        apInvInterfaceDetail.setDDrCrType("D");
        apInvInterfaceDetail.setDBdgtCde(line.getAccrdApvId().toPlainString());

        if ("KRW".equals(apInvInterfaceDetail.getHCurrUnit())) {
          apInvInterfaceDetail.setDFrgnCurrAmt(line.getForeignExchangeRate());
        }

        apInvInterfaceDetail.setDRem(line.getRemark());

        apInvInterfaceDetail.setDOccurAmt(line.getSpplyAmount());

        // 부가세 처리
        apInvInterfaceDetail.setVVatType(null);
        // businessType: 사업자유형
        if ("1".equals(line.getBusinessType())) {
          BigDecimal oriSpplyAmountOrNowSpplyAmount = null;
          BigDecimal oriVatAmountOrNowVatAmount = null;
          // 분할
          if ("Y".equals(line.getReceiptDivYn())) {
            oriSpplyAmountOrNowSpplyAmount = line.getSpplyAmount();
            oriVatAmountOrNowVatAmount = line.getVatAmount();
          } else {
            oriSpplyAmountOrNowSpplyAmount = line.getOriSpplyAmount();
            oriVatAmountOrNowVatAmount = line.getOriVatAmount();
          }

          if ("Y".equals(line.getNonDeducYn()) && oriVatAmountOrNowVatAmount.compareTo(BigDecimal.ZERO) > 0) {
            // 73: 법인카드 불공제 일반
            apInvInterfaceDetail.setVVatType("73");
            apInvInterfaceDetail.setVExDeductReason(line.getNonDeducReason());
            apInvInterfaceDetail.setDOccurAmt(oriSpplyAmountOrNowSpplyAmount);
            apInvInterfaceDetail.setDVatItemAmt(oriVatAmountOrNowVatAmount);
          } else if ("N".equals(line.getNonDeducYn()) && line.getVatAmount().compareTo(BigDecimal.ZERO) > 0) {
            apInvInterfaceDetail.setVVatType("71");
            apInvInterfaceDetail.setDOccurAmt(line.getSpplyAmount());
            apInvInterfaceDetail.setDVatItemAmt(line.getVatAmount());
          } else {
            apInvInterfaceDetail.setDOccurAmt(line.getApproveAmount());
          }
        } else {
          apInvInterfaceDetail.setDOccurAmt(line.getApproveAmount());
        }

        apInvInterfaceDetail.setDHopeMaturDate(
          apInvInterfaceDetail.getHPayHopeDate().format(DateTimeFormatter.BASIC_ISO_DATE)
        );

        apInvInterfaceDetail.setDPssnDept(line.getPssnDept());

        // 가맹점명
        apInvInterfaceDetail.setDTaxAffrVndr(line.getMerchantStoreName());
        apInvInterfaceDetail.setDVatRegtno(line.getMerchantStoreBizNo());

        apInvInterfaceDetail.setDOrgId(line.getOrgId());
        apInvInterfaceDetail.setDDvs(line.getOrgId());

        AccMgmtInfoResponse accInfo = corpCardInterfaceMapper.selectAccMgmtInfo(
          officeId, apInvInterfaceDetail.getDAccCde()
        );
        String accMgmtNbr1Opt = null;
        String accMgmtNbr1Type = null;
        String accMgmtNbr2Opt = null;
        String accMgmtNbr2Type = null;
        if (accInfo != null) {
          accMgmtNbr1Opt = accInfo.getAccMgmtNbr1Opt();
          accMgmtNbr1Type = accInfo.getAccMgmtNbr1Type();
          accMgmtNbr2Opt = accInfo.getAccMgmtNbr2Opt();
          accMgmtNbr2Type = accInfo.getAccMgmtNbr2Type();
        }

        if ("1".equals(accMgmtNbr1Opt) || "3".equals(accMgmtNbr1Opt)) {
          apInvInterfaceDetail.setDAccMgmtNbr1Type(accMgmtNbr1Type);
          /*
            01: 은행
            02: RESERVED
            03: 거래처
            04: 사원번호
            05: P/J 번호
            06: 거래처or부서
            07: 거래처or사번
            08: 사번or부서
            09: 거래처or사번or부서
            10: 계정
            11: 우편번호
            12: 거래처or은행
            13: 채권(공채)종류
            14: 차량번호
            15: Item
            16: 매출거래처
            17: 창고
            18: 거래정보
            20: L/C 번호
            23: 채널번호
           */
          if (accMgmtNbr1Type != null) {
            switch (accMgmtNbr1Type) {
              case "03":
              case "06":
              case "07":
              case "09":
              case "12":
              case "16":
              {
                apInvInterfaceDetail.setDAccMgmtNbr1(apInvInterfaceDetail.getDTaxAffrVndr());
                break;
              }
              case "04":
              case "08":
              {
                apInvInterfaceDetail.setDAccMgmtNbr1(line.getUseEmployeeId());
                break;
              }
              case "05": {
                apInvInterfaceDetail.setDAccMgmtNbr1(line.getProjectCode());
                break;
              }
              case "14": {
                apInvInterfaceDetail.setDAccMgmtNbr1(line.getCarNo());
                break;
              }
              case "15": {
                apInvInterfaceDetail.setDAccMgmtNbr1(line.getItemGroup());
                break;
              }
            }
          }
        } else {
          apInvInterfaceDetail.setDAccMgmtNbr1Type(null);
          apInvInterfaceDetail.setDAccMgmtNbr1(null);
        }

        if ("1".equals(accMgmtNbr2Opt) || "3".equals(accMgmtNbr2Opt)) {
          apInvInterfaceDetail.setDAccMgmtNbr2Type(accMgmtNbr2Type);
          /*
            01: L/C 번호
            02: 지급이자와할인료종류
            03: 공정코드
            04: 계약번호
            06: 계좌번호
            07: 고정자산코드
            08: 차입금관리코드
            08: 거래처or사번or부서
            10: 품목코드
            11: 기간비용
            12: 등록번호
            13: 거래처
            14: 품목분류
            15: 부채(채권)번호
            16: 수표/어음번호
            17: PO번호
            18: 차량번호
            19: INTSRT
            20: 카드번호
            21: 계정구분
            22: 수출신고번호
            23: 채널정보
            30: 재료 ~ 37: 명예 생략
            38: 계약번호
            40: Cost Center
            41: Project Code
            42: B/L No
            43: 선급비용여부
            45: 선적번호
           */
          if (accMgmtNbr1Type != null) {
            switch (accMgmtNbr2Type) {
              case "09":
              case "13":
              {
                apInvInterfaceDetail.setDAccMgmtNbr2(apInvInterfaceDetail.getDTaxAffrVndr());
                break;
              }
              case "10": {
                apInvInterfaceDetail.setDAccMgmtNbr2(line.getItemGroup());
                break;
              }
              case "41": {
                apInvInterfaceDetail.setDAccMgmtNbr2(line.getProjectCode());
                break;
              }
            }
          }
        } else {
          apInvInterfaceDetail.setDAccMgmtNbr2Type(null);
          apInvInterfaceDetail.setDAccMgmtNbr2(null);
        }

        // 공정코드
        apInvInterfaceDetail.setDCstCde(line.getCostCode());

        apInvInterfaceDetail.setDAccMgmtNbr3(header.getCustno());         // 법인카드 header 거래처

        apInvInterfaceDetail.setDMakeUserId(header.getPUserId());
        apInvInterfaceDetail.setDUserId(header.getPUserId());
        apInvInterfaceDetail.setDWrkDate(LocalDateTime.now());
        apInvInterfaceDetail.setDCurrency("KRW");
        apInvInterfaceDetail.setDExpEvd(line.getEvidence());              // 지출증빙
        apInvInterfaceDetail.setDItemCode(line.getItemGroup());           // 품목
        apInvInterfaceDetail.setDEntExpnYn(line.getEntertainEvidence());  // 접대비증빙

        apInvInterfaceDetail.setStatus("NEW");

        interfaceDataList.add(apInvInterfaceDetail);
      }

      for (ApInvoiceInterfaceRequest interfaceData : interfaceDataList) {
        /*
          V_STATUS_LOOKUP('N') := 'NEW';
          V_STATUS_LOOKUP('G') := 'PROCESSING';
          V_STATUS_LOOKUP('D') := 'PROCESSED';
          V_STATUS_LOOKUP('E') := 'ERROR';
         */
        interfaceData.setStatus("PROCESSING");

        if (!insertedHeaderSet.contains(interfaceData.getHInvoiceId())) {
          AcpayctfhData acpayctfHeader = AcpayctfhData.builder()
              .lastUpdatedBy(currentUser)
              .terminalId(publicIp)
              .serPayCertf(interfaceData.getHSerPayCertf())
              .mkOfficeId(interfaceData.getHMkOfficeId())
              .mkDeptPayCertf(interfaceData.getHMkDeptPayCertf())
              .mkDatePayCertf(interfaceData.getHMkDatePayCertf())
              .dvs(
                  corpCardInterfaceMapper.getDvsCde(interfaceData.getHMkOfficeId(), interfaceData.getHPssnDept())
              )
              .reqPer(interfaceData.getHReqPer())
              .payHopeDate(interfaceData.getHPayHopeDate())
              .glDate(interfaceData.getHGlDate())
              .payHopeMthd(interfaceData.getHPayHopeMthd())
              .cstPayMthd(interfaceData.getHCstPayMthd())
              .payRslnKind(interfaceData.getHPayRslnKind())
              .remVndr(interfaceData.getHRemVndr())
              .custno(interfaceData.getHCusCde())
              .payCusCde(interfaceData.getHPayCusCde())
              .accCode(interfaceData.getHAccCde())
              .reqAmt(interfaceData.getHReqAmt())
              .mgmtNbr(interfaceData.getHMgmtNbr())
              .currUnit(interfaceData.getHCurrUnit())
              .frgnCurrAmt(interfaceData.getHFrgnCurrAmt())
              .cashFlowCode(interfaceData.getHCashFlowCde())
              .orgId(interfaceData.getHOrgId())
              .makeUserId(interfaceData.getHMakeUserId())
              .userId(interfaceData.getHUserId())
              .payCertExptnSrc(interfaceData.getHPayCertExptnSrc())
              .wrkDate(LocalDateTime.now())
              .exchangeRateType(interfaceData.getHExchangeRateType())
              .exchangeRate(interfaceData.getHExchangeRate())
              .description(interfaceData.getHDescription())
              .taxCode(interfaceData.getHTaxCode())
              .paymentTerms(interfaceData.getHPaymentTerms())
              .invoiceNo(
                  String.format(
                      "%s-%s-%s",
                      interfaceData.getHMkDeptPayCertf(),
                      interfaceData.getHMkDatePayCertf(),
                      interfaceData.getHSerPayCertf().toPlainString()
                  )
              )
              .taxNo(interfaceData.getHTaxNo())
              .taxRemark(interfaceData.getHTaxRemark())
              .contractNo(interfaceData.getHContractNo())
              .docType(interfaceData.getHDocType())
              .docNumber(interfaceData.getHDocNumber())
              .accMgmtNbr2Type(interfaceData.getHAccMgmtNbr2Type())
              .accMgmtNbr2(interfaceData.getHAccMgmtNbr2())
              .brchMatrl(interfaceData.getHBrchMatrl())
              .paidAmount(interfaceData.getHPaidAmount())
              .appliedAmount(interfaceData.getHAppliedAmount())
              .appliedFrgnAmount(interfaceData.getHAppliedFrgnAmount())
              .status("N0")
              .invoiceId(interfaceData.getHInvoiceId())
              .pssnDept(interfaceData.getHPssnDept())
              .exchangeDate(interfaceData.getHExchangeDate())
              .attribute2(
                  corpCardInterfaceMapper.getEmpDeptCode(
                      interfaceData.getHMkOfficeId(),
                      interfaceData.getHMakeUserId() != null ? interfaceData.getHMakeUserId() : "ADMIN"
                  )
              )
              .build();
          corpCardInterfaceMapper.insertAcpayctfh(acpayctfHeader);
          insertedHeaderSet.add(interfaceData.getHInvoiceId());
        }

        AccMgmtInfoResponse accInfo = corpCardInterfaceMapper.selectAccMgmtInfo(
          officeId, interfaceData.getDAccCde()
        );
        String accMgmtNbr1Type = null;
        String accMgmtNbr2Type = null;
        if (accInfo != null) {
          accMgmtNbr1Type = accInfo.getAccMgmtNbr1Type();
          accMgmtNbr2Type = accInfo.getAccMgmtNbr2Type();
        }

        AcpayctfdData acpayctfDetail = AcpayctfdData.builder()
            .lastUpdatedBy(currentUser)
            .terminalId(publicIp)
            .mkOfficeId(interfaceData.getHMkOfficeId())
            .mkDeptPayCertf(interfaceData.getHMkDeptPayCertf())
            .mkDatePayCertf(interfaceData.getHMkDatePayCertf())
            .serPayCertf(interfaceData.getHSerPayCertf())
            .seqPayCertf(interfaceData.getDSeqPayCertf())
            .drCrType(interfaceData.getDDrCrType())
            .optNum(interfaceData.getDOptNum())
            .accCode(interfaceData.getDAccCde())
            .occurAmt(interfaceData.getDOccurAmt())
            .frgnCurrAmt(interfaceData.getDFrgnCurrAmt())
            .rem(interfaceData.getDRem())
            .dvs(interfaceData.getDDvs())
            .orgId(interfaceData.getDOrgId())
            .pssnDept(interfaceData.getDPssnDept())
            .accMgmtNbr1Type(accMgmtNbr1Type)
            .accMgmtNbr1(interfaceData.getDAccMgmtNbr1())
            .accMgmtNbr2Type(accMgmtNbr2Type)
            .accMgmtNbr2(interfaceData.getDAccMgmtNbr2())
            .accMgmtNbr3Type(interfaceData.getDAccMgmtNbr3Type())
            .accMgmtNbr3(interfaceData.getDAccMgmtNbr3())
            .fundIcmExpnCode(interfaceData.getDFundIcmExpnCde())
            .relCoCode(interfaceData.getDRelCoCde())
            .occurDate(interfaceData.getDOccurDate())
            .maturDate(interfaceData.getDMaturDate())
            .unit(interfaceData.getDUnit())
            .accRelAmt(interfaceData.getDAccRelAmt())
            .vatWthTaxType(interfaceData.getDVatWthTaxType())
            .taxAffrVndr(interfaceData.getDTaxAffrVndr())
            .bdgtLimitYn(interfaceData.getDBdgtLimitYn())
            .costCode(interfaceData.getDCstCde())
            .finGdsGrpCode(interfaceData.getDFinGdsGrpCde())
            .hopeMaturDate(interfaceData.getDHopeMaturDate())
            .cashFlowCode(interfaceData.getDCashFlowCde())
            .makeUserId(interfaceData.getDMakeUserId())
            .userId(interfaceData.getDUserId())
            .wrkDate(interfaceData.getDWrkDate())
            .assetYn(interfaceData.getDAssetYn())
            .relAccCde(interfaceData.getDRelAccCde())
            .taxType(interfaceData.getVVatType())
            .inCode(interfaceData.getDInCode())
            .projectCode(interfaceData.getDProjectCode())
            .channel1(interfaceData.getDChannel1())
            .channel2(interfaceData.getDChannel2())
            .channel3(interfaceData.getDChannel3())
            .itemSegment1(interfaceData.getDItemSegment1())
            .itemSegment2(interfaceData.getDItemSegment2())
            .itemSegment3(interfaceData.getDItemSegment3())
            .currency(interfaceData.getDCurrency())
            .exchgRate(interfaceData.getHExchangeRate())
            .entExpnYn(interfaceData.getDEntExpnYn())
            .invoiceLineId(interfaceData.getDInvoiceLineId())
            .invoiceId(interfaceData.getHInvoiceId())
            .glDate(interfaceData.getHGlDate())
            .itemCode(interfaceData.getDItemCode())
            .expenseHeaderId(
              (interfaceData.getDBdgtCde() != null) ? new BigDecimal(interfaceData.getDBdgtCde()) : null
            )
            .expEvd(interfaceData.getDExpEvd())
            .kpono(interfaceData.getAttribute1())
            .serRfndSlp(
              (interfaceData.getAttribute2() != null) ? new BigDecimal(interfaceData.getAttribute2()) : null
            )
            .attribute9(interfaceData.getAttribute9())
            .attribute10(interfaceData.getHPayCertExptnSrc())
            .intRate(interfaceData.getDIntRate())
            .build();

        corpCardInterfaceMapper.insertAcpayctfd(acpayctfDetail);

        interfaceData.setStatus("PROCESSED");

        // 인터페이스 삽입 (이제 인터페이스 필요없지만, AS-IS 따름.)
        // APPS.AP_INVOICE_INTERFACE_PKG.AP_INVOICE_IMPORT
        corpCardInterfaceMapper.insertApInvoiceInterface(interfaceData);
      }

      /*
        P_ACCRD_CAL_TAX
            ( P_MK_OFFICE_ID => p_office_id
            , P_MK_DEPT      => v_ap_int.h_mk_dept_pay_certf
            , P_MK_DATE      => v_ap_int.h_mk_date_pay_certf
            , P_MK_SER       => v_ap_int.h_ser_pay_certf
            , P_USER_ID      => r_value.p_user_id
            , P_G_CURR       => 'KRW');
       */
      {
        CalculateTaxRequest calculateTaxRequest = CalculateTaxRequest.builder()
            .officeId(officeId)
            .dept(apInvInterfaceHeader.getHMkDeptPayCertf())
            .date(apInvInterfaceHeader.getHMkDatePayCertf())
            .ser(apInvInterfaceHeader.getHSerPayCertf())
            .userId(header.getPUserId())
            .gCurr("KRW")
            .build();
        calculateTaxService.calculateTax(calculateTaxRequest, currentUser, publicIp);
      }

      // 전자결재 번호 업데이트
      {
        AcpayctfhData acpayctfhData = AcpayctfhData.builder()
            .docId(docId)
            .eatKey(header.getEatKey())
            .mkOfficeId(apInvInterfaceHeader.getHMkOfficeId())
            .mkDeptPayCertf(apInvInterfaceHeader.getHMkDeptPayCertf())
            .mkDatePayCertf(apInvInterfaceHeader.getHMkDatePayCertf())
            .serPayCertf(apInvInterfaceHeader.getHSerPayCertf())
            .build();
        corpCardInterfaceMapper.updateAcpayctfh(acpayctfhData);

        AccrdApproveHistoryRequest accrdApproveHistoryRequest = AccrdApproveHistoryRequest.builder()
            .payNo(
              String.format(
                "%s-%s-%s",
                apInvInterfaceHeader.getHMkDeptPayCertf(),
                apInvInterfaceHeader.getHMkDatePayCertf(),
                apInvInterfaceHeader.getHSerPayCertf().toPlainString()
              )
            )
            .officeId(apInvInterfaceHeader.getHMkOfficeId())
            .docId(docId)
            .cardNo(header.getCardNo())
            .mkDatePayCertf(apInvInterfaceHeader.getHMkDatePayCertf())
            .build();
        corpCardInterfaceMapper.updateAccrdApproveHistory(accrdApproveHistoryRequest);
      }
    }

    // AP 자동승인
    List<PayCertfResponse> cPayList = corpCardInterfaceMapper.selectPayCertfList(docId);
    for (PayCertfResponse cPay : cPayList) {
      String rateType = cPay.getRateType();
      if (rateType == null) {
        rateType = "1";
      }
      if (!rateType.equals("미확정") && cPay.getOfficeId2() == null) {
        ExpenseSlipRequest expenseSlipRequest = ExpenseSlipRequest.builder()
            .officeId(cPay.getOfficeId1())
            .glDate(cPay.getGlDate())
            .cstPayMthd(cPay.getMthd())
            .payHopeDate(cPay.getHope())
            .mkDept(cPay.getMkDept())
            .mkDate(cPay.getMkDate())
            .mkSer(cPay.getSer().intValue())
            .taxRemark(cPay.getRemark())
            .lang("KOR")
            .currUnit("KRW")
            .userId(currentUser)
            .build();
        apInvApprovePkgService.createApInvSlip(expenseSlipRequest);
      }
    }
    return;
  }

  /**
   * 지결취소
   *
   * @param request 지결취소 요청
   */
  @Transactional(readOnly = false, rollbackFor = Exception.class)
  public void approveDel(
      AccrdApproveRequest request) {
    String currentUser = getCurrentUser();

    BigDecimal docId = request.getDocId();
    String officeId = request.getOfficeId();

    AcpayctfhSrchRequest acpayctfhSrchRequest = AcpayctfhSrchRequest.builder()
        .docId(docId)
        .build();

    List<AcpayctfhResponse> acpayctfhList = corpCardInterfaceMapper.selectAcpayctfh(acpayctfhSrchRequest);
    for (AcpayctfhResponse acpayctfh : acpayctfhList) {
      ExpenseSlipRequest expenseSlipRequest = ExpenseSlipRequest.builder()
          .officeId(officeId)
          .mkDept(acpayctfh.getMkDeptPayCertf())
          .mkDate(acpayctfh.getMkDatePayCertf())
          .mkSer(acpayctfh.getSerPayCertf().intValue())
          .lang("KOR")
          .userId(currentUser)
          .build();
      apInvApprovePkgService.deleteApInvSlip(expenseSlipRequest);
    }
    acpayctfhList = corpCardInterfaceMapper.selectAcpayctfh(acpayctfhSrchRequest);
    for (AcpayctfhResponse acpayctfh : acpayctfhList) {
      BigDecimal serAckSlp = acpayctfh.getSerAckSlp();
      if (serAckSlp == null) {
        serAckSlp = BigDecimal.ZERO;
      }
      if (serAckSlp.compareTo(BigDecimal.ZERO) != 0) {
        throw new OnerpBizException("해당 지출결의가 회계승인되었습니다. 삭제불가합니다!");
      }

      String status = acpayctfh.getStatus();
      if ("N1".equals(status)) {
        throw new OnerpBizException("해당 지출결의가 결재중입니다. 삭제불가합니다!");
      } else if ("A0".equals(status)) {
        throw new OnerpBizException("해당 지출결의가 결재완료되었습니다. 삭제불가합니다!");
      }

      corpCardInterfaceMapper.deleteAcvat(acpayctfh.getInvoiceId());
      corpCardInterfaceMapper.deleteAcpayctfd(acpayctfh.getInvoiceId());
      corpCardInterfaceMapper.deleteAcpayctfh(acpayctfh.getInvoiceId());
      corpCardInterfaceMapper.updateZdtv3tApHeadOnApproveDel(acpayctfh.getInvoiceId());
      corpCardInterfaceMapper.updateAccrdApproveHistoryOnApproveDel(docId);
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
