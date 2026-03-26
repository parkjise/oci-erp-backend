
package com.ocic.onerp.fcm.fa.asset.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class FAMastrRegistSrchRequest {
    private String asOfficeId;
    private String asType;
    private String asDvs;
    private String asLcode;
    private String asScode;
    private String asAssetCode;
    private String asAssetName;
}
