/*
 * Project : ONERP
 * File Name : TransTypeMapper.java
 * Description : 거래유형 변환 매퍼 (원본 → Credit)
 * History :
 * - 2026.01.14 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.constants;

import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * 거래유형 변환 매퍼
 * - 원본 거래유형 → Credit 거래유형 변환
 * - 하드코딩된 매핑은 이 클래스에만 집중
 */
@Component
public class TransTypeMapper {
    
    /**
     * 거래유형 매핑 (원본 → Credit)
     * 수정 필요 시 이 Map만 수정하면 됨
     */
    private static final Map<String, String> TRANS_TYPE_MAP;
    
    static {
        Map<String, String> map = new HashMap<>();
        
        // 일반 거래유형 매핑
        map.put("내수", "반품내수");
        map.put("수출", "반품수출");
        map.put("위탁", "반품위탁");
        
        // 상품권정산 특수 매핑
        map.put("상품권정산", "반품내수-비용");
        
        TRANS_TYPE_MAP = Collections.unmodifiableMap(map);
    }
    
    /**
     * Credit 거래유형 조회
     * 
     * @param originalTransType 원본 거래유형
     * @return Credit 거래유형 (매핑 없으면 원본 반환)
     */
    public String toCreditType(String originalTransType) {
        if (originalTransType == null || originalTransType.isEmpty()) {
            return originalTransType;
        }
        return TRANS_TYPE_MAP.getOrDefault(originalTransType, originalTransType);
    }
    
    /**
     * 상품권정산용 Credit 거래유형 조회
     * 
     * @return "반품내수-비용"
     */
    public String getGiftCardCreditType() {
        return TRANS_TYPE_MAP.get("상품권정산");
    }
    
    /**
     * 매핑 존재 여부 확인
     * 
     * @param originalTransType 원본 거래유형
     * @return true: 매핑 존재, false: 매핑 없음
     */
    public boolean hasMappingFor(String originalTransType) {
        return TRANS_TYPE_MAP.containsKey(originalTransType);
    }
}
