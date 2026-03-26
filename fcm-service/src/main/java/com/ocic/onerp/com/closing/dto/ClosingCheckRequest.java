/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosingCheckRequest.java (fcm-service)
 * 설명        : 마감 체크 요청 DTO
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
public class ClosingCheckRequest {
    /** 회사코드 */
    private String officeId;
    /** 모듈 (AR, AP, GL, INV 등) */
    private String module;
    /** 회계일자 (YYYYMMDD) */
    private String glDate;
    /** true로 주면 백엔드 예외가 아니라 결과값을 담은 200을 반환하며, 프론트에서 처리. */
    private Boolean notException;
}
