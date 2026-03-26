package com.ocic.onerp.tr.notes.notesreceivable.dto;

import lombok.Data;

/**
 * 계정별 관리 항목 및 발생/만기일 옵션을 관리하는 DTO
 */
@Data
public class AccMgmtOptionDto {
    /** 관리 항목 1 옵션 (0:미사용, 1:필수, 2:선택) */
    private String mgmt1Opt;
    /** 관리 항목 1 타입 */
    private String mgmt1Type;
    /** 관리 항목 2 옵션 (0:미사용, 1:필수, 2:선택) */
    private String mgmt2Opt;
    /** 관리 항목 2 타입 */
    private String mgmt2Type;
    /** 발생일 등록 옵션 */
    private String occurOpt;
    /** 만기일 등록 옵션 */
    private String maturOpt;
}
