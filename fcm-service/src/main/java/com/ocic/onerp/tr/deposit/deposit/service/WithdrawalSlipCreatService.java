/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WithdrawalSlipCreatService.java (fcm-service)
 * 설명        : 출금전표 입력 Service
 * AS-IS Ref   : PowerBuilder W_TR_BA205E0
 *               P_TREASURY_SLIP_PKG (deposit_shortterm_w_slip_create, tr_slip_delete_shortterm WITHROW)
 *               devDocs/Procedure/P_TREASURY_SLIP_PKG.sql
 * 변경이력    :
 * - 2026.03.13 : (최초 작성)
 * - 2026.03.18 : GL_INTERFACE → TR_INTERFACE 교체
 */
package com.ocic.onerp.tr.deposit.deposit.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.tr.deposit.deposit.dto.request.WithdrawalSlipSaveRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.WithdrawalSlipSearchRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.response.WithdrawalSlipResponse;
import com.ocic.onerp.tr.deposit.deposit.mapper.WithdrawalSlipCreatMapper;
import com.ocic.onerp.tr.intrfc.dto.TrInterfaceDto;
import com.ocic.onerp.tr.intrfc.service.TrInterfaceLogService;
import com.ocic.onerp.tr.intrfc.service.TrInterfaceService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 출금전표 입력 Service
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WithdrawalSlipCreatService {

    private final WithdrawalSlipCreatMapper withdrawalSlipCreatMapper;
    private final TrInterfaceService trInterfaceService;
    private final TrInterfaceLogService trInterfaceLogService;
    private final SecurityContextUtils securityContextUtils;
    private final HttpServletRequest httpServletRequest;

    private static final DateTimeFormatter YYYYMMDD = DateTimeFormatter.BASIC_ISO_DATE;

    /** 고정 계정코드 */
    private static final String ACC_INTEREST_INCOME = "4530102";    // 이자수익
    private static final String ACC_PREPAID_CORP_TAX = "1390101";   // 선급법인세
    private static final String ACC_PREPAID_LOCAL_TAX = "1390201";  // 선급지방소득세
    private static final String ACC_EXCHANGE_LOSS = "4540801";      // 환차손
    private static final String ACC_EXCHANGE_GAIN = "4530701";      // 환차익

    /**
     * 목록 조회
     */
    @Transactional(readOnly = true)
    public List<WithdrawalSlipResponse> selectList(WithdrawalSlipSearchRequest request) {
        if ("N".equals(request.getGlgu())) {
            return withdrawalSlipCreatMapper.selectSlipCancelList(request);
        }
        return withdrawalSlipCreatMapper.selectSlipCreateList(request);
    }

    /**
     * 수정 저장
     */
    @Transactional(readOnly = false)
    public void save(WithdrawalSlipSaveRequest request) {
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(httpServletRequest);

        if (request.getDeposits() != null) {
            for (WithdrawalSlipSaveRequest.WithdrawalItem item : request.getDeposits()) {
                if ("U".equals(item.getRowStatus())) {
                    item.setLastUpdatedBy(userId);
                    item.setProgramId("WithdrawalSlipCreat");
                    item.setTerminalId(terminalId);
                    withdrawalSlipCreatMapper.updateWithdrawal(item);
                }
            }
        }
    }

    /**
     * 출금전표 생성
     *
     * <p>AS-IS: P_TREASURY_SLIP_PKG.deposit_shortterm_w_slip_create</p>
     * <p>TR_INTERFACE 테이블에 최대 6개 라인 INSERT 후
     * TrInterfaceService.trImport()로 TR전표 생성</p>
     */
    @Transactional(readOnly = false)
    public void createSlip(Long depositId, String officeId) {
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(httpServletRequest);

        // Step 1: CTR_DEPOSIT 마스터 조회
        WithdrawalSlipResponse master = withdrawalSlipCreatMapper.selectDepositForSlip(depositId);
        if (master == null) {
            throw new IllegalArgumentException("예금 데이터가 없습니다. depositId=" + depositId);
        }
        if (master.getWSlipId() != null) {
            throw new IllegalArgumentException("이미 출금전표가 생성되었습니다. depositId=" + depositId);
        }

        // Step 2: 회계부서 코드 조회
        String accDept = withdrawalSlipCreatMapper.selectAccDeptInfo(officeId);

        // Step 3: 사업부/부서 정보 조회
        Map<String, String> deptOrg = withdrawalSlipCreatMapper.selectDeptOrgInfo(officeId, accDept);
        String orgId = "MHD";
        String dvs = "MHD";
        String pssnDept = "MHD";
        if (deptOrg != null) {
            orgId = deptOrg.getOrDefault("orgId", "MHD");
            dvs = deptOrg.getOrDefault("dvs", "MHD");
            pssnDept = deptOrg.getOrDefault("pssnDept", "MHD");
        }

        // Step 4: JOB_ID 생성
        Long jobSeq = withdrawalSlipCreatMapper.selectTrInterfaceSeqNextVal();
        String jobId = "TR" + String.format("%09d", jobSeq);

        // 날짜 변환 - AS-IS: h_blt_date_ack_slp = deposit_date (가입일)
        LocalDate depositDate = LocalDate.parse(master.getDepositDate(), YYYYMMDD);
        String description = nvlStr(master.getBankNameD()) + nvlStr(master.getBkGubun()) + "해지";

        // CMETC segment4 조회 (Line 3~5 관리항목용)
        String bankSegment4 = withdrawalSlipCreatMapper.selectBankSegment4(master.getBankCodeD());

        // Step 5: base DTO 구성
        TrInterfaceDto baseTrInterface = TrInterfaceDto.builder()
                .jobId(jobId)
                .programId("FCM-SERVICE")
                .terminalId(terminalId)
                .status("NEW")
                .userId(userId)
                .dateCreated(LocalDateTime.now())
                .hBltOfficeId(officeId)
                .hBltDeptAckSlp("TR")
                .hBltDateAckSlp(depositDate)           // AS-IS: deposit_date (가입일)
                .hMakeDept(accDept)
                .hSlipType("T")
                .hSlipSrc("T74")                       // AS-IS: T74 (입금/출금 동일)
                .hOrgId(orgId)
                .hSourceTable("acct.ctr_treasury_slip_pkg")
                .hKeyFieldNames("DEPOSIT_ID")
                .hKeyDataType("NUMBER")
                .hKeyValue(String.valueOf(depositId))
                .hDescription(description)
                .hReference4("대체")
                .hCurrUnit(master.getCurrUnit())
                .dGlDate(depositDate)
                .dDvs(dvs)
                .dPssnDept(pssnDept)
                .dOrgId(orgId)
                .dOccurDate(depositDate)
                .dDescription(description)
                .build();

        int lineNum = 0;
        BigDecimal drTotal = BigDecimal.ZERO;
        BigDecimal crTotal = BigDecimal.ZERO;

        // ==================== Line 1 (DR/차변): 보통예금 — 필수 ====================
        lineNum++;
        BigDecimal line1Amount = calculateLine1Amount(master);
        TrInterfaceDto.TrInterfaceDtoBuilder line1Builder = baseTrInterface.toBuilder()
                .dLineNumber(BigDecimal.valueOf(lineNum))
                .dDrCrType("D")
                .dAccountCode(master.getAccCode())
                .dAccMgmtNbr1(master.getBankCode())
                .dAccMgmtNbr2(master.getAccNbrName())
                .dAmount(line1Amount)
                .dAccRelAmt(master.getOriginAmt());

        if ("KRW".equals(master.getCurrUnit())) {
            line1Builder.dCurr("KRW").dAmountFr(line1Amount).dExchgRate(BigDecimal.ONE).dExRateType("User");
        } else {
            BigDecimal foreignAmt = nvl(master.getOriginAmt()).add(nvl(master.getGainLossFr()))
                    .setScale(2, RoundingMode.HALF_UP);
            line1Builder.dCurr(master.getCurrUnit()).dUnit(master.getCurrUnit())
                    .dAmountFr(foreignAmt).dExchgRate(nvl(master.getExchgRateD())).dExRateType("Daily Rate");
        }
        trInterfaceLogService.inserTrInterface(line1Builder.build());
        drTotal = drTotal.add(line1Amount);

        // ==================== Line 2 (CR/대변): 정기예금 — 필수 ====================
        lineNum++;
        BigDecimal line2Amount = calculateLine2Amount(master);
        TrInterfaceDto.TrInterfaceDtoBuilder line2Builder = baseTrInterface.toBuilder()
                .dLineNumber(BigDecimal.valueOf(lineNum))
                .dDrCrType("C")
                .dAccountCode(master.getAccCodeD())
                .dAccMgmtNbr1(master.getBankCodeD())
                .dAccMgmtNbr2(master.getAccNbrNameD())
                .dAmount(line2Amount)
                .dAccRelAmt(master.getOriginAmt());

        if ("KRW".equals(master.getCurrUnit())) {
            line2Builder.dCurr("KRW").dAmountFr(line2Amount).dExchgRate(BigDecimal.ONE).dExRateType("User");
        } else {
            line2Builder.dCurr(master.getCurrUnit()).dUnit(master.getCurrUnit())
                    .dAmountFr(master.getOriginAmt()).dExchgRate(nvl(master.getExchgRate())).dExRateType("User");
        }
        trInterfaceLogService.inserTrInterface(line2Builder.build());
        crTotal = crTotal.add(line2Amount);

        // ==================== Line 3 (CR/대변): 이자수익 — 조건부 ====================
        if (nvl(master.getProfitAmt()).compareTo(BigDecimal.ZERO) != 0) {
            lineNum++;
            LocalDate withdrawalDate = master.getWithdrawalDate() != null
                    ? LocalDate.parse(master.getWithdrawalDate(), YYYYMMDD) : null;

            TrInterfaceDto.TrInterfaceDtoBuilder line3Builder = baseTrInterface.toBuilder()
                    .dLineNumber(BigDecimal.valueOf(lineNum))
                    .dDrCrType("C")
                    .dAccountCode(ACC_INTEREST_INCOME)
                    .dAccMgmtNbr1(nvlStr(bankSegment4))
                    .dAccMgmtNbr2(null)
                    .dAccMgmtNbr3(bankSegment4)
                    .dIntRate(master.getCalProfitRate())
                    .dAmount(master.getProfitAmt())
                    .dAmountFr(master.getProfitAmt())
                    .dExchgRate(BigDecimal.ONE)
                    .dExRateType("User")
                    .dOccurDate(depositDate)
                    .dMaturDate(withdrawalDate)
                    .dCurr("KRW");

            if (!"KRW".equals(master.getCurrUnit())) {
                line3Builder.hCurrUnit("KRW").dUnit("KRW").dAccRelAmt(master.getAcctedOriginAmt());
            } else {
                line3Builder.dAccRelAmt(master.getOriginAmt());
            }
            trInterfaceLogService.inserTrInterface(line3Builder.build());
            crTotal = crTotal.add(nvl(master.getProfitAmt()));
        }

        // ==================== Line 4 (DR/차변): 선급법인세 — 조건부 ====================
        if (nvl(master.getTaxAmt()).compareTo(BigDecimal.ZERO) != 0) {
            lineNum++;
            LocalDate withdrawalDate = master.getWithdrawalDate() != null
                    ? LocalDate.parse(master.getWithdrawalDate(), YYYYMMDD) : null;

            TrInterfaceDto.TrInterfaceDtoBuilder line4Builder = baseTrInterface.toBuilder()
                    .dLineNumber(BigDecimal.valueOf(lineNum))
                    .dDrCrType("D")
                    .dAccountCode(ACC_PREPAID_CORP_TAX)
                    .dAccMgmtNbr1(null)
                    .dAccMgmtNbr2(nvlStr(bankSegment4))
                    .dAccMgmtNbr3(bankSegment4)
                    .dIntRate(new BigDecimal("14"))
                    .dCurr("KRW")
                    .dAmount(master.getTaxAmt())
                    .dAmountFr(master.getTaxAmt())
                    .dExchgRate(BigDecimal.ONE)
                    .dExRateType("User")
                    .dAccRelAmt(master.getProfitAmt())
                    .dOccurDate(depositDate)
                    .dMaturDate(withdrawalDate);

            if (!"KRW".equals(master.getCurrUnit())) {
                line4Builder.hCurrUnit("KRW");
            }
            trInterfaceLogService.inserTrInterface(line4Builder.build());
            drTotal = drTotal.add(nvl(master.getTaxAmt()));
        }

        // ==================== Line 5 (DR/차변): 선급지방소득세 — 조건부 ====================
        if (nvl(master.getLocalTaxAmt()).compareTo(BigDecimal.ZERO) != 0) {
            lineNum++;
            LocalDate withdrawalDate = master.getWithdrawalDate() != null
                    ? LocalDate.parse(master.getWithdrawalDate(), YYYYMMDD) : null;

            TrInterfaceDto.TrInterfaceDtoBuilder line5Builder = baseTrInterface.toBuilder()
                    .dLineNumber(BigDecimal.valueOf(lineNum))
                    .dDrCrType("D")
                    .dAccountCode(ACC_PREPAID_LOCAL_TAX)
                    .dAccMgmtNbr1(null)
                    .dAccMgmtNbr2(nvlStr(bankSegment4))
                    .dAccMgmtNbr3(bankSegment4)
                    .dIntRate(new BigDecimal("10"))
                    .dCurr("KRW")
                    .dAmount(master.getLocalTaxAmt())
                    .dAmountFr(master.getLocalTaxAmt())
                    .dExchgRate(BigDecimal.ONE)
                    .dExRateType("User")
                    .dAccRelAmt(master.getTaxAmt())
                    .dOccurDate(depositDate)
                    .dMaturDate(withdrawalDate);

            if (!"KRW".equals(master.getCurrUnit())) {
                line5Builder.hCurrUnit("KRW");
            }
            trInterfaceLogService.inserTrInterface(line5Builder.build());
            drTotal = drTotal.add(nvl(master.getLocalTaxAmt()));
        }

        // ==================== Line 6: 환차손익 — 조건부 (외화 + 차대 차이 ≠ 0) ====================
        if (!"KRW".equals(master.getCurrUnit())) {
            BigDecimal diff = drTotal.subtract(crTotal);
            if (diff.compareTo(BigDecimal.ZERO) != 0) {
                lineNum++;
                BigDecimal absAmount = diff.abs();
                String drCrType;
                String accountCode;
                if (diff.compareTo(BigDecimal.ZERO) < 0) {
                    drCrType = "D";
                    accountCode = ACC_EXCHANGE_LOSS;
                } else {
                    drCrType = "C";
                    accountCode = ACC_EXCHANGE_GAIN;
                }

                TrInterfaceDto line6 = baseTrInterface.toBuilder()
                        .dLineNumber(BigDecimal.valueOf(lineNum))
                        .dDrCrType(drCrType)
                        .dAccountCode(accountCode)
                        .dCurr("KRW")
                        .hCurrUnit("KRW")
                        .dAmount(absAmount)
                        .dAmountFr(absAmount)
                        .dExchgRate(BigDecimal.ONE)
                        .dExRateType("User")
                        .dAccRelAmt(null)
                        .dOccurDate(null)
                        .dMaturDate(null)
                        .dUnit(null)
                        .dAccMgmtNbr1(null)
                        .dAccMgmtNbr2(null)
                        .build();
                trInterfaceLogService.inserTrInterface(line6);
            }
        }

        // Step 6: TR_IMPORT → TR_ACACKSLPH/D 전표 생성
        BigDecimal slpHeaderId = trInterfaceService.trImport(jobId, httpServletRequest);

        // Step 7: TR전표번호 조회 + CTR_DEPOSIT 업데이트 (w_slip_id, attribute2, complete_yn='Y')
        String slipNo = withdrawalSlipCreatMapper.selectTrSlipNo(slpHeaderId);
        withdrawalSlipCreatMapper.updateWithdrawalSlipId(depositId, slpHeaderId.longValue(), slipNo);

        log.info("출금전표 생성 완료: depositId={}, slpHeaderId={}, slipNo={}", depositId, slpHeaderId, slipNo);
    }

    /**
     * 출금전표 삭제
     *
     * <p>AS-IS: P_TREASURY_SLIP_PKG.tr_slip_delete_shortterm (p_tr_type='WITHROW')</p>
     */
    @Transactional(readOnly = false)
    public void deleteSlip(Long depositId) {
        WithdrawalSlipResponse deposit = withdrawalSlipCreatMapper.selectDepositForSlip(depositId);
        if (deposit == null) {
            throw new IllegalArgumentException("예금 데이터가 없습니다. depositId=" + depositId);
        }

        Long slipId = deposit.getWSlipId();
        if (slipId == null) {
            throw new IllegalArgumentException("삭제할 출금전표가 없습니다. depositId=" + depositId);
        }

        // TR전표 삭제 (전기 확인 포함)
        trInterfaceService.deleteTrJournal(BigDecimal.valueOf(slipId));

        // w_slip_id, attribute2 초기화 + complete_yn='N'
        withdrawalSlipCreatMapper.clearWithdrawalSlipId(depositId);

        log.info("출금전표 삭제 완료: depositId={}, slipId={}", depositId, slipId);
    }

    // ==================================================================================
    // Private Helper Methods
    // ==================================================================================

    /**
     * Line 1 금액 계산 (차변 DR: 보통예금)
     * KRW: origin_amt + profit_amt - tax_amt - local_tax_amt
     * 외화: ROUND(origin_amt + gain_loss_fr, 2) × exchg_rate_d
     */
    private BigDecimal calculateLine1Amount(WithdrawalSlipResponse master) {
        if ("KRW".equals(master.getCurrUnit())) {
            return nvl(master.getOriginAmt())
                    .add(nvl(master.getProfitAmt()))
                    .subtract(nvl(master.getTaxAmt()))
                    .subtract(nvl(master.getLocalTaxAmt()));
        } else {
            BigDecimal foreignAmt = nvl(master.getOriginAmt())
                    .add(nvl(master.getGainLossFr()))
                    .setScale(2, RoundingMode.HALF_UP);
            return foreignAmt.multiply(nvl(master.getExchgRateD()));
        }
    }

    /**
     * Line 2 금액 계산 (대변 CR: 정기예금)
     * KRW: origin_amt
     * 외화: origin_amt × exchg_rate (가입시 환율)
     */
    private BigDecimal calculateLine2Amount(WithdrawalSlipResponse master) {
        if ("KRW".equals(master.getCurrUnit())) {
            return nvl(master.getOriginAmt());
        } else {
            return nvl(master.getOriginAmt()).multiply(nvl(master.getExchgRate()));
        }
    }

    private BigDecimal nvl(BigDecimal value) {
        return value != null ? value : BigDecimal.ZERO;
    }

    private String nvlStr(String val) {
        return val == null ? "" : val;
    }
}
