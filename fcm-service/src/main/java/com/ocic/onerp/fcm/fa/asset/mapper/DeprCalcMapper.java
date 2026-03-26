package com.ocic.onerp.fcm.fa.asset.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcDto;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcSearchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcActionRequest;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcGlData;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcAssetDto;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcHistoryDto;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcSlipDto;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcAccountMgmtDto;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcSlipHeaderDto;
import com.ocic.onerp.fcm.fa.asset.dto.DeprCalcGlInterfaceRequest;

@Mapper
public interface DeprCalcMapper {

        // 조회
        List<DeprCalcDto> selectHeaderList(DeprCalcSearchRequest request);

        List<DeprCalcGlData> selectGlData(DeprCalcSearchRequest request);

        // 감가상각 전 Validation
        int checkNextMonthHistory(DeprCalcSearchRequest request);

        int checkThisMonthHistory(DeprCalcSearchRequest request);

        // 감가상각 취소 (Java Service에서 트랜잭션으로 묶어서 호출)
        int updateAssetMasterCancel(DeprCalcActionRequest request);

        int deleteAssetHistoryCancel(DeprCalcActionRequest request);

        // ==========================================
        // P_CRT_DEPRE (감가상각 계산) 관련
        // ==========================================
        // 책임사업장 조회
        String selectRspnOffice(@Param("officeId") String officeId);

        // 감가상각 대상 자산 목록 조회 (Cursor c_depre_l 대체)
        List<DeprCalcAssetDto> selectAssetListForDepr(DeprCalcActionRequest request);

        // 마지막 자산이력 조회
        DeprCalcHistoryDto selectAssetHistoryLast(@Param("officeId") String officeId,
                        @Param("assetCode") String assetCode, @Param("seq") Integer seq);

        // 국고보조금 여부 조회
        String selectFixLcodeSubsidy(@Param("lcode") String lcode);

        // 자산이력 생성
        int insertAssetHistory(DeprCalcHistoryDto param);

        // Max Seq 조회 (insertAssetHistory 내부 혹은 별도 호출)
        Integer selectMaxAssetSeq(@Param("officeId") String officeId, @Param("assetCode") String assetCode);

        // ==========================================
        // P_CRT_DEPRE_SLIP (전표 생성) 관련
        // ==========================================
        // 이미 생성된 전표 존재 여부 확인
        String selectExistingSlipId(DeprCalcActionRequest request);

        // 전표 생성 대상 조회 (Cursor c_depre 대체)
        List<DeprCalcSlipDto> selectDepreciationSlipList(DeprCalcActionRequest request);

        // GL Interface Sequence 조회
        Long selectGlInterfaceSeq();

        // GL Interface Insert
        int insertGlInterface(DeprCalcGlInterfaceRequest param);

        // 계정 관리항목 옵션 조회
        DeprCalcAccountMgmtDto selectAccountMgmtOptions(@Param("officeId") String officeId,
                        @Param("accCode") String accCode);

        // 자산이력 전표번호 업데이트
        int updateAssetHistorySlipId(@Param("officeId") String officeId, @Param("dvs") String dvs,
                        @Param("transDate") String transDate, @Param("slipId") Long slipId);

        // ==========================================
        // P_DEL_DEPRE_SLIP (전표 삭제) 관련
        // ==========================================
        // 전표 헤더 정보 조회
        DeprCalcSlipHeaderDto selectSlipHeader(@Param("slipHeaderId") String slipHeaderId);

        // 자동전기 여부 조회
        String selectAutoPostYn(@Param("officeId") String officeId);

        // 전표 전기 여부 조회
        String selectPostYn(@Param("slipHeaderId") String slipHeaderId);

        // 전표 라인 삭제
        int deleteSlipLines(@Param("slipHeaderId") String slipHeaderId);

        // 전표 헤더 삭제
        int deleteSlipHeader(@Param("slipHeaderId") String slipHeaderId);

        // 자산이력 전표번호 초기화
        int updateAssetHistorySlipIdNull(@Param("slipHeaderId") String slipHeaderId);

        // GL_INTERFACE 관련 (전표 삭제용)
        // GL_INTERFACE JOB_ID 조회
        String selectGlInterfaceJobId(@Param("jobId") String jobId);

        // GL_INTERFACE 삭제
        int deleteGlInterface(@Param("jobId") String jobId);

        // 자산이력 전표번호 초기화 (slipHeaderId 기준)
        int updateAssetHistorySlipIdToNull(@Param("slipHeaderId") String slipHeaderId);
}
