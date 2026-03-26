/*
 * Project : ONERP
 * File Name : SalesConstants.java
 * Description : 매출 관련 상수
 * History :
 * - 2026.01.14 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.constants;

/**
 * 매출 관련 상수 클래스
 * - 하드코딩된 문자열을 상수로 관리
 */
public final class SalesConstants {
    
    private SalesConstants() {
        throw new IllegalStateException("Utility class");
    }
    
    // ========================================
    // Invoice Type (매출 유형)
    // ========================================
    
    /**
     * Invoice 유형: Invoice
     */
    public static final String INVOICE_TYPE_INVOICE = "Invoice";
    
    /**
     * Invoice 유형: Credit (반품)
     */
    public static final String INVOICE_TYPE_CREDIT = "Credit";
    
    // ========================================
    // Sales Type (매출 타입)
    // ========================================
    
    /**
     * 매출 타입: OM (Order Management)
     */
    public static final String SALES_TYPE_OM = "OM";
    
    /**
     * 매출 타입: Manual (수기 발생)
     */
    public static final String SALES_TYPE_MANUAL = "Manual";
    
    // ========================================
    // Complete Flag (확정 여부)
    // ========================================
    
    /**
     * 확정: Y
     */
    public static final String COMPLETE_Y = "Y";
    
    /**
     * 미확정: N
     */
    public static final String COMPLETE_N = "N";
    
    // ========================================
    // Split Flag (분할 여부)
    // ========================================
    
    /**
     * 분할: Y
     */
    public static final String SPLIT_Y = "Y";
    
    /**
     * 비분할: N
     */
    public static final String SPLIT_N = "N";
    
    // ========================================
    // Gift Card (상품권) 관련
    // ========================================
    
    /**
     * 상품권 품목 코드
     */
    public static final String GIFT_CARD_ITEM_CODE = "GIFT";
    
    /**
     * 상품권 부가세 코드 (31: 미발행)
     */
    public static final String GIFT_CARD_VAT_CODE = "31";
    
    /**
     * 상품권 수량 (고정)
     */
    public static final int GIFT_CARD_QUANTITY = -1;
    
    // ========================================
    // Row Status (rowStatus)
    // ========================================
    
    /**
     * 생성 (Create)
     */
    public static final String ROW_STATUS_CREATE = "C";
    
    /**
     * 수정 (Update)
     */
    public static final String ROW_STATUS_UPDATE = "U";
    
    /**
     * 삭제 (Delete)
     */
    public static final String ROW_STATUS_DELETE = "D";
    
    // ========================================
    // Apply Type (정산 타입)
    // ========================================
    
    /**
     * 정산 타입: Credit (반품)
     */
    public static final String APPLY_TYPE_CREDIT = "Credit";
    
    /**
     * 정산 타입: Adjust (조정)
     */
    public static final String APPLY_TYPE_ADJUST = "Adjust";
    
    // ========================================
    // 기타
    // ========================================
    
    /**
     * 매출번호 포맷 (10자리 제로패딩)
     */
    public static final String SALES_NO_FORMAT = "%010d";
    
    /**
     * 프로그램 ID
     */
    public static final String PROGRAM_ID = "InputSelngRegist";
}
