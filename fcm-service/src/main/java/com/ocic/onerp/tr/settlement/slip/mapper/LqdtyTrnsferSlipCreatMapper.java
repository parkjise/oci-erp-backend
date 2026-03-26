package com.ocic.onerp.tr.settlement.slip.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.tr.settlement.slip.dto.request.LqdtyTrnsferSlipCreatAdjSaveRequest;
import com.ocic.onerp.tr.settlement.slip.dto.request.LqdtyTrnsferSlipCreatSrchRequest;
import com.ocic.onerp.tr.settlement.slip.dto.response.LqdtyTrnsferSlipCancelListResponse;
import com.ocic.onerp.tr.settlement.slip.dto.response.LqdtyTrnsferSlipCreatListResponse;

@Mapper
public interface LqdtyTrnsferSlipCreatMapper {
    List<LqdtyTrnsferSlipCreatListResponse> selectLqdtyTrnsferSlipCreatList(LqdtyTrnsferSlipCreatSrchRequest request);
    List<LqdtyTrnsferSlipCancelListResponse> selectLqdtyTrnsferSlipCancelList(LqdtyTrnsferSlipCreatSrchRequest request);
    
    int selectSlipCreatAt(LqdtyTrnsferSlipCreatSrchRequest request);
    long selectBatchId();
    long selectAdjId();
    
    void deleteAdj(LqdtyTrnsferSlipCreatSrchRequest request);
    Map<String, Object> selectLoanInfoForAdj(long asScheduleId);
    void createAdj(LqdtyTrnsferSlipCreatAdjSaveRequest request);
    
    void createLqdtyTrnsferSlipCmd(Map<String, Object> param);
    void cancelLqdtyTrnsferSlipCmd(Map<String, Object> param);

    void updateAdjSlpHeaderId(@Param("slpHeaderId") String slpHeaderId, @Param("asBatchId") String asBatchId);
    void deleteAdjBySlpHeaderId(@Param("slpHeaderId") Long slpHeaderId);
}
