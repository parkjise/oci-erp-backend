/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerInqireSrchRequest.java (fcm-service)
 * 설명        : 거래처 조회 검색 요청 DTO (거래처등록과 분리)
 * 변경이력    :
 * - 2026.03.03 : 김혜미 (PartnerInqire 전용 DTO 분리)
 */
package com.ocic.onerp.fcm.md.partner.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "거래처 조회 검색 요청 DTO")
public class PartnerInqireSrchRequest {

  @Schema(description = "사무소ID", example = "OSE")
  private String asOfficeId;

  @Schema(description = "거래처구분", example = "A")
  private String asType;

  @Schema(description = "검색어(거래처명/거래처코드/사업자번호 등)", example = "")
  private String asCustname;

  @Schema(description = "거래처코드(상세조회/특정코드 조회용)", example = "")
  private String asCustno;

  @Schema(description = "상세조회용 사무소ID", example = "")
  private String asDOfficeId;

  @Schema(description = "사용여부", example = "Y")
  @Pattern(regexp = "^([NOY])$", message = "asUseYno: Y/N/O 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String asUseYno;
}
