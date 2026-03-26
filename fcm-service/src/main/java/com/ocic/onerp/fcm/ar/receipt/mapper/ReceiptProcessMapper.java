/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ReceiptProcessMapper.java (fcm-service)
 * 설명        : 수금처리 Mapper Interface
 * 변경이력    :
 * - 2026.01.19 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptProcessSearchRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptProcessSaveRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptProcessUpdateRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptProcessDetailResponse;

@Mapper
public interface ReceiptProcessMapper {

    /**
     * 수금처리 리스트 조회
     * 
     * @param request 검색조건
     * @return 수금처리 리스트
     */
    List<ReceiptProcessDetailResponse> selectReceiptProcessList(ReceiptProcessSearchRequest request);

    /**
     * 수금자료 생성
     * 
     * @param item 저장데이터
     * @return 처리건수
     */
    int insertReceiptProcess(ReceiptProcessSaveRequest.ReceiptProcessSaveItem item);

    /**
     * 수금처리 제외/제외취소 (원화)
     * 
     * @param item 수정데이터
     * @return 처리건수
     */
    int updateReceiptProcessExceptionKrw(ReceiptProcessUpdateRequest.ReceiptProcessUpdateItem item);

    /**
     * 수금처리 제외/제외취소 (외화)
     * 
     * @param item 수정데이터
     * @return 처리건수
     */
    int updateReceiptProcessExceptionFrn(ReceiptProcessUpdateRequest.ReceiptProcessUpdateItem item);
}
