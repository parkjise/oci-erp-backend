package com.ocic.onerp.fcm.gl.slip.mapper;

import com.ocic.onerp.fcm.gl.slip.dto.request.SlipDetailsDrCrRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipDetailsDrCrResponse;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface SlipDetailsDrCrMapper {

    /**
     * <pre>
     * 1. MethodName : selectDRCRList
     * 2. Description: 전표 상세 차대불일치 목록을 조회합니다.
     * </pre>
     *
     * @param request 검색 요청 DTO
     * @return 전표 상세 차대불일치 목록
     */
    List<SlipDetailsDrCrResponse> selectDRCRList(SlipDetailsDrCrRequest request);
}
