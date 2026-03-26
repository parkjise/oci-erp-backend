/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipRegistListResponse.java (fcm-service)
 * 설명        : 전표 등록 목록 응답 DTO
 * 변경이력    :
 * - 2025.11.24 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "전표 등록 목록 응답 DTO")
public class SlipRegistListResponse {

  @Schema(description = "전기여부", example = "Y")
  private String exptnTgt;

  @Schema(description = "전표번호 (건설일자-일련번호)", example = "20251201-1")
  private String glNumber;

  @Schema(description = "적요", example = "전표 등록 테스트")
  private String description;

  @Schema(description = "전표구분명", example = "일반전표")
  private String slipTypeName;

  @Schema(description = "전표발생원천명", example = "수동입력")
  private String slipExptnSrcName;

  @Schema(description = "총합계금액", example = "1000000")
  private BigDecimal sumTotAmt;

  @Schema(description = "차대변건수", example = "2")
  private Integer crDbCnt;

  @Schema(description = "작성부서", example = "136")
  private String makeDept;

  @Schema(description = "작성부서명", example = "재경팀")
  private String makeDeptName;

  @Schema(description = "통화단위", example = "KRW")
  private String curUnit;

  @Schema(description = "환율타입", example = "Daily Rate")
  private String exchgRateType;

  @Schema(description = "환율", example = "1.0")
  private BigDecimal exchgRate;

  @Schema(description = "회계전표ID", example = "354676")
  private String slpHeaderId;

  @Schema(description = "전표구분", example = "01")
  private String slipType;

  @Schema(description = "전표발생원천", example = "01")
  private String slipExptnSrc;

  @Schema(description = "기본통화", example = "KRW")
  private String gCurr;

  @Schema(description = "기본통화소수점", example = "0")
  private String gCurrDeci;

  @Schema(description = "기본통화포맷", example = "###,###")
  private String gCurrFormat;

  @Schema(description = "거래처명", example = "삼성전자")
  private String custname;

  @Schema(description = "원천테이블", example = "ACACKSLPH")
  private String sourceTable;

  @Schema(description = "원천키명", example = "SLP_HEADER_ID")
  private String sourceKeyName;

  @Schema(description = "원천키", example = "354676")
  private String sourceKey;

  @Schema(description = "Detail 원천ID", example = "D001")
  private String dSourceId;

  @Schema(description = "사업부명", example = "본사")
  private String dvsName;

  @Schema(description = "건설부서회계전표", example = "MSD")
  private String bltDeptAckSlp;

  @Schema(description = "건설일자회계전표", example = "20251201")
  private String bltDateAckSlp;

  @Schema(description = "일련회계전표", example = "1")
  private String serAckSlp;

  @Schema(description = "생성자명", example = "홍길동")
  private String createdByName;

  @Schema(description = "생성일자", example = "2025-12-01 10:00:00")
  private String creationDate;

  @Schema(description = "최종수정자명", example = "홍길동")
  private String lastUpdatedByName;

  @Schema(description = "최종수정일자", example = "2025-12-01 11:00:00")
  private String lastUpdateDate;

  @Schema(description = "터미널ID", example = "LOCAL")
  private String terminalId;

  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  private String programId;

  @Schema(description = "승인자명", example = "김승인")
  private String ackPerName;

  @Schema(description = "승인일자", example = "2025-12-01 12:00:00")
  private String ackDate;

  @Schema(description = "첨부파일키", example = "123456")
  private String eatKey;

  @Schema(description = "문서ID", example = "DOC001")
  private String docId;

  @Schema(description = "전자문서상태", example = "30")
  private String edimStatus;

  @Schema(description = "전자문서상태명", example = "완료")
  private String edimStatusName;

  @Schema(description = "결재순서", example = "1")
  private Integer appSeq;

  @Schema(description = "속성8", example = "ATTR8")
  private String attribute8;

  @Schema(description = "속성10", example = "ATTR10")
  private String attribute10;

  @Schema(description = "참조1", example = "REF1")
  private String reference1;

  @Schema(description = "참조2", example = "REF2")
  private String reference2;

}
