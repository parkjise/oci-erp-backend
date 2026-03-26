/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessAssetSrchRequest.java (fcm-service)
 * 설명        : 고정자산 대체자료 자산 검색 요청 DTO
 * 변경이력    :
 * - 2026.01.21 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessRowResponse;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class FAReplcProcessAssetSrchRequest {

  private final String officeId;
  private final String assetCode;

  public FAReplcProcessAssetSrchRequest(
      FAReplcProcessRowResponse data,
      String officeId) {
    this.officeId = officeId;
    this.assetCode = data.getFixNumber();
  }

  public FAReplcProcessAssetSrchRequest(
      FAReplcProcessSaveData data,
      String officeId) {
    this.officeId = officeId;
    this.assetCode = data.getFixCode();
  }

}
