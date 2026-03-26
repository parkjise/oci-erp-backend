/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerPK.java (fcm-service)
 * 설명        : 거래처 PK DTO
 * 변경이력    :
 * - 2025.12.03 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@ToString
@AllArgsConstructor
@Schema(description = "거래처 PK DTO")
public class PartnerPK {

  @Schema(description = "회사코드", example = "OSE")
  private final String officeId;

  @Schema(description = "거래처코드", example = "")
  private final String custno;

  public PartnerPK(PartnerSaveData partnerSaveData) {
    this.officeId = partnerSaveData.getOfficeId();
    this.custno = partnerSaveData.getCustno();
  }
}
