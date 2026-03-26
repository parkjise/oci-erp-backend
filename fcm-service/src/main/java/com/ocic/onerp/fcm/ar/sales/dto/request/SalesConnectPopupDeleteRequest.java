/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesConnectPopupDeleteRequest.java (fcm-service)
 * 설명        : 매출연결 팝업 미선택 항목 삭제 요청 DTO
 * 변경이력    :
 * - 2026.02.27 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@Schema(description = "매출연결 팝업 미선택 항목 삭제 요청 DTO")
public class SalesConnectPopupDeleteRequest {

    @Schema(description = "사용자ID (KEYNO)", example = "")
    private String userId;

    @Schema(description = "선택된 SLS_MST_ID 목록 (유지할 항목)")
    private List<String> mstIds;
}
