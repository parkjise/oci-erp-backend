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
public class PrufManageAcctMenuResponse {

    @Schema(description = "계정코드")
    private String accountCode;

    @Schema(description = "계정명")
    private String accountName;

    @Schema(description = "계정 레벨")
    private Integer lvl;

    @Schema(description = "상위 계정코드")
    private String parentAcctCode;

}