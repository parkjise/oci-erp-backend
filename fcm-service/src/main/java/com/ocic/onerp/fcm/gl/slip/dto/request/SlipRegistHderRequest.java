/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipRegistHderRequest.java (fcm-service)
 * 설명        : 전표 등록 헤더 요청 DTO
 * 변경이력    :
 * - 2025.11.24 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.dto.request;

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
@Schema(description = "전표 등록 헤더 요청 DTO")
public class SlipRegistHderRequest {
  
  @Schema(description = "회계전표ID", example = "")
  private String slpHeaderId;
  
  @Schema(description = "건설사무소ID", example = "")
  private String bltOfficeId;
  
  @Schema(description = "건설부서회계전표", example = "")
  private String bltDeptAckSlp;
  
  @Schema(description = "건설일자회계전표", example = "")
  private String bltDateAckSlp;
  
  @Schema(description = "일련회계전표", example = "")
  private String serAckSlp;
  
  @Schema(description = "작성부서", example = "")
  private String makeDept;
  
  @Schema(description = "전표구분", example = "")
  private String slipType;
  
  @Schema(description = "총합계금액", example = "")
  private String sumTotAmt;
  
  @Schema(description = "최초입력", example = "")
  private String firstInput;
  
  @Schema(description = "차대개수", example = "")
  private String crDbCnt;
  
  @Schema(description = "수정빈도", example = "")
  private String udateFrq;
  
  @Schema(description = "승인자", example = "")
  private String ackPer;
  
  @Schema(description = "승인일자", example = "")
  private String ackDate;
  
  @Schema(description = "승인순번", example = "")
  private String ackSeq;
  
  @Schema(description = "전기대상", example = "")
  private String exptnTgt;
  
  @Schema(description = "전표이체원천", example = "")
  private String slipExptnSrc;
  
  @Schema(description = "만들기사무소ID", example = "")
  private String mkOfficeId;
  
  @Schema(description = "만들기부서실제증명", example = "")
  private String mkDeptActCertf;
  
  @Schema(description = "만들기일자실제증명", example = "")
  private String mkDateActCertf;
  
  @Schema(description = "일련실제증명", example = "")
  private String serActCertf;
  
  @Schema(description = "조직ID", example = "")
  private String orgId;
  
  @Schema(description = "사용자ID", example = "")
  private String userId;
  
  @Schema(description = "작업일자", example = "")
  private String wrkDate;
  
  @Schema(description = "적요", example = "")
  private String description;
  
  @Schema(description = "화폐단위", example = "")
  private String curUnit;
  
  @Schema(description = "환율유형", example = "")
  private String exchgRateType;
  
  @Schema(description = "환율", example = "")
  private String exchgRate;
  
  @Schema(description = "은행코드", example = "")
  private String bankCode;
  
  @Schema(description = "은행계좌", example = "")
  private String bankAccount;
  
  @Schema(description = "계정관리번호2", example = "")
  private String accMgmtNbr2;
  
  @Schema(description = "계정관리번호2유형", example = "")
  private String accMgmtNbr2Type;
  
  @Schema(description = "참조3", example = "")
  private String reference3;
  
  @Schema(description = "참조4", example = "")
  private String reference4;
  
  @Schema(description = "참조5", example = "")
  private String reference5;
  
  @Schema(description = "참조2", example = "")
  private String reference2;
  
  @Schema(description = "참조1", example = "")
  private String reference1;
  
  @Schema(description = "자금코드", example = "")
  private String cashFlowCode;
  
  @Schema(description = "시산사업장", example = "")
  private String dvs;
  
  @Schema(description = "참조6", example = "")
  private String reference6;
  
  @Schema(description = "참조7", example = "")
  private String reference7;
  
  @Schema(description = "참조8", example = "")
  private String reference8;
  
  @Schema(description = "참조9", example = "")
  private String reference9;
  
  @Schema(description = "참조10", example = "")
  private String reference10;
  
  @Schema(description = "원천테이블", example = "")
  private String sourceTable;
  
  @Schema(description = "키필드명", example = "")
  private String keyFieldNames;
  
  @Schema(description = "키데이터타입", example = "")
  private String keyDataType;
  
  @Schema(description = "키값", example = "")
  private String keyValue;
  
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
  
  @Schema(description = "EAT 키", example = "")
  private String eatKey;
  
  @Schema(description = "문서ID", example = "")
  private String docId;
  
  @Schema(description = "승인순번", example = "")
  private String appSeq;
  
  @Schema(description = "행상태 (C:생성, U:수정, D:삭제)", example = "C")
  private String rowStatus;
  
  @Schema(description = "생성자", example = "")
  private String createdBy;
  
  @Schema(description = "최종수정자", example = "")
  private String lastUpdatedBy;
  
  @Schema(description = "프로그램ID", example = "")
  private String programId;
  
  @Schema(description = "터미널ID", example = "")
  private String terminalId;
}



