package com.ocic.onerp.appr.enums;

import java.util.Arrays;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 결재 행위 코드 Enum
 */
@Getter
@RequiredArgsConstructor
public enum ApprovalAction {
    APPROVE("1", "승인"),
    REJECT("2", "반려"),
    ARBITRARY("3", "전결");

    private final String code;
    private final String description;

    public static ApprovalAction of(String code) {
        return Arrays.stream(values())
                .filter(v -> v.code.equals(code))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown ApprovalAction code: " + code));
    }
}
