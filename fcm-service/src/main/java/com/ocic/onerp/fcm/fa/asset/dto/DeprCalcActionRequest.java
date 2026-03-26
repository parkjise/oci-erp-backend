package com.ocic.onerp.fcm.fa.asset.dto;

import lombok.Data;

@Data
public class DeprCalcActionRequest {
    private String officeId;
    private String dvs;
    private String yyyymm;  // YYYYMM (조회/처리 월)
    private String yymmdd;  // YYYYMMDD (전표생성 기준일 등)
    private String assetCode;
    private Long histId;    // 자산이력 ID
    private String accSlpId; // 전표번호
}
