/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FileUploadRequest.java (system-service)
 * 설명        : 파일 업로드 요청 DTO (내부 DB 저장용 필드 포함)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 * - 2025.11.17 : ckkim (FileInsertRequest 통합)
 */
package com.ocic.onerp.system.common.file.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "파일 업로드 요청 DTO")
public class FileUploadRequest {
  @NotNull(message = "EAT_KEY는 필수입니다.")
  @Schema(description = "EAT_KEY", example = "1", required = true)
  private Long eatKey;
  
  @Schema(description = "EAT_IDX", example = "1")
  private String eatIdx;
  
  @Schema(description = "EDMS 이름", example = "문서명")
  private String edmsName;
  
  @Schema(description = "원본 파일명", example = "document.pdf")
  private String fileName;
  
  @Schema(description = "저장된 파일명", example = "uuid.pdf")
  private String remoteFile;
  
  @Schema(description = "저장 경로", example = "2025/11/17")
  private String remotePath;
  
  @Schema(description = "EDMS 코드", example = "EDMS001")
  private String edmsCode;
  
  @Schema(description = "파일 크기", example = "1024")
  private Long fileSize;
  
  @Schema(description = "정보", example = "추가 정보")
  private String information;
  
  @Schema(description = "부서코드", example = "DEPT001")
  private String deptcode;
  
  @Schema(description = "서브 디렉토리", example = "2025/11/17")
  private String subDir;
  
  @Schema(description = "변경 웹 이미지", example = "N")
  private String changeWebimg;
  
  @Schema(description = "IO 플래그", example = "I")
  private String ioFlag;
  
  @Schema(description = "생성자", example = "USER001")
  private String createUser;
  
  @Schema(description = "수정자", example = "USER001")
  private String modifyUser;
}

