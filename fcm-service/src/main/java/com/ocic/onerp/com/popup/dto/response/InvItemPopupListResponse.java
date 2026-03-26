/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvItemPopupListResponse.java (fcm-service)
 * 설명        : 품목 조회 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.23 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.response;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "품목 조회 팝업 목록 응답 DTO")
public class InvItemPopupListResponse {
  private BigDecimal categoryId;
  private String matclass;
  private String enabledFlag;

  private String itemGroupCd;
  private String itemGroupName;
  private String itemPartCd;
  private String itemPartName;

  public String getUniqueId() {
    return String.format(
        "%s_%s_%s",
        this.categoryId.toPlainString(),
        this.matclass,
        this.enabledFlag
    );
  }
}
