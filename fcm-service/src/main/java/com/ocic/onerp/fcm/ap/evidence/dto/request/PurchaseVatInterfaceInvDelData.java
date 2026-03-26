/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchaseVatInterfaceInvCrtData.java (fcm-service)
 * 설명        : 매입부가세 연동 지결취소 데이터 DTO
 * 변경이력    :
 * - 2026.03.05 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Schema(description = "매입부가세 연동 지결취소 데이터 DTO")
public class PurchaseVatInterfaceInvDelData {

  @Schema(description = "Invoice Id", example = "11111", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "apInvId: 필수 입력 항목입니다.")
  private BigDecimal apInvId;

  @Schema(description = "지출결의서번호", example = "111-20250101-1", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "apKey: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String apKey;
}
