package com.ocic.onerp.tr.md.master.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.tr.md.master.dto.request.DelngAntbkInputDetail2SaveRow;
import com.ocic.onerp.tr.md.master.dto.request.DelngAntbkInputSearchRequest;
import com.ocic.onerp.tr.md.master.dto.response.DelngAntbkInputDetail1Response;
import com.ocic.onerp.tr.md.master.dto.response.DelngAntbkInputDetail2Response;
import com.ocic.onerp.tr.md.master.dto.response.DelngAntbkInputHeaderResponse;

@Mapper
public interface DelngAntbkInputMapper {

    List<DelngAntbkInputHeaderResponse> selectHeaderList(DelngAntbkInputSearchRequest request);

    List<DelngAntbkInputDetail1Response> selectDetail1List(DelngAntbkInputSearchRequest request);

    List<DelngAntbkInputDetail2Response> selectDetail2List(DelngAntbkInputSearchRequest request);

    int insertDetail2(DelngAntbkInputDetail2SaveRow row);

    int updateDetail2(DelngAntbkInputDetail2SaveRow row);

    int deleteDetail2(@Param("chgId") String chgId);
}
