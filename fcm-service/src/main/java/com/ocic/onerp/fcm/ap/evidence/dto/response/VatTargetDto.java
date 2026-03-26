package com.ocic.onerp.fcm.ap.evidence.dto.response;

import lombok.*;
import java.math.BigDecimal;

/**
 * 부가세 대상 조회 DTO (c_acpay 커서 대응)
 */
@Getter
@Setter
public class VatTargetDto {
    private BigDecimal invoiceId;
    private String pOrg;
    private String orgId;
    private String dvs;
    private String taxType;
    private BigDecimal taxRate;
    private String taxAccCde;
    private String defElecYn;
    private String accMgmtNbr1Type;
    private String accMgmtNbr1;
    private String accMgmtNbr2Type;
    private String accMgmtNbr2;
    private String accMgmtNbr3;
    private String costCode;
    private String cusCde;
    private String custname;
    private String regtno;
    private String currUnit;
    private BigDecimal frgnCurrAmt;
    private BigDecimal occurAmt;
    private String relAccCde;
    private String pssnDept;
    private String hRem;
    private String eCurr;
    private Integer eCurrDeci;
    private BigDecimal exRate;
    private String nonDeduct;
    private String entExpnYn;
    private String expEvd;
    private String assetYn;
    private String pssnDeptH;
    private Integer seqPayCertf;
}
