/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FileDto.java (system-service)
 * 설명        : 파일 정보 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.common.file.dto;

import java.time.LocalDateTime;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "파일 정보 DTO")
public class FileDto {
  @Schema(description = "EAT_KEY", example = "1")
  private Long eatKey;
  
  @Schema(description = "EAT_IDX", example = "1")
  private String eatIdx;
  
  @Schema(description = "EDMS 이름", example = "문서명")
  private String edmsName;
  
  @Schema(description = "원본 파일명", example = "document.pdf")
  private String fileName;
  
  @Schema(description = "저장된 파일명", example = "1.pdf")
  private String remoteFile;
  
  @Schema(description = "저장 경로", example = "2025/11/17")
  private String remotePath;
  
  @Schema(description = "EDMS 코드", example = "EDMS001")
  private String edmsCode;
  
  @Schema(description = "파일 크기", example = "1024")
  private Long fileSize;
  
  @Schema(description = "정보", example = "추가 정보")
  private String information;
  
  @Schema(description = "생성일시")
  private LocalDateTime createDate;
  
  @Schema(description = "생성자", example = "USER001")
  private String createUser;
  
  @Schema(description = "생성자명", example = "홍길동")
  private String createUsername;
  
  @Schema(description = "수정일시")
  private LocalDateTime modifyDate;
  
  @Schema(description = "수정자", example = "USER001")
  private String modifyUser;
  
  @Schema(description = "수정자명", example = "홍길동")
  private String modifyUsername;
  
  @Schema(description = "부서코드", example = "DEPT001")
  private String deptcode;
  
  @Schema(description = "변경 웹 이미지", example = "N")
  private String changeWebimg;
  
  @Schema(description = "IO 플래그", example = "I")
  private String ioFlag;
  
  @Schema(description = "POLARIS ID")
  private String polarisId;
  
  @Schema(description = "POLARIS STAMP")
  private String polarisStamp;
  
  @Schema(description = "POLARIS STATUS")
  private String polarisStatus;
  
  @Schema(description = "확인 상태", example = "Y")
  private String confirmStatus;
}

