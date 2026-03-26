package com.ocic.onerp.appr.main.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.appr.main.dto.ErpApprovalStatRow;

@Mapper
public interface ErpApprovalSummaryMapper {
    List<ErpApprovalStatRow> selectErpApprovalSummary(
            @Param("officeId") String officeId,
            @Param("writerGuid") String writerGuid);
}
