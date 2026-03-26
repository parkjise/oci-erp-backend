/*
 * 프로젝트 명  : ONERP
 * 파일 명     : GlInterfaceResultResponse.java (fcm-service)
 * 설명        : GL 인터페이스 처리 결과 응답 DTO
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.intrfc.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "GL 인터페이스 처리 결과 응답 DTO")
public class GlInterfaceResultResponse {

    @Schema(description = "처리결과(S:성공, E:에러)", example = "S")
    private String pResult;

    @Schema(description = "에러메시지", example = "")
    private String pErrbuff;

    @Schema(description = "전표헤더ID", example = "12345")
    private Long slpHeaderId;
}
