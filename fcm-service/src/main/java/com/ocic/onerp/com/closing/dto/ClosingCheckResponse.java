/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosingCheckResponse.java (fcm-service)
 * 설명        : 마감 체크 응답 DTO
 * 변경이력    :
 * - 2026.01.06 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.closing.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClosingCheckResponse {
    /** 허용 여부 (true: 가능, false: 불가능) */
    private boolean allowed;
    /** 체크 레벨 (PERIOD, MODULE, GL, OK) */
    private String level;
    /** 결과 메시지 */
    private String message;
}
