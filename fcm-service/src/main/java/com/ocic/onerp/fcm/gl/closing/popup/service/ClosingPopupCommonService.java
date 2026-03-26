/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosingPopupCommonService.java (fcm-service)
 * 설명        : 마감 팝업 공통 서비스
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.popup.service;

import org.springframework.stereotype.Service;

import com.ocic.onerp.fcm.gl.closing.popup.mapper.ClosingPopupCommonMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClosingPopupCommonService {

  private final ClosingPopupCommonMapper closingPopupCommonMapper;

  /**
   * P_ACCT_MTH_SLG2 프로시저를 Java로 변환 (공통 메서드)
   * 
   * 프로시저 로직:
   * 1. 기간번호(period_num) 조회
   * 2. 기존 acmthslg2 데이터 삭제
   * 3. 데이터 삽입
   *    - period_num = 0인 경우: 초기월도 - acmthslg2에서 이전 년도 데이터를 가져와 집계
   *    - 그 외: 일반월도 - acackslpd, acackslph에서 전표 데이터를 가져와 집계
   * 
   * @param rspnOfficeId 대표사업장 ID
   * @param officeId 사업장 ID
   * @param realYmF 실제연월 시작 (YYYYMM 형식)
   * @param realYmT 실제연월 종료 (YYYYMM 형식)
   * @param dvs DVS (부서 구분)
   * @param userId 사용자 ID
   * @param programId 프로그램 ID
   * @param terminalId 터미널 ID
   * @return 처리 결과 ("OK" 또는 에러 메시지)
   */
  public String processAcctMthSlg2(String rspnOfficeId, String officeId, String realYmF,
      String realYmT, String dvs, String userId, String programId, String terminalId) {
    try {
      log.info("processAcctMthSlg2 서비스 시작: rspnOfficeId={}, officeId={}, realYmF={}, realYmT={}, dvs={}", 
          rspnOfficeId, officeId, realYmF, realYmT, dvs);

      // 01. 기간번호(period_num) 조회
      // acct.gl_periods에서 real_year와 real_mth로 period_num 조회
      // 공통 Mapper 사용 (월마감, 연이월 모두 동일한 쿼리 사용)
      Integer periodNum = closingPopupCommonMapper.selectPeriodNum(rspnOfficeId, realYmF);
      
      // period_num이 null이면 -1로 설정
      if (periodNum == null) {
        periodNum = -1;
      }

      log.debug("기간번호 조회 결과: periodNum={}", periodNum);

      // 02. 기존 데이터 삭제
      // acmthslg2 테이블에서 year||mth가 realYmF와 realYmT 사이인 데이터 삭제
      closingPopupCommonMapper.deleteAcmthslg2(officeId, realYmF, realYmT, dvs);

      log.debug("기존 데이터 삭제 완료");

      // 03. 데이터 삽입
      if (periodNum == 0) {
        // 03-1. 초기월도 (period_num = 0)
        // acmthslg2에서 이전 년도(real_year - 1) 데이터를 가져와서
        // 현재 년도의 초기월도(period_num=0)로 집계하여 삽입
        // 재무상태표 계정만(bs_out_yn = 'Y') 년이월잔액으로 가져옴
        log.debug("초기월도 데이터 삽입 시작");
        closingPopupCommonMapper.insertAcmthslg2Period0(officeId, realYmF, dvs, userId, programId, terminalId);
        log.debug("초기월도 데이터 삽입 완료");
      } else {
        // 03-2. 일반월도 (period_num != 0)
        // acackslpd(전표상세), acackslph(전표헤더)에서 전표 데이터를 가져와서
        // 월별로 집계하여 삽입
        // 조건: blt_dept_ack_slp = 'MSD', exptn_tgt = 'Y', adjust_flag = 'N'
        log.debug("일반월도 데이터 삽입 시작");
        closingPopupCommonMapper.insertAcmthslg2Normal(officeId, realYmF, realYmT, dvs, userId, programId, terminalId);
        log.debug("일반월도 데이터 삽입 완료");
      }

      log.info("processAcctMthSlg2 서비스 완료: officeId={}", officeId);
      return "OK";
    } catch (Exception e) {
      log.error("processAcctMthSlg2 서비스 실패: officeId={}, realYmF={}, realYmT={}", officeId, realYmF, realYmT, e);
      return "[" + e.getClass().getSimpleName() + "] : " + e.getMessage();
    }
  }
}

