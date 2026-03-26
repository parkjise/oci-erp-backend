package com.ocic.onerp.fcm.gl.slip.mapper;

import com.ocic.onerp.fcm.gl.slip.dto.request.SlipDetailsRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipDetailsResponse;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface SlipDetailsMapper {

    /**
     * <pre>
     * 1. MethodName : selectDetailList
     * 2. Description: 전표 상세 목록을 조회합니다.
     * </pre>
     *
     * @param request 검색 요청 DTO
     * @return 전표 상세 목록
     */
    List<SlipDetailsResponse> selectDetailList(SlipDetailsRequest request);
}
