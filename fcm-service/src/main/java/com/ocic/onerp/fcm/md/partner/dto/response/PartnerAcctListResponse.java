/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerAcctListResponse.java (fcm-service)
 * 설명        : 거래처 계좌 등록 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "거래처 계좌 등록 목록 응답 DTO")
public class PartnerAcctListResponse {

  public static final String INOUT_TYPE___IN = "1";
  public static final String INOUT_TYPE___OUT = "2";

  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;
  
  @Schema(description = "거래처코드", example = "000001")
  private String custno;
  
  @Schema(description = "순번", example = "1")
  private Integer seq;
  
  @Schema(description = "계좌번호", example = "110-123-456789")
  private String acctNbr;
  
  @Schema(description = "은행코드", example = "001")
  private String bankCode;
  
  @Schema(description = "은행명", example = "한국은행")
  private String bankName;
  
  @Schema(description = "Default 여부", example = "Y")
  private String defaultYn;
  
  @Schema(description = "가상계좌 여부", example = "N")
  private String virtualAcctYn;
  
  @Schema(description = "예금주", example = "홍길동")
  private String depositor;
  
  @Schema(description = "입출금 구분 (1:입금, 2:출금)", example = "1")
  private String inoutType;
  
  @Schema(description = "비고", example = "")
  private String remark;
  
  @Schema(description = "Swift Code", example = "")
  private String swiftCode;
  
  @Schema(description = "화폐단위", example = "KRW")
  private String curr;
  
  @Schema(description = "DOC ID", example = "")
  private String docId;
  
  @Schema(description = "EAT KEY", example = "")
  private String eatKey;
}




