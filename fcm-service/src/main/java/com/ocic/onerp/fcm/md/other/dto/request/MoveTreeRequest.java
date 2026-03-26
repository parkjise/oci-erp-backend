package com.ocic.onerp.fcm.md.other.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 증빙계정 트리 이동 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MoveTreeRequest {
    /** 사무소 ID */
    @NotBlank(message = "사무소 ID는 필수입니다.")
    private String officeId;

    /** 계정코드 */
    @NotBlank(message = "계정코드는 필수입니다.")
    private String accountCode;

    /** 부모 계정코드 */
    @NotBlank(message = "부모 계정코드는 필수입니다.")
    private String parentAcctCode;
}

