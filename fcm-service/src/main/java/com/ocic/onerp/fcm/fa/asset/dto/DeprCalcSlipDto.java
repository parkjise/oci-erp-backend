package com.ocic.onerp.fcm.fa.asset.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class DeprCalcSlipDto {
    private String officeId;
    private String drCrType;
    private String dvs;
    private String orgId;
    private String accCde;
    private String cstCde;
    private String deptCde;
    private String itemCode;
    private String itemGroup1;
    private String itemGroup2;
    private String itemGroup3;
    private String curr;
    private String exRateType;
    private BigDecimal exRate;
    private BigDecimal amtF;
    private BigDecimal amt;
    private String custno;
}
