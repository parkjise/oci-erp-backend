/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentCheckingSendDataInqireMapper.java (fcm-service)
 * 설명        : 당좌송부용자료 조회 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.19 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.mapper;

import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentCheckingSendDataInqireRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentCheckingSendDataInqireResponse;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface PaymentCheckingSendDataInqireMapper {

    /**
     * <pre>
     * 1. MethodName : selectSEHeaderList
     * 2. Description: 당좌송부용자료 목록을 조회합니다.
     * </pre>
     *
     * @param request 검색 조건
     * @return 당좌송부용자료 목록
     */
    List<PaymentCheckingSendDataInqireResponse> selectSEHeaderList(PaymentCheckingSendDataInqireRequest request);
}

