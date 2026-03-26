/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ArReceiptsMapper.java (fcm-service)
 * 설명        : AR 수금 전표 처리 매퍼 (AR_RECEIPTS 패키지 대체)
 * 변경이력    :
 * - 2026.01.07 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ArReceiptsMapper {

        /**
         * 수금ID(seq)조회
         */
        Long selectReceiptID();

        /**
         * 수금 헤더 조회 (전표생성용)
         */
        Map<String, Object> selectReceiptHeader(@Param("receiptId") Long receiptId);

        /**
         * 전표ID로 수금 헤더 조회
         */
        Map<String, Object> selectReceiptHeaderBySlipId(@Param("accSlpId") Long accSlpId);

        /**
         * 수금 상세 목록 조회 (전표생성용)
         */
        List<Map<String, Object>> selectReceiptDetails(@Param("receiptId") Long receiptId);

        /**
         * 수금 헤더 전표ID 업데이트
         */
        void updateReceiptSlipId(@Param("receiptId") Long receiptId, @Param("slpHeaderId") Long slpHeaderId);

        /**
         * 수금 상세 전표ID 업데이트
         */
        void updateReceiptDetailSlipId(@Param("receiptId") Long receiptId, @Param("slpHeaderId") Long slpHeaderId,
                        @Param("glDate") String glDate);

        /**
         * 수금 상세 전표ID 초기화 (삭제용)
         */
        void clearReceiptDetailSlipId(@Param("slpHeaderId") Long slpHeaderId);

        /**
         * 수금 헤더 전표ID 초기화 (삭제용)
         */
        void clearReceiptSlipId(@Param("slpHeaderId") Long slpHeaderId);

        BigDecimal selectExchangeRate(@Param("glDate") String glDate, @Param("curr") String curr);

        int insertReceiptHeaderCopy(Map<String, Object> params);

        /**
         * 자동계정코드 조회 (f_get_auto_acc_cde)
         */
        String selectAutoAccCde(@Param("officeId") String officeId, @Param("module") String module,
                        @Param("type") String type, @Param("div") String div, @Param("cls") String cls);

        /**
         * 귀속사업장 조회 (f_get_rspn_office)
         */
        String selectRspnOffice(@Param("officeId") String officeId);

        /**
         * 공통기타코드 명 조회 (f_get_cmetc_name)
         */
        String selectCmetcName(@Param("officeId") String officeId, @Param("mainCode") String mainCode,
                        @Param("subCode") String subCode);

        /**
         * 영업기타코드 명 조회 (f_get_saetc_name)
         */
        String selectSaetcName(@Param("officeId") String officeId, @Param("mainCode") String mainCode,
                        @Param("subCode") String subCode);

        /**
         * 영업기타코드 약어 조회 (f_get_saetc_abbrv)
         */
        String selectSaetcAbbrv(@Param("officeId") String officeId, @Param("mainCode") String mainCode,
                        @Param("subCode") String subCode);

        /**
         * 귀속부서 조회 (f_get_dvs_cde)
         */
        String selectDvsCde(@Param("officeId") String officeId, @Param("deptCode") String deptCode);

        /**
         * 수금등록에서 수금타입 선택 시 계정코드 및 계정명
         */
        Map<String, Object> selectOnERPCodesAccData(Map<String, Object> params);

        List<Map<String, Object>> selectAutoApplyCandidates(Map<String, Object> params);

        void updateSalesMasterAmt(Map<String, Object> params);

        String selectLastItemGun(Map<String, Object> params);

        String selectInvItemGun(Map<String, Object> params);

        Long selectReceiptApplyIdSequence();

        void updateReceiptAttribute4(Map<String, Object> params);

        void updateSalesApplyAmtKr(Map<String, Object> params);

}
