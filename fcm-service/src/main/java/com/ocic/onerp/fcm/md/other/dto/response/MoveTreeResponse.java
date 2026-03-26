package com.ocic.onerp.fcm.md.other.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 증빙계정 트리 이동 응답 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MoveTreeResponse {
    /** 결과 (S: 성공, F: 실패) */
    private String result;
}

