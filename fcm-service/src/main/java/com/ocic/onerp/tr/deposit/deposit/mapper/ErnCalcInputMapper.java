/*
 * Project     : ONERP
 * File Name   : ErnCalcInputMapper.java
 * Description : 수익률재계산 입력 - MyBatis Mapper Interface
 * AS-IS Ref   : trac108e0_mapper.xml (selectDetailList, updateHeader)
 *               d_tr_ba204e0_1.srd (dw_1 SELECT)
 *               d_tr_ba204e0_2.srd (dw_2 SELECT, UPDATE)
 * History     :
 * - 2026.03.19 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.mapper;

import com.ocic.onerp.tr.deposit.deposit.dto.request.ErnCalcInputSearchRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.response.ErnCalcInputDetailResponse;
import com.ocic.onerp.tr.deposit.deposit.dto.response.ErnCalcInputListResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ErnCalcInputMapper {

    /**
     * 목록 조회 (w_slip_id IS NULL인 건만)
     * AS-IS: d_tr_ba204e0_1.srd SELECT
     */
    List<ErnCalcInputListResponse> selectList(ErnCalcInputSearchRequest request);

    /**
     * 상세 조회 (deposit_id 기준)
     * AS-IS: d_tr_ba204e0_2.srd SELECT
     */
    ErnCalcInputDetailResponse selectDetail(@Param("depositId") Long depositId);

    /**
     * 상세 저장 (편집 가능 필드만 UPDATE)
     * AS-IS: d_tr_ba204e0_2.srd UPDATE (update=yes 컬럼)
     */
    int updateDetail(@Param("depositId") Long depositId,
                     @Param("withdrawalDate") String withdrawalDate,
                     @Param("days") Integer days,
                     @Param("mnumber") java.math.BigDecimal mnumber,
                     @Param("profitAmt") java.math.BigDecimal profitAmt,
                     @Param("calProfitRate") java.math.BigDecimal calProfitRate,
                     @Param("taxAmt") java.math.BigDecimal taxAmt,
                     @Param("localTaxAmt") java.math.BigDecimal localTaxAmt,
                     @Param("gainLoss") java.math.BigDecimal gainLoss,
                     @Param("gainLossFr") java.math.BigDecimal gainLossFr,
                     @Param("exchgRateD") java.math.BigDecimal exchgRateD,
                     @Param("accCodeD") String accCodeD,
                     @Param("attribute4") String attribute4,
                     @Param("userId") String userId,
                     @Param("programId") String programId,
                     @Param("terminalId") String terminalId);
}
