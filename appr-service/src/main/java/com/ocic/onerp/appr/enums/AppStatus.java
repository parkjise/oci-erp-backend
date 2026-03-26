package com.ocic.onerp.appr.enums;

import java.util.Arrays;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 결재 문서 상태 Enum
 */
@Getter
@RequiredArgsConstructor
public enum AppStatus {
    DRAFT("0", "임시저장"),
    CANCELLED("1", "기안취소"),
    IN_PROGRESS("2", "결재진행"),
    COMPLETED("3", "결재완료"),
    REJECTED("4", "반려"),
    RECEIVER_WAITING("5", "수신대기"),
    RECEIVER_IN_PROGRESS("6", "수신진행"),
    RECEIVER_COMPLETED("7", "수신완료"),
    RECEIVER_RETURNED("8", "수신반려"),
    DELETED("9", "삭제");

    private final String code;
    private final String description;

    public static AppStatus of(String code) {
        return Arrays.stream(values())
                .filter(v -> v.code.equals(code))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown AppStatus code: " + code));
    }
}
