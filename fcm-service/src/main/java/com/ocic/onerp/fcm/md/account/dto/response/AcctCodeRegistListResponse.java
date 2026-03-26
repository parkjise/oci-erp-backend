/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcntCodeListResponse.java (fcm-service)
 * 설명        : 계정코드 등록 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.08 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
@Schema(description = "계정코드 등록 조회 응답 DTO")
public class AcctCodeRegistListResponse {

    @Schema(description = "회사코드", example = "OSE")
    private String officeId;

    @Schema(description = "계정코드", example = "0000001")
    private String accCode;

    @Schema(description = "계정명", example = "")
    private String accName;

    @Schema(description = "계정영어명", example = "")
    private String accEngName;

    @Schema(description = "계정약명", example = "")
    private String accAbb;

    @Schema(description = "계정명1(GL제무재표)", example = "")
    private String accOutName1;

    @Schema(description = "계정명2", example = "")
    private String accOutName2;

    @Schema(description = "계정명3(원가출력명)", example = "")
    private String accOutName3;

    @Schema(description = "계정명4(계정+계정명)", example = "")
    private String accOutName4;

    @Schema(description = "계정대분류(상위계정코드1)", example = "")
    private String highAccCode1;

    @Schema(description = "계정대분류명(상위계정코드1명)", example = "")
    private String highAccName1;

    @Schema(description = "계정중분류(상위계정코드2)", example = "")
    private String highAccCode2;

    @Schema(description = "계정중분류명(상위계정코드2명)", example = "")
    private String highAccName2;

    @Schema(description = "계정소분류(상위계정코드3)", example = "")
    private String highAccCode3;

    @Schema(description = "계정소분류명(상위계정코드3명)", example = "")
    private String highAccName3;

    @Schema(description = "계정표시계정(상위계정코드4)", example = "")
    private String highAccCode4;

    @Schema(description = "계정표시계정명(상위계정코드4명)", example = "")
    private String highAccName4;

    @Schema(description = "상위계정코드5", example = "")
    private String highAccCode5;

    @Schema(description = "상위계정코드5명", example = "")
    private String highAccName5;

    @Schema(description = "일계표출력여부", example = "Y")
    private String dlyTbOutYn;

    @Schema(description = "GL사용여부", example = "Y")
    private String glOutYn;

    @Schema(description = "", example = "N")
    private String mnfCstOutYn;

    @Schema(description = "재무상태표 출력여부", example = "N")
    private String bsOutYn;

    @Schema(description = "손익계산서 출력여부", example = "N")
    private String isOutYn;

    @Schema(description = "선급비용여부", example = "N")
    private String prdExpnYn;

    @Schema(description = "Prepay YN(선급금여부)", example = "N")
    private String prepayAmtYn;

    @Schema(description = "시산표 출력여부", example = "Y")
    private String tbOutYn;

    @Schema(description = "실계정여부", example = "Y")
    private String actAccYn;

    @Schema(description = "관리번호1 사용여부", example = "2")
    private String accMgmtNbr1Opt;

    @Schema(description = "관리번호1 타입", example = "")
    private String accMgmtNbr1Type;

    @Schema(description = "관리번호2 사용여부", example = "2")
    private String accMgmtNbr2Opt;

    @Schema(description = "관리번호2 타입", example = "")
    private String accMgmtNbr2Type;

    @Schema(description = "REF 사용여부", example = "2")
    private String refOpt;

    @Schema(description = "REF 타입", example = "")
    private String refType;

    @Schema(description = "환율등 사용여부", example = "2")
    private String exchgRateOpt;

    @Schema(description = "환율등 타입", example = "")
    private String exchgRateType;

    @Schema(description = "단위등 사용여부", example = "2")
    private String unitOpt;

    @Schema(description = "단위등 타입", example = "")
    private String unitType;

    @Schema(description = "기타 사용여부", example = "2")
    private String etcOpt;

    @Schema(description = "기타 타입", example = "")
    private String etcType;

    @Schema(description = "발생일자 사용여부", example = "2")
    private String occurDateOpt;

    @Schema(description = "만기일자 사용여부", example = "2")
    private String maturDateOpt;

    @Schema(description = "공정코드 사용여부", example = "2")
    private String cstCdeOpt;

    @Schema(description = "품목군 사용여부", example = "2")
    private String finGdsGrpOpt;

    @Schema(description = "계정관리레벨", example = "1")
    private String accOutLvl;

    @Schema(description = "계정관리레벨", example = "0")
    private String accMgmtLvl;

    @Schema(description = "", example = "")
    private String bdgtCntlType;

    @Schema(description = "시산표 차대 출력구분", example = "1")
    private String tbBlncOutVndr;

    @Schema(description = "", example = "")
    private String bsPlOutType;

    @Schema(description = "", example = "N")
    private String blncArgmYn;

    @Schema(description = "접대비여부", example = "N")
    private String entItemYn;

    @Schema(description = "", example = "")
    private String zeroBlnc;

    @Schema(description = "지결입력여부", example = "N")
    private String cdtDbtYn;

    @Schema(description = "", example = "N")
    private String fundAckYn;

    @Schema(description = "", example = "N")
    private String saleUseYn;

    @Schema(description = "", example = "N")
    private String saleTrsfYn;

    @Schema(description = "", example = "")
    private String cashAccRap;

    @Schema(description = "", example = "N")
    private String etcMftuExpnYn;

    @Schema(description = "", example = "N")
    private String facTbAccYn;

    @Schema(description = "지출결의 표시여부", example = "N")
    private String cstPayYn;

    @Schema(description = "품목별배부", example = "N")
    private String cstDstYn;

    @Schema(description = "", example = "")
    private String dstStndCode;

    @Schema(description = "", example = "")
    private String cbCode;

    @Schema(description = "", example = "")
    private String slgOutKnd;

    @Schema(description = "", example = "N")
    private String alwcAccYn;

    @Schema(description = "", example = "")
    private String alwcAccCode;

    @Schema(description = "", example = "N")
    private String mbltAltYn;

    @Schema(description = "", example = "")
    private String mbltAltAccCode;

    @Schema(description = "", example = "")
    private String slgOutAccCode;

    @Schema(description = "", example = "")
    private String drCrBltVndr;

    @Schema(description = "", example = "")
    private String ldgrMgmtVndr;

    @Schema(description = "", example = "")
    private String bsAccCode;

    @Schema(description = "", example = "")
    private BigDecimal bsLineNo;

    @Schema(description = "", example = "")
    private String bsOutLoc;

    @Schema(description = "", example = "")
    private String bsAmtLoc;

    @Schema(description = "", example = "")
    private String bdgtMainDept;

    @Schema(description = "", example = "")
    private String domesAccCode;

    @Schema(description = "", example = "")
    private String tempDeptCode;

    @Schema(description = "CIP YN", example = "N")
    private String cipYn;

    @Schema(description = "출고시고정자산유형", example = "N")
    private String fundIcmExpnYn;

    @Schema(description = "", example = "")
    private String fundIcmExpnDr;

    @Schema(description = "", example = "")
    private String incrDecrTypeDr;

    @Schema(description = "", example = "")
    private String fundIcmExpnCr;

    @Schema(description = "", example = "")
    private String incrDecrTypeCr;

    @Schema(description = "", example = "N")
    private String actSstmSeinYn;

    @Schema(description = "고정자산 대분류 유형", example = "")
    private String actSstmTbl;

    @Schema(description = "실제원가배부계정여부", example = "N")
    private String saleSstmSeinYn;

    @Schema(description = "실제원가배부상위계정", example = "N")
    private String saleSstmTbl;

    @Schema(description = "귀속부서 여부", example = "Y")
    private String pssnDeptYn;

    @Schema(description = "자금코드", example = "")
    private String cashFlowCode;

    @Schema(description = "", example = "")
    private String accountVfType;

    @Schema(description = "손익분류항목", example = "")
    private String plType;

    @Schema(description = "", example = "")
    private String plTypeName;

    @Schema(description = "계정 LVL", example = "05")
    private String accLvl;

    @Schema(description = "", example = "")
    private BigDecimal acctYearSeq;

    @Schema(description = "사용여부", example = "Y")
    private String useYn;

    @Schema(description = "신규여부", example = "Y")
    private String newYn;

    @Schema(description = "", example = "")
    private String saleItemCode;

    @Schema(description = "과거코드", example = "")
    private String lagacyCode;

    @Schema(description = "", example = "")
    private String ifrsRollType;

    @Schema(description = "", example = "")
    private String ifrsAcntType;

    @Schema(description = "", example = "")
    private String ifrsDescription;

    @Schema(description = "", example = "")
    private String ifrsHierarchyCode;

    @Schema(description = "", example = "")
    private String ifrsParentFlexValue;

    @Schema(description = "", example = "")
    private String ifrsFlexValue;

    @Schema(description = "", example = "")
    private String ifrsSummaryFlag;

    @Schema(description = "", example = "")
    private BigDecimal ifrsLevelDetail;

    @Schema(description = "", example = "")
    private String ifrsPath;

    @Schema(description = "", example = "")
    private String ifrsCategory;

    @Schema(description = "", example = "")
    private BigDecimal ifrsOrderSeq;

    @Schema(description = "", example = "")
    private BigDecimal ifrsRevSign;

    @Schema(description = "원가분류항목", example = "")
    private String coType;

    @Schema(description = "", example = "")
    private String coTypeName;

    @Schema(description = "", example = "")
    private String acctType;

    @Schema(description = "관리원가집계항목", example = "")
    private String coHighCode;

    @Schema(description = "사용시작일자", example = "")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate effectiveDateFrom;

    @Schema(description = "사용종료일자", example = "")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate effectiveDateTo;

    @Schema(description = "", example = "")
    private String attribute1;

    @Schema(description = "", example = "")
    private String attribute2;

    @Schema(description = "", example = "")
    private String attribute3;

    @Schema(description = "", example = "")
    private String attribute4;

    @Schema(description = "", example = "")
    private String attribute5;

    @Schema(description = "", example = "")
    private String attribute6;

    @Schema(description = "", example = "")
    private String attribute7;

    @Schema(description = "", example = "")
    private String attribute8;

    @Schema(description = "", example = "")
    private String attribute9;

    @Schema(description = "", example = "")
    private String attribute10;

    @Schema(description = "생성자ID", example = "")
    private String createdBy;

    @Schema(description = "", example = "")
    private String createdByName;

    @Schema(description = "생성일시", example = "2025-12-01 15:32:41")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime creationDate;

    @Schema(description = "최종변경자ID", example = "")
    private String lastUpdatedBy;

    @Schema(description = "", example = "")
    private String lastUpdatedByName;

    @Schema(description = "최종수정일시", example = "2025-12-01 15:32:41")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime lastUpdateDate;

    @Schema(description = "프로그램ID", example = "")
    private String programId;

    @Schema(description = "작업자IP", example = "")
    private String terminalId;

    @Schema(description = "변동비/고정비 타입", example = "")
    private String vfType;

    @Schema(description = "증빙관리 사용여부", example = "N")
    private String evidenceYn;

}
