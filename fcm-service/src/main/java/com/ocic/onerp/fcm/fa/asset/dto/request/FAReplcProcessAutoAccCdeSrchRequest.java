package com.ocic.onerp.fcm.fa.asset.dto.request;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@EqualsAndHashCode(of = {"officeId", "applName", "accountingType", "glItem", "glClass"}, callSuper = false)
@Getter
@AllArgsConstructor
public class FAReplcProcessAutoAccCdeSrchRequest {

  private String officeId;
  private String applName;
  private String accountingType;
  private String glItem;
  private String glClass;

}
