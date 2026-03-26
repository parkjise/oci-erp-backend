/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ArCodeInqirePopupSrchRequest.java
 * 설명        : AR 코드 조회 팝업 요청 DTO
 * 변경이력    :
 * - 2026.01.27 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * AR 코드 조회 팝업 요청 DTO
 * AS-IS: FcmPopController.selectArEtcList
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArCodeInqirePopupSrchRequest {
    /** 대표사무소 */
    private String asOfficeId;
    
    /** 검색어 (코드 또는 코드명) */
    private String asData;
}

