/*
 * 프로젝트 명  : ONERP
 * 파일 명     : OrderRequest.java (fcm-service)
 * 설명        : 주문 관련 목록 조회 요청 DTO
 * 변경이력    :
 * - 2026.01.20 : Admin (최초작성)
 */
package com.ocic.onerp.com.list.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "주문 관련 목록 조회 요청 DTO")
public class OrderRequest {
    @Schema(description = "사무실 ID", example = "OFFICE001")
    private String officeId;
    
    @Schema(description = "코드 타입 (선택사항, 미입력시 전체 조회)", example = "01")
    private String cdeType;
}
