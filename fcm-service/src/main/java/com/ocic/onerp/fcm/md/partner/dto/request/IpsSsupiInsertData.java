/*
 * 프로젝트 명  : ONERP
 * 파일 명     : IpsSsupiInsertData.java (fcm-service)
 * 설명        : IPS.SSUPI 기록용 INSERT DTO
 * 변경이력    :
 * - 2025.12.03 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.request;

import jakarta.validation.constraints.Null;
import java.time.LocalDateTime;

import lombok.AccessLevel;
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
@Schema(description = "IPS.SSUPI 기록용 INSERT DTO")
public class IpsSsupiInsertData {

  @Schema(description = "회사코드")
  private String companyCode;

  @Schema(description = "협력사 코드")
  private String sellerCode;

  @Schema(description = "순번(협력사 별로 구분)")
  @Setter(AccessLevel.NONE)
  private final String seq = "1";

  @Schema(description = "사업장코드")
  private String plantCode;

  @Schema(description = "담당자명")
  private String userName;

  @Schema(description = "전화번호")
  private String phoneNo;

  @Schema(description = "휴대폰번호")
  private String mobileNo;

  @Schema(description = "이메일")
  private String email;

  @Schema(description = "삭제여부(Y:삭제,N:사용)")
  private String delFlag;

  @Schema(description = "인터페이스 처리 여부(세포아에서 I/F후 Y입력)")
  @Null
  @Setter(AccessLevel.NONE)
  private final String ifFlag = null;

  @Schema(description = "생성일자")
  @Setter(AccessLevel.NONE)
  private final LocalDateTime creationDate = LocalDateTime.now();

  @Schema(description = "세포아에서 전달한 협력사코드")
  @Setter(AccessLevel.NONE)
  private final String baseCode = "Y";
}
