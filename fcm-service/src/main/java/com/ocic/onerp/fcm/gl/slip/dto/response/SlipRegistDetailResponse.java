/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipRegistDetailResponse.java (fcm-service)
 * 설명        : 전표 등록 상세 응답 DTO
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
@Schema(description = "전표 등록 상세 응답 DTO")
public class SlipRegistDetailResponse {
  
  @Schema(description = "건설사무소ID", example = "OSE")
  private String bltOfficeId;
  
  @Schema(description = "건설부서회계전표", example = "MSD")
  private String bltDeptAckSlp;
  
  @Schema(description = "건설일자회계전표", example = "20251201")
  private String bltDateAckSlp;
  
  @Schema(description = "일련회계전표", example = "1")
  private String serAckSlp;
  
  @Schema(description = "순서회계전표", example = "1")
  private String seqAckSlp;
  
  @Schema(description = "차대유형", example = "D")
  private String drCrType;
  
  @Schema(description = "작성부서", example = "136")
  private String makeDept;
  
  @Schema(description = "전표구분", example = "01")
  private String slipType;
  
  @Schema(description = "계정코드", example = "1001")
  private String accCode;
  
  @Schema(description = "예산코드", example = "BDGT001")
  private String bdgtCode;
  
  @Schema(description = "발생금액", example = "500000")
  private String occurAmt;
  
  @Schema(description = "비고", example = "비고내용")
  private String rem;
  
  @Schema(description = "시산사업장", example = "HQ")
  private String dvs;
  
  @Schema(description = "귀속부서", example = "136")
  private String pssnDept;
  
  @Schema(description = "부서명", example = "재경팀")
  private String deptName;
  
  @Schema(description = "전기대상", example = "Y")
  private String exptnTgt;
  
  @Schema(description = "전표이체원천", example = "01")
  private String slipExptnSrc;
  
  @Schema(description = "계정관리번호1유형", example = "01")
  private String accMgmtNbr1Type;
  
  @Schema(description = "계정관리번호1", example = "MGMT001")
  private String accMgmtNbr1;
  
  @Schema(description = "계정관리번호2유형", example = "02")
  private String accMgmtNbr2Type;
  
  @Schema(description = "계정관리번호2", example = "MGMT002")
  private String accMgmtNbr2;
  
  @Schema(description = "계정관리번호3유형", example = "03")
  private String accMgmtNbr3Type;
  
  @Schema(description = "계정관리번호3", example = "CUST001")
  private String accMgmtNbr3;
  
  @Schema(description = "자금수입지출코드", example = "FUND001")
  private String fundIcmExpnCde;
  
  @Schema(description = "발생일자", example = "20251201")
  private String occurDate;
  
  @Schema(description = "만기일자", example = "20251231")
  private String maturDate;
  
  @Schema(description = "단위", example = "KRW")
  private String unit;
  
  @Schema(description = "환율", example = "1.0")
  private String exchgRate;
  
  @Schema(description = "계정관련금액", example = "500000")
  private String accRelAmt;
  
  @Schema(description = "세금유형", example = "01")
  private String taxType;
  
  @Schema(description = "부가가치세포함세금유형", example = "01")
  private String vatWthTaxType;
  
  @Schema(description = "기업지출여부", example = "Y")
  private String entExpnYn;
  
  @Schema(description = "원가포함여부", example = "N")
  private String cstInclsYn;
  
  @Schema(description = "원가코드", example = "COST001")
  private String costCode;
  
  @Schema(description = "재무상품그룹코드", example = "FIN001")
  private String finGdsGrpCode;
  
  @Schema(description = "그룹명", example = "재무상품그룹1")
  private String grpName;
  
  @Schema(description = "자금코드", example = "CASH001")
  private String cashFlowCode;
  
  @Schema(description = "이체재부서", example = "137")
  private String trReDept;
  
  @Schema(description = "이체재유형", example = "01")
  private String trReType;
  
  @Schema(description = "전송여부", example = "Y")
  private String sendYn;
  
  @Schema(description = "건설사무소ID이체", example = "OSE")
  private String bltOfficeIdTrr;
  
  @Schema(description = "건설부서이체전표", example = "MSD")
  private String bltDeptTrrSlp;
  
  @Schema(description = "건설일자이체전표", example = "20251201")
  private String bltDateTrrSlp;
  
  @Schema(description = "일련이체전표", example = "1")
  private String serTrrSlp;
  
  @Schema(description = "순서이체전표", example = "1")
  private String seqTrrSlp;
  
  @Schema(description = "만들기사무소ID", example = "OSE")
  private String mkOfficeId;
  
  @Schema(description = "만들기부서실제증명", example = "MSD")
  private String mkDeptActCertf;
  
  @Schema(description = "만들기일자실제증명", example = "20251201")
  private String mkDateActCertf;
  
  @Schema(description = "일련실제증명", example = "1")
  private String serActCertf;
  
  @Schema(description = "순서실제증명", example = "1")
  private String seqActCertf;
  
  @Schema(description = "고정자산등록여부", example = "N")
  private String fixAssRgstYn;
  
  @Schema(description = "조직ID", example = "ORG001")
  private String orgId;
  
  @Schema(description = "사용자ID", example = "USER001")
  private String userId;
  
  @Schema(description = "작업일자", example = "20251201")
  private String wrkDate;
  
  @Schema(description = "프로젝트코드", example = "PRJ001")
  private String projectCode;
  
  @Schema(description = "프로젝트명", example = "프로젝트1")
  private String projectName;
  
  @Schema(description = "차변금액", example = "500000")
  private String drAmt;
  
  @Schema(description = "대변금액", example = "0")
  private String crAmt;
  
  @Schema(description = "차변관련금액", example = "500000")
  private String drRelAmt;
  
  @Schema(description = "대변관련금액", example = "0")
  private String crRelAmt;
  
  @Schema(description = "계정코드", example = "1001")
  private String accCodeDetail;
  
  @Schema(description = "계정명", example = "현금")
  private String accName;
  
  @Schema(description = "계정약어", example = "CASH")
  private String accAbb;
  
  @Schema(description = "실제계정여부", example = "Y")
  private String actAccYn;
  
  @Schema(description = "계정관리번호1옵션", example = "1")
  private String accMgmtNbr1Opt;
  
  @Schema(description = "계정관리번호2옵션", example = "1")
  private String accMgmtNbr2Opt;
  
  @Schema(description = "참조옵션", example = "Y")
  private String refOpt;
  
  @Schema(description = "참조유형", example = "01")
  private String refType;
  
  @Schema(description = "환율옵션", example = "Y")
  private String exchgRateOpt;
  
  @Schema(description = "환율유형", example = "Daily Rate")
  private String exchgRateType;

  @Schema(description = "환율유형(호환 필드)", example = "Daily Rate")
  private String exRateType;
  
  @Schema(description = "단위옵션", example = "Y")
  private String unitOpt;
  
  @Schema(description = "단위유형", example = "KRW")
  private String unitType;
  
  @Schema(description = "발생일자옵션", example = "Y")
  private String occurDateOpt;
  
  @Schema(description = "만기일자옵션", example = "Y")
  private String maturDateOpt;
  
  @Schema(description = "원가코드옵션", example = "Y")
  private String cstCdeOpt;
  
  @Schema(description = "재무상품그룹옵션", example = "Y")
  private String finGdsGrpOpt;
  
  @Schema(description = "기업항목여부", example = "Y")
  private String entItemYn;
  
  @Schema(description = "차대건설공급업자", example = "VNDR001")
  private String drCrBltVndr;
  
  @Schema(description = "귀속부서여부", example = "Y")
  private String pssnDeptYn;
  
  @Schema(description = "자금코드상세", example = "CASH001")
  private String cashFlowCodeDetail;
  
  @Schema(description = "예산통제유형", example = "01")
  private String bdgtCntlType;
  
  @Schema(description = "예산주부서", example = "136")
  private String bdgtMainDept;
  
  @Schema(description = "자금수입지출여부", example = "Y")
  private String fundIcmExpnYn;
  
  @Schema(description = "보호여부", example = "N")
  private String protectYn;
  
  @Schema(description = "고정여부", example = "N")
  private String fixYn;
  
  @Schema(description = "세금여부", example = "Y")
  private String taxYn;
  
  @Schema(description = "기업여부", example = "Y")
  private String entYn;
  
  @Schema(description = "계정상세여부", example = "Y")
  private String accDtlYn;
  
  @Schema(description = "부가가치세여부", example = "Y")
  private String vatYn;
  
  @Schema(description = "원화여부", example = "Y")
  private String wonYn;
  
  @Schema(description = "이체부가가치세여부", example = "N")
  private String trsVatYn;
  
  @Schema(description = "관리1명", example = "관리항목1명")
  private String mgmt1Nme;
  
  @Schema(description = "원가코드명", example = "원가코드명")
  private String costCodeName;
  
  @Schema(description = "지급만들기사무소ID", example = "OSE")
  private String payMkOfficeId;
  
  @Schema(description = "지급만들기부서지급증명", example = "MSD")
  private String payMkDeptPayCertf;
  
  @Schema(description = "지급만들기일자지급증명", example = "20251201")
  private String payMkDatePayCertf;
  
  @Schema(description = "지급일련지급증명", example = "1")
  private String paySerPayCertf;
  
  @Schema(description = "회계전표ID", example = "354676")
  private String slpHeaderId;
  
  @Schema(description = "지급적용순서", example = "1")
  private String paymentApplySeq;
  
  @Schema(description = "승인순서", example = "1")
  private String ackSeq;
  
  @Schema(description = "관리번호1유형명", example = "관리항목1유형")
  private String mgmtNbr1TypeNme;
  
  @Schema(description = "계정관리번호1명", example = "관리항목1명")
  private String accMgmtNbr1Nme;
  
  @Schema(description = "관리번호2유형명", example = "관리항목2유형")
  private String mgmtNbr2TypeNme;
  
  @Schema(description = "계정관리번호2명", example = "관리항목2명")
  private String accMgmtNbr2Nme;
  
  @Schema(description = "고객명", example = "삼성전자")
  private String custname;
  
  @Schema(description = "원천", example = "SOURCE001")
  private String fromSource;
  
  @Schema(description = "속성1", example = "ATTR1")
  private String attribute1;
  
  @Schema(description = "속성2", example = "ATTR2")
  private String attribute2;
  
  @Schema(description = "속성3", example = "ATTR3")
  private String attribute3;
  
  @Schema(description = "속성4", example = "ATTR4")
  private String attribute4;
  
  @Schema(description = "속성5", example = "ATTR5")
  private String attribute5;
  
  @Schema(description = "화폐", example = "KRW")
  private String curr;
  
  @Schema(description = "발생금액외화", example = "500000")
  private String occurAmtFr;
  
  @Schema(description = "이자율", example = "3.5")
  private String intRate;
  
  @Schema(description = "CASE", example = "CASE001")
  private String caseValue;
  
  @Schema(description = "서브모듈키", example = "SUB001")
  private String subModuleKey;
  
  @Schema(description = "원천테이블명", example = "회계전표상세")
  private String srcTblNme;
  
  @Schema(description = "E화폐포맷", example = "###,###")
  private String eCurrFormat;
  
  @Schema(description = "E화폐소수점", example = "0")
  private String eCurrDeci;
  
  @Schema(description = "E화폐환산율", example = "1.0")
  private String eCurrConvRate;
  
  @Schema(description = "G화폐", example = "KRW")
  private String gCurr;
  
  @Schema(description = "G화폐소수점", example = "0")
  private String gCurrDeci;
  
  @Schema(description = "G화폐포맷", example = "###,###")
  private String gCurrFormat;
  
  @Schema(description = "채널1", example = "CH1")
  private String channel1;
  
  @Schema(description = "채널2", example = "CH2")
  private String channel2;
  
  @Schema(description = "채널3", example = "CH3")
  private String channel3;
  
  @Schema(description = "품목세그먼트1", example = "SEG1")
  private String itemSegment1;
  
  @Schema(description = "품목세그먼트2", example = "SEG2")
  private String itemSegment2;
  
  @Schema(description = "품목세그먼트3", example = "SEG3")
  private String itemSegment3;
  
  @Schema(description = "품목코드", example = "ITEM001")
  private String itemCode;
  
  @Schema(description = "품목명", example = "품목1")
  private String itemName;
  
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
  
  @Schema(description = "부모조직ID", example = "P_ORG001")
  private String pOrg;
}




