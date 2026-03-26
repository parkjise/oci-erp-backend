package com.ocic.onerp.fcm.md.other.dto.response;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "증빙계정 조회 응답 DTO")
public class PrufManageAcctListResponse {

    @Schema(description = "사업장 ID")
    private String officeId;

    @Schema(description = "계정코드")
    private String accountCode;

    @Schema(description = "원본 계정코드")
    private String oriAccountCode;

    @Schema(description = "계정명")
    private String accountName;

    @Schema(description = "상위 계정코드")
    private String parentAcctCode;

    @Schema(description = "원본 상위 계정코드")
    private String oriParentAcctCode;

    @Schema(description = "계정 레벨")
    private Integer lvl;

    @Schema(description = "집합여부")
    private String summary;

    @Schema(description = "비고 여부")
    private String remarkYn;

    @Schema(description = "사유 여부")
    private String reasonYn;

    @Schema(description = "증빙 필요 여부")
    private String payEvidenceYn;

    @Schema(description = "부서 필수 여부")
    private String pssnDeptYn;

    @Schema(description = "프로젝트 여부")
    private String projectYn;

    @Schema(description = "조직 ID")
    private String orgId;

    @Schema(description = "코스트코드 여부")
    private String costCodeYn;

    @Schema(description = "항목그룹 여부")
    private String itemGroupYn;

    @Schema(description = "사용자 여부")
    private String userYn;

    @Schema(description = "참석자 여부")
    private String attendeeYn;

    @Schema(description = "비공제 여부")
    private String nonDeductionYn;

    @Schema(description = "처리 여부")
    private String treatYn;

    @Schema(description = "차량번호 여부")
    private String carnoYn;

    @Schema(description = "사용 여부")
    private String enabledFlag;
}