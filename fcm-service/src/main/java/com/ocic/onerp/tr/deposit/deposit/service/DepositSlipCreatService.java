/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DepositSlipCreatService.java (fcm-service)
 * 설명        : 입금전표 입력 Service
 * AS-IS Ref   : PowerBuilder W_TR_BA203E0
 *               P_TREASURY_SLIP_PKG (deposit_shortterm_d_slip_create, tr_slip_delete_shortterm)
 *               devDocs/Procedure/P_TREASURY_SLIP_PKG.sql
 * 변경이력    :
 * - 2026.03.09 : (최초 작성)
 * - 2026.03.18 : GL_INTERFACE → TR_INTERFACE 교체
 */
package com.ocic.onerp.tr.deposit.deposit.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.tr.deposit.deposit.dto.request.DepositSlipSaveRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.DepositSlipSearchRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.response.DepositSlipResponse;
import com.ocic.onerp.tr.deposit.deposit.mapper.DepositSlipCreatMapper;
import com.ocic.onerp.tr.intrfc.dto.TrInterfaceDto;
import com.ocic.onerp.tr.intrfc.service.TrInterfaceLogService;
import com.ocic.onerp.tr.intrfc.service.TrInterfaceService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 입금전표 입력 Service
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DepositSlipCreatService {

    private final DepositSlipCreatMapper depositSlipCreatMapper;
    private final TrInterfaceService trInterfaceService;
    private final TrInterfaceLogService trInterfaceLogService;
    private final SecurityContextUtils securityContextUtils;
    private final HttpServletRequest httpServletRequest;

    private static final DateTimeFormatter YYYYMMDD = DateTimeFormatter.BASIC_ISO_DATE;

    /**
     * 목록 조회 (glgu에 따라 전표생성/전표취소 분기)
     */
    @Transactional(readOnly = true)
    public List<DepositSlipResponse> selectList(DepositSlipSearchRequest request) {
        if ("N".equals(request.getGlgu())) {
            return depositSlipCreatMapper.selectSlipCancelList(request);
        }
        return depositSlipCreatMapper.selectSlipCreateList(request);
    }

    /**
     * 수정 저장 (입금은행 관련 5개 필드)
     */
    @Transactional(readOnly = false)
    public void save(DepositSlipSaveRequest request) {
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(httpServletRequest);

        if (request.getDeposits() != null) {
            for (DepositSlipSaveRequest.DepositItem item : request.getDeposits()) {
                if ("U".equals(item.getRowStatus())) {
                    item.setLastUpdatedBy(userId);
                    item.setProgramId("DepositSlipCreat");
                    item.setTerminalId(terminalId);
                    depositSlipCreatMapper.updateDeposit(item);
                }
            }
        }
    }

    /**
     * 입금전표 생성
     *
     * <p>AS-IS: P_TREASURY_SLIP_PKG.deposit_shortterm_d_slip_create</p>
     * <p>TR_INTERFACE 테이블에 2개 라인(대변/차변) INSERT 후
     * TrInterfaceService.trImport()로 TR전표 생성,
     * 성공 시 CTR_DEPOSIT.d_slip_id / attribute1 업데이트</p>
     */
    @Transactional(readOnly = false)
    public void createSlip(Long depositId, String officeId) {
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(httpServletRequest);

        // Step 1: CTR_DEPOSIT 마스터 조회
        DepositSlipResponse master = depositSlipCreatMapper.selectDepositForSlip(depositId);
        if (master == null) {
            throw new IllegalArgumentException("예금 데이터가 없습니다. depositId=" + depositId);
        }
        if (master.getDSlipId() != null) {
            throw new IllegalArgumentException("이미 전표가 생성되었습니다. depositId=" + depositId);
        }

        // Step 2: 회계부서 코드 조회
        String accDept = depositSlipCreatMapper.selectAccDeptInfo(officeId);

        // Step 3: 사업부/부서 정보 조회
        Map<String, String> deptOrg = depositSlipCreatMapper.selectDeptOrgInfo(officeId, accDept);
        String orgId = "MHD";
        String dvs = "MHD";
        String pssnDept = "MHD";
        if (deptOrg != null) {
            orgId = deptOrg.getOrDefault("orgId", "MHD");
            dvs = deptOrg.getOrDefault("dvs", "MHD");
            pssnDept = deptOrg.getOrDefault("pssnDept", "MHD");
        }

        // Step 4: JOB_ID 생성 (TR_INTERFACE_S 시퀀스)
        Long jobSeq = depositSlipCreatMapper.selectTrInterfaceSeqNextVal();
        String jobId = "TR" + String.format("%09d", jobSeq);

        // 날짜 변환
        LocalDate depositDate = LocalDate.parse(master.getDepositDate(), YYYYMMDD);
        String description = nvlStr(master.getBankNameD()) + nvlStr(master.getBkGubun()) + "가입";

        // Step 5: base DTO 구성 (공통 필드)
        TrInterfaceDto baseTrInterface = TrInterfaceDto.builder()
                .jobId(jobId)
                .programId("FCM-SERVICE")
                .terminalId(terminalId)
                .status("NEW")
                .userId(userId)
                .dateCreated(LocalDateTime.now())
                .hBltOfficeId(officeId)
                .hBltDeptAckSlp("TR")
                .hBltDateAckSlp(depositDate)
                .hMakeDept(accDept)
                .hSlipType("T")
                .hSlipSrc("T74")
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

        // 금액 결정 (KRW vs 외화)
        BigDecimal amount;
        BigDecimal amountFr = master.getOriginAmt();
        BigDecimal exchgRate;
        String exRateType;
        String dCurr = master.getCurrUnit();
        String dUnit = null;

        if ("KRW".equals(master.getCurrUnit())) {
            amount = master.getOriginAmt();
            exchgRate = BigDecimal.ONE;
            exRateType = "User";
        } else {
            amount = master.getAcctedOriginAmt();
            exchgRate = master.getExchgRate();
            exRateType = "Daily Rate";
            dUnit = master.getCurrUnit();
        }

        // Step 6: Line 1 (CR/대변) - 정기예금 계정
        TrInterfaceDto line1 = baseTrInterface.toBuilder()
                .dLineNumber(BigDecimal.ONE)
                .dDrCrType("C")
                .dAccountCode(master.getAccCode())
                .dAccMgmtNbr1(master.getBankCode())
                .dAccMgmtNbr2(master.getAccNbrName())
                .dAmount(amount)
                .dCurr(dCurr)
                .dUnit(dUnit)
                .dAmountFr(amountFr)
                .dExchgRate(exchgRate)
                .dExRateType(exRateType)
                .dAccRelAmt(master.getOriginAmt())
                .build();
        trInterfaceLogService.inserTrInterface(line1);

        // Step 7: Line 2 (DR/차변) - 보통예금 계정
        TrInterfaceDto line2 = baseTrInterface.toBuilder()
                .dLineNumber(BigDecimal.TWO)
                .dDrCrType("D")
                .dAccountCode(master.getAccCodeD())
                .dAccMgmtNbr1(master.getBankCodeD())
                .dAccMgmtNbr2(master.getAccNbrNameD())
                .dAmount(amount)
                .dCurr(dCurr)
                .dUnit(dUnit)
                .dAmountFr(amountFr)
                .dExchgRate(exchgRate)
                .dExRateType(exRateType)
                .dAccRelAmt(master.getOriginAmt())
                .build();
        trInterfaceLogService.inserTrInterface(line2);

        // Step 8: TR_IMPORT → TR_ACACKSLPH/D 전표 생성
        BigDecimal slpHeaderId = trInterfaceService.trImport(jobId, httpServletRequest);

        // Step 9: TR전표번호 조회 + CTR_DEPOSIT 업데이트
        String slipNo = depositSlipCreatMapper.selectTrSlipNo(slpHeaderId);
        depositSlipCreatMapper.updateDepositSlipId(depositId, slpHeaderId.longValue(), slipNo);

        log.info("입금전표 생성 완료: depositId={}, slpHeaderId={}, slipNo={}", depositId, slpHeaderId, slipNo);
    }

    /**
     * 입금전표 삭제
     *
     * <p>AS-IS: P_TREASURY_SLIP_PKG.tr_slip_delete_shortterm (p_tr_type='DEPOSIT')</p>
     * <p>TrInterfaceService.deleteTrJournal()로 TR전표 삭제 (전기 확인 포함),
     * 성공 시 CTR_DEPOSIT.d_slip_id / attribute1 초기화</p>
     */
    @Transactional(readOnly = false)
    public void deleteSlip(Long depositId) {
        DepositSlipResponse deposit = depositSlipCreatMapper.selectDepositForSlip(depositId);
        if (deposit == null) {
            throw new IllegalArgumentException("예금 데이터가 없습니다. depositId=" + depositId);
        }

        Long slipId = deposit.getDSlipId();
        if (slipId == null) {
            throw new IllegalArgumentException("삭제할 전표가 없습니다. depositId=" + depositId);
        }

        // TR전표 삭제 (전기 확인 포함)
        trInterfaceService.deleteTrJournal(BigDecimal.valueOf(slipId));

        // d_slip_id, attribute1 초기화
        depositSlipCreatMapper.clearDepositSlipId(depositId);

        log.info("입금전표 삭제 완료: depositId={}, slipId={}", depositId, slipId);
    }

    /**
     * CMBANK 계좌 정보 조회
     */
    @Transactional(readOnly = true)
    public Map<String, Object> selectBankAccountInfo(String officeId, String accNbrName) {
        return depositSlipCreatMapper.selectBankAccountInfo(officeId, accNbrName);
    }

    /**
     * 상품구분 목록 조회 (금융기관별)
     */
    @Transactional(readOnly = true)
    public List<String> selectBkGubunList(String officeId, String bankCode) {
        return depositSlipCreatMapper.selectBkGubunList(officeId, bankCode);
    }

    private String nvlStr(String val) {
        return val == null ? "" : val;
    }
}
