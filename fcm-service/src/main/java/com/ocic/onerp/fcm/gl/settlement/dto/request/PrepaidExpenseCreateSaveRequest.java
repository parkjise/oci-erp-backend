/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseCreateSaveRequest.java (fcm-service)
 * 설명        : 선급비용자료생성 저장 요청 DTO
 * 변경이력    :
 * - 2025.12.04 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.dto.request;

import java.util.List;

import com.ocic.onerp.fcm.gl.settlement.dto.PrepaidExpenseCreateHeaderData;
import com.ocic.onerp.fcm.gl.settlement.dto.PrepaidExpenseCreateDetailData;
import com.ocic.onerp.fcm.gl.settlement.dto.PrepaidExpenseCreateInvoiceLineData;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "선급비용자료생성 저장 요청 DTO")
public class PrepaidExpenseCreateSaveRequest {
  
  @Schema(description = "헤더 목록")
  private List<PrepaidExpenseCreateHeaderData> headerList;
  
  @Schema(description = "상세 목록")
  private List<PrepaidExpenseCreateDetailData> detailList;
  
  @Schema(description = "인보이스라인 목록")
  private List<PrepaidExpenseCreateInvoiceLineData> invoiceLineList;
}

