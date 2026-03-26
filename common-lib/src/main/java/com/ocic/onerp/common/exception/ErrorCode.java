/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ErrorCode.java
 * 설명        : 프로젝트 전체에서 사용되는 공통 에러 코드 정의 Enum
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {
  // 공통 오류
  /** 시스템 내부 오류 (HTTP 500) */
  SYSTEM_ERROR("5000", "MSG_CM_2472", HttpStatus.INTERNAL_SERVER_ERROR),
  /** 유효하지 않은 입력 값 (HTTP 400) */
  INVALID_INPUT("4000", "MSG_CM_2473", HttpStatus.BAD_REQUEST),
  /** 비밀번호 불일치 (HTTP 400) */
  INVALID_PASSWORD("4001", "MSG_AU_0001", HttpStatus.BAD_REQUEST),
  /** 접근 권한 없음 (HTTP 403) */
  ACCESS_DENIED("4003", "MSG_CM_2474", HttpStatus.FORBIDDEN),
  /**
   * 일반적인 비즈니스 로직 오류 (HTTP 400). String 메시지 코드만으로 OnerpBizException이 생성될 때 사용되며, 해당 String 메시지는
   * {@code MSG_CM_2475} 메시지의 인자로 전달됩니다.
   */
  DEFAULT_BIZ_ERROR("4004", "MSG_CM_2475", HttpStatus.BAD_REQUEST),
  /** 인증되지 않은 요청 (HTTP 401) */
  UNAUTHORIZED("4010", "MSG_CM_2476", HttpStatus.UNAUTHORIZED),
  /** 사용자(멤버)를 찾을 수 없음 (HTTP 404) */
  MEMBER_NOT_FOUND("4040", "MSG_AU_0002", HttpStatus.NOT_FOUND),
  /** 중복된 데이터 (HTTP 409) */
  DUPLICATE_ENTRY("4090", "MSG_CM_2477", HttpStatus.CONFLICT),

  /** 유효하지 않은 토큰 (HTTP 401) */
  TOKEN_INVALID("4011", "MSG_AU_0003", HttpStatus.UNAUTHORIZED),
  /** 만료된 토큰 (HTTP 401) */
  TOKEN_EXPIRED("4012", "MSG_AU_0004", HttpStatus.UNAUTHORIZED),
  /** 토큰을 찾을 수 없음 (HTTP 401) */
  TOKEN_NOT_FOUND("4013", "MSG_AU_0005", HttpStatus.UNAUTHORIZED),
  /** 데이터가 존재하지 않음 (HTTP 404) */
  DATA_NOT_FOUND("4042", "MSG_CM_2478", HttpStatus.NOT_FOUND),
  /** 게이트웨이 처리 중 오류 (HTTP 500) */
  GATEWAY_ERROR("5002", "MSG_CM_2479", HttpStatus.INTERNAL_SERVER_ERROR),
  /** 외부 서비스 호출 오류 (HTTP 500) */
  REMOTE_SERVICE_ERROR("5001", "MSG_CM_2480", HttpStatus.INTERNAL_SERVER_ERROR),
  /** 지원하지 않는 HTTP 메서드 (HTTP 405) */
  METHOD_NOT_SUPPORTED("4050", "MSG_CM_2481", HttpStatus.METHOD_NOT_ALLOWED),

  // 계정 잠금 관련 오류
  /** 계정이 잠겨있음 (HTTP 403) */
  ACCOUNT_LOCKED("4007", "MSG_AU_0006", HttpStatus.FORBIDDEN),
  /** 비밀번호 오류 횟수 초과 (HTTP 403) */
  PASSWORD_LOCK_EXCEEDED("4008", "MSG_AU_0007", HttpStatus.FORBIDDEN),
  /** 비밀번호 변경 필요 (HTTP 400) */
  PASSWORD_CHANGE_REQUIRED("4009", "MSG_AU_0008", HttpStatus.BAD_REQUEST),

  // 사용자 기간 관련 오류
  /** 사용 기간이 시작되지 않음 (HTTP 400) */
  PERIOD_NOT_START("4014", "MSG_AU_0009", HttpStatus.BAD_REQUEST),
  /** 사용 기간이 만료됨 (HTTP 400) */
  PERIOD_EXPIRED("4015", "MSG_AU_0010", HttpStatus.BAD_REQUEST),

  ;

  private final String code;
  private final String messageKey;
  private final HttpStatus httpStatus;
}
