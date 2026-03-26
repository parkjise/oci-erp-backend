package com.ocic.onerp.appr.enums;

import java.util.Arrays;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 행 상태 (Row Status) Enum
 */
@Getter
@RequiredArgsConstructor
public enum RowStatus {
    CREATE("C", "생성"),
    UPDATE("U", "수정"),
    DELETE("D", "삭제");

    private final String code;
    private final String description;

    public static RowStatus of(String code) {
        return Arrays.stream(values())
                .filter(v -> v.code.equals(code))
                .findFirst()
                .orElse(null);
    }
}
