package com.ocic.onerp.fcm.fa.asset.dto;

import lombok.Data;

@Data
public class DeprCalcSearchRequest {
    private String officeId;
    private String dvs;
    private String yyyymm;
    private String assetCode;
}
