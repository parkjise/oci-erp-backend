package com.ocic.onerp.appr.enums;

import java.util.Arrays;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 결재 구분 (GB Code) Enum - Origin System/Type
 */
@Getter
@RequiredArgsConstructor
public enum ApprovalOrigin {
    INTERNAL("I", "내부결재"),
    RECEIVER("S", "수신결재"),
    PASS("P", "경유");

    private final String code;
    private final String description;

    public static ApprovalOrigin of(String code) {
        return Arrays.stream(values())
                .filter(v -> v.code.equals(code))
                .findFirst()
                .orElse(null);
    }
}
