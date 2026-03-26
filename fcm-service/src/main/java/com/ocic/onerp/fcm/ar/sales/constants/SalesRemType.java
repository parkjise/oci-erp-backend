/*
 * Project : ONERP
 * File Name : SalesRemType.java
 * Description : 매출 구분 타입 Enum
 * History :
 * - 2026.01.14 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 매출 구분 타입
 * - 하드코딩된 매출 구분 문자열을 Enum으로 관리
 */
@Getter
@AllArgsConstructor
public enum SalesRemType {
    
    /**
     * 1.일반
     */
    GENERAL("1", "1.General", "일반"),
    
    /**
     * 2.판촉비
     */
    PROMOTION("2", "2.판촉비", "판촉비"),
    
    /**
     * 3.상품권정산
     */
    GIFT_CARD("3", "3.상품권정산", "상품권정산"),
    
    /**
     * 4.택배비
     */
    DELIVERY("4", "4.택배비", "택배비");
    
    /**
     * 코드 ("1", "2", "3", "4")
     */
    private final String code;
    
    /**
     * 전체 이름 (DB 저장용: "1.General", "3.상품권정산")
     */
    private final String fullName;
    
    /**
     * 표시 이름 ("일반", "상품권정산")
     */
    private final String displayName;
    
    /**
     * 코드로 Enum 조회
     * 
     * @param code 매출 구분 코드 ("1", "3" 등)
     * @return SalesRemType Enum (없으면 GENERAL 반환)
     */
    public static SalesRemType fromCode(String code) {
        if (code == null || code.isEmpty()) {
            return GENERAL;
        }
        return Arrays.stream(values())
            .filter(type -> type.code.equals(code))
            .findFirst()
            .orElse(GENERAL);
    }
    
    /**
     * 전체 이름으로 Enum 조회
     * 
     * @param fullName 전체 이름 ("3.상품권정산" 등)
     * @return SalesRemType Enum (없으면 GENERAL 반환)
     */
    public static SalesRemType fromFullName(String fullName) {
        if (fullName == null || fullName.isEmpty()) {
            return GENERAL;
        }
        return Arrays.stream(values())
            .filter(type -> type.fullName.equals(fullName))
            .findFirst()
            .orElse(GENERAL);
    }
    
    /**
     * 상품권정산 여부 확인
     * 
     * @return true: 상품권정산, false: 기타
     */
    public boolean isGiftCard() {
        return this == GIFT_CARD;
    }
}
