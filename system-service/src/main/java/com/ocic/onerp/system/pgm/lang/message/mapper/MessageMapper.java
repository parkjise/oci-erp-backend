/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MessageMapper.java (system-service)
 * 설명        : 다국어 메시지 관리 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 * - 2025.12.01 : ckkim (LanguageMessageMapper에서 MessageMapper로 변경)
 */
package com.ocic.onerp.system.pgm.lang.message.mapper;

import com.ocic.onerp.system.pgm.lang.message.dto.MessageDto;
import com.ocic.onerp.system.pgm.lang.message.dto.request.MessageSearchRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MessageMapper {

  // ========== 조회 ==========
  /**
   * 검색 조건에 따른 다국어 메시지 목록 조회
   */
  List<MessageDto> searchMessageList(MessageSearchRequest request);

  /**
   * 다국어 메시지 상세 조회
   */
  MessageDto selectMessageByKey(@Param("lang") String lang, @Param("msgKey") String msgKey);

  // ========== CRUD ==========
  /**
   * 다국어 메시지 등록
   */
  int insertMessage(MessageDto messageDto);

  /**
   * 다국어 메시지 수정
   */
  int updateMessage(MessageDto messageDto);

  /**
   * 다국어 메시지 삭제
   */
  int deleteMessage(@Param("lang") String lang, @Param("msgKey") String msgKey);
}
