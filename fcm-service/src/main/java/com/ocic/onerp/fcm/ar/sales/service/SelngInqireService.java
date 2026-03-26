/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SelngInqireService.java (fcm-service)
 * 설명        : 매출내역 조회회 서비스
 * 변경이력    :
 * - 2026.01.15 : 고은서 (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.service;

import com.ocic.onerp.fcm.ar.sales.dto.request.SelngInqireSrchRequest;
import com.ocic.onerp.fcm.ar.sales.dto.response.SelngInqireListResponse;
import com.ocic.onerp.fcm.ar.sales.dto.response.SelngInqireDetailResponse;
import com.ocic.onerp.fcm.ar.sales.dto.request.SelngInqireDetailSrchRequest;
import com.ocic.onerp.fcm.ar.sales.mapper.SelngInqireMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SelngInqireService {

    private final SelngInqireMapper selngInqireMapper;

    /**
     * 매출내역 목록 조회
     */
    @Transactional(readOnly = true)
    public List<SelngInqireListResponse> selectSelngInqireList(SelngInqireSrchRequest request) {
        log.info("매출내역 목록 조회 요청: {}", request);
        return selngInqireMapper.selectSelngInqireList(request);
    }

    /**
     * 매출내역 상세 조회
     */
    @Transactional(readOnly = true)
    public List<SelngInqireDetailResponse> selectSelngInqireDetail(SelngInqireDetailSrchRequest request) {
        log.info("매출내역 상세 조회 요청: {}", request);
        return selngInqireMapper.selectSelngInqireDetail(request);
    }
}