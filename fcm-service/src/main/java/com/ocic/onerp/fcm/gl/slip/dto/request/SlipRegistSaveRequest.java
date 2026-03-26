/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipRegistSaveRequest.java (fcm-service)
 * 설명        : 전표 등록 저장 요청 DTO (헤더 + 상세)
 * 변경이력    :
 * - 2025.11.24 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "전표 등록 저장 요청 DTO")
public class SlipRegistSaveRequest {
  
  @Schema(description = "전표 헤더 정보")
  private SlipRegistHderRequest header;
  
  @Schema(description = "전표 상세 목록")
  private List<SlipRegistDetailRequest> detailList;
}



