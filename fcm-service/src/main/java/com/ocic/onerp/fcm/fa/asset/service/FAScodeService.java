/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAScodeService.java (fcm-service)
 * 설명        : 고정자산 세부분류 서비스
 * 변경이력    :
 * - 2026.01.22 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.fa.asset.dto.request.FALcodeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAScodeSaveData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAScodeSaveRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAScodeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FALcodeResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAScodeResponse;
import com.ocic.onerp.fcm.fa.asset.mapper.FALcodeMapper;
import com.ocic.onerp.fcm.fa.asset.mapper.FAScodeMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class FAScodeService {

  private final FAScodeMapper fAScodeMapper;
  private final FALcodeMapper fALcodeMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 고정자산 세부분류 목록 조회
   * @return 고정자산 세부분류 목록
   */
  @Transactional(readOnly = true)
  public List<FAScodeResponse> selectFAScodeList(FAScodeSrchRequest request) {
    // asOfficeId 설정
    if (request.getAsOfficeId() == null) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return fAScodeMapper.selectFAScodeList(request);
  }
  
  /**
   * 고정자산 세부분류 저장
   */
  @Transactional(readOnly = false)
  public void saveFAScodeList(FAScodeSaveRequest request,
      HttpServletRequest httpServletRequest) {
    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    List<FAScodeSaveData> deleteList = new ArrayList<>();
    List<FAScodeSaveData> updateList = new ArrayList<>();
    List<FAScodeSaveData> createList = new ArrayList<>();

    // LCode 불필요하게 반복하여 얻어오지 않도록 캐시화.
    HashMap<String, FALcodeResponse> lcodeMap = new HashMap<>();

    for (FAScodeSaveData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);
      if ("C".equals(data.getRowStatus())) {
        createList.add(data);
      } else if ("U".equals(data.getRowStatus())) {
        // 수정(U)시 PK값 지정 필수
        if (data.getScode() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].scode"});
        }
        updateList.add(data);
      } else if ("D".equals(data.getRowStatus())) {
        // 삭제(D)시 PK값 지정 필수
        if (data.getScode() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].scode"});
        }
        deleteList.add(data);
      }
    }
    for (FAScodeSaveData data : deleteList) {
      fAScodeMapper.deleteFAScode(data);
    }
    for (FAScodeSaveData data : updateList) {
      this.validateAcntCde(data);
      fAScodeMapper.updateFAScode(data);
    }
    for (FAScodeSaveData data : createList) {
      this.validateAcntCde(data);
      FALcodeResponse lcode = null;
      lcode = lcodeMap.get(data.getLcode());
      if (lcode == null) {
        FALcodeSrchRequest lcodeSrchRequest = new FALcodeSrchRequest(data);
        List<FALcodeResponse> lcodeList = fALcodeMapper.selectFALcodeList(lcodeSrchRequest);
        if (lcodeList.size() != 1) {
          // 대분류 얻어오기 실패.
          throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
        }
        lcode = lcodeList.getFirst();
        lcodeMap.put(lcode.getLcode(), lcode);
      }

      Long sequence = fAScodeMapper.selectPKSequenceNextVal();
      if (sequence == null) {
        // 시퀀스 값 얻어오기 실패.
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }
      String scode = String.format("%03d", sequence);   // 001, 023, 312, 4312, 56311, ...
      data.setScode(scode);

      String scodeName = data.getScodeName();
      if (scodeName == null) {
        scodeName = "";
      }

      data.setScodeNameWithLcode(String.format(
          "%s %s %s",
          lcode.getLcodeName().replaceAll(" ", ""),
          scode,
          scodeName
      ));

      fAScodeMapper.insertFAScode(data);
    }
  }

  private void validateAcntCde(FAScodeSaveData data) {
    String accCode = data.getAccCode();
    String accCodeS = data.getAccCodeS();
    String accCodeG = data.getAccCodeG();
    String accCodeI = data.getAccCodeI();
    String accCodeF = data.getAccCodeF();
    String accCodeR = data.getAccCodeR();
    String accCodeP = data.getAccCodeP();
    String accCodeL = data.getAccCodeL();
    String accCodeQ = data.getAccCodeQ();
    if (accCode != null
        || accCodeS != null
        || accCodeG != null
        || accCodeI != null
        || accCodeF != null
        || accCodeR != null
        || accCodeP != null
        || accCodeL != null
        || accCodeQ != null) {
      Set<String> acntCdeSet = fAScodeMapper.getSelectedAcntCdeSet(data);
      if (accCode != null) {
        if (!acntCdeSet.contains(accCode)) {
          throw new OnerpBizException("입력한 자산 계정을 찾을 수 없습니다.");
        }
      }
      if (accCodeS != null) {
        if (!acntCdeSet.contains(accCodeS)) {
          throw new OnerpBizException("입력한 상각비 계정을 찾을 수 없습니다.");
        }
      }
      if (accCodeG != null) {
        if (!acntCdeSet.contains(accCodeG)) {
          throw new OnerpBizException("입력한 상각누계액 계정을 찾을 수 없습니다.");
        }
      }
      if (accCodeI != null) {
        if (!acntCdeSet.contains(accCodeI)) {
          throw new OnerpBizException("입력한 손상차손 계정을 찾을 수 없습니다.");
        }
      }
      if (accCodeF != null) {
        if (!acntCdeSet.contains(accCodeF)) {
          throw new OnerpBizException("입력한 손상차손누계액 계정을 찾을 수 없습니다.");
        }
      }
      if (accCodeR != null) {
        if (!acntCdeSet.contains(accCodeR)) {
          throw new OnerpBizException("입력한 손상차손환입 계정을 찾을 수 없습니다.");
        }
      }
      if (accCodeP != null) {
        if (!acntCdeSet.contains(accCodeP)) {
          throw new OnerpBizException("입력한 처분이익 계정을 찾을 수 없습니다.");
        }
      }
      if (accCodeL != null) {
        if (!acntCdeSet.contains(accCodeL)) {
          throw new OnerpBizException("입력한 처분손실 계정을 찾을 수 없습니다.");
        }
      }
      if (accCodeQ != null) {
        if (!acntCdeSet.contains(accCodeQ)) {
          throw new OnerpBizException("입력한 폐기손실 계정을 찾을 수 없습니다.");
        }
      }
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
