package com.ocic.onerp.tr.notes.notesreceivable.dto;

import lombok.Data;

/**
 * 조직/부서 정보를 관리하는 DTO
 */
@Data
public class NoteOrgDvsDto {
    /** 조직 코드 */
    private String orgId;
    /** 부서 코드 (DVS) */
    private String dvsId;
}
