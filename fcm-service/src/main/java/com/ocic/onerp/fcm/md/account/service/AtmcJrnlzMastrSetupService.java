/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AtmcJrnlzMastrSetupService.java (fcm-service)
 * 설명        : 자동분개마스터셋업 서비스
 * 변경이력    :
 * - 2025.12.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.account.dto.request.AtmcJrnlzMastrSetupDetailData;
import com.ocic.onerp.fcm.md.account.dto.request.AtmcJrnlzMastrSetupHderData;
import com.ocic.onerp.fcm.md.account.dto.request.AtmcJrnlzMastrSetupHderPK;
import com.ocic.onerp.fcm.md.account.dto.request.AtmcJrnlzMastrSetupSaveRequest;
import com.ocic.onerp.fcm.md.account.dto.request.AtmcJrnlzMastrSetupSrchRequest;
import com.ocic.onerp.fcm.md.account.dto.response.AtmcJrnlzMastrSetupDetailListResponse;
import com.ocic.onerp.fcm.md.account.dto.response.AtmcJrnlzMastrSetupHderListResponse;
import com.ocic.onerp.fcm.md.account.mapper.AtmcJrnlzMastrSetupMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AtmcJrnlzMastrSetupService {

  private final AtmcJrnlzMastrSetupMapper atmcJrnlzMastrSetupMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 자동분개마스터셋업 헤더 목록 조회
   *
   * @return 자동분개마스터셋업 헤더 목록
   */
  @Transactional(readOnly = true)
  public List<AtmcJrnlzMastrSetupHderListResponse> selectAtmcJrnlzMastrSetupHderList() {
    return atmcJrnlzMastrSetupMapper.selectAtmcJrnlzMastrSetupHderList();
  }

  /**
   * 자동분개마스터셋업 상세 목록 조회
   * 
   * @param request 조회 요청
   * @return 자동분개마스터셋업 상세 목록
   */
  @Transactional(readOnly = true)
  public List<AtmcJrnlzMastrSetupDetailListResponse> selectAtmcJrnlzMastrSetupDetailList(
      AtmcJrnlzMastrSetupSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return atmcJrnlzMastrSetupMapper.selectAtmcJrnlzMastrSetupDetailList(request);
  }

  /**
   * 자동분개마스터셋업 저장
   * 
   * @param request 저장 요청
   */
  @Transactional
  public void saveAtmcJrnlzMastrSetup(
      HttpServletRequest httpServletRequest,
      AtmcJrnlzMastrSetupSaveRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    /*
      데이터의 무결성(아래 기술)을 보장하기 위해 작업 순서가 지켜져야 한다.
      - 헤더가 없는 곳에 상세가 존재해서는 안 됨.
      - 헤더가 이동(PK가 변경)할 때 연결되어있던 상세들도 함께 이동(PK 변경)해야 한다.
      - 헤더가 이동할 때 목적지 헤더는 없어야 하며, 목적지에 상세들도 없어야 한다.
      - 헤더가 삭제될 때 연결되어있던 상세들도 함께 삭제되어야 한다.
      - 헤더를 생성할 때 목적지 헤더는 없어야 하며, 목적지에 상세들도 없어야 한다.
      - 상세가 이동(PK 변경)할 때, 목적지 헤더가 존재해야 한다.

      요청은 삭제의 경우에는 따로 들어오겠지만, 서버는 가능한 무결성을 검증하고 보장한다.

      1. 가장 먼저 [헤더 삭제]를 수행한다. 삭제될 키로 이동하거나 생성될 헤더가 있을 수 있음.
        1-1. 연결되어 있던 상세들도 함께 삭제한다.
      2. [상세 삭제]를 수행한다. 삭제될 키로 이동하거나 생성될 상세가 있을 수 있음.
      3. [헤더 수정]을 수행한다. 이동하는 헤더가 있을 수 있고, 비워진 키로 이동하거나 생성될 헤더가 있을 수 있음.
        3-1. (이동의 경우) 이동 목적지 헤더가 있는지 확인하고, 있다면 예외를 발생시킨다.
        3-2. (이동의 경우) 이동 목적지에 헤더가 없는데도 잔존 상세가 남아있다면 예외를 발생시킨다.
        3-3. (이동의 경우) 서로 바꾸는 경우처럼 충돌이 나는 요청은 항상 검증에 실패하며, 그러한 요청은 따로 수행하도록 한다.
        3-4. (이동의 경우) 연결되어 있던 상세들도 함께 이동한다.
        3-5. (이동의 경우) 연결되어 있던 상세들의 변경사항(수정요청)도 있을 수 있으므로, 이동전후 키를 기록해둔다.
      4. [헤더 생성]을 수행한다.
        4-1. 여기서는 생성될 목적지에 잔존하는 상세가 있는지 검증하지 않는다.
              원래라면 해야하지만, 이미 DB에 잔존하는 상세가 있어 무결성이 보장되지 않으므로(주석 맨 아래 쿼리문 참고),
              항상 수행할 수 없는 요청 대신
              어떠한 이유로든 해당 헤더가 필요하다면
              별개의 요청으로 헤더만 생성하고 연결된 잔존 상세들을 스스로 정리 후
              다른 요청들을 수행하든 헤더를 지우든 할 수 있도록 둔다.
      5. [상세 수정]을 수행한다.
        5-1. 위에서 헤더 수정시 이미 이동된 항목이라면(기록해 둔 이동전후 키 매치) ori키들(WHERE target)을 변경 후 키로 바꾸어 매치한다.
        5-2. (헤더가 이동했던 경우) 요청에서 이미 변경지로 이동한 결과로 들어와서 키들의 변함이 없거나(ori == new),
              아예 다른 곳으로 이동할 것임.
        5-3. (이동의 경우) 이동 목적지에 헤더가 없으면 예외를 발생시킨다.
        5-4. (헤더가 이동했던 경우) 만약 요청에서 기존 키로 복귀하는 잘못된 입력인데
              하필 기존 키로 다른 헤더가 이동되거나 만들어졌다면 5-3에서 검증할 수 없다.
              요청에서는 헤더 이동이 포함된 경우 상세 이동을 금지(다른 항목만 변경 가능)하거나 요청을 매우 잘 해야 한다.
      6. [상세 생성]을 수행한다.
        6-1. 목적지에 헤더가 없으면 예외를 발생시킨다. 위에서 헤더는 모두 작업이 완료되었으므로 존재해야만 한다.


      하지만 이미 DB에는 헤더가 없이 상세만 존재하는 데이터들이 남아있다...

      SELECT Detail.*
        FROM AUTO_ACCOUNTING Detail
      LEFT JOIN AUTO_ACCOUNTING_MST Header
        ON Detail.APPL_NAME = Header.APPL_NAME
          AND Detail.ACCOUNTING_TYPE = Header.ACCOUNTING_TYPE
          AND Detail.GL_ITEM = Header.GL_ITEM
      WHERE Header.APPL_NAME IS NULL;

      잔존하는 상세들 때문에 요청이 거부된다면,
      단일 요청으로 [헤더 생성]만 한 후, 잔존 상세들을 정리하고 다른 요청들을 이어서 수행하면 된다.
     */

    // 작업 순서를 지키기 위해 들어온 요청에서 작업별로 따로 데이터를 담음.
    int headerListSize = 0;
    if (request.getHeaderList() != null) {
      headerListSize = request.getHeaderList().size();
    }
    int detailListSize = 0;
    if (request.getDetailList() != null) {
      detailListSize = request.getDetailList().size();
    }
    ArrayList<AtmcJrnlzMastrSetupHderData> deleteHderList = new ArrayList<>(headerListSize);
    ArrayList<AtmcJrnlzMastrSetupHderData> updateHderList = new ArrayList<>(headerListSize);
    ArrayList<AtmcJrnlzMastrSetupHderData> createHderList = new ArrayList<>(headerListSize);
    ArrayList<AtmcJrnlzMastrSetupDetailData> deleteDetailList = new ArrayList<>(detailListSize);
    ArrayList<AtmcJrnlzMastrSetupDetailData> updateDetailList = new ArrayList<>(detailListSize);
    ArrayList<AtmcJrnlzMastrSetupDetailData> createDetailList = new ArrayList<>(detailListSize);
    // 이동한 헤더가 있다면 기록해 둠
    HashMap<AtmcJrnlzMastrSetupHderPK, AtmcJrnlzMastrSetupHderPK> movedHderPKMap = new HashMap<>();

    // 요청의 헤더 데이터 목록에서 작업 종류별로 구분
    if (request.getHeaderList() != null && !request.getHeaderList().isEmpty()) {
      for (AtmcJrnlzMastrSetupHderData header : request.getHeaderList()) {
        header.setLastUpdatedBy(currentUser);
        header.setTerminalId(publicIp);
        validateHderData(header);

        if ("C".equals(header.getRowStatus())) {
          createHderList.add(header);
        } else if ("U".equals(header.getRowStatus())) {
          updateHderList.add(header);
        } else if ("D".equals(header.getRowStatus())) {
          deleteHderList.add(header);
        }
      }
    }

    // 요청의 상세 데이터 목록에서 작업 종류별로 구분
    if (request.getDetailList() != null && !request.getDetailList().isEmpty()) {
      for (AtmcJrnlzMastrSetupDetailData detail : request.getDetailList()) {
        detail.setLastUpdatedBy(currentUser);
        detail.setTerminalId(publicIp);
        validateDetailData(detail);

        if ("C".equals(detail.getRowStatus())) {
          createDetailList.add(detail);
        } else if ("U".equals(detail.getRowStatus())) {
          updateDetailList.add(detail);
        } else if ("D".equals(detail.getRowStatus())) {
          deleteDetailList.add(detail);
        }
      }
    }

    // 헤더 삭제: 삭제를 가장 먼저 해야 수정 및 생성될 헤더가 비워진 키로 들어올 수 있음.
    for (AtmcJrnlzMastrSetupHderData header : deleteHderList) {
      atmcJrnlzMastrSetupMapper.deleteAtmcJrnlzMastrSetupHder(header);
      // 헤더 삭제 시 관련 상세도 모두 삭제
      atmcJrnlzMastrSetupMapper.deleteAllAtmcJrnlzMastrSetupDetail(header);
    }
    // 상세 삭제
    for (AtmcJrnlzMastrSetupDetailData detail : deleteDetailList) {
      atmcJrnlzMastrSetupMapper.deleteAtmcJrnlzMastrSetupDetail(detail);
    }

    // 헤더 수정: 생성 전에 수정을 해야 이후 생성 헤더가 비워진 키로 들어올 수 있음.
    for (AtmcJrnlzMastrSetupHderData header : updateHderList) {
      /*
        헤더의 키가 변경되는(이동하는) 것이라면 기록해 둠
       */
      AtmcJrnlzMastrSetupHderPK originPK = new AtmcJrnlzMastrSetupHderPK(
          header.getOriApplName(), header.getOriAccountingType(), header.getOriGlItem());
      AtmcJrnlzMastrSetupHderPK newPK = new AtmcJrnlzMastrSetupHderPK(
          header.getApplName(), header.getAccountingType(), header.getGlItem());
      boolean isMoving = !originPK.equals(newPK);
      if (isMoving) {
        movedHderPKMap.put(originPK, newPK);
        {
          /*
            PK 요소를 UPDATE 할 수 있으므로, 미리 존재하는지 확인.
            존재하면 UPDATE는 0건 수행되지만 예외가 발생하지 않아 성공으로 오해할 수 있고,
            헤더가 변경되지 않았는데 상세들만 옮겨가는 상황을 미리 방지.
          */
          Integer countExist = atmcJrnlzMastrSetupMapper.selectCountAtmcJrnlzMastrSetupHder(header);
          if (countExist != null && countExist > 0) {
            throw new OnerpBizException(ErrorCode.DUPLICATE_ENTRY);
          }
        }
        {
          /*
            변경지의 잔존 상세가 남아있는지 확인.
            위에서 헤더의 변경지가 없는 것을 확인했는데, 상세가 남아있다면 해당 데이터들이 이후에 뒤섞여버림.
            헤더가 없는데 상세만 존재하는 상황은 없어야할 일이고, 무결성 확립을 DB 관리자가 작업해야 함.
          */
          Integer countExist = atmcJrnlzMastrSetupMapper.selectCountAtmcJrnlzMastrSetupDetailOfDestination(header);
          if (countExist != null && countExist > 0) {
            throw new OnerpBizException(ErrorCode.DUPLICATE_ENTRY);
          }
        }
      }
      // 헤더 수정
      atmcJrnlzMastrSetupMapper.updateAtmcJrnlzMastrSetupHder(header);
      // 헤더가 이동한 것이면 연결되어 있던 상세들도 함께 이동
      if (isMoving) {
        atmcJrnlzMastrSetupMapper.moveConnectedAtmcJrnlzMastrSetupDetail(header);
      }
    }

    // 헤더 생성
    for (AtmcJrnlzMastrSetupHderData header : createHderList) {
      /*
        새로 생성할 헤더의 잔존 상세가 남아있는지 확인해야 하나,
        DB에 이미 그러한 상세들이 있으므로,
        해당 상세들을 정리할 수 있게 헤더 생성에서는 검증하지 않음.
        독립 요청으로 해당 헤더만 생성하고 잔존된 상세들이 연결되면 해당 상세들을 처리하면 됨.
        그 전에는 무결성 검증으로 잔존 상세 때문에 요청들이 실패할 수 있음.
       */
      // 헤더 생성
      atmcJrnlzMastrSetupMapper.insertAtmcJrnlzMastrSetupHder(header);
    }

    // 상세 수정
    for (AtmcJrnlzMastrSetupDetailData detail : updateDetailList) {
      /*
        위에서 헤더가 이동했을 때 상세들을 함께 이미 옮겨주었음.
        요청 들어올 당시의 ori키들을 updateHderPKMap를 참고하여 바뀐 키들로 바꿔서 식별.
       */
      AtmcJrnlzMastrSetupHderPK oriPK = new AtmcJrnlzMastrSetupHderPK(
          detail.getOriApplName(), detail.getOriAccountingType(), detail.getOriGlItem());
      if (movedHderPKMap.containsKey(oriPK)) {
        AtmcJrnlzMastrSetupHderPK newPK = movedHderPKMap.get(oriPK);
        detail.setOriApplName(newPK.getApplName());
        detail.setOriAccountingType(newPK.getAccountingType());
        detail.setOriGlItem(newPK.getGlItem());
      }
      {
        /*
          목적지의 헤더가 존재하지 않는다면 이동해서는 안 됨.
          이미 위에서 헤더는 모두 UPDATE/INSERT가 완료되었으므로,
          상세의 변경 목적지 헤더는 존재해야 함.
         */
        Integer countExist = atmcJrnlzMastrSetupMapper.selectCountAtmcJrnlzMastrSetupHderByDetail(detail);
        if (countExist == null || countExist == 0) {
          throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
        }
      }
      {
        /*
          PK 요소를 UPDATE 할 수 있으므로, 미리 존재하는지 확인.
          존재하면 UPDATE는 0건 수행되지만 예외가 발생하지 않아 성공으로 오해할 수 있음.
         */
        Integer countExist = atmcJrnlzMastrSetupMapper.selectCountAtmcJrnlzMastrSetupDetail(detail);
        if (countExist != null && countExist > 0) {
          throw new OnerpBizException(ErrorCode.DUPLICATE_ENTRY);
        }
      }
      // 상세 수정
      atmcJrnlzMastrSetupMapper.updateAtmcJrnlzMastrSetupDetail(detail);
    }

    // 상세 생성
    for (AtmcJrnlzMastrSetupDetailData detail : createDetailList) {
      {
        /*
          목적지의 헤더가 존재하지 않는다면 생성해서는 안 됨.
          이미 위에서 헤더는 모두 UPDATE/INSERT가 완료되었으므로,
          상세의 생성 목적지 헤더는 존재해야 함.
         */
        Integer countExist = atmcJrnlzMastrSetupMapper.selectCountAtmcJrnlzMastrSetupHderByDetail(detail);
        if (countExist == null || countExist == 0) {
          throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
        }
      }
      // 상세 생성
      atmcJrnlzMastrSetupMapper.insertAtmcJrnlzMastrSetupDetail(detail);
    }

    return;
  }

  private void validateHderData(AtmcJrnlzMastrSetupHderData header) {
    if ("C".equals(header.getRowStatus())) {
      if (header.getApplName() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"headerList[].applName"});
      }
      if (header.getAccountingType() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"headerList[].accountingType"});
      }
      if (header.getGlItem() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"headerList[].glItem"});
      }
    } else if  ("U".equals(header.getRowStatus())) {
      if (header.getOriApplName() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"headerList[].oriApplName"});
      }
      if (header.getOriAccountingType() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"headerList[].oriAccountingType"});
      }
      if (header.getOriGlItem() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"headerList[].oriGlItem"});
      }
      if (header.getApplName() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"headerList[].applName"});
      }
      if (header.getAccountingType() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"headerList[].accountingType"});
      }
      if (header.getGlItem() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"headerList[].glItem"});
      }
    } else if  ("D".equals(header.getRowStatus())) {
      if (header.getOriApplName() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"headerList[].oriApplName"});
      }
      if (header.getOriAccountingType() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"headerList[].oriAccountingType"});
      }
      if (header.getOriGlItem() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"headerList[].oriGlItem"});
      }
    }
  }

  private void validateDetailData(AtmcJrnlzMastrSetupDetailData detail) {
    if ("C".equals(detail.getRowStatus())) {
      if (detail.getApplName() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].applName"});
      }
      if (detail.getAccountingType() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].accountingType"});
      }
      if (detail.getGlItem() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].glItem"});
      }
      if (detail.getGlClass() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].glClass"});
      }
    } else if  ("U".equals(detail.getRowStatus())) {
      if (detail.getOriApplName() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].oriApplName"});
      }
      if (detail.getOriAccountingType() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].oriAccountingType"});
      }
      if (detail.getOriGlItem() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].oriGlItem"});
      }
      if (detail.getOriGlClass() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].oriGlClass"});
      }
      if (detail.getApplName() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].applName"});
      }
      if (detail.getAccountingType() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].accountingType"});
      }
      if (detail.getGlItem() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].glItem"});
      }
      if (detail.getGlClass() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].glClass"});
      }
    } else if  ("D".equals(detail.getRowStatus())) {
      if (detail.getOriApplName() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].oriApplName"});
      }
      if (detail.getOriAccountingType() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].oriAccountingType"});
      }
      if (detail.getOriGlItem() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].oriGlItem"});
      }
      if (detail.getOriGlClass() == null) {
        throw new OnerpBizException("MSG_CM_2482", new Object[] {"detailList[].oriGlClass"});
      }
    }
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


