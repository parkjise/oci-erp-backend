package com.ocic.onerp.tr.borrowing.borrowing.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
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
@Builder
public class LoanSlipCreateSlipRequest {

  @Schema(description = "종류 (C: 전표생성, D: 전표취소)", example = "C", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "type: C/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CD])$", message = "type: C/D 중 하나여야 합니다.")
  private String type;

  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String officeId;

  @Builder.Default
  @NotEmpty
  private List<Long> idList = new ArrayList<>();

  // 전표생성 후 생성된 전표 ID
  @JsonIgnore
  private BigDecimal slpHeaderId;

}
