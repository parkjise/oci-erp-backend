package com.ocic.onerp.fcm.gl.slip.mapper;

import com.ocic.onerp.fcm.gl.slip.dto.request.SlipDetailsModuleRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipDetailsModuleResponse;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface SlipDetailsModuleMapper {

    /**
     * <pre>
     * 1. MethodName : selectModuleList
     * 2. Description: 전표 상세(모듈별) 목록을 조회합니다.
     * </pre>
     *
     * @param request 검색 요청 DTO
     * @return 전표 상세(모듈별) 목록
     */
    List<SlipDetailsModuleResponse> selectModuleList(SlipDetailsModuleRequest request);
}

