package com.ocic.onerp.fcm.md.other.dto.request;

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
@Schema(description = "증빙계정 조회 요청 DTO")
public class PrufManageAcctListRequest {

    @Schema(description = "사업장 ID", example = "OSE")
    private String asOfficeId;

    @Schema(description = "상위 계정코드", example = "511000")
    private String asParentAcctCode;

}