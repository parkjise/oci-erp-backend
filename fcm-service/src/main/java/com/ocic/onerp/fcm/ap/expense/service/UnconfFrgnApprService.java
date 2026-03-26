/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UnconfFrgnApprService.java (fcm-service)
 * 설명        : 미확정외화채무 승인 서비스 클래스
 * 변경이력    :
 * - 2026.02.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseSlipRequest;
import com.ocic.onerp.fcm.ap.expense.dto.request.UnconfFrgnApprSrchRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseSlipResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.UnconfFrgnApprListResponse;
import com.ocic.onerp.fcm.ap.expense.mapper.UnconfFrgnApprMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class UnconfFrgnApprService {

    private final UnconfFrgnApprMapper unconfFrgnApprMapper;
    private final ApInvApprovePkgService apInvApprovePkgService;

    /**
     * 미확정외화채무 승인 목록 조회
     */
    public List<UnconfFrgnApprListResponse> selectUnconfFrgnApprList(
            UnconfFrgnApprSrchRequest request) {
        return unconfFrgnApprMapper.selectUnconfFrgnApprList(request);
    }

    /**
     * 미확정외화채무 승인 처리
     */
    @Transactional
    public void approveUnconfFrgnAppr(List<UnconfFrgnApprListResponse> requestList) {
        for (UnconfFrgnApprListResponse item : requestList) {
            // "승인" 상태인 데이터만 처리 (Legacy 로직 준수)
            if (!"승인".equals(item.getStatus())) {
                continue;
            }

            String officeId = item.getMkOfficeId();
            String currUnit = item.getCurrUnit();
            String exchangeDate = item.getExchangeDate();

            // 1. 환율 정보 체크
            Map<String, Object> param = new HashMap<>();
            param.put("exchangeDate", exchangeDate);
            param.put("currUnit", currUnit);

            int rateCnt = unconfFrgnApprMapper.selectExchgRateCount(param);
            if (rateCnt <= 0) {
                throw new OnerpBizException("당일 환율 정보가 없습니다. (통화: " + currUnit + ", 일자: " + exchangeDate + ")");
            }

            // 2. 환율 정보 조회
            BigDecimal rate = unconfFrgnApprMapper.selectExchgRate(param);
            if (rate == null || rate.compareTo(BigDecimal.ZERO) == 0) {
                throw new OnerpBizException("환율 정보가 0이거나 유효하지 않습니다.");
            }

            // 3. 지출결의 라인 업데이트 (환율 반영)
            param.clear();
            param.put("mkOfficeId", officeId);
            param.put("mkDeptPayCertf", item.getMkDeptPayCertf());
            param.put("mkDatePayCertf", item.getMkDatePayCertf());
            param.put("serPayCertf", item.getSerPayCertf());
            param.put("rate", rate);
            param.put("currDeci", 0); // 기본값 0, 필요 시 환경변수에서 조회

            int lineCnt = unconfFrgnApprMapper.selectAcPayCtfdCount(param);
            if (lineCnt > 0) {
                unconfFrgnApprMapper.updateAcPayCtfd(param);

                // 4. 지출결의 라인 합계 금액 조회
                BigDecimal drAmt = unconfFrgnApprMapper.selectOccurAmountSum(param);

                // 5. 지출결의 헤더 업데이트 (환율 및 금액 반영)
                param.put("drAmt", drAmt);
                unconfFrgnApprMapper.updateAcPayCtfh(param);
            }

            // 6. 지출결의 전표 생성 서비스 호출 (기존 P_CRT_AP_INV_SLIP 프로시저 대체)
            ExpenseSlipRequest slipReq = new ExpenseSlipRequest();
            slipReq.setOfficeId(officeId);
            slipReq.setGlDate(item.getGlDate().replace("-", ""));
            slipReq.setCstPayMthd(item.getCstPayMthd());
            slipReq.setPayHopeDate(item.getPayHopeDate().replace("-", ""));
            slipReq.setMkDept(item.getMkDeptPayCertf());
            slipReq.setMkDate(item.getMkDatePayCertf());
            slipReq.setMkSer(item.getSerPayCertf() != null ? item.getSerPayCertf().intValue() : null);
            slipReq.setTaxRemark(item.getTaxRemark());
            slipReq.setLang("KO");
            slipReq.setCurrUnit(item.getCurrUnit());
            // userId는 현재 세션 정보 등에서 가져와야 하지만, 일단 DTO에 있으면 설정 (없을 시 비워둠)
            // slipReq.setUserId(SecurityUtils.getCurrentUserId());

            ExpenseSlipResponse slipRes = apInvApprovePkgService.createApInvSlip(slipReq);

            if (!"OK!".equals(slipRes.getResult())) {
                throw new OnerpBizException("전표 생성 중 오류가 발생했습니다: " + slipRes.getErrBuff());
            }
        }
    }
}
