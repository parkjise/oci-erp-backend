package com.ocic.onerp.fcm.md.other.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 증빙계정 메뉴 추가 응답 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsertMenuResponse {
    /** 생성된 계정코드 */
    private String accountCode;

    /** 부모 계정코드 */
    private String parentAcctCode;
}


