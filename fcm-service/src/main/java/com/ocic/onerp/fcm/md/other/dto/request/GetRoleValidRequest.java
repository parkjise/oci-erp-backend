package com.ocic.onerp.fcm.md.other.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 운영담당자 권한 여부 조회 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GetRoleValidRequest {
    /** 사용자 ID */
    @NotBlank(message = "사용자 ID는 필수입니다.")
    private String asUserId;
}

