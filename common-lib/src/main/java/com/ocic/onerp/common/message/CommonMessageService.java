/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CommonMessageService.java
 * 설명        : 다국어 메시지를 조회하고 관리하는 서비스 클래스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 * - 2025.12.01 : ckkim (MessageService에서 CommonMessageService로 변경)
 */
package com.ocic.onerp.common.message;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.message.mapper.CommonMessageMapper;
import com.ocic.onerp.common.message.model.OnerpLangMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.Optional;

@Slf4j
@Service
public class CommonMessageService {

  @Autowired(required = false)
  private CommonMessageMapper messageMapper;

  @Autowired(required = false)
  private CacheManager cacheManager;

  private static final String CACHE_NAME = "onerp_messages";

  /**
   * <pre>
   * 1. MethodName : getMessage
   * 2. Description: 주어진 메시지 키에 해당하는 다국어 메시지를 조회하고, 필요시 인자를 치환합니다.
   *                 lang 파라미터가 없거나 비어있는 경우 {@link LocaleContextHolder}에서 현재 요청의 Locale을 가져옵니다.
   *                 메시지 템플릿은 캐싱되고, 인자는 템플릿을 가져온 후 적용됩니다.
   * </pre>
   * 
   * @param messageKey 메시지 키 ({@link ErrorCode}의 messageKey와 매핑)
   * @param args 메시지에 치환될 인자들
   * @param lang 메시지 언어 (예: "ko", "en"). null 또는 빈 문자열인 경우 {@link LocaleContextHolder} 사용
   * @return 최종 메시지 문자열. 메시지를 찾을 수 없는 경우 messageKey 자체를 반환합니다.
   */
  public String getMessage(String messageKey, Object[] args, String lang) {
    Locale locale = Optional.ofNullable(lang).filter(s -> !s.isEmpty()).map(Locale::forLanguageTag)
        .orElse(LocaleContextHolder.getLocale());

    // 메시지 템플릿을 캐시에서 가져오거나 DB에서 조회
    String messageTemplate = getMessageTemplate(locale.getLanguage(), messageKey);

    if (messageTemplate != null) {
      // 인자가 있으면 템플릿에 인자 적용
      if (args != null && args.length > 0) {
        return MessageFormat.format(messageTemplate, args);
      } else {
        return messageTemplate;
      }
    } else {
      log.warn("Message not found in DB for key: {} (Lang: {}), returning default: {}", messageKey,
          locale.getLanguage(), messageKey);
      return messageKey;
    }
  }

  /**
   * 메시지 템플릿 조회 (캐싱됨, 인자 제외) CacheManager를 직접 사용하여 순환 참조 방지
   */
  private String getMessageTemplate(String lang, String messageKey) {
    if (cacheManager == null) {
      return getMessageFromDb(lang, messageKey);
    }

    Cache cache = cacheManager.getCache(CACHE_NAME);
    if (cache == null) {
      return getMessageFromDb(lang, messageKey);
    }

    String cacheKey = lang + "::" + messageKey;
    Cache.ValueWrapper wrapper = cache.get(cacheKey);
    if (wrapper != null) {
      return (String) wrapper.get();
    }

    // 캐시에 없으면 DB 조회
    String messageTemplate = getMessageFromDb(lang, messageKey);
    if (messageTemplate != null) {
      cache.put(cacheKey, messageTemplate);
    }

    return messageTemplate;
  }

  /**
   * <pre>
   * 1. MethodName : getMessage
   * 2. Description: 주어진 메시지 키와 인자들로 다국어 메시지를 조회합니다. 언어는 {@link LocaleContextHolder}에서 가져옵니다.
   * </pre>
   * 
   * @param messageKey 메시지 키
   * @param args 메시지에 치환될 인자들
   * @return 최종 메시지 문자열
   */
  public String getMessage(String messageKey, Object... args) {
    return getMessage(messageKey, args, null);
  }

  /**
   * <pre>
   * 1. MethodName : getMessageFromDb
   * 2. Description: DB에서 특정 언어와 메시지 키에 해당하는 메시지 내용을 조회합니다.
   *                 CommonMessageMapper가 없으면 null을 반환합니다 (Gateway에서도 사용 가능하도록 최소한의 MyBatis 설정 필요).
   * </pre>
   * 
   * @param lang 메시지 언어
   * @param messageKey 메시지 키
   * @return 조회된 메시지 내용. 없으면 null 반환.
   */
  private String getMessageFromDb(String lang, String messageKey) {
    // CommonMessageMapper가 없으면 null 반환 (메시지 조회 불가)
    if (messageMapper == null) {
      log.debug("CommonMessageMapper not available. Cannot retrieve message from DB for key: {}",
          messageKey);
      return null;
    }
    // lang이 null이거나 비어있으면 OnerpConstants.DEFAULT_LOCALE을 사용
    String finalLang =
        Optional.ofNullable(lang).filter(s -> !s.isEmpty()).orElse(OnerpConstants.DEFAULT_LOCALE);
    // messageMapper를 사용하여 DB 조회
    Optional<OnerpLangMessage> dbMsg = messageMapper.findByLangAndMsgKey(finalLang, messageKey);
    return dbMsg.map(OnerpLangMessage::getMsgContents).orElse(null);
  }
}

