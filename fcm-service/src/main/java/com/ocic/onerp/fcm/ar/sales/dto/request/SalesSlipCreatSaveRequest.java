/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SalesSlipCreatSaveRequest.java (fcm-service)
 * 설명        : 매출전표 생성 저장 요청 DTO
 * 변경이력    :
 * - 2026.01.07 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
@Schema(description = "매출전표 생성 저장 요청")
public class SalesSlipCreatSaveRequest {

  @Schema(description = "저장할 매출전표 데이터 목록")
  @NotEmpty(message = "저장할 데이터가 없습니다")
  @Valid
  private List<SalesSlipCreatData> list;
}

