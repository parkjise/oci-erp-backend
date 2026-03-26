/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CommonMessageMapper.java
 * 설명        : 다국어 메시지 정보에 접근하기 위한 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 * - 2025.12.01 : ckkim (MessageMapper에서 CommonMessageMapper로 변경)
 */
package com.ocic.onerp.common.message.mapper;

import com.ocic.onerp.common.message.model.OnerpLangMessage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Mapper
@Repository
public interface CommonMessageMapper {
  /**
   * <pre>
   * 1. MethodName : findByLangAndMsgKey
   * 2. Description: 언어(LANG)와 메시지 키(MSG_KEY)로 메시지를 조회합니다.
   * </pre>
   * 
   * @param lang 메시지 언어
   * @param msgKey 메시지 키
   * @return Optional로 감싸진 OnerpLangMessage 객체
   */
  Optional<OnerpLangMessage> findByLangAndMsgKey(@Param("lang") String lang,
      @Param("msgKey") String msgKey);
}

