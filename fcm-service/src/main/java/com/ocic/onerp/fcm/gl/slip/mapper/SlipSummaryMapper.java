package com.ocic.onerp.fcm.gl.slip.mapper;

import com.ocic.onerp.fcm.gl.slip.dto.request.SlipSummaryRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipSummaryResponse;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface SlipSummaryMapper {

    /**
     * <pre>
     * 1. MethodName : selectStatementInfo
     * 2. Description: 전표 요약 목록을 조회합니다.
     * </pre>
     *
     * @param request 검색 요청 DTO
     * @return 전표 요약 목록
     */
    List<SlipSummaryResponse> selectStatementInfo(SlipSummaryRequest request);
}
