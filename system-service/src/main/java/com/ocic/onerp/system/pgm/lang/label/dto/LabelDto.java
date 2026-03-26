/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LabelDto.java (system-service)
 * 설명        : 다국어 라벨 정보를 담는 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성, LanguageLabelDto에서 LabelDto로 변경)
 */
package com.ocic.onerp.system.pgm.lang.label.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * ONERP_LANG_LABLE 테이블의 데이터를 담는 DTO
 * 단순 단어형 라벨 데이터를 담습니다.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LabelDto {
  /**
   * 언어 코드 (예: "ko", "en")
   */
  private String locale;

  /**
   * 라벨 키
   */
  private String key;

  /**
   * 라벨 텍스트
   */
  private String label;

  /**
   * 라벨 설명 (tooltip 등에 사용, nullable)
   */
  private String desc;

  /**
   * 생성자
   */
  private String createdBy;

  /**
   * 생성일
   */
  private LocalDateTime creationDate;

  /**
   * 최종수정자
   */
  private String lastUpdatedBy;

  /**
   * 최종수정일
   */
  private LocalDateTime lastUpdateDate;

  /**
   * 수정프로그램
   */
  private String programId;

  /**
   * 수정IP
   */
  private String terminalId;

  /**
   * 원본 언어 코드 (수정 시 사용)
   */
  private String oriLocable;

  /**
   * 원본 레이블 키 (수정 시 사용)
   */
  private String oriLKey;
}

