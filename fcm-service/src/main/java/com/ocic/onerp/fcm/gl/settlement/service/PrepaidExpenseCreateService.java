/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseCreateService.java (fcm-service)
 * 설명        : 선급비용자료생성 서비스
 * 변경이력    :
 * - 2025.12.04 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.fcm.gl.settlement.dto.PrepaidExpenseCreateInvoiceLineData;
import com.ocic.onerp.fcm.gl.settlement.dto.request.PrepaidExpenseCreateSrchRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.request.PrepaidExpenseCreateSaveRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.response.PrepaidExpenseCreateListResponse;
import com.ocic.onerp.fcm.gl.settlement.mapper.PrepaidExpenseCreateMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PrepaidExpenseCreateService {

  private final PrepaidExpenseCreateMapper prepaidExpenseCreateMapper;

  /**
   * 선급비용자료생성 목록 조회
   * 
   * @param request 조회 요청
   * @return 선급비용자료생성 목록
   */
  @Transactional(readOnly = true)
  public List<PrepaidExpenseCreateListResponse> selectPrepaidExpenseCreateList(PrepaidExpenseCreateSrchRequest request) {
    if (request == null) {
      throw new IllegalArgumentException("조회 요청이 null입니다.");
    }
    return prepaidExpenseCreateMapper.selectPrepaidExpenseCreateList(request);
  }

  /**
   * 선급비용자료생성 신규자료검색
   * 
   * @param request 조회 요청
   * @return 선급비용자료생성 목록
   */
  @Transactional(readOnly = true)
  public List<PrepaidExpenseCreateListResponse> selectNewPrepaidExpenseCreateList(PrepaidExpenseCreateSrchRequest request) {
    if (request == null) {
      throw new IllegalArgumentException("조회 요청이 null입니다.");
    }
    return prepaidExpenseCreateMapper.selectNewPrepaidExpenseCreateList(request);
  }

  /**
   * 선급비용자료생성 저장 (통합)
   * 헤더와 상세를 저장하고 인보이스라인을 업데이트합니다.
   * rowStatus가 "C"인 경우만 처리합니다.
   * 
   * @param request 저장 요청
   */
  @Transactional
  public void savePrepaidExpenseCreate(PrepaidExpenseCreateSaveRequest request) {
    if (request == null) {
      throw new IllegalArgumentException("저장 요청이 null입니다.");
    }
    
    log.info("선급비용자료생성 저장 시작");
    
    // prepaid_exp 업데이트를 위한 invoiceLineId 수집
    Set<String> createInvoiceLineIds = new HashSet<>();
    
    // 헤더 저장 (rowStatus == "C"만 처리)
    if (request.getHeaderList() != null && !request.getHeaderList().isEmpty()) {
      for (var header : request.getHeaderList()) {
        if ("C".equals(header.getRowStatus())) {
          prepaidExpenseCreateMapper.insertPrepaidExpenseCreateHeader(header);
          // 자료 생성 시 prepaid_exp를 'Y'로 변경하기 위해 invoiceLineId 수집
          if (header.getInvoiceLineId() != null && !header.getInvoiceLineId().isEmpty()) {
            createInvoiceLineIds.add(header.getInvoiceLineId());
          }
        }
      }
    }
    
    // 상세 저장 (rowStatus == "C"만 처리)
    if (request.getDetailList() != null && !request.getDetailList().isEmpty()) {
      for (var detail : request.getDetailList()) {
        if ("C".equals(detail.getRowStatus())) {
          prepaidExpenseCreateMapper.insertPrepaidExpenseCreateDetail(detail);
          // 자료 생성 시 prepaid_exp를 'Y'로 변경하기 위해 invoiceLineId 수집
          if (detail.getInvoiceLineId() != null && !detail.getInvoiceLineId().isEmpty()) {
            createInvoiceLineIds.add(detail.getInvoiceLineId());
          }
        }
      }
    }
    
    // 자료 생성 시 prepaid_exp를 'Y'로 변경
    for (String invoiceLineId : createInvoiceLineIds) {
      PrepaidExpenseCreateInvoiceLineData invoiceLine = new PrepaidExpenseCreateInvoiceLineData();
      invoiceLine.setInvoiceLineId(invoiceLineId);
      invoiceLine.setPrepaidExp("Y");
      prepaidExpenseCreateMapper.updateInvoiceLinePrepaidExp(invoiceLine);
    }
    
    log.info("선급비용자료생성 저장 완료");
  }

  /**
   * 선급비용자료생성 삭제
   * 헤더와 상세를 삭제하고 인보이스라인을 업데이트합니다.
   * rowStatus가 "D"인 경우만 처리합니다.
   * 
   * @param request 삭제 요청
   */
  @Transactional
  public void deletePrepaidExpenseCreate(PrepaidExpenseCreateSaveRequest request) {
    if (request == null) {
      throw new IllegalArgumentException("삭제 요청이 null입니다.");
    }
    
    log.info("선급비용자료생성 삭제 시작");
    
    // prepaid_exp 업데이트를 위한 invoiceLineId 수집
    Set<String> deleteInvoiceLineIds = new HashSet<>();
    
    // 헤더 삭제 (rowStatus == "D"만 처리)
    if (request.getHeaderList() != null && !request.getHeaderList().isEmpty()) {
      for (var header : request.getHeaderList()) {
        if ("D".equals(header.getRowStatus())) {
          prepaidExpenseCreateMapper.deletePrepaidExpenseCreateHeader(header);
          // 자료 삭제 시 prepaid_exp를 'N'으로 변경하기 위해 invoiceLineId 수집
          if (header.getInvoiceLineId() != null && !header.getInvoiceLineId().isEmpty()) {
            deleteInvoiceLineIds.add(header.getInvoiceLineId());
          }
        }
      }
    }
    
    // 상세 삭제 (rowStatus == "D"만 처리)
    if (request.getDetailList() != null && !request.getDetailList().isEmpty()) {
      for (var detail : request.getDetailList()) {
        if ("D".equals(detail.getRowStatus())) {
          prepaidExpenseCreateMapper.deletePrepaidExpenseCreateDetail(detail);
          // 자료 삭제 시 prepaid_exp를 'N'으로 변경하기 위해 invoiceLineId 수집
          if (detail.getInvoiceLineId() != null && !detail.getInvoiceLineId().isEmpty()) {
            deleteInvoiceLineIds.add(detail.getInvoiceLineId());
          }
        }
      }
    }
    
    // 자료 삭제 시 prepaid_exp를 'N'으로 변경
    for (String invoiceLineId : deleteInvoiceLineIds) {
      PrepaidExpenseCreateInvoiceLineData invoiceLine = new PrepaidExpenseCreateInvoiceLineData();
      invoiceLine.setInvoiceLineId(invoiceLineId);
      invoiceLine.setPrepaidExp("N");
      prepaidExpenseCreateMapper.updateInvoiceLinePrepaidExp(invoiceLine);
    }
    
    log.info("선급비용자료생성 삭제 완료");
  }
}









