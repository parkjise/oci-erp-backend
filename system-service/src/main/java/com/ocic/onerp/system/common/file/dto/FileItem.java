/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FileItem.java (system-service)
 * 설명        : 파일 정보 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.common.file.dto;

import java.time.LocalDateTime;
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
public class FileItem {
  private String uid;           // 파일 고유 ID (fileSeq를 문자열로)
  private String name;          // 원본 파일명 (originFileNm)
  private String status;        // 'done' | 'uploading' | 'error'
  private String url;           // 다운로드 URL
  private String thumbUrl;      // 미리보기 URL (이미지인 경우)
  private Long size;            // 파일 크기
  private String type;          // 파일 타입 (MIME type)
  
  // MCF_EDMS_FILE 테이블 정보
  private Long fileSeq;            // EAT_KEY (MCF_EDMS_FILE)
  private Long dataSeq;            // EAT_KEY (MCF_EDMS_FILE)
  private Long fileGrpSeq;         // 미사용 (향후 확장용)
  private String storedFileNm;     // REMOTE_FILE (MCF_EDMS_FILE)
  private LocalDateTime fileUploadDate;  // CREATE_DATE (MCF_EDMS_FILE)
}

