/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseRegistSaveRequest.java (fcm-service)
 * 설명        : 지출결의 등록 저장 요청 DTO
 * 변경이력    :
 * - 2026.01.21 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.request;

import java.util.List;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseRegistHderResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseRegistDetailResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseRegistVatResponse;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExpenseRegistSaveRequest {
    private ExpenseRegistHderResponse header;
    private List<ExpenseRegistDetailResponse> details;
    private List<ExpenseRegistVatResponse> vats;
}
