package com.ocic.onerp.fcm.md.other.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "출장비 추가항목 저장 요청 DTO")
public class WagOptionListSaveRequest {

    @Valid
    @NotEmpty
    @Schema(description = "출장비 추가항목 저장 대상 목록")
    private List<WagOptionListData> data;
}

