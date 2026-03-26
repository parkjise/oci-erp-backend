/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseBudgetRegistService.java
 * 설명        : 비용예산 등록 Service
 * 변경이력    :
 * - 2026.02.19 : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.allocation.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.ma.budget.allocation.dto.request.*;
import com.ocic.onerp.ma.budget.allocation.dto.response.*;
import com.ocic.onerp.ma.budget.allocation.mapper.ExpenseBudgetRegistMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExpenseBudgetRegistService {

    private final ExpenseBudgetRegistMapper expenseBudgetRegistMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 초기화: 통제코드 조회 (주예산 + 비용예산)
     * AS-IS: /bg/aa/BGAB101E0/init
     */
    @Transactional(readOnly = true)
    public ExpenseBudgetRegistInitResponse init(ExpenseBudgetRegistInitRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return expenseBudgetRegistMapper.init(request);
    }

    /**
     * 통제코드 ID 조회
     * AS-IS: /bg/aa/BGAB101E0/selectBgCodeId
     */
    @Transactional(readOnly = true)
    public ExpenseBudgetRegistBgCodeIdResponse selectBgCodeId(ExpenseBudgetRegistBgCodeIdRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return expenseBudgetRegistMapper.selectBgCodeId(request);
    }

    /**
     * 비용예산 목록 조회
     * AS-IS: /bg/aa/BGAB101E0/selectListHeader
     */
    @Transactional(readOnly = true)
    public List<ExpenseBudgetRegistListResponse> selectListHeader(ExpenseBudgetRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return expenseBudgetRegistMapper.selectListHeader(request);
    }

    /**
     * 통제코드 목록 조회 (비용예산용)
     * AS-IS: selectCommonList (CLASSIFY_ID=BG_CONTROL_ALL)
     */
    @Transactional(readOnly = true)
    public List<ExpenseBudgetRegistControlCodeResponse> selectControlCodeList(
            ExpenseBudgetRegistControlCodeRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return expenseBudgetRegistMapper.selectControlCodeList(request);
    }

    /**
     * 연도복사 중복 확인
     * AS-IS: /bg/aa/BGAB101E0/selectCountInfo
     */
    @Transactional(readOnly = true)
    public ExpenseBudgetRegistCountInfoResponse selectCountInfo(ExpenseBudgetRegistCountInfoRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return expenseBudgetRegistMapper.selectCountInfo(request);
    }

    /**
     * 연도복사 실행
     * AS-IS: /bg/aa/BGAB101E0/copyCur
     * 3단계: 1) To년도 데이터 백업 → 2) To년도 데이터 삭제 → 3) From년도 → To년도 복사
     */
    @Transactional
    public void copyCur(HttpServletRequest req, ExpenseBudgetRegistCopyCurRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        // 공통 감사 필드 설정
        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(req);
        String programId = "FCM-SERVICE";

        request.setLastUpdatedBy(userId);
        request.setTerminalId(terminalId);
        request.setProgramId(programId);

        // 1단계: To년도 기존 데이터를 BG_DETAIL_DELETE로 백업
        expenseBudgetRegistMapper.backupCopyCurToDelete(request);

        // 2단계: To년도 기존 데이터 삭제
        expenseBudgetRegistMapper.deleteCopyCur(request);

        // 3단계: From년도 데이터를 To년도로 복사
        expenseBudgetRegistMapper.insertCopyCur(request);
    }

    /**
     * 비용예산 저장 (C/U/D)
     * AS-IS: /bg/aa/BGAB101E0/saveHeader
     */
    @Transactional
    public void saveHeader(HttpServletRequest req, ExpenseBudgetRegistSaveRequest request) {
        if (request == null || request.getList() == null || request.getList().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(req);
        String programId = "FCM-SERVICE";

        for (ExpenseBudgetRegistData data : request.getList()) {
            // 공통 감사 필드 설정
            data.setLastUpdatedBy(userId);
            data.setTerminalId(terminalId);
            data.setProgramId(programId);

            String rowStatus = data.getRowStatus();
            if ("C".equals(rowStatus)) {
                expenseBudgetRegistMapper.insertHeader(data);
            } else if ("U".equals(rowStatus)) {
                expenseBudgetRegistMapper.updateHeader(data);
            } else if ("D".equals(rowStatus)) {
                // AS-IS 로직: 삭제 전 BG_DETAIL_DELETE로 백업 후 삭제
                expenseBudgetRegistMapper.backupBeforeDelete(data);
                expenseBudgetRegistMapper.deleteHeader(data);
            }
        }
    }
}

