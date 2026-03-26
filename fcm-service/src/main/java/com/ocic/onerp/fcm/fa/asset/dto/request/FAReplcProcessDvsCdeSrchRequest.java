package com.ocic.onerp.fcm.fa.asset.dto.request;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@EqualsAndHashCode(of = {"officeId", "deptCde"}, callSuper = false)
@Getter
@AllArgsConstructor
public class FAReplcProcessDvsCdeSrchRequest {

  private String officeId;

  private String deptCde;

}
