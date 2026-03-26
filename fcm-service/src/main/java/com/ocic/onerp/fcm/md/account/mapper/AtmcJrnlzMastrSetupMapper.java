/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AtmcJrnlzMastrSetupMapper.java (fcm-service)
 * 설명        : 자동분개마스터셋업 Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.mapper;

import com.ocic.onerp.fcm.md.account.dto.request.AtmcJrnlzMastrSetupDetailData;
import com.ocic.onerp.fcm.md.account.dto.request.AtmcJrnlzMastrSetupHderData;
import com.ocic.onerp.fcm.md.account.dto.request.AtmcJrnlzMastrSetupSrchRequest;
import com.ocic.onerp.fcm.md.account.dto.response.AtmcJrnlzMastrSetupDetailListResponse;
import com.ocic.onerp.fcm.md.account.dto.response.AtmcJrnlzMastrSetupHderListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AtmcJrnlzMastrSetupMapper {
  
  /**
   * 자동분개마스터셋업 헤더 목록 조회
   *
   * @return 자동분개마스터셋업 헤더 목록
   */
  List<AtmcJrnlzMastrSetupHderListResponse> selectAtmcJrnlzMastrSetupHderList();
  
  /**
   * 자동분개마스터셋업 상세 목록 조회
   * 
   * @param request 조회 요청
   * @return 자동분개마스터셋업 상세 목록
   */
  List<AtmcJrnlzMastrSetupDetailListResponse> selectAtmcJrnlzMastrSetupDetailList(AtmcJrnlzMastrSetupSrchRequest request);
  
  /**
   * 자동분개마스터셋업 헤더 추가
   * 
   * @param header 헤더 데이터
   */
  void insertAtmcJrnlzMastrSetupHder(AtmcJrnlzMastrSetupHderData header);

  /**
   * 자동분개마스터셋업 헤더 UPDATE 전 미리 중복되는 항목 있는지 확인
   * @param header 헤더 데이터
   * @return 기존에 존재하는 중복되는 헤더 수
   */
  Integer selectCountAtmcJrnlzMastrSetupHder(AtmcJrnlzMastrSetupHderData header);
  
  /**
   * 자동분개마스터셋업 헤더 수정
   * 
   * @param header 헤더 데이터
   */
  void updateAtmcJrnlzMastrSetupHder(AtmcJrnlzMastrSetupHderData header);
  
  /**
   * 자동분개마스터셋업 헤더 삭제
   * 
   * @param header 헤더 데이터
   */
  void deleteAtmcJrnlzMastrSetupHder(AtmcJrnlzMastrSetupHderData header);
  
  /**
   * 자동분개마스터셋업 상세 추가
   * 
   * @param detail 상세 데이터
   */
  void insertAtmcJrnlzMastrSetupDetail(AtmcJrnlzMastrSetupDetailData detail);

  /**
   * 자동분개마스터셋업 상세 UPDATE 전 미리 중복되는 항목 있는지 확인
   * @param header 상세 데이터
   * @return 기존에 존재하는 중복되는 상세 수
   */
  Integer selectCountAtmcJrnlzMastrSetupDetail(AtmcJrnlzMastrSetupDetailData header);
  
  /**
   * 자동분개마스터셋업 상세 수정
   * 
   * @param detail 상세 데이터
   */
  void updateAtmcJrnlzMastrSetupDetail(AtmcJrnlzMastrSetupDetailData detail);
  
  /**
   * 자동분개마스터셋업 상세 삭제
   * 
   * @param detail 상세 데이터
   */
  void deleteAtmcJrnlzMastrSetupDetail(AtmcJrnlzMastrSetupDetailData detail);
  
  /**
   * 자동분개마스터셋업 상세 전체 삭제
   * 
   * @param header 헤더 데이터
   */
  void deleteAllAtmcJrnlzMastrSetupDetail(AtmcJrnlzMastrSetupHderData header);

  /**
   * 자동분개마스터셋업 헤더 UPDATE 전 미리 목적지의 상세가 잔존하는지 확인
   * @param header 헤더 데이터
   * @return 목적지에 잔존하는 상세 수
   */
  Integer selectCountAtmcJrnlzMastrSetupDetailOfDestination(AtmcJrnlzMastrSetupHderData header);

  /**
   * 자동분개마스터셋업 헤더와 연결된 상세 전체 이동
   * @param header 헤더 데이터
   */
  void moveConnectedAtmcJrnlzMastrSetupDetail(AtmcJrnlzMastrSetupHderData header);

  /**
   * 자동분개마스터셋업 상세 INSERT/UPDATE 전 미리 목적지의 헤더가 잔존하는지 확인
   * @param detail 상세 데이터
   * @return 목적지에 존재하는 헤더 수
   */
  Integer selectCountAtmcJrnlzMastrSetupHderByDetail(AtmcJrnlzMastrSetupDetailData detail);
}


