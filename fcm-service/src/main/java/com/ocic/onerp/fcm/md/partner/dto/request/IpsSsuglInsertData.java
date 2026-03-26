/*
 * 프로젝트 명  : ONERP
 * 파일 명     : IpsSsuglInsertData.java (fcm-service)
 * 설명        : IPS.SSUGL 기록용 INSERT DTO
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
@Schema(description = "IPS.SSUGL 기록용 INSERT DTO")
public class IpsSsuglInsertData {

  @Schema(description = "회사코드")
  private String companyCode;

  @Schema(description = "협력사 코드(없는경우 사업자등록번호)")
  private String sellerCode;

  @Schema(description = "사업장코드")
  private String plantCode;

  @Schema(description = "업체명")
  private String sellerNameLoc;

  @Schema(description = "업체명(영어)")
  @Null
  @Setter(AccessLevel.NONE)
  private final String sellerNameEng = null;

  @Schema(description = "사업자 등록번호")
  private String irsNo;

  @Schema(description = "대표메일주소")
  private String email;

  @Schema(description = "대표전화번호")
  private String phoneNo;

  @Schema(description = "대표자명")
  private String ceoNameLoc;

  @Schema(description = "우편번호")
  private String zipCode;

  @Schema(description = "주소")
  private String addressLoc;

  @Schema(description = "상세주소")
  @Null
  @Setter(AccessLevel.NONE)
  private final String addressText = null;

  @Schema(description = "주소(영문)")
  @Null
  @Setter(AccessLevel.NONE)
  private final String addressEng = null;

  @Schema(description = "상세주소(영문)")
  @Null
  @Setter(AccessLevel.NONE)
  private final String addressTextEng = null;

  @Schema(description = "업종")
  private String industryType;

  @Schema(description = "업태")
  private String businessType;

  @Schema(description = "국가코드")
  private String country;

  @Schema(description = "삭제여부(Y:삭제,N:사용)")
  private String delFlag;

  @Schema(description = "인터페이스 처리 여부(세포아에서 I/F후 Y입력)")
  @Null
  @Setter(AccessLevel.NONE)
  private final String ifFlag = null;

  @Schema(description = "생성일자")
  @Setter(AccessLevel.NONE)
  private final LocalDateTime creationDate = LocalDateTime.now();

  @Schema(description = "세포아소프트 협력사코드")
  @Setter(AccessLevel.NONE)
  private final String baseCode = "Y";
}
