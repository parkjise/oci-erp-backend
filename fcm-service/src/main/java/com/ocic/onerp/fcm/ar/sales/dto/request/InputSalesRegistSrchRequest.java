/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InputSalesRegistSrchRequest.java (fcm-service)
 * 설명        : 입력매출 등록 검색 요청 DTO
 * 변경이력    :
 * - 2026.01.14 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "입력매출 등록 검색 요청")
public class InputSalesRegistSrchRequest {

    // ==================== AS-IS 호환 파라미터 (실제 쿼리에서 사용) ====================
    
    @Schema(description = "매출 마스터 ID (AS-IS: AS_SLS_MST_ID)", example = "133244")
    private Long asSlsMstId;

    @Schema(description = "법인코드 (AS-IS: AS_OFFICE_ID)", example = "OSE")
    private String asOfficeId;
    
    @Schema(description = "기준통화 (AS-IS: AS_G_CURR)", example = "KRW")
    private String asGCurr;
    
    @Schema(description = "기준통화 소수점 (AS-IS: AS_G_CURR_DECI)", example = "0")
    private Integer asGCurrDeci;
    
    @Schema(description = "기준통화 포맷 (AS-IS: AS_G_CURR_FORMAT)", example = "#,##0")
    private String asGCurrFormat;

    @Schema(description = "매출번호 (selectSalesHeaderBySalesNo에서 사용)")
    private String salesNo;
}
