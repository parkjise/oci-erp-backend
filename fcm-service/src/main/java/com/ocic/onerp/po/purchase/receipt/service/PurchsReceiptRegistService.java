/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsReceiptRegistService.java
 * 설명        : 구매입고등록 서비스
 * 변경이력    :
 * - 2026.02.06 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.receipt.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.po.purchase.receipt.dto.request.PurchsReceiptDetailSearchRequest;
import com.ocic.onerp.po.purchase.receipt.dto.request.PurchsReceiptHeaderSearchRequest;
import com.ocic.onerp.po.purchase.receipt.dto.request.PurchsReceiptSaveRequest;
import com.ocic.onerp.po.purchase.receipt.dto.response.PurchsReceiptDetailResponse;
import com.ocic.onerp.po.purchase.receipt.dto.response.PurchsReceiptHeaderResponse;
import com.ocic.onerp.po.purchase.receipt.mapper.PurchsReceiptRegistMapper;
import com.ocic.onerp.common.security.SecurityContextUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 구매입고등록 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PurchsReceiptRegistService {

    private final PurchsReceiptRegistMapper purchsReceiptRegistMapper;
    private final InventoryTransactionService inventoryTransactionService;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 구매입고 헤더 목록 조회
     *
     * @param request 검색 조건
     * @return 헤더 목록
     */
    @Transactional(readOnly = true)
    public List<PurchsReceiptHeaderResponse> selectHeaderList(PurchsReceiptHeaderSearchRequest request) {
        return purchsReceiptRegistMapper.selectHeaderList(request);
    }

    /**
     * 구매입고 상세 목록 조회
     *
     * @param request 검색 조건 (헤더 ID)
     * @return 상세 목록
     */
    @Transactional(readOnly = true)
    public List<PurchsReceiptDetailResponse> selectDetailList(PurchsReceiptDetailSearchRequest request) {
        return purchsReceiptRegistMapper.selectDetailList(request);
    }

    /**
     * 구매입고 저장 (헤더 + 상세)
     * <p>
     * rowStatus에 따라 C(생성), U(수정), D(삭제)를 처리합니다.
     *
     * @param request 저장 요청 데이터 (헤더, 상세 목록)
     */
    @Transactional(readOnly = false)
    public void saveHeaderDetail(PurchsReceiptSaveRequest request) {
        List<PurchsReceiptHeaderResponse> headers = request.getHeaders();
        List<PurchsReceiptDetailResponse> details = request.getDetails();

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String newInputSheetHId = null;  // 신규 헤더 ID 저장용

        // 헤더 저장 처리
        if (headers != null) {
            for (PurchsReceiptHeaderResponse header : headers) {
                String rowStatus = header.getRowStatus();
                if (rowStatus == null || rowStatus.isEmpty()) {
                    throw new IllegalArgumentException("헤더 rowStatus가 없습니다. inputSheetHId=" + header.getInputSheetHId());
                }

                header.setLastUpdatedBy(userId);
                header.setProgramId("saveHeaderDetail");

                switch (rowStatus) {
                    case "C":
                        header.setCreatedBy(userId);
                        purchsReceiptRegistMapper.insertHeader(header);
                        newInputSheetHId = header.getInputSheetHId();
                        break;
                    case "U":
                        purchsReceiptRegistMapper.updateHeader(header);
                        break;
                    case "D":
                        purchsReceiptRegistMapper.deleteDetailAll(header.getInputSheetHId());
                        purchsReceiptRegistMapper.deleteHeader(header.getInputSheetHId());
                        break;
                    default:
                        throw new IllegalArgumentException("유효하지 않은 헤더 rowStatus: " + rowStatus);
                }
            }
        }

        // 상세 저장 처리
        if (details != null) {
            for (PurchsReceiptDetailResponse detail : details) {
                String rowStatus = detail.getRowStatus();
                if (rowStatus == null || rowStatus.isEmpty()) {
                    throw new IllegalArgumentException("상세 rowStatus가 없습니다. inputSheetDId=" + detail.getInputSheetDId());
                }

                detail.setLastUpdatedBy(userId);
                detail.setProgramId("saveHeaderDetail");

                switch (rowStatus) {
                    case "C":
                        if ((detail.getInputSheetHId() == null || detail.getInputSheetHId().isEmpty()) && newInputSheetHId != null) {
                            detail.setInputSheetHId(newInputSheetHId);
                        }
                        detail.setCreatedBy(userId);

                        // 재고 트랜잭션 처리 (INSERT) - 시퀀스 생성 및 재고 반영
                        inventoryTransactionService.processInsert(detail, detail.getInputSheetHId());

                        // 상세 INSERT
                        purchsReceiptRegistMapper.insertDetail(detail);
                        break;
                    case "U":
                        // 기존 상세 조회 (UPDATE 전 old 데이터 필요)
                        PurchsReceiptDetailResponse oldDetail = selectDetailById(detail.getInputSheetDId());

                        // 재고 트랜잭션 처리 (UPDATE)
                        if (oldDetail != null) {
                            inventoryTransactionService.processUpdate(detail, oldDetail);
                        }

                        // 상세 UPDATE
                        purchsReceiptRegistMapper.updateDetail(detail);
                        break;
                    case "D":
                        // 삭제 전 상세 조회
                        PurchsReceiptDetailResponse deleteDetail = selectDetailById(detail.getInputSheetDId());

                        // 재고 트랜잭션 처리 (DELETE) - 구매 Close 복구, 재고 차감
                        if (deleteDetail != null) {
                            inventoryTransactionService.processDelete(deleteDetail);
                        }

                        // 상세 DELETE
                        purchsReceiptRegistMapper.deleteDetail(detail.getInputSheetDId());
                        break;
                    default:
                        throw new IllegalArgumentException("유효하지 않은 상세 rowStatus: " + rowStatus);
                }
            }
        }
    }

    /**
     * 상세 단건 조회 (ID 기준)
     */
    private PurchsReceiptDetailResponse selectDetailById(String inputSheetDId) {
        if (inputSheetDId == null || inputSheetDId.isEmpty()) {
            return null;
        }
        return purchsReceiptRegistMapper.selectDetailById(inputSheetDId);
    }
}
