package com.ocic.onerp.fcm.md.other.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 증빙계정 메뉴 삭제 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeleteMenuRequest {
    /** 사무소 ID */
    @NotBlank(message = "사무소 ID는 필수입니다.")
    private String officeId;

    /** 계정코드 */
    @NotBlank(message = "계정코드는 필수입니다.")
    private String accountCode;
}


