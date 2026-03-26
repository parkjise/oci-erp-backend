package com.ocic.onerp.hr.management.basic.dto.response;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 인사마스터(목록) 응답 DTO
 */
@Data
public class HrMastrResponse {

    @Schema(description = "사업장 ID")
    private String officeId;

    @Schema(description = "사원 번호")
    private String empyId;

    @Schema(description = "사원 성명")
    private String empyNme;

    @Schema(description = "사원 성명(약자)")
    private String empyNmeS;

    @Schema(description = "사원 성명(풀네임)")
    private String empyNmeF;

    @Schema(description = "주민(외국인)등록번호")
    private String idNbr;

    @Schema(description = "성별")
    private String gender;

    @Schema(description = "성별명")
    private String genderNme;

    @Schema(description = "입사일자")
    private String entDate;

    @Schema(description = "그룹입사일자")
    private String grpEntDate;

    @Schema(description = "채용구분")
    private String empyType;

    @Schema(description = "채용구분명")
    private String empyTypeNme;

    @Schema(description = "입사구분상세")
    private String entDtl;

    @Schema(description = "부서코드")
    private String deptCde;

    @Schema(description = "부서명")
    private String deptNme;

    @Schema(description = "조직 ID")
    private String orgId;

    @Schema(description = "조직명")
    private String orgNme;

    @Schema(description = "내부부서코드")
    private String intnlDeptCde;

    @Schema(description = "직급코드")
    private String pstnGradeCde;

    @Schema(description = "직급명")
    private String pstnGradeNme;

    @Schema(description = "직종코드")
    private String pstnKindCde;

    @Schema(description = "직종명")
    private String pstnKindNme;

    @Schema(description = "직위코드")
    private String pstnCde;

    @Schema(description = "직위명")
    private String pstnNme;

    @Schema(description = "직책코드")
    private String pstnDutyCde;

    @Schema(description = "직책명")
    private String pstnDutyNme;

    @Schema(description = "직책수당코드")
    private String pstnAffrCde;

    @Schema(description = "휴직사유코드")
    private String restRson;

    @Schema(description = "휴직일자")
    private String restDate;

    @Schema(description = "복직일자")
    private String raptmDate;

    @Schema(description = "퇴직일자")
    private String rtrmDate;

    @Schema(description = "퇴직사유코드")
    private String rtrmRson;

    @Schema(description = "재직상태")
    private String empyStts;

    @Schema(description = "재직상태명")
    private String empySttsNme;

    @Schema(description = "사원사진이미지ID")
    private String empyImgId;

}
