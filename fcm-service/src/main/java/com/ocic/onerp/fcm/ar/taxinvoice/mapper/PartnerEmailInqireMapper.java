/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerEmailInqireMapper.java (fcm-service)
 * 설명        : 거래처 메일 내역 Mapper Interface
 * 변경이력    :
 * - 2026.02.27 :  고은서(최초 작성)
 */
package com.ocic.onerp.fcm.ar.taxinvoice.mapper;

import com.ocic.onerp.fcm.ar.taxinvoice.dto.request.PartnerEmailInqireRequest;
import com.ocic.onerp.fcm.ar.taxinvoice.dto.response.PartnerEmailInqireResponse;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PartnerEmailInqireMapper {

    /**
     * 거래처 메일 내역 조회
     */
    List<PartnerEmailInqireResponse> selectPartnerEmailInqire(PartnerEmailInqireRequest request);

}
