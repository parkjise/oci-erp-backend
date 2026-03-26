/**
 * 프로젝트 명 : ONERP
 * 파일 명 : ExpenseVatPopupSaveRequest.java
 * 설명 : 지출결의 부가세 팝업 저장 요청 DTO
 * 변경이력 :
 * - 2026.02.09 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.dto.request;

import com.ocic.onerp.fcm.ap.expense.popup.dto.ExpenseVatPopupDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Schema(description = "지출결의 부가세 팝업 저장 요청")
public class ExpenseVatPopupSaveRequest {

    @Schema(description = "부가세 데이터 목록")
    private List<ExpenseVatPopupDto> vatList;
}
