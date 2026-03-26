package com.ocic.onerp.fcm.md.other.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 증빙계정 저장 데이터 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrufManageAcctSaveData {
    /** 행 상태 (C: 생성, U: 수정, D: 삭제) */
    private String rowStatus;

    /** 사무소 ID */
    private String officeId;

    /** 계정코드 */
    private String accountCode;

    /** 원본 계정코드 */
    private String oriAccountCode;

    /** 계정명 */
    private String accountName;

    /** 상위 계정코드 */
    private String parentAcctCode;

    /** 원본 상위 계정코드 */
    private String oriParentAcctCode;

    /** 계정 레벨 */
    private Integer lvl;

    /** 집합여부 */
    private String summary;

    /** 비고 여부 */
    private String remarkYn;

    /** 사유 여부 */
    private String reasonYn;

    /** 증빙 필요 여부 */
    private String payEvidenceYn;

    /** 부서 필수 여부 */
    private String pssnDeptYn;

    /** 프로젝트 여부 */
    private String projectYn;

    /** 조직 ID */
    private String orgId;

    /** 코스트코드 여부 */
    private String costCodeYn;

    /** 항목그룹 여부 */
    private String itemGroupYn;

    /** 사용자 여부 */
    private String userYn;

    /** 참석자 여부 */
    private String attendeeYn;

    /** 비공제 여부 */
    private String nonDeductionYn;

    /** 처리 여부 */
    private String treatYn;

    /** 차량번호 여부 */
    private String carnoYn;

    /** 사용 여부 */
    private String enabledFlag;

    /** Audit 필드 */
    private String lastUpdatedBy;
    private String terminalId;
    private String programId;
}

