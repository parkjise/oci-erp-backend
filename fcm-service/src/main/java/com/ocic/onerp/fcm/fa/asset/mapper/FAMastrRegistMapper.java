
package com.ocic.onerp.fcm.fa.asset.mapper;

import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistDetail;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistMaster;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistDetailSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistTransSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.FAMastrRegistDeleteCheck;

@Mapper
public interface FAMastrRegistMapper {

        /**
         * 고정자산 마스터 목록 조회
         */
        List<FAMastrRegistMaster> selectHeaderList(FAMastrRegistSrchRequest request);

        /**
         * 고정자산 디테일(이력) 목록 조회
         */
        List<FAMastrRegistDetail> selectDetailList(FAMastrRegistDetailSrchRequest request);

        /**
         * 비망가액 조회
         */
        BigDecimal selectSalvageValue(@Param("officeId") String officeId);

        /**
         * 사업장간이동 검색 조회
         */
        List<FAMastrRegistMaster> selectTransAssetFind(FAMastrRegistTransSrchRequest request);

        /**
         * 고정자산 마스터 저장 (Insert)
         */
        int insertHeader(FAMastrRegistMaster master);

        /**
         * 고정자산 마스터 수정 (Update)
         */
        int updateHeader(FAMastrRegistMaster master);

        /**
         * 고정자산 마스터 삭제 (Delete)
         */
        int deleteHeader(FAMastrRegistMaster master);

        /**
         * 고정자산 히스토리 생성 (Insert)
         */
        int insertHistory(FAMastrRegistDetail history);

        int updateHistory(FAMastrRegistDetail history);

        int deleteHistory(FAMastrRegistDetail history);

        String selectMaxSeq(@Param("officeId") String officeId, @Param("assetCode") String assetCode);

        /**
         * 고정자산 히스토리 삭제 (Master 삭제 시 연쇄 삭제)
         */
        int deleteHistoryByAssetCode(FAMastrRegistMaster master);

        /**
         * 자산코드 중복 체크
         */
        int selectCountByAssetCode(@Param("officeId") String officeId, @Param("assetCode") String assetCode);

        /**
         * 마스터 ID 시퀀스 조회
         */
        Long selectAssetMasterSeq();

        /**
         * 히스토리 ID 시퀀스 조회
         */
        Long selectAssetHistorySeq();

        /**
         * 자산 히스토리 존재 여부 체크 (삭제 전 체크용)
         */
        FAMastrRegistDeleteCheck selectHistoryCheckForDelete(FAMastrRegistMaster master);

        /**
         * 자산코드 자동생성 설정 조회
         */
        String selectAutoNumConfig();

        /**
         * 자산코드 최대 시퀀스 조회
         */
        String selectMaxAssetCodeSeq(@Param("officeId") String officeId,
                        @Param("lcode") String lcode,
                        @Param("scode") String scode);

        // ====================================================
        // 전표 생성/삭제 관련 메서드 (P_CRT_SLIP, P_DEL_SLIP)
        // ====================================================

        /** 이력 단건 조회 (by ASSET_HIST_ID) */
        Map<String, Object> selectAssetHistoryById(@Param("assetHistId") Long assetHistId);

        /** 마스터 단건 조회 (by MASTER_ID) */
        Map<String, Object> selectAssetMasterById(@Param("masterId") Long masterId);

        /** 소분류 정보 조회 */
        Map<String, Object> selectFixScodeInfo(@Param("lcode") String lcode, @Param("scode") String scode);

        /** 이력 타입의 FIXSTS 속성 조회 */
        Map<String, Object> selectFixStsType(@Param("type") String type);

        /** 대표사업장 조회 */
        String getRpsnOffice(@Param("officeId") String officeId);

        /** 자동 계정코드 조회 */
        String getAutoAccCde(@Param("officeId") String officeId,
                        @Param("accType") String accType,
                        @Param("subType") String subType,
                        @Param("defaultCode") String defaultCode);

        /** CIP_CLEARING 조회 */
        String getCipClearing(@Param("rpsnOffice") String rpsnOffice);

        /** DVS 코드 조회 */
        String getDvsCde(@Param("officeId") String officeId, @Param("deptCde") String deptCde);

        /** 계정코드 관리번호 옵션 정보 조회 */
        Map<String, Object> selectAccountCodeInfo(@Param("officeId") String officeId, @Param("accCode") String accCode);

        /** 이력 전표ID 업데이트 (전표 생성 후) */
        int updateHistoryAccSlpId(@Param("assetHistId") Long assetHistId, @Param("accSlpId") Long accSlpId);

        /** 전표삭제 시 이력 전표ID NULL 처리 */
        int updateHistoryAccSlpIdNull(@Param("accSlpId") Long accSlpId);

        /** 마스터 상태 업데이트 */
        int updateMasterStatus(@Param("officeId") String officeId, @Param("assetCode") String assetCode);

        /** 이력 비고 업데이트 */
        int updateHistoryRemark(@Param("assetHistId") Long assetHistId,
                        @Param("officeId") String officeId,
                        @Param("remark") String remark);

        /** 이력 건수 조회 */
        int selectHistorySaveCount(@Param("officeId") String officeId, @Param("assetCode") String assetCode);

        /** 감가상각 최종 년월 조회 (이력 저장 시 마감 검증용) */
        String selectMaxTransYyyymm(@Param("officeId") String officeId, @Param("assetCode") String assetCode);

        /** 해당 자산의 해당 연도 이력 건수 조회 (년 이월 판단용, ASIS: selectAssetCount) */
        int selectAssetCountByYear(@Param("officeId") String officeId,
                        @Param("assetCode") String assetCode,
                        @Param("transDate") String transDate);
}
