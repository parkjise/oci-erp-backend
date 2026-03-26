/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvestBudgetRegistMapper.java
 * 설명        : 투자예산 등록 MyBatis Mapper
 */
package com.ocic.onerp.ma.budget.allocation.mapper;

import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistBgCodeIdRequest;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistControlCodeRequest;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistData;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistInitRequest;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistSrchRequest;
import com.ocic.onerp.ma.budget.allocation.dto.response.InvestBudgetRegistBgCodeIdResponse;
import com.ocic.onerp.ma.budget.allocation.dto.response.InvestBudgetRegistControlCodeResponse;
import com.ocic.onerp.ma.budget.allocation.dto.response.InvestBudgetRegistInitResponse;
import com.ocic.onerp.ma.budget.allocation.dto.response.InvestBudgetRegistListResponse;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface InvestBudgetRegistMapper {

    InvestBudgetRegistInitResponse init(InvestBudgetRegistInitRequest request);

    InvestBudgetRegistBgCodeIdResponse selectBgCodeId(InvestBudgetRegistBgCodeIdRequest request);

    List<InvestBudgetRegistListResponse> selectListHeader(InvestBudgetRegistSrchRequest request);

    List<InvestBudgetRegistControlCodeResponse> selectControlCodeList(InvestBudgetRegistControlCodeRequest request);

    void insertHeader(@Param("data") InvestBudgetRegistData data);

    void updateHeader(@Param("data") InvestBudgetRegistData data);

    void backupBeforeDelete(@Param("data") InvestBudgetRegistData data);

    void deleteHeader(@Param("data") InvestBudgetRegistData data);
}
