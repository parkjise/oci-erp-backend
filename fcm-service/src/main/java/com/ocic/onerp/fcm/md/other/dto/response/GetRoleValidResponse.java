package com.ocic.onerp.fcm.md.other.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 운영담당자 권한 여부 조회 응답 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GetRoleValidResponse {
    /** 결과 (Y: 권한 있음, N: 권한 없음) */
    private String result;
}

