/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvestPlanRegistService.java (fcm-service)
 * 설명        : 투자계획수립 Service
 * AS-IS Ref   : PowerBuilder W_TR_BA201E0
 *               wf_create_invest (L59~178) - 투자실행 로직
 *               uo_cpy::clicked (L1399~1538) - 문서복사 로직
 * 변경이력    :
 * - 2026.03.05 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.tr.deposit.deposit.dto.request.InvestPlanCopyRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.InvestPlanHeaderSearchRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.InvestPlanSaveRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.response.InvestPlanDetailResponse;
import com.ocic.onerp.tr.deposit.deposit.dto.response.InvestPlanHeaderResponse;
import com.ocic.onerp.tr.deposit.deposit.dto.response.InvestPlanNewHeaderResponse;
import com.ocic.onerp.tr.deposit.deposit.mapper.InvestPlanRegistMapper;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

/**
 * 투자계획수립 Service
 */
@Service
@RequiredArgsConstructor
public class InvestPlanRegistService {

    private final InvestPlanRegistMapper investPlanRegistMapper;
    private final SecurityContextUtils securityContextUtils;
    private final HttpServletRequest httpServletRequest;

    /**
     * 헤더 목록 조회
     *
     * @param request 검색 조건 (officeId, dateFr, dateTo)
     * @return 헤더 목록
     */
    @Transactional(readOnly = true)
    public List<InvestPlanHeaderResponse> selectHeaderList(InvestPlanHeaderSearchRequest request) {
        return investPlanRegistMapper.selectHeaderList(request);
    }

    /**
     * 단건 헤더 조회 (폼용)
     *
     * @param investId 투자계획 ID
     * @param officeId 회사 ID
     * @return 헤더 정보
     */
    @Transactional(readOnly = true)
    public InvestPlanHeaderResponse selectHeader(Long investId, String officeId) {
        return investPlanRegistMapper.selectHeader(investId, officeId);
    }

    /**
     * 상세 목록 조회
     *
     * @param investId 투자계획 ID
     * @return 상세 목록
     */
    @Transactional(readOnly = true)
    public List<InvestPlanDetailResponse> selectDetailList(Long investId) {
        return investPlanRegistMapper.selectDetailList(investId);
    }

    /**
     * 신규 헤더 정보 조회 (ID 채번 + 작성일 + 작성번호)
     * <p>
     * AS-IS: dw_4.insertrowend (L1033~1060)
     * 1. CTR_INVEST_H_S.NEXTVAL → investId
     * 2. dateH = 오늘 날짜 (YYYYMMDD)
     * 3. dateNum = 동일 날짜 내 기존 건수 + 1
     *
     * @param officeId 회사 ID
     * @return 신규 헤더 정보
     */
    @Transactional(readOnly = false)
    public InvestPlanNewHeaderResponse selectNextHeaderInfo(String officeId) {
        Long investId = investPlanRegistMapper.selectNextInvestId();
        String dateH = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        int count = investPlanRegistMapper.selectDateNumCount(dateH, officeId);
        String dateNum = String.valueOf(count + 1);
        return new InvestPlanNewHeaderResponse(investId, dateH, dateNum);
    }

    /**
     * 저장 (헤더 + 상세 통합)
     * <p>
     * rowStatus에 따라 C(생성), U(수정), D(삭제)를 처리합니다.
     * 상세에서 rowStatus='U' + selected='Y'인 경우 투자실행(CTR_DEPOSIT INSERT)을 수행합니다.
     *
     * @param request 저장 요청 데이터 (헤더, 상세 목록)
     */
    @Transactional(readOnly = false)
    public void save(InvestPlanSaveRequest request) {
        List<InvestPlanHeaderResponse> headers = request.getHeaders();
        List<InvestPlanDetailResponse> details = request.getDetails();

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(httpServletRequest);
        Long newInvestId = null;

        // 헤더 저장 처리
        if (headers != null) {
            for (InvestPlanHeaderResponse header : headers) {
                String rowStatus = header.getRowStatus();
                if (rowStatus == null || rowStatus.isEmpty()) {
                    throw new IllegalArgumentException("헤더 rowStatus가 없습니다. investId=" + header.getInvestId());
                }

                header.setLastUpdatedBy(userId);
                header.setTerminalId(terminalId);
                header.setProgramId("save");

                switch (rowStatus) {
                    case "C":
                        header.setCreatedBy(userId);
                        investPlanRegistMapper.insertHeader(header);
                        newInvestId = header.getInvestId();
                        break;
                    case "U":
                        investPlanRegistMapper.updateHeader(header);
                        break;
                    case "D":
                        investPlanRegistMapper.deleteDetailsByInvestId(header.getInvestId());
                        investPlanRegistMapper.deleteHeader(header.getInvestId());
                        break;
                    default:
                        throw new IllegalArgumentException("유효하지 않은 헤더 rowStatus: " + rowStatus);
                }
            }
        }

        // 상세 저장 처리
        if (details != null) {
            for (InvestPlanDetailResponse detail : details) {
                String rowStatus = detail.getRowStatus();
                if (rowStatus == null || rowStatus.isEmpty()) {
                    throw new IllegalArgumentException("상세 rowStatus가 없습니다. detailNum=" + detail.getDetailNum());
                }

                detail.setLastUpdatedBy(userId);
                detail.setTerminalId(terminalId);
                detail.setProgramId("save");

                // 신규 헤더에 속하는 상세인 경우 investId 설정
                if (detail.getInvestId() == null && newInvestId != null) {
                    detail.setInvestId(newInvestId);
                }

                switch (rowStatus) {
                    case "C":
                        detail.setCreatedBy(userId);
                        investPlanRegistMapper.insertDetail(detail);
                        break;
                    case "U":
                        investPlanRegistMapper.updateDetail(detail);
                        // ★ 투자실행: selected='Y' && DataModified (중복 체크 포함)
                        if ("Y".equals(detail.getSelected())) {
                            int exists = investPlanRegistMapper.selectDepositExistsByInvest(
                                    detail.getInvestId(), detail.getDetailNum());
                            if (exists == 0) {
                                createInvest(detail, userId, terminalId);
                            }
                        }
                        break;
                    case "D":
                        investPlanRegistMapper.deleteDetail(detail);
                        break;
                    default:
                        throw new IllegalArgumentException("유효하지 않은 상세 rowStatus: " + rowStatus);
                }
            }
        }
    }

    /**
     * 헤더 삭제 (헤더 + 상세 일괄 삭제)
     *
     * @param investId 투자계획 ID
     */
    @Transactional(readOnly = false)
    public void deleteHeader(Long investId) {
        investPlanRegistMapper.deleteDetailsByInvestId(investId);
        investPlanRegistMapper.deleteHeader(investId);
    }

    /**
     * 문서 복사
     * <p>
     * AS-IS: uo_cpy::clicked (L1399~1538)
     * 원본 헤더의 maturedDate, amount, curr를 복사하고,
     * 상세는 INSERT...SELECT로 일괄 복사합니다.
     * selected, attribute10, doc_id, eat_key는 초기화됩니다.
     *
     * @param request 복사 요청 (sourceInvestId, officeId)
     * @return 새로 생성된 헤더 정보
     */
    @Transactional(readOnly = false)
    public InvestPlanNewHeaderResponse copyDocument(InvestPlanCopyRequest request) {
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(httpServletRequest);

        // 원본 헤더 조회
        InvestPlanHeaderResponse source = investPlanRegistMapper.selectHeaderForInvest(request.getSourceInvestId());
        if (source == null) {
            throw new IllegalArgumentException("원본 투자계획이 존재하지 않습니다. investId=" + request.getSourceInvestId());
        }

        // 신규 ID/번호 채번
        Long newInvestId = investPlanRegistMapper.selectNextInvestId();
        String newDateH = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        int count = investPlanRegistMapper.selectDateNumCount(newDateH, request.getOfficeId());
        String newDateNum = String.valueOf(count + 1);

        // 헤더 복사 INSERT
        Map<String, Object> headerParams = new HashMap<>();
        headerParams.put("officeId", request.getOfficeId());
        headerParams.put("investId", newInvestId);
        headerParams.put("dateH", newDateH);
        headerParams.put("dateNum", newDateNum);
        headerParams.put("maturedDate", source.getMaturedDate());
        headerParams.put("amount", source.getAmount());
        headerParams.put("curr", source.getCurr());
        headerParams.put("createdBy", userId);
        headerParams.put("programId", "copyDocument");
        headerParams.put("terminalId", terminalId);
        investPlanRegistMapper.copyInsertHeader(headerParams);

        // 상세 복사 INSERT...SELECT
        Map<String, Object> detailParams = new HashMap<>();
        detailParams.put("investId", newInvestId);
        detailParams.put("dateH", newDateH);
        detailParams.put("dateNum", newDateNum);
        detailParams.put("sourceInvestId", request.getSourceInvestId());
        detailParams.put("createdBy", userId);
        detailParams.put("programId", "copyDocument");
        detailParams.put("terminalId", terminalId);
        investPlanRegistMapper.copyInsertDetails(detailParams);

        return new InvestPlanNewHeaderResponse(newInvestId, newDateH, newDateNum);
    }

    /**
     * 은행별 운용잔액 합계 조회
     *
     * @param bankCode 은행코드
     * @return 운용잔액 합계
     */
    @Transactional(readOnly = true)
    public BigDecimal selectBankTotalAmt(String bankCode) {
        return investPlanRegistMapper.selectBankTotalAmt(bankCode);
    }

    /**
     * 투자실행 (CTR_DEPOSIT INSERT)
     * <p>
     * AS-IS: wf_create_invest (L59~178)
     * 상세 저장 시 selected='Y' + DataModified인 행에 대해 자동 실행됩니다.
     *
     * @param detail 상세 데이터 (저장 요청에서 전달)
     * @param userId 현재 사용자 ID
     */
    private void createInvest(InvestPlanDetailResponse detail, String userId, String terminalId) {
        // Step 1: 헤더 조회 (maturedDate, amount, curr, officeId)
        InvestPlanHeaderResponse header = investPlanRegistMapper.selectHeaderForInvest(detail.getInvestId());
        if (header == null) {
            throw new IllegalArgumentException("투자실행 대상 헤더가 존재하지 않습니다. investId=" + detail.getInvestId());
        }

        // Step 2: 일수 계산 (만기일 - 작성일)
        Integer daysResult = investPlanRegistMapper.selectCalcDays(header.getMaturedDate(), detail.getDateH());
        int days = (daysResult != null) ? daysResult : 0;

        // Step 3: 환율 조회
        BigDecimal exchRate = investPlanRegistMapper.selectExchangeRate(detail.getDateH(), header.getCurr());

        // Step 4: 통화별 계좌 결정 (하드코딩)
        String accCode;
        String accNbrCode;
        String accNbrName;
        String depositBankCode;
        String depositBankName;
        if ("KRW".equals(header.getCurr())) {
            accCode = "1110110";
            accNbrCode = "150-000-009579";
            accNbrName = "신한.소공.당좌.KRW.9579";
            depositBankCode = "088";
            depositBankName = "신한";
        } else {
            accCode = "1110111";
            accNbrCode = "181-000-016843";
            accNbrName = "신한.소공.외당.USD.6843";
            depositBankCode = "088";
            depositBankName = "신한";
        }

        // Step 5: 금액 계산 (BigDecimal - 금융 계산 부동소수점 오차 방지)
        BigDecimal amount = header.getAmount();
        BigDecimal daysBd = BigDecimal.valueOf(days);
        BigDecimal jucsu = amount.multiply(daysBd);
        BigDecimal standardProfitAmt = jucsu
                .multiply(detail.getProposeInterest())
                .divide(BigDecimal.valueOf(36500), 2, RoundingMode.HALF_UP);

        // Step 6: 시퀀스 채번
        Long depositId = investPlanRegistMapper.selectNextDepositId();

        // Step 7: 투자번호 (dateH + dateNum + detailNum)
        String investNum = detail.getDateH() + detail.getDateNum() + detail.getDetailNum();

        // Step 8: CTR_DEPOSIT INSERT
        Map<String, Object> depositParams = new HashMap<>();
        depositParams.put("officeId", header.getOfficeId());
        depositParams.put("depositId", depositId);
        depositParams.put("bankCodeD", detail.getBankCode());
        depositParams.put("bankNameD", detail.getBankName());
        depositParams.put("bkGubun", detail.getProduct());
        depositParams.put("originAmt", amount);
        depositParams.put("acctedOriginAmt", amount);
        depositParams.put("depositDate", detail.getDateH());
        depositParams.put("withdrawalDate", header.getMaturedDate());
        depositParams.put("days", days);
        depositParams.put("mnumber", jucsu);
        depositParams.put("standardProfitRate", detail.getProposeInterest());
        depositParams.put("standardProfitAmt", standardProfitAmt);
        depositParams.put("accCode", accCode);
        depositParams.put("accNbrCode", accNbrCode);
        depositParams.put("accNbrName", accNbrName);
        depositParams.put("currUnit", header.getCurr());
        depositParams.put("exchgRate", exchRate);
        depositParams.put("attribute3", investNum);
        depositParams.put("attribute9", "Y");
        depositParams.put("bankCode", depositBankCode);
        depositParams.put("bankName", depositBankName);
        depositParams.put("programId", "save");
        depositParams.put("terminalId", terminalId);
        depositParams.put("createdBy", userId);
        depositParams.put("lastUpdatedBy", userId);
        investPlanRegistMapper.insertDeposit(depositParams);
    }
}
