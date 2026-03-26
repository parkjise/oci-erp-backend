/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatRegistService.java (fcm-service)
 * 설명        : 매출부가세 등록(수동) 서비스
 *               - 매출부가세 CRUD (헤더/상세)
 *               - 매출 임시 테이블 관리 (PL/SQL 인라인 블록 → Java 변환)
 *               - 매출 연결/해제
 * 변경이력    :
 * - 2026.02.25 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.ar.sales.dto.request.*;
import com.ocic.onerp.fcm.ar.sales.dto.response.*;
import com.ocic.onerp.fcm.ar.sales.mapper.SalesVatRegistMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 매출부가세 등록(수동) 서비스
 *
 * <p>매출부가세의 목록/상세 조회, 헤더/상세 저장,
 * 매출 임시 테이블 관리, 매출 연결/해제 등 11개 메서드를 제공한다.</p>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SalesVatRegistService {

    private final SalesVatRegistMapper salesVatRegistMapper;
    private final SecurityContextUtils securityContextUtils;

    // ==========================================================================
    // 1~7. 조회 메서드
    // ==========================================================================

    /**
     * 1. 매출부가세 등록 헤더 목록 조회
     *
     * @param request 검색 조건 (officeId, orgId 필수)
     * @return 매출부가세 등록 헤더 목록
     */
    @Transactional(readOnly = true)
    public List<SalesVatRegistHeaderResponse> selectHeaderList(SalesVatRegistSearchRequest request) {
        if (request == null || !StringUtils.hasText(request.getOfficeId())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return salesVatRegistMapper.selectHeaderList(request);
    }

    /**
     * 2. 매출부가세 등록 상세(품목) 목록 조회
     *
     * @param request 검색 조건 (vatNumber 필수)
     * @return 매출부가세 등록 상세 목록
     */
    @Transactional(readOnly = true)
    public List<SalesVatRegistDetailResponse> selectDetailList(SalesVatRegistDetailSearchRequest request) {
        if (request == null || !StringUtils.hasText(request.getVatNumber())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return salesVatRegistMapper.selectDetailList(request);
    }

    /**
     * 3. 사업장 정보 조회
     *
     * @param request 사업장 조건 (officeId, orgId 필수)
     * @return 사업장 정보 (사업자번호, 대표자, 업태, 업종, 주소, 담당자)
     */
    @Transactional(readOnly = true)
    public SalesVatRegistOrgInfoResponse selectOrgInfo(SalesVatRegistOrgInfoRequest request) {
        return salesVatRegistMapper.selectOrgInfo(request);
    }

    /**
     * 4. 세율 조회
     *
     * @param request 세율 조건 (officeId, vatCode 필수)
     * @return 세율 정보
     */
    @Transactional(readOnly = true)
    public SalesVatRegistTaxRateResponse selectTaxRate(SalesVatRegistTaxRateRequest request) {
        return salesVatRegistMapper.selectTaxRate(request);
    }

    /**
     * 5. 세금코드 정보 조회 (DTI_TYPE, ELEC_YN)
     *
     * @param request 세금코드 조건 (taxCode 필수)
     * @return DTI_TYPE(과세/면세), ELEC_YN(전자여부)
     */
    @Transactional(readOnly = true)
    public SalesVatRegistTaxCodeResponse selectTaxCode(SalesVatRegistTaxCodeRequest request) {
        return salesVatRegistMapper.selectTaxCode(request);
    }

    /**
     * 6. 부가세 시퀀스 번호 조회
     *
     * @return 시퀀스 번호 (ACVAT_AR_S.NEXTVAL)
     */
    @Transactional(readOnly = true)
    public SalesVatRegistSeqResponse selectVatSeq() {
        return salesVatRegistMapper.selectVatSeq();
    }

    /**
     * 7. 매출 연결 가능 건수 조회
     *
     * @param request 조건 (officeId, frDate, toDate, custno 필수)
     * @return 연결 가능 매출 건수
     */
    @Transactional(readOnly = true)
    public SalesVatRegistConnectCntResponse selectVatConnectCnt(SalesVatRegistConnectCntRequest request) {
        return salesVatRegistMapper.selectVatConnectCnt(request);
    }

    // ==========================================================================
    // 8~10. CUD 메서드
    // ==========================================================================

    /**
     * 8. 매출 임시 데이터 생성 (PL/SQL 인라인 블록 → Java 변환)
     * <p>AS-IS deleteInsertSalesTemp PL/SQL 블록을 2단계로 분리 구현:</p>
     * <ol>
     *   <li>TEMP 테이블 삭제 (사용자별)</li>
     *   <li>대상 매출 INSERT</li>
     * </ol>
     *
     * @param request 임시 테이블 요청 (officeId, userId, frDate, toDate, custno 필수)
     */
    @Transactional
    public void createSalesTemp(SalesVatRegistTempRequest request) {
        salesVatRegistMapper.deleteSalesTemp(request.getUserId());
        salesVatRegistMapper.insertSalesTemp(request);
    }

    /**
     * 9. 공급금액/부가세 합계 조회
     *
     * @param userId 사원코드
     * @return 공급가액 합계, 부가세 합계
     */
    @Transactional(readOnly = true)
    public SalesVatRegistSupVatAmtResponse selectSupVatAmt(String userId) {
        return salesVatRegistMapper.selectSupVatAmt(userId);
    }

    /**
     * 10. 매출마스터 VAT_NUMBER 업데이트 (매출 연결)
     *
     * @param request 업데이트 요청 (vatNumber, userId 필수)
     */
    @Transactional
    public void updateVatNumber(SalesVatRegistTempRequest request) {
        salesVatRegistMapper.updateVatNumber(request.getVatNumber(), request.getUserId());
    }

    // ==========================================================================
    // 매출연결 팝업
    // ==========================================================================

    /**
     * 매출연결 팝업 - 임시테이블 매출 목록 조회
     *
     * @param request 조회 조건 (userId 필수, ordNo 선택)
     * @return 매출 목록
     */
    @Transactional(readOnly = true)
    public List<SalesConnectPopupResponse> selectSalesConnectList(SalesConnectPopupSearchRequest request) {
        return salesVatRegistMapper.selectSalesConnectList(request);
    }

    /**
     * 매출연결 팝업 - 미선택 항목 임시테이블에서 삭제
     *
     * @param request 삭제 요청 (userId 필수, mstIds: 유지할 SLS_MST_ID 목록)
     */
    @Transactional
    public void deleteSalesConnectTemp(SalesConnectPopupDeleteRequest request) {
        salesVatRegistMapper.deleteSalesConnectTemp(request);
    }

    /**
     * 11. 헤더/상세 저장 (C/U/D 일괄 처리)
     * <p>AS-IS batchMasterDetail 유틸리티 → TO-BE rowStatus 별 분기 직접 구현</p>
     * <p>헤더 삭제 시 PL/SQL deleteHeader 인라인 블록을 3단계 Java로 변환:</p>
     * <ol>
     *   <li>연결된 매출 건수 확인 (countLinkedSales)</li>
     *   <li>연결된 매출이 있으면 VAT_NUMBER 초기화 (clearSalesVatNumber)</li>
     *   <li>상세 전체 삭제 → 헤더 삭제</li>
     * </ol>
     *
     * @param request 저장 요청 (headers, details)
     */
    @Transactional
    public void saveHeaderDetail(SalesVatRegistSaveRequest request) {
        String currentUserId = securityContextUtils.getCurrentUserIdOrSystem();

        // 1. 헤더 처리
        if (request.getHeaders() != null) {
            for (SalesVatRegistHeaderResponse header : request.getHeaders()) {
                if (header.getRowStatus() == null) continue;

                switch (header.getRowStatus()) {
                    case "C":
                        header.setCreatedBy(currentUserId);
                        header.setLastUpdatedBy(currentUserId);
                        salesVatRegistMapper.insertHeader(header);
                        break;
                    case "U":
                        header.setLastUpdatedBy(currentUserId);
                        salesVatRegistMapper.updateHeader(header);
                        break;
                    case "D":
                        // PL/SQL deleteHeader 로직 Java 변환 (3단계)
                        int linkedCount = salesVatRegistMapper.countLinkedSales(header.getVatNumber());
                        if (linkedCount > 0) {
                            salesVatRegistMapper.clearSalesVatNumber(header.getVatNumber());
                        }
                        salesVatRegistMapper.deleteDetailAll(header.getVatNumber());
                        salesVatRegistMapper.deleteHeader(header.getVatNumber());
                        break;
                    default:
                        break;
                }
            }
        }

        // 2. 상세 처리
        if (request.getDetails() != null) {
            for (SalesVatRegistDetailResponse detail : request.getDetails()) {
                if (detail.getRowStatus() == null) continue;

                switch (detail.getRowStatus()) {
                    case "C":
                        detail.setCreatedBy(currentUserId);
                        detail.setLastUpdatedBy(currentUserId);
                        salesVatRegistMapper.insertDetail(detail);
                        break;
                    case "U":
                        detail.setLastUpdatedBy(currentUserId);
                        salesVatRegistMapper.updateDetail(detail);
                        break;
                    case "D":
                        salesVatRegistMapper.deleteDetail(detail.getVatNumber(), detail.getLineNum());
                        break;
                    default:
                        break;
                }
            }
        }
    }
}
