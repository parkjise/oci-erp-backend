package com.ocic.onerp.appr.enums;

import java.util.Arrays;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 결재 유형 (Line Type) Enum
 */
@Getter
@RequiredArgsConstructor
public enum ApprovalType {
    REFERENCE("1", "참조"),
    GENERAL("2", "일반결재"),
    AGREEMENT("3", "합의"),
    AUDIT("4", "감사"),
    NOTIFICATION("NOT", "통보");

    private final String code;
    private final String description;

    public static ApprovalType of(String code) {
        return Arrays.stream(values())
                .filter(v -> v.code.equals(code))
                .findFirst()
                .orElse(null); // Return null if unknown (e.g. custom types)
    }
}
