/*
 * 프로젝트 명  : ONERP
 * 파일 명     : GlInterfaceService.java (fcm-service)
 * 설명        : GL 인터페이스 공통 서비스
 * 변경이력    :
 * - 2025.12.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.intrfc.service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.fcm.gl.intrfc.mapper.GlInterfaceMapper;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceDeleteRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceImportRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.response.GlInterfaceResultResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class GlInterfaceService {

  private final GlInterfaceMapper glInterfaceMapper;

  /**
   * GL 인터페이스 임포트
   * GL_INTERFACE_PKG.GL_IMPORT 프로시저를 Java로 변환
   * 
   * @param jobId      작업ID
   * @param delIfTable 인터페이스 테이블 삭제 여부
   * @param commit     커밋 여부
   * @return 처리 결과 (전표헤더ID 포함)
   */
  @Transactional
  public GlInterfaceResultResponse importGlInterface(GlInterfaceImportRequest request) {
    GlInterfaceResultResponse response = new GlInterfaceResultResponse();

    try {
      String jobId = request.getJobId();
      String delIfTable = request.getDelIfTable();
      String commit = request.getCommit();

      log.info("GL 인터페이스 임포트 시작: jobId={}", jobId);

      // GL_INTERFACE 헤더 조회 및 검증
      List<Map<String, Object>> headerList = new ArrayList<>();
      Map<String, Object> header = glInterfaceMapper.selectGlInterfaceHeader(jobId);
      if (header == null) {
        response.setPResult("E");
        response.setPErrbuff("JOB_ID(" + jobId + ") There is not existed interface data");
        return response;
      }
      headerList.add(header);

      // 헤더가 2개 이상인지 확인 (프로시저에서는 FETCH를 두 번 수행)
      // 실제로는 쿼리 결과가 1개인지 확인해야 함

      // 상태 업데이트: N -> G
      glInterfaceMapper.updateGlInterfaceStatus(jobId, "N", "G");

      // 검증 로직 (JRNL_IMPORT_VALIDATION)
      // GL_INTERFACE_PKG.JRNL_IMPORT_VALIDATION 프로시저를 Java로 변환
      // 전표 데이터의 무결성을 검증합니다.

      // 1. 차변/대변 금액 일치 검증
      // 전표의 차변(Debit) 합계와 대변(Credit) 합계가 일치하는지 확인
      // 회계 원칙상 차변과 대변은 반드시 일치해야 합니다.
      Map<String, Object> amountSum = glInterfaceMapper.selectGlInterfaceAmountSum(jobId);
      BigDecimal amountDr = (BigDecimal) amountSum.get("amountDr");
      BigDecimal amountCr = (BigDecimal) amountSum.get("amountCr");

      // null 값 처리
      if (amountDr == null) {
        amountDr = BigDecimal.ZERO;
      }
      if (amountCr == null) {
        amountCr = BigDecimal.ZERO;
      }

      // 차변과 대변 금액이 일치하지 않으면 오류 반환
      if (amountDr.compareTo(amountCr) != 0) {
        response.setPResult("E");
        response.setPErrbuff("Error of slip data : There is a different between Debit and Credit");
        // 검증 실패 시 상태 롤백: G -> N
        glInterfaceMapper.updateGlInterfaceStatus(jobId, "G", "N");
        return response;
      }

      // 2. 계정코드 유효성 검증
      // 각 전표 라인의 계정코드가 존재하고 활성화되어 있는지 확인
      // ACACCCDE 테이블에서 ACT_ACC_YN = 'Y'인 계정코드만 사용 가능합니다.
      List<Map<String, Object>> detailListForValidation = glInterfaceMapper.selectGlInterfaceDetail(jobId);
      for (Map<String, Object> detail : detailListForValidation) {
        String accCode = (String) detail.get("dAccountCode");
        if (accCode != null) {
          // 계정코드가 존재하고 활성화되어 있는지 확인
          int activeCount = glInterfaceMapper.countActiveAccountCode(accCode);
          if (activeCount == 0) {
            response.setPResult("E");
            response.setPErrbuff("Account code (" + accCode + ") Error(not existed)");
            // 검증 실패 시 상태 롤백: G -> N
            glInterfaceMapper.updateGlInterfaceStatus(jobId, "G", "N");
            return response;
          }
        }
      }

      // 전표 헤더 ID 생성
      Long slpHeaderId = glInterfaceMapper.getNextSlipHeaderId();

      // 전표 일련번호 조회
      String bltDate = formatDate((Date) header.get("hBltDateAckSlp"));
      Integer serAckSlp = glInterfaceMapper.getGlSlipNextSer(bltDate);

      // 전표 헤더 데이터 준비
      Map<String, Object> slipHeader = new HashMap<>();
      slipHeader.put("slpHeaderId", slpHeaderId);
      slipHeader.put("bltOfficeId", header.get("hBltOfficeId"));
      slipHeader.put("bltDeptAckSlp", header.get("hBltDeptAckSlp"));
      slipHeader.put("bltDateAckSlp", bltDate);
      slipHeader.put("serAckSlp", serAckSlp);
      slipHeader.put("makeDept", header.get("hMakeDept"));
      slipHeader.put("slipType", header.get("hSlipType"));
      slipHeader.put("exptnTgt", glInterfaceMapper.getAutoPostYn(
          (String) header.get("hBltOfficeId"),
          (String) header.get("hSlipSrc")));
      slipHeader.put("slipExptnSrc", header.get("hSlipSrc"));
      slipHeader.put("orgId", header.get("hOrgId") != null ? header.get("hOrgId") : header.get("hDvs"));
      slipHeader.put("sourceTable", header.get("hSourceTable"));
      slipHeader.put("keyFieldNames", header.get("hKeyFieldNames"));
      slipHeader.put("keyDataType", header.get("hKeyDataType"));
      slipHeader.put("keyValue", header.get("hKeyValue"));
      slipHeader.put("reference1", header.get("hReference1"));
      slipHeader.put("reference2", header.get("hReference2"));
      slipHeader.put("reference3", header.get("hReference3"));
      slipHeader.put("reference4", header.get("hReference4"));
      slipHeader.put("reference5", header.get("hReference5"));
      slipHeader.put("reference6", header.get("hReference6"));
      slipHeader.put("reference7", header.get("hReference7"));
      slipHeader.put("reference8", header.get("hReference8"));
      slipHeader.put("reference9", header.get("hReference9"));
      slipHeader.put("reference10", header.get("hReference10"));
      slipHeader.put("docId", header.get("hReference10"));
      slipHeader.put("curUnit", header.get("hCurrUnit"));
      slipHeader.put("dvs", header.get("hDvs") != null ? header.get("hDvs") : header.get("hOrgId"));
      slipHeader.put("description", header.get("hDescription"));

      // 전표 헤더 합계 계산
      List<Map<String, Object>> detailList = glInterfaceMapper.selectGlInterfaceDetail(jobId);
      BigDecimal sumTotAmt = BigDecimal.ZERO;
      int crDbCnt = 0;
      String userId = null;

      for (Map<String, Object> detail : detailList) {
        if (userId == null) {
          userId = (String) detail.get("userId");
        }
        String drCrType = (String) detail.get("dDrCrType");
        BigDecimal amount = (BigDecimal) detail.get("dAmount");
        if ("D".equals(drCrType)) {
          sumTotAmt = sumTotAmt.add(amount);
        }
        crDbCnt++;
      }

      slipHeader.put("userId", userId);
      slipHeader.put("sumTotAmt", sumTotAmt);
      slipHeader.put("crDbCnt", crDbCnt);
      slipHeader.put("createdBy", userId);
      slipHeader.put("lastUpdatedBy", userId);
      slipHeader.put("programId", header.get("PROGRAM_ID"));
      slipHeader.put("terminalId", header.get("TERMINAL_ID"));

      // 전표 헤더 삽입
      glInterfaceMapper.insertSlipHeader(slipHeader);

      // 전표 상세 삽입
      int seqAckSlp = 0;
      for (Map<String, Object> detail : detailList) {
        seqAckSlp++;

        // 계정코드 정보 조회
        Map<String, Object> accInfo = glInterfaceMapper.selectAccountCode(
            (String) header.get("hBltOfficeId"),
            (String) detail.get("dAccountCode"));

        Map<String, Object> slipDetail = new HashMap<>();
        slipDetail.put("slpHeaderId", slpHeaderId);
        slipDetail.put("bltOfficeId", header.get("hBltOfficeId"));
        slipDetail.put("bltDeptAckSlp", header.get("hBltDeptAckSlp"));
        slipDetail.put("bltDateAckSlp", bltDate);
        slipDetail.put("serAckSlp", serAckSlp);
        slipDetail.put("seqAckSlp", seqAckSlp);
        slipDetail.put("drCrType", detail.get("dDrCrType"));
        slipDetail.put("makeDept", header.get("hMakeDept"));
        slipDetail.put("slipType", header.get("hSlipType"));
        slipDetail.put("accCode", detail.get("dAccountCode"));
        slipDetail.put("bdgtCode", detail.get("dBudgetCode"));
        slipDetail.put("occurAmt", detail.get("dAmount"));
        slipDetail.put("rem", detail.get("dDescription"));
        slipDetail.put("dvs", detail.get("dDvs"));
        slipDetail.put("pssnDept", detail.get("dPssnDept"));
        slipDetail.put("exptnTgt", "N");
        slipDetail.put("slipExptnSrc", header.get("hSlipSrc"));

        if (accInfo != null) {
          slipDetail.put("accMgmtNbr1Type", accInfo.get("accMgmtNbr1Type"));
          slipDetail.put("accMgmtNbr1", detail.get("dAccMgmtNbr1"));
          slipDetail.put("accMgmtNbr2Type", accInfo.get("accMgmtNbr2Type"));
          slipDetail.put("accMgmtNbr2", detail.get("dAccMgmtNbr2"));
        }

        slipDetail.put("accMgmtNbr3Type", null);
        slipDetail.put("accMgmtNbr3", detail.get("dAccMgmtNbr3"));
        slipDetail.put("taxType", detail.get("dTaxType"));
        slipDetail.put("finGdsGrpCode", detail.get("dFinGdsGrpCde"));
        slipDetail.put("costCode", detail.get("dCstCde"));
        slipDetail.put("occurDate", formatDate((Date) detail.get("dOccurDate")));
        slipDetail.put("maturDate",
            detail.get("dMaturDate") != null ? formatDate((Date) detail.get("dMaturDate")) : null);
        slipDetail.put("unit", detail.get("dUnit"));
        slipDetail.put("exchgRate", detail.get("dExchgRate"));
        slipDetail.put("accRelAmt", detail.get("dAccRelAmt"));
        slipDetail.put("curr", detail.get("dCurr"));
        slipDetail.put("occurAmtFr", detail.get("dAmountFr"));
        slipDetail.put("exRateType", detail.get("dExRateType"));
        slipDetail.put("orgId", detail.get("dOrgId"));
        slipDetail.put("userId", userId);
        slipDetail.put("createdBy", userId);
        slipDetail.put("lastUpdatedBy", userId);
        slipDetail.put("programId", header.get("programId"));
        slipDetail.put("terminalId", header.get("terminalId"));

        glInterfaceMapper.insertSlipDetail(slipDetail);
      }

      // 상태 업데이트: G -> D
      glInterfaceMapper.updateGlInterfaceStatus(jobId, "G", "D");

      // 인터페이스 테이블 삭제 (옵션)
      if ("Y".equals(delIfTable)) {
        glInterfaceMapper.deleteGlInterface(jobId);
      }

      response.setPResult("S");
      response.setPErrbuff(null);
      response.setSlpHeaderId(slpHeaderId);
      log.info("GL 인터페이스 임포트 완료: jobId={}, slpHeaderId={}", jobId, slpHeaderId);

    } catch (Exception e) {
      log.error("GL 인터페이스 임포트 실패", e);
      response.setPResult("E");
      response.setPErrbuff(e.getMessage());
    }

    return response;
  }

  /**
   * GL 전표 삭제
   * GL_INTERFACE_PKG.DELETE_GL_JOURNAL 프로시저를 Java로 변환
   * 
   * @param slipHeaderId 전표헤더ID
   * @param commit       커밋 여부
   * @return 처리 결과
   */
  @Transactional
  public GlInterfaceResultResponse deleteGlJournal(GlInterfaceDeleteRequest request) {
    GlInterfaceResultResponse response = new GlInterfaceResultResponse();

    try {
      Long slipHeaderId = request.getSlpHeaderId();
      String commit = request.getCommit();

      log.info("GL 전표 삭제 시작: slipHeaderId={}", slipHeaderId);

      // 전표 헤더 존재 여부 확인
      int chkCnt = glInterfaceMapper.countSlipHeader(slipHeaderId);
      if (chkCnt == 0) {
        response.setPResult("E");
        response.setPErrbuff("There is no slip header\nHeader ID = " + slipHeaderId);
        return response;
      }

      // 전기 여부 확인
      int postedCnt = glInterfaceMapper.countPostedSlip(slipHeaderId);
      if (postedCnt > 0) {
        response.setPResult("E");
        response.setPErrbuff("이미 전기된 전표입니다.");
        return response;
      }

      // 전표 상세 삭제
      glInterfaceMapper.deleteSlipDetail(slipHeaderId);

      // 전표 헤더 삭제
      glInterfaceMapper.deleteSlipHeader(slipHeaderId);

      response.setPResult("S");
      response.setPErrbuff(null);
      log.info("GL 전표 삭제 완료: slipHeaderId={}", slipHeaderId);

    } catch (Exception e) {
      log.error("GL 전표 삭제 실패", e);
      response.setPResult("E");
      response.setPErrbuff(e.getMessage());
    }

    return response;
  }

  /**
   * Date를 yyyyMMdd 형식 문자열로 변환
   */
  private String formatDate(Date date) {
    if (date == null) {
      return null;
    }
    SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
    return sdf.format(date);
  }
}
