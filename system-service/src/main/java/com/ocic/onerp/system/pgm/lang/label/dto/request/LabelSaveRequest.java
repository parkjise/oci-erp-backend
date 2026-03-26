/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LabelSaveRequest.java (system-service)
 * 설명        : 다국어 라벨 저장 요청 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성, LanguageLabelSaveRequest에서 LabelSaveRequest로 변경)
 */
package com.ocic.onerp.system.pgm.lang.label.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 다국어 라벨 저장 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "다국어 라벨 저장 요청 DTO")
public class LabelSaveRequest {

  @Schema(description = "저장할 라벨 목록")
  private List<LabelItem> labels;

  @Data
  @Builder
  @NoArgsConstructor
  @AllArgsConstructor
  @Schema(description = "다국어 라벨 항목")
  public static class LabelItem {

    @Schema(description = "행 상태 (C: 추가, U: 수정, D: 삭제)", example = "C")
    @JsonProperty("rowStatus")
    private String rowStatus;

    @NotBlank(message = "언어 코드는 필수입니다.")
    @Schema(description = "언어 코드", example = "ko", required = true)
    @JsonProperty("locable")
    private String locable;

    @NotBlank(message = "레이블 키는 필수입니다.")
    @Schema(description = "레이블 키", example = "menu.login", required = true)
    @JsonProperty("lKey")
    private String lKey;

    @Schema(description = "레이블 내용", example = "로그인")
    @JsonProperty("lable")
    private String lable;

    @Schema(description = "레이블 설명", example = "로그인 버튼")
    @JsonProperty("lableDesc")
    private String lableDesc;

    @Schema(description = "원본 언어 코드 (수정 시 사용)")
    @JsonProperty("oriLocable")
    private String oriLocable;

    @Schema(description = "원본 레이블 키 (수정 시 사용)")
    @JsonProperty("oriLKey")
    private String oriLKey;
  }
}

