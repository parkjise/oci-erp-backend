/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcntInqirePopupListResponse.java (fcm-service)
 * 설명        : 계정조회 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.response;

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
@Schema(description = "계정조회 팝업 목록 응답 DTO")
public class AcntInqirePopupListResponse {

  @Schema(description = "대표사무소", example = "OSE")
  private String officeId;

  @Schema(description = "계정코드", example = "1110101")
  private String accCode;

  @Schema(description = "계정명", example = "현금")
  private String accName;

  @Schema(description = "계정영문명", example = "Cash")
  private String accEngName;

  @Schema(description = "계정약어", example = "CASH")
  private String accAbb;

  @Schema(description = "활성계정여부", example = "Y")
  private String actAccYn;

  @Schema(description = "계정레벨", example = "1")
  private String accLvl;

  @Schema(description = "계정출력명1", example = "현금")
  private String accOutName1;

  @Schema(description = "계정출력명2", example = "현금")
  private String accOutName2;

  @Schema(description = "계정출력명3", example = "현금")
  private String accOutName3;

  @Schema(description = "계정출력명4", example = "현금")
  private String accOutName4;

  @Schema(description = "상위계정코드1", example = "1110101")
  private String highAccCode1;

  @Schema(description = "상위계정코드2", example = "1110101")
  private String highAccCode2;

  @Schema(description = "상위계정코드3", example = "1110101")
  private String highAccCode3;

  @Schema(description = "상위계정코드4", example = "1110101")
  private String highAccCode4;

  @Schema(description = "상위계정코드5", example = "1110101")
  private String highAccCode5;

  @Schema(description = "일계표출력여부", example = "Y")
  private String dlyTbOutYn;

  @Schema(description = "총계정원장출력여부", example = "Y")
  private String glOutYn;

  @Schema(description = "제조원가출력여부", example = "N")
  private String mnfCstOutYn;

  @Schema(description = "대차대조표출력여부", example = "Y")
  private String bsOutYn;

  @Schema(description = "손익계산서출력여부", example = "N")
  private String isOutYn;

  @Schema(description = "시산표출력여부", example = "Y")
  private String tbOutYn;

  @Schema(description = "관리항목1필수여부", example = "N")
  private String accMgmtNbr1Opt;

  @Schema(description = "관리항목1유형", example = "00")
  private String accMgmtNbr1Type;

  @Schema(description = "관리항목2필수여부", example = "N")
  private String accMgmtNbr2Opt;

  @Schema(description = "관리항목2유형", example = "00")
  private String accMgmtNbr2Type;

  @Schema(description = "관련번호필수여부", example = "N")
  private String refOpt;

  @Schema(description = "관련번호유형", example = "00")
  private String refType;

  @Schema(description = "환율필수여부", example = "N")
  private String exchgRateOpt;

  @Schema(description = "환율유형", example = "00")
  private String exchgRateType;

  @Schema(description = "단위필수여부", example = "N")
  private String unitOpt;

  @Schema(description = "단위유형", example = "00")
  private String unitType;

  @Schema(description = "기타필수여부", example = "N")
  private String etcOpt;

  @Schema(description = "기타유형", example = "00")
  private String etcType;

  @Schema(description = "발생일자필수여부", example = "N")
  private String occurDateOpt;

  @Schema(description = "만기일자필수여부", example = "N")
  private String maturDateOpt;

  @Schema(description = "원가코드필수여부", example = "N")
  private String cstCdeOpt;

  @Schema(description = "재무재표그룹필수여부", example = "N")
  private String finGdsGrpOpt;

  @Schema(description = "계정출력레벨", example = "1")
  private String accOutLvl;

  @Schema(description = "계정관리레벨", example = "1")
  private String accMgmtLvl;

  @Schema(description = "예산통제유형", example = "1")
  private String bdgtCntlType;

  @Schema(description = "시산표잔액출력구분", example = "1")
  private String tbBlncOutVndr;

  @Schema(description = "대차대조표/손익계산서출력유형", example = "1")
  private String bsPlOutType;

  @Schema(description = "잔액정렬여부", example = "Y")
  private String blncArgmYn;

  @Schema(description = "접대비항목여부", example = "N")
  private String entItemYn;

  @Schema(description = "제로잔액", example = "0")
  private String zeroBlnc;

  @Schema(description = "생산비용여부", example = "N")
  private String prdExpnYn;

  @Schema(description = "채권채무여부", example = "N")
  private String cdtDbtYn;

  @Schema(description = "자금승인여부", example = "N")
  private String fundAckYn;

  @Schema(description = "매출사용여부", example = "Y")
  private String saleUseYn;

  @Schema(description = "매출이관여부", example = "N")
  private String saleTrsfYn;

  @Schema(description = "현금계정구분", example = "1")
  private String cashAccRap;

  @Schema(description = "기타제조비용여부", example = "N")
  private String etcMftuExpnYn;

  @Schema(description = "공장시산표계정여부", example = "N")
  private String facTbAccYn;

  @Schema(description = "원가지급여부", example = "N")
  private String cstPayYn;

  @Schema(description = "원가배부여부", example = "N")
  private String cstDstYn;

  @Schema(description = "배부기준코드", example = "001")
  private String dstStndCode;

  @Schema(description = "현금흐름코드", example = "001")
  private String cbCode;

  @Schema(description = "보조원장출력종류", example = "1")
  private String slgOutKnd;

  @Schema(description = "충당금계정여부", example = "N")
  private String alwcAccYn;

  @Schema(description = "충당금계정코드", example = "1000")
  private String alwcAccCode;

  @Schema(description = "이동대체여부", example = "N")
  private String mbltAltYn;

  @Schema(description = "이동대체계정코드", example = "1000")
  private String mbltAltAccCode;

  @Schema(description = "보조원장출력계정코드", example = "1000")
  private String slgOutAccCode;

  @Schema(description = "차대변구분", example = "D")
  private String drCrBltVndr;

  @Schema(description = "원장관리구분", example = "1")
  private String ldgrMgmtVndr;

  @Schema(description = "대차대조표계정코드", example = "1000")
  private String bsAccCode;

  @Schema(description = "대차대조표라인번호", example = "1")
  private String bsLineNo;

  @Schema(description = "대차대조표출력위치", example = "L")
  private String bsOutLoc;

  @Schema(description = "대차대조표금액위치", example = "R")
  private String bsAmtLoc;

  @Schema(description = "예산주관부서", example = "OSE")
  private String bdgtMainDept;

  @Schema(description = "국내계정코드", example = "1000")
  private String domesAccCode;

  @Schema(description = "임시부서코드", example = "OSE")
  private String tempDeptCode;

  @Schema(description = "자금수입비용여부", example = "N")
  private String fundIcmExpnYn;

  @Schema(description = "자금수입비용차변", example = "0")
  private String fundIcmExpnDr;

  @Schema(description = "증감유형차변", example = "1")
  private String incrDecrTypeDr;

  @Schema(description = "자금수입비용대변", example = "0")
  private String fundIcmExpnCr;

  @Schema(description = "증감유형대변", example = "1")
  private String incrDecrTypeCr;

  @Schema(description = "회계시스템승인여부", example = "N")
  private String actSstmSeinYn;

  @Schema(description = "회계시스템테이블", example = "TABLE")
  private String actSstmTbl;

  @Schema(description = "매출시스템승인여부", example = "N")
  private String saleSstmSeinYn;

  @Schema(description = "매출시스템테이블", example = "TABLE")
  private String saleSstmTbl;

  @Schema(description = "귀속부서여부", example = "N")
  private String pssnDeptYn;

  @Schema(description = "현금흐름코드", example = "1000")
  private String cashFlowCode;
}
