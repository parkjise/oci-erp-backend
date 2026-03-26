/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsOrderRegistService.java
 * 설명        : 구매결의등록 서비스
 * 변경이력    :
 * - 2026.02.06 :  (최초 작성)
 */
package com.ocic.onerp.po.purchase.order.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.po.purchase.order.dto.request.PurchsOrderDetailSearchRequest;
import com.ocic.onerp.po.purchase.order.dto.request.PurchsOrderExchgSearchRequest;
import com.ocic.onerp.po.purchase.order.dto.request.PurchsOrderHeaderSearchRequest;
import com.ocic.onerp.po.purchase.order.dto.request.PurchsOrderSaveRequest;
import com.ocic.onerp.po.purchase.order.dto.request.PurchsOrderTaxRateSearchRequest;
import com.ocic.onerp.po.purchase.order.dto.request.PurreqFindSearchRequest;
import com.ocic.onerp.po.purchase.order.dto.response.PurchsOrderDetailResponse;
import com.ocic.onerp.po.purchase.order.dto.response.PurchsOrderExchgResponse;
import com.ocic.onerp.po.purchase.order.dto.response.PurchsOrderHeaderResponse;
import com.ocic.onerp.po.purchase.order.dto.response.PurchsOrderTaxRateResponse;
import com.ocic.onerp.po.purchase.order.dto.response.PurreqFindResponse;
import com.ocic.onerp.po.purchase.order.mapper.PurchsOrderRegistMapper;
import com.ocic.onerp.common.security.SecurityContextUtils;

import lombok.RequiredArgsConstructor;

/**
 * 구매결의등록 서비스
 */
@Service
@RequiredArgsConstructor
public class PurchsOrderRegistService {

    private final PurchsOrderRegistMapper purchsOrderRegistMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 구매결의 헤더 목록 조회
     *
     * @param request 검색 조건
     * @return 헤더 목록
     */
    @Transactional(readOnly = true)
    public List<PurchsOrderHeaderResponse> selectHeaderList(PurchsOrderHeaderSearchRequest request) {
        return purchsOrderRegistMapper.selectHeaderList(request);
    }

    /**
     * 구매결의 상세 목록 조회
     *
     * @param request 검색 조건 (헤더 ID)
     * @return 상세 목록
     */
    @Transactional(readOnly = true)
    public List<PurchsOrderDetailResponse> selectDetailList(PurchsOrderDetailSearchRequest request) {
        return purchsOrderRegistMapper.selectDetailList(request);
    }

    /**
     * 구매결의 저장 (헤더 + 상세)
     * <p>
     * rowStatus에 따라 C(생성), U(수정), D(삭제)를 처리합니다.
     *
     * @param request 저장 요청 데이터 (헤더, 상세 목록)
     */
    @Transactional(readOnly = false)
    public void saveHeaderDetail(PurchsOrderSaveRequest request) {
        List<PurchsOrderHeaderResponse> headers = request.getHeaders();
        List<PurchsOrderDetailResponse> details = request.getDetails();

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String newPurkpoHId = null;  // 신규 헤더 ID 저장용

        // 헤더 저장 처리
        if (headers != null) {
            for (PurchsOrderHeaderResponse header : headers) {
                String rowStatus = header.getRowStatus();
                if (rowStatus == null || rowStatus.isEmpty()) {
                    throw new IllegalArgumentException("헤더 rowStatus가 없습니다. purkpoHId=" + header.getPurkpoHId());
                }

                header.setLastUpdatedBy(userId);
                header.setTerminalId("LOCAL");
                header.setProgramId("saveHeaderDetail");

                switch (rowStatus) {
                    case "C":
                        header.setCreatedBy(userId);
                        purchsOrderRegistMapper.insertHeader(header);
                        newPurkpoHId = header.getPurkpoHId();
                        break;
                    case "U":
                        purchsOrderRegistMapper.updateHeader(header);
                        break;
                    case "D":
                        purchsOrderRegistMapper.deleteDetailAll(header.getPurkpoHId());
                        purchsOrderRegistMapper.deleteHeader(header.getPurkpoHId());
                        break;
                    default:
                        throw new IllegalArgumentException("유효하지 않은 헤더 rowStatus: " + rowStatus);
                }
            }
        }

        // 상세 저장 처리
        if (details != null) {
            for (PurchsOrderDetailResponse detail : details) {
                String rowStatus = detail.getRowStatus();
                if (rowStatus == null || rowStatus.isEmpty()) {
                    throw new IllegalArgumentException("상세 rowStatus가 없습니다. purkpoDId=" + detail.getPurkpoDId());
                }

                detail.setLastUpdatedBy(userId);
                detail.setTerminalId("LOCAL");
                detail.setProgramId("saveHeaderDetail");

                switch (rowStatus) {
                    case "C":
                        if ((detail.getPurkpoHId() == null || detail.getPurkpoHId().isEmpty()) && newPurkpoHId != null) {
                            detail.setPurkpoHId(newPurkpoHId);
                        }
                        detail.setCreatedBy(userId);
                        purchsOrderRegistMapper.insertDetail(detail);
                        break;
                    case "U":
                        purchsOrderRegistMapper.updateDetail(detail);
                        break;
                    case "D":
                        purchsOrderRegistMapper.deleteDetail(detail.getPurkpoDId());
                        break;
                    default:
                        throw new IllegalArgumentException("유효하지 않은 상세 rowStatus: " + rowStatus);
                }
            }
        }
    }

    /**
     * 부가세율 조회
     *
     * @param officeId 회사 ID
     * @param vatType  부가세유형
     * @return 부가세율
     */
    @Transactional(readOnly = true)
    public PurchsOrderTaxRateResponse selectTaxRate(String officeId, String vatType) {
        PurchsOrderTaxRateSearchRequest request = new PurchsOrderTaxRateSearchRequest();
        request.setOfficeId(officeId);
        request.setVatType(vatType);

        return purchsOrderRegistMapper.selectTaxRate(request);
    }

    /**
     * 환율 조회
     *
     * @param curDate  환율일자 (YYYYMMDD)
     * @param currency 통화코드
     * @return 환율
     */
    @Transactional(readOnly = true)
    public PurchsOrderExchgResponse selectExchgRate(String curDate, String currency) {
        PurchsOrderExchgSearchRequest request = new PurchsOrderExchgSearchRequest();
        request.setCurDate(curDate);
        request.setCurrency(currency);

        return purchsOrderRegistMapper.selectExchgRate(request);
    }

    /**
     * 구매요청 검색 팝업 목록 조회
     *
     * @param request 검색 조건
     * @return 구매요청 목록 (잔량 != 0)
     */
    @Transactional(readOnly = true)
    public List<PurreqFindResponse> selectPurreqFindList(PurreqFindSearchRequest request) {
        return purchsOrderRegistMapper.selectPurreqFindList(request);
    }
}
