/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MailConfig.java (common-lib)
 * 설명        : 메일 발송을 위한 공통 설정 클래스
 * 변경이력    :
 * - 2026.01.13 : AI Assistant (최초작성)
 */
package com.ocic.onerp.common.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.mail.MailSenderAutoConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
@ConditionalOnProperty(name = "spring.mail.host")
@Import(MailSenderAutoConfiguration.class)
public class MailConfig {
  // Spring Boot의 메일 자동 구성을 활성화합니다.
  // spring.mail.host 속성이 설정되어 있을 때만 활성화됩니다.
}