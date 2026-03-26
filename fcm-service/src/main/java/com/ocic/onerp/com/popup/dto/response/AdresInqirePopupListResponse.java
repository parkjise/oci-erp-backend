
package com.ocic.onerp.com.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "주소 검색 팝업 응답 DTO")
public class AdresInqirePopupListResponse {

    @Schema(description = "전체 도로명주소")
    private String roadAddr;

    @Schema(description = "지번 정보")
    private String jibunAddr;

    @Schema(description = "우편번호")
    private String zipNo;

    @Schema(description = "총 검색 데이터 수")
    private String totalCount;

    @Schema(description = "페이지 번호")
    private String currentPage;

    @Schema(description = "페이지당 출력할 결과 Row 수")
    private String countPerPage;

    @Schema(description = "에러 코드")
    private String errorCode;

    @Schema(description = "에러 메시지")
    private String errorMessage;
}
