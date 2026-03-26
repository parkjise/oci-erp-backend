package com.ocic.onerp.fcm.md.other.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 증빙계정 메뉴 추가 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsertMenuRequest {
    /** 사무소 ID */
    @NotBlank(message = "사무소 ID는 필수입니다.")
    private String officeId;

    /** 부모 계정코드 */
    private String parentAcctCode;

    /** 집합여부 */
    @NotBlank(message = "집합여부는 필수입니다.")
    private String summary;

    /** 계정명 */
    @NotBlank(message = "계정명은 필수입니다.")
    private String accountName;

    /** 계정코드 (Mapper의 selectKey에서 자동 생성되어 설정됨) */
    private String accountCode;
}

