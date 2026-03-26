package com.ocic.onerp.fcm.md.other.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "법인카드등록 목록 응답 DTO")
public class CorpCardRegistListResponse {

    @Schema(description = "사무소ID", example = "OSE")
    private String officeId;

    @Schema(description = "카드번호", example = "0000134201")
    private String cardNbr;

    @Schema(description = "원카드번호(비교/변경추적용)", example = "0000134201")
    private String oriCardNbr;

    @Schema(description = "소지자명", example = "홍길동")
    private String mbrName;

    @Schema(description = "카드사코드", example = "KB")
    private String cardCo;

    @Schema(description = "카드사명", example = "국민카드")
    private String cardCoNm;

    @Schema(description = "발급일자", example = "20250101")
    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate issueDate;

    @Schema(description = "사용여부", example = "Y")
    private String useYn;

    @Schema(description = "공용여부", example = "N")
    private String commonYn;

    @Schema(description = "소지자(텍스트)", example = "홍길동")
    private String depositer;

    @Schema(description = "소지자ID(사번)", example = "E12345")
    private String depositerId;

    @Schema(description = "소지자FR(원천 컬럼)", example = "")
    private String depositerFr;

    @Schema(description = "만료일자", example = "20251231")
    @JsonFormat(pattern = "yyyyMMdd")
    private LocalDate expirationDate;

    @Schema(description = "계정코드", example = "111010")
    private String accCode;

    @Schema(description = "코스트코드", example = "COST001")
    private String costCode;

    @Schema(description = "거래처명(고객명)", example = "OCI정보통신")
    private String custname;

    @Schema(description = "계정명", example = "현금")
    private String accNme;

    @Schema(description = "코스트명", example = "본사")
    private String cstNme;

    @Schema(description = "차량번호", example = "12가3456")
    private String carNo;

    @Schema(description = "조직ID", example = "ORG001")
    private String orgId;

    @Schema(description = "카드관리자 사번", example = "E99999")
    private String ctrlUser;

    @Schema(description = "카드관리자명", example = "김관리")
    private String ctrlName;

    @Schema(description = "카드회사(원천 컬럼)", example = "")
    private String cardCompany;

    @Schema(description = "카드회사명(원천 컬럼)", example = "")
    private String cardComName;

    @Schema(description = "유효기간(원천 컬럼)", example = "")
    private String validity;

    @Schema(description = "결제은행코드", example = "004")
    private String settingBank;

    @Schema(description = "은행명", example = "국민은행")
    private String bankName;

    @Schema(description = "결제계좌번호", example = "123-456-7890")
    private String settingAcctno;

    @Schema(description = "전화번호", example = "02-0000-0000")
    private String tel;

    @Schema(description = "이전카드번호", example = "")
    private String beforeCard;

    @Schema(description = "생성자", example = "admin")
    private String createdBy;

    @Schema(description = "생성일시", example = "2025-01-01 10:00:00")
    private String creationDate;

    @Schema(description = "최종수정자", example = "admin")
    private String lastUpdatedBy;

    @Schema(description = "최종수정일시", example = "2025-01-02 10:00:00")
    private String lastUpdateDate;

    @Schema(description = "프로그램ID", example = "ACAC105E0")
    private String programId;

    @Schema(description = "터미널ID(IP 등)", example = "10.0.0.1")
    private String terminalId;

    @Schema(description = "문서ID(결재/EDMS)", example = "")
    private String docId;

    @Schema(description = "EAT_KEY(첨부키)", example = "")
    private String eatKey;

    @Schema(description = "사번(조인: PF_EMPLOYEE)", example = "E12345")
    private String empCd;

    @Schema(description = "사용자명(조인: PF_EMPLOYEE)", example = "홍길동")
    private String userNm;

    @Schema(description = "부서코드(조인: PF_EMPLOYEE)", example = "D001")
    private String deptCd;

    @Schema(description = "부서명", example = "재무팀")
    private String deptNm;

    @Schema(description = "직급명", example = "대리")
    private String pstnName;

    @Schema(description = "직급명2", example = "")
    private String pstnName2;

}