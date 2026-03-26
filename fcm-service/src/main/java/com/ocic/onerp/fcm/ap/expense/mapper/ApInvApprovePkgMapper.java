/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApInvApprovePkgMapper.java (fcm-service)
 * 설명        : 지출결의 승인 및 전표 생성 Mapper Interface (AP_INV_APPROVE_PKG 변환)
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

@Mapper
public interface ApInvApprovePkgMapper {

        /**
         * 지출결의 헤더 조회 (전표 생성용)
         */
        Map<String, Object> selectExpenseHeaderForSlip(@Param("officeId") String officeId,
                        @Param("mkDept") String mkDept,
                        @Param("mkDate") String mkDate,
                        @Param("mkSer") Integer mkSer);

        /**
         * 지출결의 승인 대상 정보 조회 (docId 기반)
         */
        Map<String, Object> selectExpenseHeaderByDocId(@Param("docId") Long docId);

        /**
         * 생성된 전표 헤더 정보 조회 (ACACKSLPH)
         */
        Map<String, Object> selectSlipHeaderInfo(@Param("slpHeaderId") Long slpHeaderId);

        /**
         * 지출결의 상세 목록 조회 (전표 생성용)
         */
        List<Map<String, Object>> selectExpenseDetailsForSlip(@Param("officeId") String officeId,
                        @Param("mkDept") String mkDept,
                        @Param("mkDate") String mkDate,
                        @Param("mkSer") Integer mkSer);

        /**
         * 선급정산 내역 조회
         */
        Map<String, Object> selectPrepayApply(@Param("applySeq") Object applySeq);

        /**
         * 지출결의 상세 회계일자 업데이트
         */
        int updateDetailGlDate(Map<String, Object> params);

        /**
         * 지출결의 헤더 정보 업데이트 (전표 생성 전)
         */
        int updateHeaderBeforeSlip(Map<String, Object> params);

        /**
         * 전표 생성 후 지출결의 관련 테이블 업데이트 (P_UPT_AP_INV_SLIP)
         */
        int updateHeaderAfterSlip(Map<String, Object> params);

        int updateDetailAfterSlip(Map<String, Object> params);

        int updateVatAfterSlip(Map<String, Object> params);

        /**
         * 마감 여부 체크 (f_chk_closing_module)
         */
        String checkClosingModule(@Param("officeId") String officeId, @Param("module") String module,
                        @Param("date") String date);

        /**
         * 마감 여부 체크 (f_chk_closing)
         */
        String checkClosing(@Param("officeId") String officeId, @Param("date") String date);

        /**
         * 자동 계정 코드 조회 (f_get_auto_acc_cde)
         */
        String getAutoAccCode(@Param("officeId") String officeId, @Param("module") String module,
                        @Param("type") String type, @Param("subType") String subType, @Param("target") String target);

        /**
         * DVS 코드 조회 (f_get_dvs_cde)
         */
        String getDvsCode(@Param("officeId") String officeId, @Param("pssnDept") String pssnDept);

        /**
         * 자동 포스팅 여부 조회 (f_get_auto_post_yn)
         */
        String getAutoPostYn(@Param("officeId") String officeId, @Param("slipType") String slipType);

        /**
         * 포스팅 여부 조회 (f_get_post_yn)
         */
        String getPostYn(@Param("slpHeaderId") Long slpHeaderId);

        /**
         * GL 전표 라인 삭제
         */
        int deleteSlipLines(@Param("slpHeaderId") Long slpHeaderId);

        /**
         * GL 전표 헤더 삭제
         */
        int deleteSlipHeader(@Param("slpHeaderId") Long slpHeaderId);

        /**
         * 전표 삭제 후 지출결의 헤더 업데이트 (P_UPT_AP_INV_SLIP - 삭제 모드)
         */
        int updateHeaderAfterSlipDelete(Map<String, Object> params);

        /**
         * 전표 삭제 후 지출결의 상세 업데이트
         */
        int updateDetailAfterSlipDelete(Map<String, Object> params);

        /**
         * 전표 삭제 후 부가세 업데이트
         */
        int updateVatAfterSlipDelete(Map<String, Object> params);
}
