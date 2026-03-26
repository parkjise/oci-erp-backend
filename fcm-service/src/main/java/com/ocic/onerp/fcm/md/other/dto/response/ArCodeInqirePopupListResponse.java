/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ArCodeInqirePopupListResponse.java
 * 설명        : AR 코드 조회 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2026.01.27 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * AR 코드 조회 팝업 목록 응답 DTO
 * AS-IS: FcmPopController.selectArEtcList
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArCodeInqirePopupListResponse {
    /** 타입, 코드 */
    private String type;
    
    /** 코드명 */
    private String name1;
    
    /** 수정권한 A : Admin, U : User */
    private String userType;
}

