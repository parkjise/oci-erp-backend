package com.ocic.onerp.fcm.fa.asset.dto.request;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@EqualsAndHashCode(of = {"officeId", "etcCdeType", "dtlEtcType"}, callSuper = false)
@Getter
@AllArgsConstructor
public class FAReplcProcessCmetcSrchRequest {

  private String officeId;

  private String etcCdeType;

  private String dtlEtcType;

}
