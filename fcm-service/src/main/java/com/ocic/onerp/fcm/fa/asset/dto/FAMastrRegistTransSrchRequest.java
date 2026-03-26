
package com.ocic.onerp.fcm.fa.asset.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class FAMastrRegistTransSrchRequest {
    private String asOfficeId;
    private String asFind;
    private String asOrgId;
    private String asDateFr;
    private String asDateTo;
}
