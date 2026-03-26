/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FATmplatService.java (fcm-service)
 * 설명        : 고정자산 템플릿 서비스
 * 변경이력    :
 * - 2026.01.06 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAFixCodeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FATmplatSaveData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FATmplatSaveRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAFixCodeListResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FATmplatListResponse;
import com.ocic.onerp.fcm.fa.asset.mapper.FACommonMapper;
import com.ocic.onerp.fcm.fa.asset.mapper.FATmplatMapper;

import jakarta.servlet.http.HttpServletRequest;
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
public class FATmplatService {

  private final FATmplatMapper fATmplatMapper;
  private final FACommonMapper fACommonMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 고정자산 템플릿 목록 조회
   *
   * @return 고정자산 템플릿 목록
   */
  @Transactional(readOnly = true)
  public List<FATmplatListResponse> selectFATmplatList() {
    return fATmplatMapper.selectFATmplatList();
  }

  /**
   * 고정자산 분류 목록 조회
   *
   * @return 고정자산 분류 목록
   */
  @Transactional(readOnly = true)
  public List<FAFixCodeListResponse> selectFixScodeList(FAFixCodeSrchRequest request) {
    // asOfficeId 설정
    if (request.getAsOfficeId() == null) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return fACommonMapper.selectFixScodeList(request);
  }

  /**
   * 고정자산 템플릿 저장
   *
   */
  @Transactional(readOnly = false)
  public void saveFATmplatList(
      FATmplatSaveRequest request,
      HttpServletRequest httpServletRequest) {
    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    // 이번 트랜잭션에서 이미 조회된 항목은 다음번에 가져다 쓰도록 저장하여 불필요하게 조회를 반복하지 않음.
    HashMap<String, FAFixCodeListResponse> lsCodeMap = new HashMap<>();
    HashSet<String> existInvoiceAccountSet = new HashSet<>();
    HashSet<String> existCostCodeSet = new HashSet<>();
    HashSet<String> existProjectCodeSet = new HashSet<>();

    for (FATmplatSaveData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);

      // 고정자산 템플릿에서 기존 항목 수정/삭제 불가능. 생성만 가능.
      if (data.getOfficeId() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].officeId" });
      }
      if (data.getOrgCode() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].orgCode" });
      }
      if (data.getScode() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].scode" });
      }
      if (data.getLcode() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].lcode" });
      }
      if (data.getAcquisitionDate() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].acquisitionDate" });
      }
      if (data.getDescription() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] { "list[].description" });
      }

      String lsCodePK = String.format("%s%s", data.getLcode(), data.getScode());
      FAFixCodeListResponse lsCode = lsCodeMap.get(lsCodePK);
      if (lsCode == null) {
        FAFixCodeSrchRequest lsCodeSrchRequest = FAFixCodeSrchRequest.builder()
            .asOfficeId(data.getOfficeId())
            .asScode(data.getScode())
            .asLcode(data.getLcode())
            .build();
        List<FAFixCodeListResponse> lsCodeList = selectFixScodeList(lsCodeSrchRequest);
        if (lsCodeList.isEmpty()) {
          // 입력한 분류를 찾을 수 없음
          throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
        }
        lsCode = lsCodeList.getFirst();
        lsCodeMap.put(lsCodePK, lsCode);
      }

      if ("Y".equals(lsCode.getLsCostCodeChk()) && data.getCstCde() == null) {
        // 속하는 분류의 상각여부가 Y면 공정코드가 필수임.
        throw new OnerpBizException("세분류의 상각여부가 Y인 항목은 공정코드가 필수입니다.");
      }

      if (data.getInvoiceAccount() != null) {
        if (!existInvoiceAccountSet.contains(data.getInvoiceAccount())) {
          Long countInvoiceAccount = fACommonMapper.selectCountAccount(data.getOfficeId(), data.getInvoiceAccount());
          if (countInvoiceAccount == null || countInvoiceAccount == 0L) {
            // 입력한 INVOICE 계정을 찾을 수 없음
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
          }
          existInvoiceAccountSet.add(data.getInvoiceAccount());
        }
      }
      if (data.getCstCde() != null) {
        if (!existCostCodeSet.contains(data.getCstCde())) {
          Long countCostCode = fACommonMapper.selectCountCostCode(data.getOfficeId(), data.getCstCde());
          if (countCostCode == null || countCostCode == 0L) {
            // 입력한 공정코드를 찾을 수 없음
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
          }
          existCostCodeSet.add(data.getCstCde());
        }
      }
      if (data.getProjectCode() != null) {
        if (!existProjectCodeSet.contains(data.getProjectCode())) {
          Long countProject = fACommonMapper.selectCountProject(data.getOfficeId(), data.getOrgCode(), data.getProjectCode());
          if (countProject == null || countProject == 0L) {
            // 입력한 프로젝트를 찾을 수 없음
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
          }
          existProjectCodeSet.add(data.getProjectCode());
        }
      }
      // LCODE(세부분류)로부터 값 가져옴.
      setDataByLsCode(data, lsCode);

      Long sequenceNextval = fATmplatMapper.selectSequenceNextVal();
      if (sequenceNextval == null) {
        // 시퀀스 조회 불가능
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }
      data.setInterfaceId(String.valueOf(sequenceNextval));

      fATmplatMapper.insertFixTemplate(data);
    }
    return;
  }

  private void setDataByLsCode(
      FATmplatSaveData data,
      FAFixCodeListResponse lsCode) {
    {
      String deprnFlag = "N";
      if (lsCode.getLsDeprnFlag() != null) {
        deprnFlag = lsCode.getLsDeprnFlag();
      }
      data.setDeprnFlag(deprnFlag);
    }
    {
      String costCodeChk = "N";
      if (lsCode.getLsCostCodeChk() != null) {
        costCodeChk = lsCode.getLsCostCodeChk();
      }
      data.setCostCodeChk(costCodeChk);
    }
    data.setExpenseAccount(lsCode.getLsExpenseAccount());
    {
      String governmentSubsidiesYn = "N";
      if (lsCode.getIsGovernmentSubsidiesYn() != null) {
        governmentSubsidiesYn = lsCode.getIsGovernmentSubsidiesYn();
      }
      data.setGovernmentSubsidiesYn(governmentSubsidiesYn);
    }
    {
      String lifeTime = "0";
      if (lsCode.getLsYear() != null) {
        lifeTime = lsCode.getLsYear().toString();
      }
      data.setLifeTerm(lifeTime);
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
