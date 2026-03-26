/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessListResponse.java (fcm-service)
 * 설명        : 고정자산 대체처리 목록 응답 DTO
 * 변경이력    :
 * - 2026.01.14 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.response;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import lombok.Getter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@ToString
@Schema(description = "고정자산 대체처리 목록 응답 DTO")
public class FAReplcProcessListResponse {

  @Schema(description = "목록")
  private final List<FAReplcProcessRowResponse> list;

  @Schema(description = "총 CIP 금액", example = "0")
  private final BigDecimal totalOccurAmt;

  public FAReplcProcessListResponse(
      Collection<FAReplcProcessRowResponse> list,
      BigDecimal totalOccurAmt) {
    if (list == null) {
      this.list = Collections.emptyList();
      this.totalOccurAmt = BigDecimal.ZERO;
    } else {
      this.list = new ArrayList<>(list);
      BigDecimal sum = BigDecimal.ZERO;
      if (totalOccurAmt != null) {
        sum = totalOccurAmt;
      }
      this.totalOccurAmt = sum;
    }
  }
}
