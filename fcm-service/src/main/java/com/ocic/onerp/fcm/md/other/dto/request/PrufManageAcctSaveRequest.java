package com.ocic.onerp.fcm.md.other.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 증빙계정 저장 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrufManageAcctSaveRequest {
    /** 저장 대상 목록 */
    @NotEmpty(message = "저장할 데이터가 없습니다.")
    @Valid
    private List<PrufManageAcctSaveData> data;
}

