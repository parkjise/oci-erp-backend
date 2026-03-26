/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipRegistDetailRequest.java (fcm-service)
 * 설명        : 전표 등록 상세 요청 DTO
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
@Schema(description = "전표 등록 상세 요청 DTO")
public class SlipRegistDetailRequest {
  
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
  
  @Schema(description = "순서회계전표", example = "")
  private String seqAckSlp;
  
  @Schema(description = "차대유형", example = "")
  private String drCrType;
  
  @Schema(description = "작성부서", example = "")
  private String makeDept;
  
  @Schema(description = "전표구분", example = "")
  private String slipType;
  
  @Schema(description = "계정코드", example = "")
  private String accCode;
  
  @Schema(description = "예산코드", example = "")
  private String bdgtCode;
  
  @Schema(description = "발생금액", example = "")
  private String occurAmt;
  
  @Schema(description = "비고", example = "")
  private String rem;
  
  @Schema(description = "시산사업장", example = "")
  private String dvs;
  
  @Schema(description = "귀속부서", example = "")
  private String pssnDept;
  
  @Schema(description = "전기대상", example = "")
  private String exptnTgt;
  
  @Schema(description = "전표이체원천", example = "")
  private String slipExptnSrc;
  
  @Schema(description = "계정관리번호1옵션", example = "")
  private String accMgmtNbr1Opt;
  
  @Schema(description = "계정관리번호1유형", example = "")
  private String accMgmtNbr1Type;
  
  @Schema(description = "계정관리번호1", example = "")
  private String accMgmtNbr1;
  
  @Schema(description = "계정관리번호2옵션", example = "")
  private String accMgmtNbr2Opt;
  
  @Schema(description = "계정관리번호2유형", example = "")
  private String accMgmtNbr2Type;
  
  @Schema(description = "계정관리번호2", example = "")
  private String accMgmtNbr2;
  
  @Schema(description = "계정관리번호3유형", example = "")
  private String accMgmtNbr3Type;
  
  @Schema(description = "계정관리번호3", example = "")
  private String accMgmtNbr3;
  
  @Schema(description = "자금수입지출코드", example = "")
  private String fundIcmExpnCde;
  
  @Schema(description = "발생일자", example = "")
  private String occurDate;
  
  @Schema(description = "만기일자", example = "")
  private String maturDate;
  
  @Schema(description = "단위", example = "")
  private String unit;
  
  @Schema(description = "환율", example = "")
  private String exchgRate;
  
  @Schema(description = "계정관련금액", example = "")
  private String accRelAmt;
  
  @Schema(description = "세금유형", example = "")
  private String taxType;
  
  @Schema(description = "부가가치세포함세금유형", example = "")
  private String vatWthTaxType;
  
  @Schema(description = "기업지출여부", example = "")
  private String entExpnYn;
  
  @Schema(description = "원가포함여부", example = "")
  private String cstInclsYn;
  
  @Schema(description = "원가코드", example = "")
  private String costCode;
  
  @Schema(description = "재무상품그룹코드", example = "")
  private String finGdsGrpCode;
  
  @Schema(description = "자금코드", example = "")
  private String cashFlowCode;
  
  @Schema(description = "이체재부서", example = "")
  private String trReDept;
  
  @Schema(description = "이체재유형", example = "")
  private String trReType;
  
  @Schema(description = "전송여부", example = "")
  private String sendYn;
  
  @Schema(description = "건설사무소ID이체", example = "")
  private String bltOfficeIdTrr;
  
  @Schema(description = "건설부서이체전표", example = "")
  private String bltDeptTrrSlp;
  
  @Schema(description = "건설일자이체전표", example = "")
  private String bltDateTrrSlp;
  
  @Schema(description = "일련이체전표", example = "")
  private String serTrrSlp;
  
  @Schema(description = "순서이체전표", example = "")
  private String seqTrrSlp;
  
  @Schema(description = "만들기사무소ID", example = "")
  private String mkOfficeId;
  
  @Schema(description = "만들기부서실제증명", example = "")
  private String mkDeptActCertf;
  
  @Schema(description = "만들기일자실제증명", example = "")
  private String mkDateActCertf;
  
  @Schema(description = "일련실제증명", example = "")
  private String serActCertf;
  
  @Schema(description = "순서실제증명", example = "")
  private String seqActCertf;
  
  @Schema(description = "고정자산등록여부", example = "")
  private String fixAssRgstYn;
  
  @Schema(description = "조직ID", example = "")
  private String orgId;
  
  @Schema(description = "사용자ID", example = "")
  private String userId;
  
  @Schema(description = "작업일자", example = "")
  private String wrkDate;
  
  @Schema(description = "승인순번", example = "")
  private String ackSeq;
  
  @Schema(description = "지급적용순번", example = "")
  private String paymentApplySeq;
  
  @Schema(description = "원천", example = "")
  private String fromSource;
  
  @Schema(description = "프로젝트코드", example = "")
  private String projectCode;
  
  @Schema(description = "품목코드", example = "")
  private String itemCode;
  
  @Schema(description = "채널1", example = "")
  private String channel1;
  
  @Schema(description = "채널2", example = "")
  private String channel2;
  
  @Schema(description = "채널3", example = "")
  private String channel3;
  
  @Schema(description = "품목세그먼트1", example = "")
  private String itemSegment1;
  
  @Schema(description = "품목세그먼트2", example = "")
  private String itemSegment2;
  
  @Schema(description = "품목세그먼트3", example = "")
  private String itemSegment3;
  
  @Schema(description = "화폐", example = "")
  private String curr;
  
  @Schema(description = "발생금액외화", example = "")
  private String occurAmtFr;
  
  @Schema(description = "환율유형", example = "")
  private String exRateType;
  
  @Schema(description = "이자율", example = "")
  private String intRate;
  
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



