
package com.ocic.onerp.com.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "주소 검색 팝업 요청 DTO")
public class AdresInqirePopupSrchRequest {

    @Schema(description = "검색어(도로명주소, 지번주소, 건물명 등)", example = "세종대로 209")
    private String keyword;

    @Schema(description = "현재 페이지 번호", example = "1")
    private int currentPage;

    @Schema(description = "페이지당 출력할 결과 Row 수", example = "10")
    private int countPerPage;

    @Schema(description = "검색결과형식", example = "json")
    private String resultType;
}
