package com.ocic.onerp.appr.main.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ErpApprovalStatRow {
    /** T:전체, P:진행중, H:보류, R:반려, C:완료, W:결재대기 */
    private String code;
    private String name;
    private Long cnt;
}
