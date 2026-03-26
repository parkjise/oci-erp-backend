/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerRegistService.java (fcm-service)
 * 설명        : 거래처 등록 서비스
 * 변경이력    :
 * - 2025.12.01 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerPK;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerSaveData;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerSaveRequest;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerShipToSaveData;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.request.IpsSsuglInsertData;
import com.ocic.onerp.fcm.md.partner.dto.request.IpsSsupiInsertData;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerDetailResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerInsertInfoResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerListResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipResponse;
import com.ocic.onerp.fcm.md.partner.mapper.PartnerRegistMapper;
import com.ocic.onerp.fcm.md.partner.mapper.PartnerShipToRegistMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import static com.ocic.onerp.fcm.md.partner.dto.response.PartnerDetailResponse.CUSTNO_GB___ONLY_SELLING;

@Slf4j
@Service
@RequiredArgsConstructor
public class PartnerRegistService {

  private final PartnerRegistMapper partnerRegistMapper;
  private final PartnerShipToRegistMapper partnerShipToRegistMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 거래처 등록 목록 조회
   */
  @Transactional(readOnly = true)
  public List<PartnerListResponse> selectPartnerList(PartnerSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return partnerRegistMapper.selectPartnerList(request);
  }

  /**
   * 거래처 등록 상세 조회
   */
  @Transactional(readOnly = true)
  public List<PartnerDetailResponse> selectPartnerDetailList(PartnerSrchRequest request) {
    if (request == null || !StringUtils.hasText(request.getAsCustno())) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return partnerRegistMapper.selectPartnerDetailList(request);
  }

  /**
   * 거래처 등록 배송지 목록 조회
   */
  @Transactional(readOnly = true)
  public List<PartnerShipResponse> selectPartnerShipList(PartnerSrchRequest request) {
    if (request == null || !StringUtils.hasText(request.getAsCustno())) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asDOfficeId 설정
    if (request.getAsDOfficeId() == null || request.getAsDOfficeId().isEmpty()) {
      request.setAsDOfficeId(request.getAsOfficeId());
    }
    return partnerRegistMapper.selectPartnerShipList(request);
  }

  /**
   * 거래처 등록 저장
   */
  @Transactional
  public void savePartner(
      HttpServletRequest httpServletRequest,
      PartnerSaveRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    // 요청의 거래처 목록 생성/수정
    if (request.getBcncList() != null && !request.getBcncList().isEmpty()) {
      for (PartnerSaveData data : request.getBcncList()) {
        data.setLastUpdatedBy(currentUser);
        data.setTerminalId(publicIp);
        validatePartnerSaveRequest(data);

        // IPS.SSUGL, IPS.SSUPI 에 데이터 복제하기 위해 반영된 항목 혹은 제거될 항목 데이터 가져올 준비.
        PartnerDetailResponse oldOne = null;
        PartnerDetailResponse newOne = null;
        PartnerSrchRequest srchRequest = PartnerSrchRequest.builder()
            .asOfficeId(data.getOfficeId())
            .asCustno(data.getCustno())
            .build();

        if ("C".equals(data.getRowStatus())) {
          partnerRegistMapper.insertPartner(data);
          List<PartnerDetailResponse> newOneList = partnerRegistMapper.selectPartnerDetailList(srchRequest);
          if (!newOneList.isEmpty()) {
            newOne = newOneList.getFirst();
          }
        } else if ("U".equals(data.getRowStatus())) {
          List<PartnerDetailResponse> oldOneList = partnerRegistMapper.selectPartnerDetailList(srchRequest);
          if (!oldOneList.isEmpty()) {
            oldOne = oldOneList.getFirst();
          }
          partnerRegistMapper.updatePartner(data);
          List<PartnerDetailResponse> newOneList = partnerRegistMapper.selectPartnerDetailList(srchRequest);
          if (!newOneList.isEmpty()) {
            newOne = newOneList.getFirst();
          }
          // Hard Delete 는 금지하고, 사용여부 변경의 Soft Delete 로 한다.
//        } else if ("D".equals(data.getRowStatus())) {
//          oldOne = bcncRegistMapper.selectBcncDetail(srchRequest);
//          bcncRegistMapper.deleteBcnc(data);
        }

        // APPS.CD_CUSTOMER의 데이터 일부를 IPS.SSUGL, IPS.SSUPI에 복제.
        cloneToIps(data, oldOne, newOne);
      }
    }

    // 요청의 배송지 목록 생성/수정
    if (request.getShipToList() != null && !request.getShipToList().isEmpty()) {
      for (PartnerShipToSaveData data : request.getShipToList()) {
        data.setLastUpdatedBy(currentUser);
        data.setTerminalId(publicIp);
        validatePartnerShipToSaveRequest(data);

        // 거래처가 존재하지 않는다면 배송지 생성/수정 불가능
        PartnerSrchRequest srchRequest = PartnerSrchRequest.builder()
            .asOfficeId(data.getOfficeId())
            .asCustno(data.getCustno())
            .build();
        PartnerDetailResponse partnerDetailResponse = null;
        List<PartnerDetailResponse> detailList = partnerRegistMapper.selectPartnerDetailList(srchRequest);
        if (!detailList.isEmpty()) {
          partnerDetailResponse = detailList.getFirst();
        }
        if (partnerDetailResponse == null) {
          throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
        }

        if ("C".equals(data.getRowStatus())) {
          Long nextSequence = partnerShipToRegistMapper.selectNextSeqBcncShipTo();
          if (nextSequence == null) {
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
          }
          data.setShipId(String.valueOf(nextSequence));

          partnerShipToRegistMapper.insertBcncShipTo(data);
        } else if ("U".equals(data.getRowStatus())) {
          partnerShipToRegistMapper.updateBcncShipTo(data);
          // Hard Delete 는 금지하고, 사용여부 변경의 Soft Delete 로 한다.
//        } else if ("D".equals(data.getRowStatus())) {
//          bcncShipToRegistMapper.deleteBcncShipTo(data);
        }
      }
    }

    return;
  }

  /**
   * 거래처 등록 입력 관련정보 조회
   */
  @Transactional(readOnly = true)
  public PartnerInsertInfoResponse selectPartnerInsertInfo(PartnerSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }

    return partnerRegistMapper.selectPartnerInsertInfo(request);
  }

  /**
   * 팝업 검색 - 거래처 검색
   */
  @Transactional(readOnly = true)
  public List<PartnerDetailResponse> searchPartnerList(PartnerSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return partnerRegistMapper.searchPartnerList(request);
  }

  /**
   * 거래처 데이터 유효성 검증
   */
  public void validatePartnerSaveRequest(PartnerSaveData data) {
    // 생성(C)/수정(U)일 땐 regtno가 필수
    if (("C".equals(data.getRowStatus()) || "U".equals(data.getRowStatus()))
        && data.getRegtno() == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"bcncList[].regtno"});
    }
  }

  /**
   * 거래처 SHIP TO 데이터 유효성 검증
   */
  public void validatePartnerShipToSaveRequest(PartnerShipToSaveData data) {
    // 생성(C)이 아니라 수정(U)/삭제(D)일 땐 PK인 shipId가 필수임.
    if (!"C".equals(data.getRowStatus())
        && data.getShipId() == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"shipToList[].shipId"});
    }
    // 생성(C)일 땐 어느 거래처의 배송지가 될지 custno가 필수임.
    if ("C".equals(data.getRowStatus())
        && data.getCustno() == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"shipToList[].custno"});
    }
  }

  private String getCurrentUser() {
    return securityContextUtils.getCurrentEmpCode()
        .orElse("SYSTEM");
  }

  /**
   * APPS.CD_CUSTOMER의 데이터 일부를 IPS.SSUGL와 IPS.SSUPI에 복제할 때, UPDATE인 경우 유효 데이터들이
   * 변경되었는지 확인.
   */
  private boolean checkUpdatedForTrigger(
      PartnerDetailResponse oldOne,
      PartnerDetailResponse newOne) {
    {
      String newValue = newOne.getCustname() == null ? "" : newOne.getCustname();
      String oldValue = oldOne.getCustname() == null ? "" : oldOne.getCustname();
      if (!newValue.equals(oldValue)) {
        return true;
      }
    }
    {
      String newValue = newOne.getRegtno() == null ? " " : newOne.getRegtno();
      String oldValue = oldOne.getRegtno() == null ? " " : oldOne.getRegtno();
      if (!newValue.equals(oldValue)) {
        return true;
      }
    }
    {
      String newValue = newOne.getEmailId() == null ? " " : newOne.getEmailId();
      String oldValue = oldOne.getEmailId() == null ? " " : oldOne.getEmailId();
      if (!newValue.equals(oldValue)) {
        return true;
      }
    }
    // attribute10은 'Y'로 모두 동일하므로 비교하지 않음.
    {
      String newValue = newOne.getTel() == null ? " " : newOne.getTel();
      String oldValue = oldOne.getTel() == null ? " " : oldOne.getTel();
      if (!newValue.equals(oldValue)) {
        return true;
      }
    }
    {
      String newValue = newOne.getPname() == null ? " " : newOne.getPname();
      String oldValue = oldOne.getPname() == null ? " " : oldOne.getPname();
      if (!newValue.equals(oldValue)) {
        return true;
      }
    }
    {
      String newValue = newOne.getZipcode() == null ? " " : newOne.getZipcode();
      String oldValue = oldOne.getZipcode() == null ? " " : oldOne.getZipcode();
      if (!newValue.equals(oldValue)) {
        return true;
      }
    }
    {
      String newValue = newOne.getAddr() == null ? " " : newOne.getAddr();
      String oldValue = oldOne.getAddr() == null ? " " : oldOne.getAddr();
      if (!newValue.equals(oldValue)) {
        return true;
      }
    }
    {
      String newValue = newOne.getJong() == null ? " " : newOne.getJong();
      String oldValue = oldOne.getJong() == null ? " " : oldOne.getJong();
      if (!newValue.equals(oldValue)) {
        return true;
      }
    }
    {
      String newValue = newOne.getUptae() == null ? " " : newOne.getUptae();
      String oldValue = oldOne.getUptae() == null ? " " : oldOne.getUptae();
      if (!newValue.equals(oldValue)) {
        return true;
      }
    }
    {
      String newValue = newOne.getUseYno() == null ? " " : newOne.getUseYno();
      String oldValue = oldOne.getUseYno() == null ? " " : oldOne.getUseYno();
      if (!newValue.equals(oldValue)) {
        return true;
      }
    }
    return false;
  }

  /**
   * APPS.CD_CUSTOMER의 데이터 일부를 IPS.SSUGL, IPS.SSUPI에 복제.
   */
  private void cloneToIps(
      PartnerSaveData data,
      PartnerDetailResponse oldOne,
      PartnerDetailResponse newOne) {
    if ("D".equals(data.getRowStatus())) {
      // 삭제(D)는 기존 데이터가 존재해야 함.
      if (oldOne == null) {
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }
      if (CUSTNO_GB___ONLY_SELLING.equals(oldOne.getCustnoGb())) {
        // 매출거래처는 IPS.SSUGL, IPS.SSUPI 입력 제외
        return;
      }
    } else {
      // 생성(C), 수정(U)은 반영된 데이터가 존재해야 함.
      if (newOne == null) {
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }
      // 수정(U)은 기존 데이터가 존재해야 함.
      if ("U".equals(data.getRowStatus())) {
        if (oldOne == null) {
          throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
        }
      }
      if (CUSTNO_GB___ONLY_SELLING.equals(newOne.getCustnoGb())) {
        // 매출만 하는 거래처는 IPS.SSUGL, IPS.SSUPI 입력 제외
        return;
      }
    }

    // 수정(U)시 기록되는 데이터들에 변함이 없으면 굳이 새로 기록하지 않고 중단.
    if ("U".equals(data.getRowStatus())
        && !checkUpdatedForTrigger(oldOne, newOne)) {
      return;
    }

    PartnerPK partnerPK = new PartnerPK(data);
    insertToIpsSsugl(data, partnerPK, oldOne, newOne);
    insertToIpsSsupi(data, partnerPK, oldOne, newOne);
  }

  /**
   * APPS.CD_CUSTOMER의 데이터 일부를 IPS.SSUGL에 복제.
   */
  private void insertToIpsSsugl(
      PartnerSaveData data,
      PartnerPK partnerPK,
      PartnerDetailResponse oldOne,
      PartnerDetailResponse newOne) {
    // 기존 데이터가 존재한다면 먼저 제거.
    partnerRegistMapper.deleteExistIpsSsugl(partnerPK);
    {
      IpsSsuglInsertData ipsSsuglInsertData = new IpsSsuglInsertData();
      if ("D".equals(data.getRowStatus())) {
        ipsSsuglInsertData.setCompanyCode(oldOne.getOfficeId());
        ipsSsuglInsertData.setSellerCode(oldOne.getCustno());
        ipsSsuglInsertData.setPlantCode(oldOne.getOrgId());
        ipsSsuglInsertData.setSellerNameLoc(oldOne.getCustname());
        // IPS.SSUGL의 IRS_NO컬럼은 NOT NULL이므로 공백 한 칸(ORACLE_DB는 EMPTY를 NULL로 치환하니 문자 한 칸)
        String irsNo = " ";
        if (oldOne.getRegtno() != null) {
          irsNo = oldOne.getRegtno();
        }
        ipsSsuglInsertData.setIrsNo(irsNo);
        ipsSsuglInsertData.setEmail(oldOne.getEmailId());
        ipsSsuglInsertData.setPhoneNo(oldOne.getTel());
        ipsSsuglInsertData.setCeoNameLoc(oldOne.getPname());
        ipsSsuglInsertData.setZipCode(oldOne.getZipcode());
        ipsSsuglInsertData.setAddressLoc(oldOne.getAddr());
        ipsSsuglInsertData.setIndustryType(oldOne.getJong());
        ipsSsuglInsertData.setBusinessType(oldOne.getUptae());
        ipsSsuglInsertData.setCountry(oldOne.getNationalCde());
        ipsSsuglInsertData.setDelFlag("Y");
      } else {
        ipsSsuglInsertData.setCompanyCode(newOne.getOfficeId());
        ipsSsuglInsertData.setSellerCode(newOne.getCustno());
        ipsSsuglInsertData.setPlantCode(newOne.getOrgId());
        ipsSsuglInsertData.setSellerNameLoc(newOne.getCustname());
        // IPS.SSUGL의 IRS_NO컬럼은 NOT NULL이므로 공백 한 칸(ORACLE_DB는 EMPTY를 NULL로 치환하니 문자 한 칸)
        String irsNo = " ";
        if (newOne.getRegtno() != null) {
          irsNo = newOne.getRegtno();
        }
        ipsSsuglInsertData.setIrsNo(irsNo);
        ipsSsuglInsertData.setEmail(newOne.getEmailId());
        ipsSsuglInsertData.setPhoneNo(newOne.getTel());
        ipsSsuglInsertData.setCeoNameLoc(newOne.getPname());
        ipsSsuglInsertData.setZipCode(newOne.getZipcode());
        ipsSsuglInsertData.setAddressLoc(newOne.getAddr());
        ipsSsuglInsertData.setIndustryType(newOne.getJong());
        ipsSsuglInsertData.setBusinessType(newOne.getUptae());
        ipsSsuglInsertData.setCountry(newOne.getNationalCde());
        String delFlag = "Y";
        if ("Y".equals(newOne.getUseYno())) {
          delFlag = "N";
        }
        ipsSsuglInsertData.setDelFlag(delFlag);
      }
      partnerRegistMapper.insertIpsSsugl(ipsSsuglInsertData);
    }
  }

  /**
   * APPS.CD_CUSTOMER의 데이터 일부를 IPS.SSUPI에 복제.
   */
  private void insertToIpsSsupi(
      PartnerSaveData data,
      PartnerPK partnerPK,
      PartnerDetailResponse oldOne,
      PartnerDetailResponse newOne) {
    // 기존 데이터가 존재한다면 먼저 제거.
    partnerRegistMapper.deleteExistIpsSsupi(partnerPK);
    {
      IpsSsupiInsertData ipsSsupiInsertData = new IpsSsupiInsertData();
      if ("D".equals(data.getRowStatus())) {
        ipsSsupiInsertData.setCompanyCode(oldOne.getOfficeId());
        ipsSsupiInsertData.setSellerCode(oldOne.getCustno());
        ipsSsupiInsertData.setPlantCode(oldOne.getOrgId());
        ipsSsupiInsertData.setUserName(oldOne.getCharger());
        ipsSsupiInsertData.setPhoneNo(oldOne.getTel());
        ipsSsupiInsertData.setMobileNo(oldOne.getPhoneMobile1());
        ipsSsupiInsertData.setEmail(oldOne.getEmailId());
        ipsSsupiInsertData.setDelFlag("Y");
      } else {
        ipsSsupiInsertData.setCompanyCode(newOne.getOfficeId());
        ipsSsupiInsertData.setSellerCode(newOne.getCustno());
        ipsSsupiInsertData.setPlantCode(newOne.getOrgId());
        ipsSsupiInsertData.setUserName(newOne.getCharger());
        ipsSsupiInsertData.setPhoneNo(newOne.getTel());
        ipsSsupiInsertData.setMobileNo(newOne.getPhoneMobile1());
        ipsSsupiInsertData.setEmail(newOne.getEmailId());
        String delFlag = "Y";
        if ("Y".equals(newOne.getUseYno())) {
          delFlag = "N";
        }
        ipsSsupiInsertData.setDelFlag(delFlag);
      }
      partnerRegistMapper.insertIpsSsupi(ipsSsupiInsertData);
    }
  }
}
