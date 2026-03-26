package com.ocic.onerp.tr.notes.notespayable.dto;

import lombok.Data;

/**
 * 은행 계좌(CMBANK) 정보를 관리하는 DTO
 */
@Data
public class CmbankDto {
    /** 사무소 ID */
    private String officeId;
    /** 은행 코드 */
    private String bankCode;
    /** 은행 계좌 번호 */
    private String accNbr;
    /** 계정 코드 */
    private String accCode;
}
