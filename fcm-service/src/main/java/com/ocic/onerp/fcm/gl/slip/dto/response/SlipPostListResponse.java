/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipPostListResponse.java (fcm-service)
 * 설명        : 전표 전기 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.02 : LeeSangChan (최초 작성)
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
@Schema(description = "전표 전기 목록 응답 DTO")
public class SlipPostListResponse {

  @Schema(description = "선택여부", example = "N")
  private String chk;

  @Schema(description = "건설부서회계전표", example = "")
  private String bltDeptAckSlp;

  @Schema(description = "건설일자회계전표", example = "20251202")
  private String bltDateAckSlp;

  @Schema(description = "일련회계전표", example = "1")
  private String serAckSlp;

  @Schema(description = "작성부서", example = "")
  private String makeDept;

  @Schema(description = "작성부서명", example = "")
  private String mkDeptName;

  @Schema(description = "전표유형", example = "")
  private String slipType;

  @Schema(description = "총합계금액", example = "1000000")
  private BigDecimal sumTotAmt;

  @Schema(description = "승인일자", example = "")
  private String ackDate;

  @Schema(description = "적요", example = "")
  private String description;

  @Schema(description = "승인자", example = "")
  private String ackPer;

  @Schema(description = "전표발생원천", example = "")
  private String slipExptnSrc;

  @Schema(description = "전표발생원천명", example = "")
  private String slipExptnSrcNme;

  @Schema(description = "전기여부 (Y: 전기, N: 미전기)", example = "Y")
  private String exptnTgt;

  @Schema(description = "작성부서활동증명서", example = "")
  private String mkDeptActCertf;

  @Schema(description = "부서명", example = "")
  private String deptName;

  @Schema(description = "작성일자활동증명서", example = "")
  private String mkDateActCertf;

  @Schema(description = "일련활동증명서", example = "")
  private String serActCertf;

  @Schema(description = "전표유형명", example = "")
  private String slipTypeName;

  @Schema(description = "원천테이블명", example = "")
  private String sourceTableName;

  @Schema(description = "블록", example = "")
  private String blk;

  @Schema(description = "승인순번", example = "")
  private String ackSeq;

  @Schema(description = "사용자명", example = "")
  private String cBname;

  @Schema(description = "마감태그", example = "N")
  private String magamTag;

  @Schema(description = "마감태그2", example = "N")
  private String magamTag2;

  @Schema(description = "원천키", example = "")
  private String sourceKey;

  @Schema(description = "회계전표ID", example = "")
  private String slpHeaderId;

  @Schema(description = "기준화폐", example = "KRW")
  private String gCurr;

  @Schema(description = "기준화폐 소수점", example = "0")
  private String gCurrDeci;

  @Schema(description = "기준화폐 포맷", example = "###,###,###")
  private String gCurrFormat;

  @Schema(description = "전기일자", example = "2025-12-02")
  private String reference2;

  @Schema(description = "전기취소일자", example = "")
  private String reference4;

  @Schema(description = "거래처명", example = "")
  private String custname;

  @Schema(description = "원천테이블", example = "")
  private String sourceTable;

  @Schema(description = "디테일 원천ID", example = "")
  private String dSourceId;

  @Schema(description = "역전", example = "")
  private String reverse;

  @Schema(description = "문서상태", example = "")
  private String cdStatus;

  @Schema(description = "전자결재상태명", example = "")
  private String appStatusName;

  @Schema(description = "행 순번", example = "0")
  private Integer rowSeq;

  @Schema(description = "마스터ID", example = "")
  private String masterId;
}



