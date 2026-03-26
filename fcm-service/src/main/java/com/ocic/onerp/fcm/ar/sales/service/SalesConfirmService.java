/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesConfirmService.java (fcm-service)
 * 설명        : 매출 확정 서비스
 * 변경이력    :
 * - 2026.01.28 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.ar.sales.dto.request.*;
import com.ocic.onerp.fcm.ar.sales.dto.response.SalesConfirmCreditListResponse;
import com.ocic.onerp.fcm.ar.sales.dto.response.SalesConfirmListResponse;
import com.ocic.onerp.fcm.ar.sales.mapper.SalesConfirmMapper;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceDeleteRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.response.GlInterfaceResultResponse;
import com.ocic.onerp.fcm.gl.intrfc.service.GlInterfaceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SalesConfirmService {

    private final SalesConfirmMapper salesConfirmMapper;
    private final SecurityContextUtils securityContextUtils;
    private final GlInterfaceService glInterfaceService;
    private final InputSalesRegistService inputSalesRegistService;

    /**
     * 매출 확정 리스트 조회
     */
    @Transactional(readOnly = true)
    public List<SalesConfirmListResponse> selectSalesConfirmList(SalesConfirmSrchRequest request) {
        if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "법인코드는 필수입니다.");
        }
        if (request.getAsSaleDateF() == null || request.getAsSaleDateF().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "매출일자 시작일은 필수입니다.");
        }
        if (request.getAsSaleDateT() == null || request.getAsSaleDateT().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "매출일자 종료일은 필수입니다.");
        }

        log.debug("매출 확정 리스트 조회 - officeId: {}, dateFrom: {}, dateTo: {}",
                request.getAsOfficeId(), request.getAsSaleDateF(), request.getAsSaleDateT());

        return salesConfirmMapper.selectSalesConfirmList(request);
    }

    /**
     * Credit 리스트 조회
     */
    @Transactional(readOnly = true)
    public List<SalesConfirmCreditListResponse> selectCreditList(SalesConfirmCreditListSrchRequest request) {
        if (request.getAsDocId() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "문서 ID는 필수입니다.");
        }

        log.debug("Credit 리스트 조회 - docId: {}", request.getAsDocId());

        return salesConfirmMapper.selectCreditList(request);
    }

    /**
     * Credit 확정일 저장
     */
    @Transactional
    public void updateCreditDate(SalesConfirmUpdateCreditDateRequest request) {
        if (request.getCreditDateList() == null || request.getCreditDateList().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "Credit 확정일 목록은 필수입니다.");
        }

        String currentUser = securityContextUtils.getCurrentUserId().orElse("SYSTEM");
        log.debug("Credit 확정일 저장 - userId: {}, count: {}", currentUser, request.getCreditDateList().size());

        int updateCount = 0;
        for (SalesConfirmUpdateCreditDateRequest.CreditDateItem item : request.getCreditDateList()) {
            if (item.getCreditDate() == null || item.getCreditDate().isEmpty()) {
                throw new OnerpBizException(ErrorCode.INVALID_INPUT, "Credit 확정일은 필수입니다.");
            }
            if (item.getSlsMstId() == null) {
                throw new OnerpBizException(ErrorCode.INVALID_INPUT, "매출 마스터 ID는 필수입니다.");
            }

            int result = salesConfirmMapper.updateCreditDate(item.getCreditDate(), item.getSlsMstId(), currentUser);
            updateCount += result;
        }

        log.info("Credit 확정일 저장 완료 - userId: {}, updateCount: {}", currentUser, updateCount);
    }

    /**
     * 전표 삭제
     * 프로시저: P_DEL_SALES_SLIP
     */
    @Transactional
    public void deleteGlSlip(SalesConfirmDeleteGlSlipRequest request) {
        if (request.getAccSlpId() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "전표 헤더 ID는 필수입니다.");
        }

        String currentUser = securityContextUtils.getCurrentUserId().orElse("SYSTEM");
        log.debug("전표 삭제 시작 - accSlpId: {}, userId: {}", request.getAccSlpId(), currentUser);

        // 1. 매출 마스터 조회 (검증용)
        Long slsMstId = salesConfirmMapper.selectSlsMstIdByAccSlpId(request.getAccSlpId());
        if (slsMstId == null) {
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND, "해당 전표와 연결된 매출 마스터를 찾을 수 없습니다.");
        }

        // 2. GL 전표 삭제 (GlInterfaceService 사용)
        // - 전기 여부 확인 및 전표 삭제를 내부에서 처리
        GlInterfaceResultResponse deleteResult = glInterfaceService.deleteGlJournal(
                GlInterfaceDeleteRequest.builder()
                        .slpHeaderId(request.getAccSlpId())
                        .commit("Y")
                        .build());

        if (!"S".equals(deleteResult.getPResult())) {
            throw new OnerpBizException(ErrorCode.DEFAULT_BIZ_ERROR,
                    "전표 삭제 실패: " + (deleteResult.getPErrbuff() != null ? deleteResult.getPErrbuff() : "알 수 없는 오류"));
        }

        // 3. 매출 마스터 업데이트 (acc_slp_id = null, complete = 'N', doc_id = '')
        int updateCount = salesConfirmMapper.updateSalesMasterAfterDeleteGlSlip(slsMstId, currentUser);
        if (updateCount == 0) {
            log.warn("매출 마스터 업데이트 실패 - slsMstId: {}", slsMstId);
        }

        log.info("전표 삭제 완료 - accSlpId: {}, slsMstId: {}, userId: {}",
                request.getAccSlpId(), slsMstId, currentUser);
    }

    /**
     * 전표 생성
     * 프로시저: P_CRT_SALES_SLIP
     * InputSalesRegistService의 createAccountingSlip을 재사용
     */
    @Transactional
    public Long makeSlip(SalesConfirmMakeSlipRequest request) {
        if (request.getSlsMstId() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "매출 마스터 ID는 필수입니다.");
        }
        String currentUser = securityContextUtils.getCurrentUserId().orElse("SYSTEM");
        log.info("전표 생성 시작 - slsMstId: {}, userId: {}",
                request.getSlsMstId(), currentUser);

        // InputSalesRegistService의 createAccountingSlip 재사용
        // - GL Interface 데이터 생성 및 임포트
        // - 매출 마스터 업데이트 (전표 ID 설정)
        Long slpHeaderId = inputSalesRegistService.createAccountingSlip(request.getSlsMstId());

        log.info("전표 생성 완료 - slsMstId: {}, slpHeaderId: {}, userId: {}",
                request.getSlsMstId(), slpHeaderId, currentUser);

        return slpHeaderId;
    }

    /**
     * 이관 취소
     * 프로시저: P_DEL_SALES_INV
     */
    @Transactional
    public void cancelTransfer(SalesConfirmCancelTransferRequest request) {
        if (request.getSlsMstId() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "매출 마스터 ID는 필수입니다.");
        }
        if (request.getSlsMstPreId() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "매출 마스터 Pre ID는 필수입니다.");
        }

        String currentUser = securityContextUtils.getCurrentUserId().orElse("SYSTEM");
        log.info("이관 취소 시작 - slsMstId: {}, slsMstPreId: {}, userId: {}",
                request.getSlsMstId(), request.getSlsMstPreId(), currentUser);

        // 1. 매출 상세 삭제
        int detailDeleted = salesConfirmMapper.deleteSalesDetail(request.getSlsMstId());
        log.debug("매출 상세 삭제 완료 - count: {}", detailDeleted);

        // 2. 매출 마스터 삭제
        int masterDeleted = salesConfirmMapper.deleteSalesMaster(request.getSlsMstId());
        if (masterDeleted == 0) {
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND, "매출 마스터를 찾을 수 없습니다.");
        }
        log.debug("매출 마스터 삭제 완료 - count: {}", masterDeleted);

        // 3. 매출 Pre 상세 삭제
        int preDetailDeleted = salesConfirmMapper.deleteSalesPreDetail(request.getSlsMstPreId());
        log.debug("매출 Pre 상세 삭제 완료 - count: {}", preDetailDeleted);

        // 4. 매출 Pre 마스터 삭제
        int preMasterDeleted = salesConfirmMapper.deleteSalesPreMaster(request.getSlsMstPreId());
        if (preMasterDeleted == 0) {
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND, "매출 Pre 마스터를 찾을 수 없습니다.");
        }
        log.debug("매출 Pre 마스터 삭제 완료 - count: {}", preMasterDeleted);

        // 5. 출하 Lot 상태 업데이트
        int lotUpdated = salesConfirmMapper.updateShipLotStatus(request.getSlsMstPreId());
        log.debug("출하 Lot 상태 업데이트 완료 - count: {}", lotUpdated);

        // 6. 출하 데이터 업데이트
        int shipUpdated = salesConfirmMapper.updateShipData(request.getSlsMstPreId(), currentUser);
        log.debug("출하 데이터 업데이트 완료 - count: {}", shipUpdated);

        log.info("이관 취소 완료 - slsMstId: {}, slsMstPreId: {}, userId: {}",
                request.getSlsMstId(), request.getSlsMstPreId(), currentUser);
    }
}
