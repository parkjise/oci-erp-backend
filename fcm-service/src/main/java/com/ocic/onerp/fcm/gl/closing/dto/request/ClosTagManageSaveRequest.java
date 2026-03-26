/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosTagManageSaveRequest.java (fcm-service)
 * 설명        : 마감 TAG 관리 저장 요청 DTO
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.dto.request;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import com.ocic.onerp.fcm.gl.closing.dto.ClosTagManageDetailData;
import com.ocic.onerp.fcm.gl.closing.dto.ClosTagManageHderData;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "마감 TAG 관리 저장 요청 DTO")
public class ClosTagManageSaveRequest {
  
  @Schema(description = "헤더 목록")
  private List<ClosTagManageHderData> headerList;
  
  @Schema(description = "상세 목록")
  private List<ClosTagManageDetailData> detailList;
}


