/*
 * Project     : ONERP
 * File Name   : ErnCalcInputService.java
 * Description : 수익률재계산 입력 Service
 * AS-IS Ref   : W_TR_BA204E0 (w_tr_ba204e0.srw - dw_2 updatestart)
 *               trac108e0_mapper.xml (selectDetailList, updateHeader)
 * History     :
 * - 2026.03.19 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.service;

import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.tr.deposit.deposit.dto.request.ErnCalcInputSaveRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.ErnCalcInputSearchRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.response.ErnCalcInputDetailResponse;
import com.ocic.onerp.tr.deposit.deposit.dto.response.ErnCalcInputListResponse;
import com.ocic.onerp.tr.deposit.deposit.mapper.ErnCalcInputMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ErnCalcInputService {

    private final ErnCalcInputMapper ernCalcInputMapper;
    private final SecurityContextUtils securityContextUtils;
    private final HttpServletRequest httpServletRequest;

    /**
     * 목록 조회 (w_slip_id IS NULL, bank_code_d 기준 필터링)
     * AS-IS: dw_1 SELECT
     */
    @Transactional(readOnly = true)
    public List<ErnCalcInputListResponse> selectList(ErnCalcInputSearchRequest request) {
        return ernCalcInputMapper.selectList(request);
    }

    /**
     * 상세 조회 (deposit_id 기준)
     * AS-IS: dw_2 SELECT
     */
    @Transactional(readOnly = true)
    public ErnCalcInputDetailResponse selectDetail(Long depositId) {
        return ernCalcInputMapper.selectDetail(depositId);
    }

    /**
     * 상세 저장 (편집 가능 필드만 UPDATE)
     * AS-IS: dw_2 UPDATE (update=yes 컬럼: withdrawal_date, days, mnumber,
     *        profit_amt, cal_profit_rate, tax_amt, local_tax_amt,
     *        gain_loss, gain_loss_fr, exchg_rate_d, acc_code_d, attribute4)
     */
    @Transactional(readOnly = false)
    public void save(ErnCalcInputSaveRequest request) {
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(httpServletRequest);

        ernCalcInputMapper.updateDetail(
                request.getDepositId(),
                request.getWithdrawalDate(),
                request.getDays(),
                request.getMnumber(),
                request.getProfitAmt(),
                request.getCalProfitRate(),
                request.getTaxAmt(),
                request.getLocalTaxAmt(),
                request.getGainLoss(),
                request.getGainLossFr(),
                request.getExchgRateD(),
                request.getAccCodeD(),
                request.getAttribute4(),
                userId,
                "ErnCalcInput",
                terminalId
        );
    }
}
