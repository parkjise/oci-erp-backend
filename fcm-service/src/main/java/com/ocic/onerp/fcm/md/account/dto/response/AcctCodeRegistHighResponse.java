/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcntCodeHighResponse.java (fcm-service)
 * 설명        : 계정코드 등록 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.08 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "계정코드 등록 상위계정 응답 DTO")
public class AcctCodeRegistHighResponse {

    @Schema(description = "계정대분류(상위계정코드1)", example = "")
    private String highAccCode1;

    @Schema(description = "계정대분류명(상위계정코드1명)", example = "")
    private String highAccName1;

    @Schema(description = "계정중분류(상위계정코드2)", example = "")
    private String highAccCode2;

    @Schema(description = "계정중분류명(상위계정코드2명)", example = "")
    private String highAccName2;

    @Schema(description = "계정소분류(상위계정코드3)", example = "")
    private String highAccCode3;

    @Schema(description = "계정소분류명(상위계정코드3명)", example = "")
    private String highAccName3;

    @Schema(description = "계정 LVL", example = "05")
    private String accLvl;

}
