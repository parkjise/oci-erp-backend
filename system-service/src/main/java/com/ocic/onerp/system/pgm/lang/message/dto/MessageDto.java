/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MessageDto.java (system-service)
 * 설명        : 다국어 메시지 정보 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 * - 2025.12.01 : ckkim (LanguageMessageDto에서 MessageDto로 변경)
 */
package com.ocic.onerp.system.pgm.lang.message.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 다국어 메시지 정보 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageDto {

  /**
   * 언어 코드
   */
  private String lang;

  /**
   * 메시지 키
   */
  private String msgKey;

  /**
   * 메시지 내용
   */
  private String msgContents;

  /**
   * 아이콘 타입
   */
  private String msgIconType;

  /**
   * 메시지 버튼 타입
   */
  private String msgButtonType;

  /**
   * 사용여부
   */
  private String isUse;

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
  private String oriLang;

  /**
   * 원본 메시지 키 (수정 시 사용)
   */
  private String oriMsgKey;
}

