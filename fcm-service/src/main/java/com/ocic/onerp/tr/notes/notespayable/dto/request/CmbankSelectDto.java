package com.ocic.onerp.tr.notes.notespayable.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper= false)
public class CmbankSelectDto {
  private String officeId;
  private String bankCode;
  private String accNbr;
}
