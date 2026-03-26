/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentBatchApprovalMapper.java (fcm-service)
 * 설명        : 지급처리일괄결재 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.10 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.mapper;

import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentBatchApprovalDetailSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentBatchApprovalHeaderSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentBatchApprovalDetailListResponse;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentBatchApprovalHeaderListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PaymentBatchApprovalMapper {

  /**
   * 지급처리일괄결재 헤더 목록 조회
   *
   * @param request 헤더 검색 조건
   * @return 지급처리일괄결재 헤더 목록
   */
  List<PaymentBatchApprovalHeaderListResponse> selectHeaderList(
      PaymentBatchApprovalHeaderSrchRequest request);

  /**
   * 지급처리일괄결재 상세 목록 조회
   *
   * @param request 상세 검색 조건
   * @return 지급처리일괄결재 상세 목록
   */
  List<PaymentBatchApprovalDetailListResponse> selectDetailList(
      PaymentBatchApprovalDetailSrchRequest request);

}
