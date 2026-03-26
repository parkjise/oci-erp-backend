
package com.ocic.onerp.fcm.fa.asset.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;

@Getter
@Setter
@ToString
public class FAMastrRegistDeleteCheck {
    private int cnt;
    private BigDecimal maxAccSlpId;
    private BigDecimal maxInterfaceId;
}
