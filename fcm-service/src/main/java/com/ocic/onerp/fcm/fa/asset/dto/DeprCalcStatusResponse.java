package com.ocic.onerp.fcm.fa.asset.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeprCalcStatusResponse {
    private String status;
    private String message;
}
