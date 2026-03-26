package com.ocic.onerp.fcm.md.other.mapper;

import com.ocic.onerp.fcm.md.other.dto.request.VatCodeRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.VatCodeRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.VatCodeRegistListResponse;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VatCodeRegistMapper {

    List<VatCodeRegistListResponse> selectVatCodeRegistList(VatCodeRegistSrchRequest request);


    void insertVatCodeRegist(VatCodeRegistData row);

    void updateVatCodeRegist(VatCodeRegistData row);

    void deleteVatCodeRegist(VatCodeRegistData row);

}
