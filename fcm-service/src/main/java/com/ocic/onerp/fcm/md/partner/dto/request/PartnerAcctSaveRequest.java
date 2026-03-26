/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerAcctSaveRequest.java (fcm-service)
 * 설명        : 거래처 계좌 등록 저장 요청 DTO
 * 변경이력    :
 * - 2025.12.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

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
@Schema(description = "거래처 계좌 등록 저장 요청 DTO")
public class PartnerAcctSaveRequest {
  
  @Valid
  @NotEmpty(message = "list: 필수 입력 항목입니다.")
  @Schema(description = "계좌 목록", requiredMode = Schema.RequiredMode.REQUIRED)
  private List<PartnerAcctSaveData> list;
}




