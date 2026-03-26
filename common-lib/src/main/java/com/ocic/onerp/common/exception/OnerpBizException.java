/*
 * 프로젝트 명  : ONERP
 * 파일 명     : OnerpBizException.java
 * 설명        : 프로젝트의 모든 비즈니스 로직 예외 처리를 위한 최상위 커스텀 예외 클래스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.exception;

import lombok.Getter;

@Getter
public class OnerpBizException extends RuntimeException {
  private static final long serialVersionUID = 5289083408681939653L;
  /** 에러 코드 */
  private final ErrorCode errorCode;
  /** 메시지에 전달될 인자 */
  private final Object[] args;
  /** 예외 발생 시 사용될 언어 */
  private final String lang;

  /**
   * <pre>
   * 1. MethodName : OnerpBizException
   * 2. Description: ErrorCode만으로 예외를 생성합니다. (기본 언어: 한국어)
   * </pre>
   * 
   * @param errorCode 발생한 예외에 대한 ErrorCode
   */
  public OnerpBizException(ErrorCode errorCode) {
    super(errorCode.getMessageKey());
    this.errorCode = errorCode;
    this.args = null;
    this.lang = "ko";
  }

  /**
   * <pre>
   * 1. MethodName : OnerpBizException
   * 2. Description: ErrorCode와 메시지 인자들로 예외를 생성합니다. (기본 언어: 한국어)
   * </pre>
   * 
   * @param errorCode 발생한 예외에 대한 ErrorCode
   * @param args 메시지에 치환될 인자들
   */
  public OnerpBizException(ErrorCode errorCode, Object... args) {
    super(errorCode.getMessageKey());
    this.errorCode = errorCode;
    this.args = args;
    this.lang = "ko";
  }

  /**
   * <pre>
   * 1. MethodName : OnerpBizException
   * 2. Description: ErrorCode, 언어, 메시지 인자들로 예외를 생성합니다.
   * </pre>
   * 
   * @param errorCode 발생한 예외에 대한 ErrorCode
   * @param lang 예외 메시지에 사용될 언어 (예: "ko", "en")
   * @param args 메시지에 치환될 인자들
   */
  public OnerpBizException(ErrorCode errorCode, String lang, Object... args) {
    super(errorCode.getMessageKey());
    this.errorCode = errorCode;
    this.args = args;
    this.lang = lang;
  }

  /**
   * <pre>
   * 1. MethodName : OnerpBizException
   * 2. Description: String 형태의 메시지 코드만으로 예외를 생성합니다.
   *                 이 경우 {@link ErrorCode#DEFAULT_BIZ_ERROR}를 기본으로 사용하며,
   *                 전달된 메시지 코드는 {@code
   * DEFAULT_BIZ_ERROR
   * }의 메시지 인자로 사용됩니다.
   *                 이는 프론트엔드에서 알림 메시지를 직접 처리할 때 유용합니다.
   * </pre>
   * 
   * @param messageCode 클라이언트에 전달될 상세 메시지 코드 또는 내용
   */
  public OnerpBizException(String messageCode) {
    super(ErrorCode.DEFAULT_BIZ_ERROR.getMessageKey());
    this.errorCode = ErrorCode.DEFAULT_BIZ_ERROR;
    this.args = new Object[] {messageCode};
    this.lang = "ko";
  }

  /**
   * <pre>
   * 1. MethodName : OnerpBizException
   * 2. Description: String 형태의 메시지 코드와 메시지 인자들로 예외를 생성합니다.
   *                 {@link ErrorCode#DEFAULT_BIZ_ERROR}를 기본으로 사용하며,
   *                 전달된 메시지 코드는 {@code
   * DEFAULT_BIZ_ERROR
   * }의 메시지 인자로 사용됩니다.
   *                 이는 프론트엔드에서 알림 메시지를 직접 처리할 때 유용합니다.
   * </pre>
   * 
   * @param messageCode 클라이언트에 전달될 상세 메시지 코드 또는 내용
   * @param args 메시지에 치환될 인자들
   */
  public OnerpBizException(String messageCode, Object... args) {
    super(ErrorCode.DEFAULT_BIZ_ERROR.getMessageKey());
    this.errorCode = ErrorCode.DEFAULT_BIZ_ERROR;
    if (args != null && args.length > 0) {
      Object[] combinedArgs = new Object[args.length + 1];
      combinedArgs[0] = messageCode;
      System.arraycopy(args, 0, combinedArgs, 1, args.length);
      this.args = combinedArgs;
    } else {
      this.args = new Object[] {messageCode};
    }
    this.lang = "ko";
  }

  /**
   * <pre>
   * 1. MethodName : OnerpBizException
   * 2. Description: String 형태의 메시지 코드와 언어 정보로 예외를 생성합니다.
   *                 {@link ErrorCode#DEFAULT_BIZ_ERROR}를 기본으로 사용하며,
   *                 전달된 메시지 코드는 {@code
   * DEFAULT_BIZ_ERROR
   * }의 메시지 인자로 사용됩니다.
   * </pre>
   * 
   * @param messageCode 클라이언트에 전달될 상세 메시지 코드 또는 내용
   * @param lang 예외 메시지에 사용될 언어 (예: "ko", "en")
   */
  public OnerpBizException(String messageCode, String lang) {
    super(ErrorCode.DEFAULT_BIZ_ERROR.getMessageKey());
    this.errorCode = ErrorCode.DEFAULT_BIZ_ERROR;
    this.args = new Object[] {messageCode};
    this.lang = lang;
  }

  /**
   * <pre>
   * 1. MethodName : withCombinedMessages
   * 2. Description: 통일된 방식으로 메시지를 조합하여 비즈니스 예외를 생성하는 정적 팩토리 메서드입니다.
   *                 (메시지키1, 메시지키2, 메시지키1 인자, 메시지키2 인자) 형태로 통일하여 사용합니다.
   *                 
   *                 프리픽스가 필요한 경우:
   *                 - 메시지키1에 프리픽스 메시지키를 사용 (예: "MSG_CM_PFX_0001")
   *                 - 메시지키1 인자에 행 번호를 포함 (예: new Object[] {3})
   *                 - 메시지키2에 실제 메시지키를 사용 (예: "MSG_CM_0088")
   *                 
   *                 프리픽스가 없는 경우:
   *                 - 메시지키1, 메시지키2에 실제 메시지키를 사용
   *                 - 각각의 인자 배열을 전달
   *                 
   *                 메시지키2가 null이면 메시지1만 사용합니다.
   * </pre>
   * 
   * @param messageKey1 첫 번째 메시지 키 (프리픽스 메시지키 또는 일반 메시지키)
   * @param messageKey2 두 번째 메시지 키 (null이면 메시지1만 사용)
   * @param messageArgs1 첫 번째 메시지에 전달될 인자 배열 (null 가능, 프리픽스인 경우 행 번호 포함)
   * @param messageArgs2 두 번째 메시지에 전달될 인자 배열 (null 가능)
   * @return OnerpBizException 인스턴스
   */
  public static OnerpBizException withCombinedMessages(
      String messageKey1, 
      String messageKey2, 
      Object[] messageArgs1, 
      Object[] messageArgs2) {
    // 메시지키2가 있으면 두 메시지 조합, 없으면 메시지1만 사용
    String combinedKey;
    if (messageKey2 != null && !messageKey2.isEmpty()) {
      combinedKey = String.format("@COMBINE:%s:%s", messageKey1, messageKey2);
    } else {
      combinedKey = String.format("@COMBINE:%s:", messageKey1);
    }
    
    Object[] args = new Object[] {combinedKey, messageArgs1, messageArgs2};
    return new OnerpBizException(ErrorCode.DEFAULT_BIZ_ERROR, args);
  }

  /**
   * <pre>
   * 1. MethodName : withCombinedMessages
   * 2. Description: 통일된 방식으로 메시지를 조합하여 비즈니스 예외를 생성하는 정적 팩토리 메서드입니다.
   *                 인자가 없는 경우 사용합니다.
   * </pre>
   * 
   * @param messageKey1 첫 번째 메시지 키
   * @param messageKey2 두 번째 메시지 키
   * @return OnerpBizException 인스턴스
   */
  public static OnerpBizException withCombinedMessages(String messageKey1, String messageKey2) {
    return withCombinedMessages(messageKey1, messageKey2, null, null);
  }

  /**
   * <pre>
   * 1. MethodName : withCombinedMessages
   * 2. Description: 통일된 방식으로 메시지를 조합하여 비즈니스 예외를 생성하는 정적 팩토리 메서드입니다.
   *                 메시지 1개만 사용하는 경우의 편의 메서드입니다.
   * </pre>
   * 
   * @param messageKey 메시지 키
   * @return OnerpBizException 인스턴스
   */
  public static OnerpBizException withCombinedMessages(String messageKey) {
    return withCombinedMessages(messageKey, null, null, null);
  }

}
