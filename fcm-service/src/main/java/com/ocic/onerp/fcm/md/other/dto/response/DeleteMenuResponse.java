package com.ocic.onerp.fcm.md.other.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 증빙계정 메뉴 삭제 응답 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeleteMenuResponse {
    /** 부모 계정코드 */
    private String parentAcctCode;
}


