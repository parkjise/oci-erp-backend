/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SelngInqireDetailSrchRequest.java (fcm-service)
 * 설명        : 매출내역 상세 조회 검색 조건 DTO
 * 변경이력    :
 * - 2026.01.15 : 고은서 (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "매출내역 상세 조회 검색 조건 DTO")
public class SelngInqireDetailSrchRequest {

    @Schema(description = "매출마스터 ID", example = "135410")
//    @NotBlank(message = "매출마스터 ID는 필수입니다")
    private String asSlsMstId;
}

