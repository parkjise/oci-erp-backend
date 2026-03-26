/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalValidator.java (fcm-service)
 * 설명        : 승인 연동 시 식별자(테이블/컬럼명) 검증 - 동적 테이블
 * 변경이력    :
 * - 2025.02.09 : 추가
 */
package com.ocic.onerp.com.approve;

import java.util.regex.Pattern;

import com.ocic.onerp.common.exception.OnerpBizException;

/**
 * 승인 연동 시 테이블명·컬럼명 검증.
 * 식별자 패턴([a-zA-Z0-9_]+)만 허용하여 SQL 인젝션 방지.
 */
public final class ApprovalValidator {

    private ApprovalValidator() {
    }

    /** 파라미터(키 값 등) 최대 길이 */
    public static final int MAX_PARAM_LENGTH = 30;

    /** DB 식별자(테이블/컬럼명) 허용 패턴: 영문, 숫자, 언더스코어만 */
    private static final Pattern IDENTIFIER_PATTERN = Pattern.compile("^[a-zA-Z0-9_,]+$");

    /**
     * 테이블명 또는 컬럼명 검증 후 반환.
     * 허용: 영문, 숫자, 언더스코어만. 그 외 문자 또는 길이 초과 시 예외.
     *
     * @param value  검증할 식별자 (trim 적용)
     * @param fieldName 예외 메시지용 필드명 (예: "테이블명", "키 컬럼명")
     * @return 검증 통과한 trim된 값
     */
    public static String validateIdentifier(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new OnerpBizException("승인 연동: " + fieldName + "은(는) 필수입니다.");
        }
        String trimmed = value.trim();
        if (trimmed.length() > MAX_PARAM_LENGTH) {
            throw new OnerpBizException("승인 연동: " + fieldName + " 길이가 초과되었습니다.");
        }
        if (!IDENTIFIER_PATTERN.matcher(trimmed).matches()) {
            throw new OnerpBizException("승인 연동: " + fieldName + "에 허용되지 않은 문자가 포함되어 있습니다.");
        }
        return trimmed;
    }
}
