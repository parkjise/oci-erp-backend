package com.ocic.onerp.fcm.ap.evidence.dto.response;

import java.math.BigDecimal;

import lombok.*;

/**
 * 초기 정보 조회 DTO
 */
@Getter
@Setter
public class VatInitInfoDto {
    private BigDecimal maxSeq;
    private Integer gCurrDeci;
    private Integer orgCnt;
}
