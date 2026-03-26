package com.ocic.onerp.fcm.ap.evidence.dto.response;

import lombok.Getter;
import lombok.Setter;

/**
 * 부가세 로직 처리를 위한 DB 함수 결과 DTO
 */
@Getter
@Setter
public class VatLogicInfoDto {
    private String orgName;
    private String taxRemark;
}
