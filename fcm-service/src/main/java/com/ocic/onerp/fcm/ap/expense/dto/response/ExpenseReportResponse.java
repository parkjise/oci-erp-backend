package com.ocic.onerp.fcm.ap.expense.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * 비용내역 조회 응답 DTO
 */
public class ExpenseReportResponse {

    /**
     * 비용내역 마스터 응답 DTO
     */
    @Getter
    @Setter
    @ToString
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "비용내역 마스터 조회 응답 DTO")
    public static class Master {

        /** Level 1 코드 */
        @Schema(description = "Level 1 코드")
        private String lvl1;

        /** Level 1 명 */
        @Schema(description = "Level 1 명")
        private String lvl1Nme;

        /** Level 2 코드 */
        @Schema(description = "Level 2 코드")
        private String lvl2;

        /** Level 3 코드 */
        @Schema(description = "Level 3 코드")
        private String lvl3;

        /** Level 4 코드 */
        @Schema(description = "Level 4 코드")
        private String lvl4;

        /** Level 5 코드 */
        @Schema(description = "Level 5 코드")
        private String lvl5;

        /** 화폐 */
        @Schema(description = "화폐")
        private String curr;

        /** 금액 */
        @Schema(description = "금액")
        private BigDecimal amt;

        /** 통화 포맷 */
        @Schema(description = "통화 포맷")
        private String eCurrFormat;
    }

    /**
     * 비용내역 상세 응답 DTO
     */
    @Getter
    @Setter
    @ToString
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "비용내역 상세 조회 응답 DTO")
    public static class Detail {

        /** Level 1 코드 */
        @Schema(description = "Level 1 코드")
        private String lvl1;

        /** Level 2 코드 */
        @Schema(description = "Level 2 코드")
        private String lvl2;

        /** Level 3 코드 */
        @Schema(description = "Level 3 코드")
        private String lvl3;

        /** Level 4 코드 */
        @Schema(description = "Level 4 코드")
        private String lvl4;

        /** Level 5 코드 */
        @Schema(description = "Level 5 코드")
        private String lvl5;

        /** Level 1 명 */
        @Schema(description = "Level 1 명")
        private String lvl1Nme;

        /** Level 2 명 */
        @Schema(description = "Level 2 명")
        private String lvl2Nme;

        /** Level 3 명 */
        @Schema(description = "Level 3 명")
        private String lvl3Nme;

        /** Level 4 명 */
        @Schema(description = "Level 4 명")
        private String lvl4Nme;

        /** Level 5 명 */
        @Schema(description = "Level 5 명")
        private String lvl5Nme;

        /** 원천 키 (지출결의번호) */
        @Schema(description = "원천 키 (지출결의번호)")
        private String srcKey;

        /** 순번 */
        @Schema(description = "순번")
        private String seq;

        /** 적요 */
        @Schema(description = "적요")
        private String description;

        /** 화폐 */
        @Schema(description = "화폐")
        private String curr;

        /** 차변금액 */
        @Schema(description = "차변금액")
        private BigDecimal drAmt;

        /** 대변금액 */
        @Schema(description = "대변금액")
        private BigDecimal crAmt;

        /** 전표번호 */
        @Schema(description = "전표번호")
        private String glKey;

        /** 계정코드 */
        @Schema(description = "계정코드")
        private String accCde;

        /** 계정명 */
        @Schema(description = "계정명")
        private String accNme;

        /** 귀속부서 */
        @Schema(description = "귀속부서")
        private String pssnDept;

        /** 귀속부서명 */
        @Schema(description = "귀속부서명")
        private String pssnDeptNme;

        /** 프로젝트 */
        @Schema(description = "프로젝트")
        private String project;

        /** 프로젝트명 */
        @Schema(description = "프로젝트명")
        private String projectNme;

        /** 관리번호(1)명 */
        @Schema(description = "관리번호(1)명")
        private String accMgmtNbr1Nme;

        /** 통화 포맷 */
        @Schema(description = "통화 포맷")
        private String eCurrFormat;
    }

    /**
     * 비용내역 월별 응답 DTO
     */
    @Getter
    @Setter
    @ToString
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "비용내역 월별 조회 응답 DTO")
    public static class Month {

        /** Level 1 코드 */
        @Schema(description = "Level 1 코드")
        private String lvl1;

        /** Level 2 코드 */
        @Schema(description = "Level 2 코드")
        private String lvl2;

        /** Level 3 코드 */
        @Schema(description = "Level 3 코드")
        private String lvl3;

        /** Level 4 코드 */
        @Schema(description = "Level 4 코드")
        private String lvl4;

        /** Level 5 코드 */
        @Schema(description = "Level 5 코드")
        private String lvl5;

        /** Level 1 명 */
        @Schema(description = "Level 1 명")
        private String lvl1Nme;

        /** Level 2 명 */
        @Schema(description = "Level 2 명")
        private String lvl2Nme;

        /** Level 3 명 */
        @Schema(description = "Level 3 명")
        private String lvl3Nme;

        /** Level 4 명 */
        @Schema(description = "Level 4 명")
        private String lvl4Nme;

        /** Level 5 명 */
        @Schema(description = "Level 5 명")
        private String lvl5Nme;

        /** 화폐 */
        @Schema(description = "화폐")
        private String curr;

        /** 통화 포맷 */
        @Schema(description = "통화 포맷")
        private String eCurrFormat;

        /** 년월 */
        @Schema(description = "년월")
        private String yyyymm;

        /** 금액 */
        @Schema(description = "금액")
        private BigDecimal amt;

        /** 사용자 */
        @Schema(description = "사용자")
        private String user;
    }

    /**
     * 비용내역 공정별 응답 DTO
     */
    @Getter
    @Setter
    @ToString
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "비용내역 공정별 조회 응답 DTO")
    public static class Process {

        /** Level 1 코드 */
        @Schema(description = "Level 1 코드")
        private String lvl1;

        /** Level 2 코드 */
        @Schema(description = "Level 2 코드")
        private String lvl2;

        /** Level 3 코드 */
        @Schema(description = "Level 3 코드")
        private String lvl3;

        /** Level 4 코드 */
        @Schema(description = "Level 4 코드")
        private String lvl4;

        /** Level 5 코드 */
        @Schema(description = "Level 5 코드")
        private String lvl5;

        /** Level 1 명 */
        @Schema(description = "Level 1 명")
        private String lvl1Nme;

        /** Level 2 명 */
        @Schema(description = "Level 2 명")
        private String lvl2Nme;

        /** Level 3 명 */
        @Schema(description = "Level 3 명")
        private String lvl3Nme;

        /** Level 4 명 */
        @Schema(description = "Level 4 명")
        private String lvl4Nme;

        /** Level 5 명 */
        @Schema(description = "Level 5 명")
        private String lvl5Nme;

        /** 화폐 */
        @Schema(description = "화폐")
        private String curr;

        /** 년월 */
        @Schema(description = "년월")
        private String yyyymm;

        /** 공정코드 */
        @Schema(description = "공정코드")
        private String cstCde;

        /** 공정명 */
        @Schema(description = "공정명")
        private String cstNme;

        /** 금액 */
        @Schema(description = "금액")
        private BigDecimal amt;

        /** 통화 포맷 */
        @Schema(description = "통화 포맷")
        private String eCurrFormat;

        /** 사용자 ID */
        @Schema(description = "사용자 ID")
        private String userId;
    }
}

