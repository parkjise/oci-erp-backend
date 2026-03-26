
package com.ocic.onerp.fcm.fa.asset.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FAMastrRegistDetailSrchRequest {
    private String asOfficeId;
    private String asAssetCode;
    private String asGCurr;
    private Integer asGCurrDeci;
    private String asGCurrFormat;
}
