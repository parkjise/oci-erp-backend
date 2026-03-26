/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessAddAssetMasterData.java (fcm-service)
 * 설명        : 고정자산 대체자료 증감 자산등재 데이터 DTO
 * 변경이력    :
 * - 2026.01.21 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessRowResponse;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class FAReplcProcessAddAssetMasterData {
  private final String officeId;
  private final String assetCode;
  private final BigDecimal occurredAmount;

  public FAReplcProcessAddAssetMasterData(
      FAReplcProcessRowResponse data,
      String officeId,
      BigDecimal occurredAmount) {
    this.officeId = officeId;
    this.assetCode = data.getFixCode();
    this.occurredAmount = occurredAmount;
  }

}
