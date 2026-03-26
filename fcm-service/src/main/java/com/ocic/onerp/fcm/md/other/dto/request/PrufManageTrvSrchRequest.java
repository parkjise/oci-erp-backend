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
@Schema(description = "증빙관리등록 출장비 조회 요쳥 DTO")
public class PrufManageTrvSrchRequest {

    @Schema(description = "사무소 ID", example = "OSE")
    private String asOfficeId;
}