/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrufManageRegistService.java
 * 설명        :
 * 변경이력    :
 * - 2026-01-06 : Admin (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;

import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.other.dto.request.*;
import com.ocic.onerp.fcm.md.other.dto.response.DeleteMenuResponse;
import com.ocic.onerp.fcm.md.other.dto.response.GetRoleValidResponse;
import com.ocic.onerp.fcm.md.other.dto.response.InsertMenuResponse;
import com.ocic.onerp.fcm.md.other.dto.response.MoveTreeResponse;
import com.ocic.onerp.fcm.md.other.dto.response.PrufManageAcctListResponse;
import com.ocic.onerp.fcm.md.other.dto.response.PrufManageAcctMenuResponse;
import com.ocic.onerp.fcm.md.other.dto.response.PrufManageTrvListResponse;
import com.ocic.onerp.fcm.md.other.dto.response.WagOptionListResponse;
import com.ocic.onerp.fcm.md.other.mapper.PrufManageRegistMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class PrufManageRegistService {

    private final PrufManageRegistMapper prufManageRegistMapper;
    private final SecurityContextUtils securityContextUtils;

    public List<PrufManageTrvListResponse> selectTrvList(PrufManageTrvSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
            request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
        }

        return prufManageRegistMapper.selectTrvList(request);
    }

    public void savePrufManageTrv(
            HttpServletRequest httpServletRequest,
            @Valid PrufManageTrvSaveRequest request) {


        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        String user = getCurrentUser();
        String ip = IpUtil.getPublicIp(httpServletRequest);

        for(PrufManageTrvSaveData data : request.getData()) {
            data.setLastUpdatedBy(user);
            data.setTerminalId(ip);

            switch (data.getRowStatus()) {
                case "C" :
                    prufManageRegistMapper.insertWage(data);
                    break;
                case "U":
                    prufManageRegistMapper.updateWage(data);
                    break;
                case "D":
                    prufManageRegistMapper.deleteWage(data);
                    break;
                default:
                    throw new OnerpBizException(ErrorCode.INVALID_INPUT);
            }
        }
    }

    protected String getCurrentUser() {
        return securityContextUtils.getCurrentEmpCode()
                .orElse("SYSTEM");
    }

    public List<PrufManageAcctMenuResponse> selectListAcctMenu(PrufManageAcctMenuRequest request)
    {
        return prufManageRegistMapper.selectListAcctMenu(request);
    }

    public List<PrufManageAcctListResponse> selectListAcct(PrufManageAcctListRequest request)
    {
        return prufManageRegistMapper.selectListAcct(request);
    }

    /**
     * 출장비 추가항목 목록 조회
     */
    @Transactional(readOnly = true)
    public List<WagOptionListResponse> selectWagOptionList(WagOptionListSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return prufManageRegistMapper.selectWagOptionList(request);
    }

    /**
     * 출장비 추가항목 저장 (C/U/D)
     */
    @Transactional
    public void saveWagOptionList(
            HttpServletRequest httpServletRequest,
            WagOptionListSaveRequest request) {

        if (request == null || request.getData() == null || request.getData().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String user = getCurrentUser();
        String ip = IpUtil.getPublicIp(httpServletRequest);

        for (WagOptionListData data : request.getData()) {
            if (data == null || data.getRowStatus() == null) {
                throw new OnerpBizException(ErrorCode.INVALID_INPUT);
            }

            data.setLastUpdatedBy(user);
            data.setTerminalId(ip);

            switch (data.getRowStatus()) {
                case "C":
                    prufManageRegistMapper.insertWagOptionList(data);
                    break;
                case "U":
                    prufManageRegistMapper.updateWagOptionList(data);
                    break;
                case "D":
                    prufManageRegistMapper.deleteWagOptionList(data);
                    break;
                default:
                    throw new OnerpBizException(ErrorCode.INVALID_INPUT, "잘못된 rowStatus입니다.");
            }
        }
    }

    /**
     * 운영담당자 권한 여부 조회
     */
    @Transactional(readOnly = true)
    public GetRoleValidResponse getRoleValid(GetRoleValidRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        int count = prufManageRegistMapper.getRoleValid(request);
        return GetRoleValidResponse.builder()
                .result(count > 0 ? "Y" : "N")
                .build();
    }

    /**
     * 증빙계정 트리 이동
     */
    @Transactional
    public MoveTreeResponse moveTree(MoveTreeRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        try {
            int updatedRows = prufManageRegistMapper.moveTree(request);
            return MoveTreeResponse.builder()
                    .result(updatedRows == 1 ? "S" : "F")
                    .build();
        } catch (Exception e) {
            log.error("트리 이동 중 오류 발생", e);
            return MoveTreeResponse.builder()
                    .result("F")
                    .build();
        }
    }

    /**
     * 증빙계정 저장 (C/U/D)
     */
    @Transactional
    public void saveAccount(
            HttpServletRequest httpServletRequest,
            PrufManageAcctSaveRequest request) {

        if (request == null || request.getData() == null || request.getData().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String user = getCurrentUser();
        String ip = IpUtil.getPublicIp(httpServletRequest);

        for (PrufManageAcctSaveData data : request.getData()) {
            if (data == null || data.getRowStatus() == null) {
                throw new OnerpBizException(ErrorCode.INVALID_INPUT);
            }

            data.setLastUpdatedBy(user);
            data.setTerminalId(ip);

            switch (data.getRowStatus()) {
                case "C":
                    prufManageRegistMapper.insertAccount(data);
                    break;
                case "U":
                    prufManageRegistMapper.updateAccount(data);
                    break;
                case "D":
                    prufManageRegistMapper.deleteAccount(data);
                    break;
                default:
                    throw new OnerpBizException(ErrorCode.INVALID_INPUT, "잘못된 rowStatus입니다.");
            }
        }
    }

    /**
     * 증빙계정 메뉴 추가
     * AS-IS 방식: 서비스 레이어에서 계정코드 생성
     */
    public InsertMenuResponse insertMenu(InsertMenuRequest request) {
        String accountCode;
        
        // AS-IS 로직: summary == "Y"일 때만 getMaxAccCode 호출
        if ("Y".equals(request.getSummary())) {
            accountCode = prufManageRegistMapper.getMaxAccCode();
            // null 체크 및 기본값 처리
            if (accountCode == null) {
                accountCode = "0100"; // 기본값
            }
        } else {
            // summary != "Y"일 때는 부모 계정코드 기준으로 최대값 조회
            accountCode = prufManageRegistMapper.getMaxAccCodeByParent(request.getParentAcctCode());
            // null 체크 및 기본값 처리 (부모 계정코드 + 100)
            if (accountCode == null && request.getParentAcctCode() != null) {
                // 부모 계정코드가 있으면 부모 계정코드 + 100으로 시작
                try {
                    int parentCode = Integer.parseInt(request.getParentAcctCode());
                    accountCode = String.format("%04d", parentCode + 100);
                } catch (NumberFormatException e) {
                    accountCode = "0100"; // 기본값
                }
            } else if (accountCode == null) {
                accountCode = "0100"; // 기본값
            }
        }
        
        // 생성된 계정코드를 request에 설정
        request.setAccountCode(accountCode);
        
        // INSERT 실행
        prufManageRegistMapper.insertMenu(request);
        
        return InsertMenuResponse.builder()
                .accountCode(accountCode)
                .parentAcctCode(request.getParentAcctCode())
                .build();
    }

    /**
     * 증빙계정 메뉴 삭제
     * AS-IS 방식: 삭제 전에 부모 계정코드 조회
     */
    public DeleteMenuResponse deleteMenu(DeleteMenuRequest request) {
        // 삭제 전 부모 계정코드 조회 (삭제할 레코드에서 조회)
        String parentAcctCode = prufManageRegistMapper.getParentAcctCodeBeforeDelete(request);
        
        // 메뉴 삭제
        int deletedRows = prufManageRegistMapper.deleteMenu(request);
        
        return DeleteMenuResponse.builder()
                .parentAcctCode(parentAcctCode)
                .build();
    }
}
