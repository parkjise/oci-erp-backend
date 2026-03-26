/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipRegistHderResponse.java (fcm-service)
 * 설명        : 전표 등록 헤더 응답 DTO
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

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "전표 등록 헤더 응답 DTO")
public class SlipRegistHderResponse {

  @Schema(description = "건설사무소ID", example = "OSE")
  private String bltOfficeId;

  @Schema(description = "건설부서회계전표", example = "MSD")
  private String bltDeptAckSlp;

  @Schema(description = "건설일자회계전표", example = "20251201")
  private String bltDateAckSlp;

  @Schema(description = "일련회계전표", example = "1")
  private String serAckSlp;

  @Schema(description = "작성부서", example = "136")
  private String makeDept;

  @Schema(description = "전표구분", example = "01")
  private String slipType;

  @Schema(description = "전표명", example = "일반전표")
  private String slipName;

  @Schema(description = "총합계금액", example = "1000000")
  private String sumTotAmt;

  @Schema(description = "최초입력", example = "Y")
  private String firstInput;

  @Schema(description = "차대개수", example = "2")
  private String crDbCnt;

  @Schema(description = "수정빈도", example = "1")
  private String udateFrq;

  @Schema(description = "승인자", example = "USER001")
  private String ackPer;

  @Schema(description = "승인일자", example = "20251201")
  private String ackDate;

  @Schema(description = "전기대상", example = "Y")
  private String exptnTgt;

  @Schema(description = "전표이체원천", example = "01")
  private String slipExptnSrc;

  @Schema(description = "전표이체원천명", example = "수동입력")
  private String slipExptnName;

  @Schema(description = "만들기사무소ID", example = "OSE")
  private String mkOfficeId;

  @Schema(description = "만들기부서실제증명", example = "MSD")
  private String mkDeptActCertf;

  @Schema(description = "만들기일자실제증명", example = "20251201")
  private String mkDateActCertf;

  @Schema(description = "일련실제증명", example = "1")
  private String serActCertf;

  @Schema(description = "조직ID", example = "ORG001")
  private String orgId;

  @Schema(description = "사용자ID", example = "USER001")
  private String userId;

  @Schema(description = "작업일자", example = "20251201")
  private String wrkDate;

  @Schema(description = "부서명", example = "재경팀")
  private String deptNme;

  @Schema(description = "부서약어", example = "재경")
  private String deptAbrrv;

  @Schema(description = "승인순서", example = "1")
  private String ackSeq;

  @Schema(description = "회계전표ID", example = "354676")
  private String slpHeaderId;

  @Schema(description = "키필드명", example = "SLP_HEADER_ID")
  private String keyFieldNames;

  @Schema(description = "키데이터유형", example = "VARCHAR2")
  private String keyDataType;

  @Schema(description = "키값", example = "354676")
  private String keyValue;

  @Schema(description = "화폐단위", example = "KRW")
  private String curUnit;

  @Schema(description = "환율유형", example = "Daily Rate")
  private String exchgRateType;

  @Schema(description = "환율", example = "1.0")
  private String exchgRate;

  @Schema(description = "은행코드", example = "001")
  private String bankCode;

  @Schema(description = "은행계좌", example = "123-456-789012")
  private String bankAccount;

  @Schema(description = "참조3", example = "REF3")
  private String reference3;

  @Schema(description = "참조4", example = "REF4")
  private String reference4;

  @Schema(description = "참조5", example = "REF5")
  private String reference5;

  @Schema(description = "참조2", example = "REF2")
  private String reference2;

  @Schema(description = "고객명", example = "삼성전자")
  private String custName;

  @Schema(description = "은행명", example = "KB국민은행")
  private String bankName;

  @Schema(description = "참조1", example = "REF1")
  private String reference1;

  @Schema(description = "자금코드", example = "CASH001")
  private String cashFlowCode;

  @Schema(description = "시산사업장", example = "HQ")
  private String dvs;

  @Schema(description = "적요", example = "전표 등록 테스트")
  private String description;

  @Schema(description = "참조10", example = "REF10")
  private String reference10;

  @Schema(description = "원천테이블", example = "ACACKSLPH")
  private String sourceTable;

  @Schema(description = "작성자명", example = "홍길동")
  private String makerName;

  @Schema(description = "작성자부서명", example = "재경팀")
  private String makerDeptName;

  @Schema(description = "원천테이블명", example = "회계전표헤더")
  private String srcTblNme;

  @Schema(description = "원천키", example = "354676")
  private String sourceKey;

  @Schema(description = "마감태그", example = "N")
  private String magamTag;

  @Schema(description = "마감GL태그", example = "N")
  private String magamGlTag;

  @Schema(description = "생성자", example = "ADMIN")
  private String createdBy;

  @Schema(description = "생성일시", example = "2025-12-01 10:00:00")
  private String creationDate;

  @Schema(description = "최종수정자", example = "ADMIN")
  private String lastUpdatedBy;

  @Schema(description = "최종수정일시", example = "2025-12-01 11:00:00")
  private String lastUpdateDate;

  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  private String programId;

  @Schema(description = "터미널ID", example = "LOCAL")
  private String terminalId;

  @Schema(description = "EAT키", example = "123456")
  private String eatKey;

  @Schema(description = "문서ID", example = "DOC001")
  private String docId;

  @Schema(description = "EDIM상태", example = "30")
  private String edimStatus;

  @Schema(description = "EDIM상태명", example = "완료")
  private String edimStatusName;

  @Schema(description = "승인순서", example = "1")
  private String appSeq;

  @Schema(description = "GL전표번호", example = "20251201-1")
  private String glSlipNo;

  @Schema(description = "부모조직ID", example = "P_ORG001")
  private String pOrg;

  @Schema(description = "속성10", example = "ATTR10")
  private String attribute10;

  @Schema(description = "속성8", example = "ATTR8")
  private String attribute8;

  @Schema(description = "SEGMENT6", example = "SEG6")
  private String segment6;

}
