/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentCndRegistListResponse.java (fcm-service)
 * 설명        : 지급조건 등록 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.15 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "지급조건 등록 목록 응답 DTO")
public class PaymentCndRegistListResponse {

  public static final String TERMS_TYPE___AR = "A";
  public static final String TERMS_TYPE___AP = "B";
  public static final String TERMS_TYPE___CM = "C";
  public static final String HOLIDAY_PAY_TYPE___SAMEDAY = "S";   // 지급 조건 - 당일
  public static final String HOLIDAY_PAY_TYPE___NEXTDAY = "N";   // 지급 조건 - 익일
  public static final String HOLIDAY_PAY_TYPE___PREVDAY = "P";   // 지급 조건 - 이전

  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;
  
  @Schema(description = "지급조건코드", example = "급여_익월25일")
  private String termsCode;
  
  @Schema(description = "지급조건명", example = "급여_익월25일")
  private String termsName;
  
  @Schema(description = "구분 (A: AR, B: AP, C: CM)", example = "A")
  private String termsType;
  
  @Schema(description = "기준일자", example = "15")
  private Integer cutOfDate;
  
  @Schema(description = "말일여부", example = "Y")
  private String monthOfLast;
  
  @Schema(description = "공휴일지급구분 (S: 당일, N: 익일, P: 이전)", example = "P")
  private String holidayPayType;
  
  @Schema(description = "+월수", example = "1")
  private Integer monthForword;
  
  @Schema(description = "+일수(+월수후)", example = "10")
  private Integer dayOfMonth;
  
  @Schema(description = "특정일", example = "15")
  private Integer dateForword;
  
  @Schema(description = "+일수", example = "5")
  private Integer days;
  
  @Schema(description = "어음만기일수", example = "30")
  private Integer noteDueDays;
  
  @Schema(description = "사용여부", example = "Y")
  private String useYn;
  
  @Schema(description = "속성1", example = "")
  private String attribute1;
  
  @Schema(description = "속성2", example = "")
  private String attribute2;
  
  @Schema(description = "속성3", example = "")
  private String attribute3;
  
  @Schema(description = "속성4", example = "")
  private String attribute4;
  
  @Schema(description = "속성5", example = "")
  private String attribute5;
  
  @Schema(description = "속성6", example = "")
  private String attribute6;
  
  @Schema(description = "속성7", example = "")
  private String attribute7;
  
  @Schema(description = "속성8", example = "")
  private String attribute8;
  
  @Schema(description = "속성9", example = "")
  private String attribute9;
  
  @Schema(description = "속성10", example = "")
  private String attribute10;
  
  @Schema(description = "구코드ID", example = "")
  private String oldTermsCode;
}
