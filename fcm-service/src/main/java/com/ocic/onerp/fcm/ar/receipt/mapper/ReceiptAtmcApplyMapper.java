/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ReceiptAtmcApplyMapper.java (fcm-service)
 * 설명        : 수금 자동Apply Mapper
 * 변경이력    :
 * - 2026.01.20 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptAtmcApplySearchRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptAtmcApplyDetailResponse;

@Mapper
public interface ReceiptAtmcApplyMapper {
    List<ReceiptAtmcApplyDetailResponse> selectReceiptAtmcApplyList(ReceiptAtmcApplySearchRequest request);

}
