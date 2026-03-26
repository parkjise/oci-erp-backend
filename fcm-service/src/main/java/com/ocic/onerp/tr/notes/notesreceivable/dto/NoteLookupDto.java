package com.ocic.onerp.tr.notes.notesreceivable.dto;

import lombok.Data;

/**
 * 어음 공통 코드(Lookup) 정보를 관리하는 DTO
 */
@Data
public class NoteLookupDto {
    /** 룩업 타입 */
    private String lookupType;
    /** 룩업 코드 */
    private String lookupCode;
    /** 의미 (명칭) */
    private String meaning;
    /** 속성 1 (은행 계좌 등) */
    private String attribute1;
    /** 속성 2 */
    private String attribute2;
}
