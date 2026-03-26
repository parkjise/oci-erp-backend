package com.ocic.onerp.fcm.fa.asset.dto;

import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

@Data
public class DeprCalcDto {
    private String masterId;
    private String officeId;
    private String orgId;
    private String dvs;
    private String orgNme;
    private String assetCode;
    private String assetName;
    private String lcode;
    private String lcodeName;
    private String scode;
    private String scodeName;
    private String deprnFlag;
    private String deprnMethod;
    private String costCodeChk;
    private String accCode;
    private String accName;
    private String accCodeS;
    private String accCodeG;
    private String occurredDate; // YYYYMMDD
    private Date maturedDate;
    private Date deprnStartDate;
    private Date deposalDate;
    private BigDecimal occurredAmount; // 원시취득가액
    private BigDecimal thisBasicAmt; // 기초장부가액
    private BigDecimal assetAmount; // 자산가액
    private BigDecimal salvageValue;
    private BigDecimal accRate;
    private BigDecimal taxRate;
    private BigDecimal accTerm;
    private BigDecimal taxTerm;
    private String accYear;
    private String taxYear;
    private String cstCde;
    private String itemCode;
    private String itemGroup1;
    private String itemGroup2;
    private String itemGroup3;
    private String curr;
    private String exRateType;
    private BigDecimal exRate;
    private String giaYn; // 국고보조금여부
    private BigDecimal thisYearP; // 당기증가액
    private BigDecimal thisYearM; // 당기감소액
    private BigDecimal thisYearDepreExp; // 상각대상액
    private BigDecimal remainDepreAmt; // 미상각액
    private BigDecimal thisYearDepreAmt; // 당기상각누계액
    private BigDecimal depreciatedAmt; // 상각누계액
    private BigDecimal thisPeriodDepreAmt; // 당월상각액
    private String remark;
    private String accSlpId;
    private String assetHistId;
    private String prospectiveYn;
    private String deptCde;
    private String deptNme;
    private String costCode;
    private String costCodeName;
    private String typeName;
    private String status; // 자산상태
    private BigDecimal accuDemageAmt; // 손상누계액
    private BigDecimal restedMonths; // 잔여월수
}
