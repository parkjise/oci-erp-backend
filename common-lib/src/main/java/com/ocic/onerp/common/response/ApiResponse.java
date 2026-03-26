/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApiResponse.java
 * 설명        : 모든 API 응답의 표준 포맷을 정의하는 DTO.
 *               성공 여부, 응답 코드, 메시지, 그리고 실제 데이터를 포함합니다.
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.response;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.message.CommonMessageService;
import com.ocic.onerp.common.util.SpringContextHolder;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class ApiResponse<T> {
  private boolean success; // 요청 처리 성공 여부
  private String code; // 응답 코드 (성공: "2000", 실패: ErrorCode의 코드)
  private String message; // 사용자에게 보여줄 응답 메시지
  private T data; // 실제 응답 데이터

  /**
   * <pre>
   * 1. MethodName : ApiResponse (성공 응답)
   * 2. Description: 요청이 성공했을 때 사용하는 생성자.
   * </pre>
   * 
   * @param data 응답할 실제 데이터
   */
  public ApiResponse(T data) {
    this.success = true;
    this.code = "2000"; // 성공 코드
    this.message = "성공적으로 처리되었습니다.";
    this.data = data;
  }

  /**
   * <pre>
   * 1. MethodName : ApiResponse (성공 응답, 메시지 포함)
   * 2. Description: 요청이 성공했고, 특정 성공 메시지를 포함하고 싶을 때 사용하는 생성자.
   * </pre>
   * 
   * @param data    응답할 실제 데이터
   * @param message 사용자에게 보여줄 성공 메시지
   */
  public ApiResponse(T data, String message) {
    this.success = true;
    this.code = "2000"; // 성공 코드
    this.message = message;
    this.data = data;
  }

  /**
   * <pre>
   * 1. MethodName : ApiResponse (실패 응답 - ErrorCode 활용)
   * 2. Description: 요청이 실패했을 때 사용하는 생성자.
   * </pre>
   * 
   * @param errorCode 실패의 원인이 되는 {@link ErrorCode}
   * @param message   사용자에게 보여줄 실패 메시지
   */
  public ApiResponse(ErrorCode errorCode, String message) {
    this.success = false;
    this.code = errorCode.getCode();
    this.message = message;
    this.data = null;
  }

  /**
   * <pre>
   * 1. MethodName : ApiResponse (실패 응답 - 커스텀 코드 및 메시지)
   * 2. Description: 요청이 실패했을 때 사용하는 생성자 (ErrorCode가 아닌 커스텀 코드를 사용할 경우).
   * </pre>
   * 
   * @param code    실패 응답 코드
   * @param message 사용자에게 보여줄 실패 메시지
   */
  public ApiResponse(String code, String message) {
    this.success = false;
    this.code = code;
    this.message = message;
    this.data = null;
  }

  /**
   * <pre>
   * 1. MethodName : success
   * 2. Description: 성공 응답을 생성하는 팩토리 메소드.
   * </pre>
   * 
   * @param data 응답 데이터
   * @return 성공 ApiResponse 객체
   */
  public static <T> ApiResponse<T> success(T data) {
    return new ApiResponse<>(data);
  }

  /**
   * <pre>
   * 1. MethodName : success
   * 2. Description: 성공 응답을 생성하는 팩토리 메소드 (메시지 포함).
   * </pre>
   * 
   * @param data       응답 데이터
   * @param messageKey 메시지 키 (MessageService에 등록된 키)
   * @param args       메시지 포맷 인자 (선택)
   * @return 성공 ApiResponse 객체
   */
  public static <T> ApiResponse<T> success(T data, String messageKey, Object... args) {
    CommonMessageService messageService = SpringContextHolder.getBean(CommonMessageService.class);
    String resolved = messageService.getMessage(messageKey, args);
    return new ApiResponse<>(data, resolved);
  }

  /**
   * <pre>
   * 1. MethodName : fail
   * 2. Description: 실패 응답을 생성하는 팩토리 메소드.
   * </pre>
   * 
   * @param errorCode 실패 코드 {@link ErrorCode}
   * @param message   실패 메시지
   * @return 실패 ApiResponse 객체
   */
  public static <T> ApiResponse<T> fail(ErrorCode errorCode, String message) {
    return new ApiResponse<>(errorCode, message);
  }

  /**
   * <pre>
   * 1. MethodName : fail
   * 2. Description: 실패 응답을 생성하는 팩토리 메소드 (커스텀 코드 및 메시지).
   * </pre>
   * 
   * @param code    실패 코드
   * @param message 실패 메시지
   * @return 실패 ApiResponse 객체
   */
  public static <T> ApiResponse<T> fail(String code, String message) {
    return new ApiResponse<>(code, message);
  }
}
