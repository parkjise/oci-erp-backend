/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FileSaveRequest.java (system-service)
 * 설명        : 파일 정보 저장 요청 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.common.file.dto;

import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "파일 정보 저장 요청 DTO")
public class FileSaveRequest {
  @Schema(description = "파일 목록")
  private List<FileItem> fileList;
}

