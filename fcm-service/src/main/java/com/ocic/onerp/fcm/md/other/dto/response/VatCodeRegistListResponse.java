/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VatCodeRegistListResponse.java
 * 설명        : 부가세코드등록 저장 Request DTO (dlt_main 저장용)
 * 변경이력    :
 * - 2026.01.21 : 박지연
 */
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
@Schema(description = "")
public class VatCodeRegistListResponse {
    @Schema(description = "세금코드")
    private String taxCode;

    @Schema(description = "설명")
    private String description;

    @Schema(description = "세율")
    private String taxRate;

    @Schema(description = "카테고리1")
    private String category1;

    @Schema(description = "카테고리2")
    private String category2;

    @Schema(description = "카테고리3")
    private String category3;

    @Schema(description = "카테고리4")
    private String category4;

    @Schema(description = "계정코드")
    private String accountCode;

    @Schema(description = "계정명")
    private String accName;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "사업장ID")
    private String officeId;

    @Schema(description = "세금유형")
    private String taxType;

    @Schema(description = "세금명")
    private String taxName;

    @Schema(description = "불공제여부(Y/N)")
    private String nonDeduct;

    @Schema(description = "관계사여부(Y/N)")
    private String relCusYn;

    @Schema(description = "전자여부(Y/N)")
    private String elecYn;

    @Schema(description = "사용여부(Y/N)")
    private String useYn;

    @Schema(description = "수정여부(Y/N)")
    private String modified;
}