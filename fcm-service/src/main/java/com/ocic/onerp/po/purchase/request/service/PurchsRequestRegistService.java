/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsRequestRegistService.java
 * 설명        : 구매요청등록 서비스
 * 변경이력    :
 * - 2026.02.04 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.request.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.po.purchase.request.dto.request.PurchsRequestDetailSearchRequest;
import com.ocic.onerp.po.purchase.request.dto.request.PurchsRequestHeaderSearchRequest;
import com.ocic.onerp.po.purchase.request.dto.request.PurchsRequestMatInfoSearchRequest;
import com.ocic.onerp.po.purchase.request.dto.request.PurchsRequestSaveRequest;
import com.ocic.onerp.po.purchase.request.dto.response.PurchsRequestDetailResponse;
import com.ocic.onerp.po.purchase.request.dto.response.PurchsRequestExpPriceResponse;
import com.ocic.onerp.po.purchase.request.dto.response.PurchsRequestHeaderResponse;
import com.ocic.onerp.po.purchase.request.mapper.PurchsRequestRegistMapper;
import com.ocic.onerp.common.security.SecurityContextUtils;

import lombok.RequiredArgsConstructor;

/**
 * 구매요청등록 서비스
 */
@Service
@RequiredArgsConstructor
public class PurchsRequestRegistService {

    private final PurchsRequestRegistMapper purchsRequestRegistMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 구매요청 헤더 목록 조회
     *
     * @param request 검색 조건
     * @return 헤더 목록
     */
    @Transactional(readOnly = true)
    public List<PurchsRequestHeaderResponse> selectHeaderList(PurchsRequestHeaderSearchRequest request) {
        return purchsRequestRegistMapper.selectHeaderList(request);
    }

    /**
     * 구매요청 상세 목록 조회
     *
     * @param request 검색 조건 (헤더 ID)
     * @return 상세 목록
     */
    @Transactional(readOnly = true)
    public List<PurchsRequestDetailResponse> selectDetailList(PurchsRequestDetailSearchRequest request) {
        return purchsRequestRegistMapper.selectDetailList(request);
    }

    /**
     * 구매요청 저장 (헤더 + 상세)
     * <p>
     * rowStatus에 따라 C(생성), U(수정), D(삭제)를 처리합니다.
     *
     * @param request 저장 요청 데이터 (헤더, 상세 목록)
     */
    @Transactional(readOnly = false)
    public void saveHeaderDetail(PurchsRequestSaveRequest request) {
        List<PurchsRequestHeaderResponse> headers = request.getHeaders();
        List<PurchsRequestDetailResponse> details = request.getDetails();

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String newPurreqHId = null;  // 신규 헤더 ID 저장용

        // 헤더 저장 처리
        if (headers != null) {
            for (PurchsRequestHeaderResponse header : headers) {
                String rowStatus = header.getRowStatus();
                if (rowStatus == null || rowStatus.isEmpty()) {
                    throw new IllegalArgumentException("헤더 rowStatus가 없습니다. purreqHId=" + header.getPurreqHId());
                }

                header.setLastUpdatedBy(userId);
                header.setProgramId("saveHeaderDetail");

                switch (rowStatus) {
                    case "C":
                        header.setCreatedBy(userId);
                        purchsRequestRegistMapper.insertHeader(header);
                        newPurreqHId = header.getPurreqHId();
                        break;
                    case "U":
                        purchsRequestRegistMapper.updateHeader(header);
                        break;
                    case "D":
                        purchsRequestRegistMapper.deleteDetailAll(header.getPurreqHId());
                        purchsRequestRegistMapper.deleteHeader(header.getPurreqHId());
                        break;
                    default:
                        throw new IllegalArgumentException("유효하지 않은 헤더 rowStatus: " + rowStatus);
                }
            }
        }

        // 상세 저장 처리
        if (details != null) {
            for (PurchsRequestDetailResponse detail : details) {
                String rowStatus = detail.getRowStatus();
                if (rowStatus == null || rowStatus.isEmpty()) {
                    throw new IllegalArgumentException("상세 rowStatus가 없습니다. purreqDId=" + detail.getPurreqDId());
                }

                detail.setLastUpdatedBy(userId);
                detail.setProgramId("saveHeaderDetail");

                switch (rowStatus) {
                    case "C":
                        if ((detail.getPurreqHId() == null || detail.getPurreqHId().isEmpty()) && newPurreqHId != null) {
                            detail.setPurreqHId(newPurreqHId);
                        }
                        detail.setCreatedBy(userId);
                        purchsRequestRegistMapper.insertDetail(detail);
                        break;
                    case "U":
                        purchsRequestRegistMapper.updateDetail(detail);
                        break;
                    case "D":
                        purchsRequestRegistMapper.deleteDetail(detail.getPurreqDId());
                        break;
                    default:
                        throw new IllegalArgumentException("유효하지 않은 상세 rowStatus: " + rowStatus);
                }
            }
        }
    }

    /**
     * 최근 구매단가 조회
     *
     * @param officeId 회사 ID
     * @param orgId    사업장 ID
     * @param matcode  품목코드
     * @return 최근 구매단가
     */
    @Transactional(readOnly = true)
    public PurchsRequestExpPriceResponse selectExpPrice(String officeId, String orgId, String matcode) {
        PurchsRequestMatInfoSearchRequest request = new PurchsRequestMatInfoSearchRequest();
        request.setOfficeId(officeId);
        request.setOrgId(orgId);
        request.setMatcode(matcode);

        return purchsRequestRegistMapper.selectExpPrice(request);
    }
}
