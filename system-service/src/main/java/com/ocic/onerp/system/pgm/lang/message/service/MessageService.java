/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MessageService.java (system-service)
 * 설명        : 다국어 메시지 관리 서비스
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 * - 2025.12.01 : ckkim (LanguageMessageService에서 MessageService로 변경)
 */
package com.ocic.onerp.system.pgm.lang.message.service;

import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.system.pgm.lang.message.dto.MessageDto;
import com.ocic.onerp.system.pgm.lang.message.dto.request.MessageSearchRequest;
import com.ocic.onerp.system.pgm.lang.message.dto.request.MessageSaveRequest;
import com.ocic.onerp.common.response.SaveResponse;
import com.ocic.onerp.system.pgm.lang.message.mapper.MessageMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 다국어 메시지 관리 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MessageService {

  private final MessageMapper messageMapper;

  // ========== 조회 ==========
  /**
   * 검색 조건에 따른 다국어 메시지 목록 조회
   */
  @Transactional(readOnly = true)
  public List<MessageDto> searchMessageList(MessageSearchRequest request) {
    return messageMapper.searchMessageList(request);
  }

  /**
   * 다국어 메시지 상세 조회
   */
  @Transactional(readOnly = true)
  public MessageDto selectMessageByKey(String lang, String msgKey) {
    MessageDto message = messageMapper.selectMessageByKey(lang, msgKey);
    if (message == null) {
      throw new OnerpBizException("MSG_SY_0117");
    }
    return message;
  }

  // ========== 저장 ==========
  /**
   * 다국어 메시지 저장 (추가/수정/삭제)
   */
  @Transactional
  public SaveResponse saveMessage(MessageSaveRequest request) {
    int insertCount = 0;
    int updateCount = 0;
    int deleteCount = 0;

    if (request.getMessages() == null || request.getMessages().isEmpty()) {
      return SaveResponse.builder()
          .result("S")
          .insertCount(0)
          .updateCount(0)
          .deleteCount(0)
          .message("저장할 데이터가 없습니다.")
          .build();
    }

    for (MessageSaveRequest.MessageItem item : request.getMessages()) {
      String rowStatus = item.getRowStatus();

      if ("C".equals(rowStatus)) {
        // 추가 (감사 필드는 인터셉터에서 자동 설정)
        MessageDto messageDto = MessageDto.builder()
            .lang(item.getLang())
            .msgKey(item.getMsgKey())
            .msgContents(item.getMsgContents())
            .msgIconType(item.getMsgIconType())
            .msgButtonType(item.getMsgButtonType())
            .build();
        insertCount += messageMapper.insertMessage(messageDto);
      } else if ("U".equals(rowStatus)) {
        // 수정 (감사 필드는 인터셉터에서 자동 설정)
        MessageDto messageDto = MessageDto.builder()
            .lang(item.getLang())
            .msgKey(item.getMsgKey())
            .msgContents(item.getMsgContents())
            .msgIconType(item.getMsgIconType())
            .msgButtonType(item.getMsgButtonType())
            .oriLang(item.getOriLang())
            .oriMsgKey(item.getOriMsgKey())
            .build();
        updateCount += messageMapper.updateMessage(messageDto);
      } else if ("D".equals(rowStatus)) {
        // 삭제
        deleteCount += messageMapper.deleteMessage(item.getLang(), item.getMsgKey());
      }
    }

    return SaveResponse.builder()
        .result("S")
        .insertCount(insertCount)
        .updateCount(updateCount)
        .deleteCount(deleteCount)
        .message("저장 성공")
        .build();
  }
}
