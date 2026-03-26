/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InventoryTransactionService.java
 * 설명        : 재고 트랜잭션 서비스 (INPUT_SHEET_D_TRG 트리거 대체)
 * 변경이력    :
 * - 2026.02.13 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.receipt.service;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ocic.onerp.po.purchase.receipt.dto.inventory.InoutFifoDto;
import com.ocic.onerp.po.purchase.receipt.dto.inventory.MtlOnhandDto;
import com.ocic.onerp.po.purchase.receipt.dto.inventory.MtlTransDto;
import com.ocic.onerp.po.purchase.receipt.dto.inventory.MtlTransLotDto;
import com.ocic.onerp.po.purchase.receipt.dto.response.PurchsReceiptDetailResponse;
import com.ocic.onerp.po.purchase.receipt.mapper.InventoryTransactionMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 재고 트랜잭션 서비스
 * <p>
 * INPUT_SHEET_D_TRG 트리거 로직을 Java로 전환한 서비스
 * <p>
 * 주요 기능:
 * <ul>
 *   <li>구매 Close 복구 (DELETE 시)</li>
 *   <li>현재고(MTL_ONHAND) 반영</li>
 *   <li>수불 내역(MTL_TRANS) 반영</li>
 *   <li>LOT 수불(MTL_TRANS_LOT) 반영</li>
 *   <li>선입선출(INOUT_FIFO) 처리</li>
 * </ul>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class InventoryTransactionService {

    private final InventoryTransactionMapper inventoryTransactionMapper;

    /** 구매입고 트랜잭션 유형 ID */
    private static final String T_TYPE_ID_PURCHASE_RECEIPT = "111";

    /** 선입선출 대상 품목 코드 (Coal, WP 등) */
    private static final List<String> FIFO_TARGET_MATCODES = Arrays.asList("20001", "20009", "20015", "20019");

    /** 재고 처리 제외 프로그램 ID */
    private static final List<String> EXCLUDED_PROGRAM_IDS = Arrays.asList(
            "w_inv_ba103e0",  // 검사등록
            "w_inv_ba105e0",  // 라벨출력
            "w_pur_ab201e0"   // 구매단가
    );

    // =========================================================================
    // 메인 처리 메서드
    // =========================================================================

    /**
     * 상세 INSERT 시 재고 트랜잭션 처리
     *
     * @param detail        입고 상세 데이터
     * @param inputSheetHId 입고 헤더 ID
     * @return 생성된 mtlTransId, mtlTransLotId가 세팅된 detail
     */
    public PurchsReceiptDetailResponse processInsert(PurchsReceiptDetailResponse detail, String inputSheetHId) {
        // 1. 필터링 체크
        if (shouldSkipInventoryProcess(detail, null)) {
            return detail;
        }

        // 2. 헤더 정보 조회
        Map<String, Object> headerInfo = inventoryTransactionMapper.selectHeaderInfo(inputSheetHId);
        if (headerInfo == null) {
            log.warn("입고 헤더 정보를 찾을 수 없습니다. inputSheetHId={}", inputSheetHId);
            return detail;
        }

        String officeId = getStringValue(headerInfo, "officeId");
        String orgId = getStringValue(headerInfo, "orgId");
        Date inputDate = getDateValue(headerInfo, "inputDate");
        String inputNo = getStringValue(headerInfo, "inputNo");
        String deptCode = getStringValue(headerInfo, "deptCode");
        String custno = getStringValue(headerInfo, "custno");
        String blNoFromHeader = getStringValue(headerInfo, "blNo");

        // 3. LOT 관리 여부 조회
        String lotGb = inventoryTransactionMapper.selectLotGb(officeId, orgId, detail.getMatcode());

        // 4. 시퀀스 조회
        Long mtlTransId = inventoryTransactionMapper.selectMtlTransNextVal();
        Long mtlTransLotId = inventoryTransactionMapper.selectMtlTransLotNextVal();
        detail.setMtlTransId(String.valueOf(mtlTransId));
        detail.setMtlTransLotId(String.valueOf(mtlTransLotId));

        // 5. 현재고 반영
        if (!"Y".equals(lotGb)) {
            processOnhandInsert(detail, officeId, orgId);
        }

        // 6. 수불 내역 등록
        processMtlTransInsert(detail, officeId, orgId, inputDate, inputNo, deptCode, mtlTransId, inputSheetHId);

        // 7. LOT 수불 등록 (LOT 관리 품목인 경우)
        if ("Y".equals(lotGb)) {
            processMtlTransLotInsert(detail, officeId, orgId, mtlTransId, mtlTransLotId, inputSheetHId);
        }

        // 8. 선입선출 처리 (특정 품목인 경우)
        processInoutFifoInsert(detail, officeId, orgId, inputNo, custno, blNoFromHeader, inputSheetHId, "I");

        return detail;
    }

    /**
     * 상세 UPDATE 시 재고 트랜잭션 처리
     *
     * @param newDetail 새로운 입고 상세 데이터
     * @param oldDetail 기존 입고 상세 데이터
     */
    public void processUpdate(PurchsReceiptDetailResponse newDetail, PurchsReceiptDetailResponse oldDetail) {
        // 1. 필터링 체크
        if (shouldSkipInventoryProcess(newDetail, oldDetail)) {
            return;
        }

        // 2. 헤더 정보 조회
        String inputSheetHId = newDetail.getInputSheetHId();
        Map<String, Object> headerInfo = inventoryTransactionMapper.selectHeaderInfo(inputSheetHId);
        if (headerInfo == null) {
            log.warn("입고 헤더 정보를 찾을 수 없습니다. inputSheetHId={}", inputSheetHId);
            return;
        }

        String officeId = getStringValue(headerInfo, "officeId");
        String orgId = getStringValue(headerInfo, "orgId");
        Date inputDate = getDateValue(headerInfo, "inputDate");
        String inputNo = getStringValue(headerInfo, "inputNo");
        String deptCode = getStringValue(headerInfo, "deptCode");
        String custno = getStringValue(headerInfo, "custno");
        String blNoFromHeader = getStringValue(headerInfo, "blNo");

        // 3. LOT 관리 여부 조회
        String lotGb = inventoryTransactionMapper.selectLotGb(officeId, orgId, newDetail.getMatcode());

        // 4. 현재고 반영 (수량 변경분)
        if (!"Y".equals(lotGb)) {
            processOnhandUpdate(newDetail, oldDetail, officeId, orgId);
        }

        // 5. 수불 내역 갱신 (DELETE + INSERT)
        Long mtlTransId = parseLongOrNull(newDetail.getMtlTransId());
        if (mtlTransId != null) {
            inventoryTransactionMapper.deleteMtlTrans(mtlTransId);
        }
        processMtlTransInsert(newDetail, officeId, orgId, inputDate, inputNo, deptCode, mtlTransId, inputSheetHId);

        // 6. LOT 수불 갱신 (LOT 관리 품목인 경우)
        if ("Y".equals(lotGb)) {
            Long mtlTransLotId = parseLongOrNull(newDetail.getMtlTransLotId());
            if (mtlTransLotId != null) {
                inventoryTransactionMapper.deleteMtlTransLot(mtlTransLotId);
            }
            processMtlTransLotInsert(newDetail, officeId, orgId, mtlTransId, mtlTransLotId, inputSheetHId);
        }

        // 7. 선입선출 갱신 (특정 품목인 경우)
        processInoutFifoInsert(newDetail, officeId, orgId, inputNo, custno, blNoFromHeader, inputSheetHId, "U");
    }

    /**
     * 상세 DELETE 시 재고 트랜잭션 처리
     *
     * @param detail 삭제할 입고 상세 데이터
     */
    public void processDelete(PurchsReceiptDetailResponse detail) {
        // 1. 구매 Close 복구 (트리거와 동일: EXP 필터링 전에 실행)
        processPurkpoCloseRestore(detail);

        // 2. 필터링 체크 (mat_gb='EXP'는 재고 처리 안함)
        if ("EXP".equals(detail.getMatGb())) {
            return;
        }

        // 3. 헤더 정보 조회
        String inputSheetHId = detail.getInputSheetHId();
        Map<String, Object> headerInfo = inventoryTransactionMapper.selectHeaderInfo(inputSheetHId);
        if (headerInfo == null) {
            return;
        }

        String officeId = getStringValue(headerInfo, "officeId");
        String orgId = getStringValue(headerInfo, "orgId");

        // 4. LOT 관리 여부 조회
        String lotGb = inventoryTransactionMapper.selectLotGb(officeId, orgId, detail.getMatcode());

        // 5. 현재고 차감
        if (!"Y".equals(lotGb)) {
            processOnhandDelete(detail, officeId, orgId);
        }

        // 6. 수불 내역 삭제
        Long mtlTransId = parseLongOrNull(detail.getMtlTransId());
        if (mtlTransId != null) {
            inventoryTransactionMapper.deleteMtlTrans(mtlTransId);
        }

        // 7. LOT 수불 삭제
        Long mtlTransLotId = parseLongOrNull(detail.getMtlTransLotId());
        if (mtlTransLotId != null) {
            inventoryTransactionMapper.deleteMtlTransLot(mtlTransLotId);
        }

        // 8. 선입선출 삭제 (트리거와 동일: load_ship_d_id 또는 purkpo_d_id 존재 시에만)
        Long inputSheetDId = parseLongOrNull(detail.getInputSheetDId());
        Long fifoLoadShipDId = parseLongOrNull(detail.getLoadShipDId());
        Long fifoPurkpoDId = parseLongOrNull(detail.getPurkpoDId());
        if (inputSheetDId != null && isFifoTargetMatcode(detail.getMatcode())
                && (fifoLoadShipDId != null || fifoPurkpoDId != null)) {
            inventoryTransactionMapper.deleteInoutFifoCheck();
            inventoryTransactionMapper.deleteInoutFifo("I", inputSheetDId);
        }
    }

    // =========================================================================
    // 필터링 체크
    // =========================================================================

    /**
     * 재고 처리를 Skip 해야 하는지 확인
     */
    private boolean shouldSkipInventoryProcess(PurchsReceiptDetailResponse newDetail,
                                               PurchsReceiptDetailResponse oldDetail) {
        // 비용품목(EXP)은 재고 처리 안함
        String matGb = newDetail.getMatGb();
        if (matGb == null && oldDetail != null) {
            matGb = oldDetail.getMatGb();
        }
        if ("EXP".equals(matGb)) {
            return true;
        }

        // 지출결의 PO 매치 변경 시 중단
        if (oldDetail != null) {
            Long newSerPayCertf = parseLongOrNull(newDetail.getSerPayCertf());
            Long oldSerPayCertf = parseLongOrNull(oldDetail.getSerPayCertf());
            if (newSerPayCertf != null && !newSerPayCertf.equals(oldSerPayCertf)) {
                return true;
            }
        }

        // 특정 프로그램에서 수정 시 중단
        String programId = newDetail.getProgramId();
        if (programId == null && oldDetail != null) {
            programId = oldDetail.getProgramId();
        }
        if (programId != null && EXCLUDED_PROGRAM_IDS.contains(programId.toLowerCase())) {
            return true;
        }

        return false;
    }

    // =========================================================================
    // 구매 Close 복구
    // =========================================================================

    /**
     * 삭제 시 구매결의 Close 상태 복구
     */
    private void processPurkpoCloseRestore(PurchsReceiptDetailResponse detail) {
        BigDecimal qty = detail.getQty();
        if (qty == null || qty.compareTo(BigDecimal.ZERO) == 0) {
            return;
        }

        Long purkpoDId = parseLongOrNull(detail.getPurkpoDId());
        Long loadShipDId = parseLongOrNull(detail.getLoadShipDId());

        if (purkpoDId != null && purkpoDId > 0) {
            inventoryTransactionMapper.updatePurkpoCloseYn(purkpoDId, "N");
        } else if (loadShipDId != null && loadShipDId > 0) {
            Long foundPurkpoDId = inventoryTransactionMapper.selectPurkpoDIdByLoadShipDId(loadShipDId);
            if (foundPurkpoDId != null) {
                inventoryTransactionMapper.updatePurkpoCloseYn(foundPurkpoDId, "N");
            }
        }
    }

    // =========================================================================
    // 현재고(MTL_ONHAND) 처리
    // =========================================================================

    /**
     * INSERT 시 현재고 반영
     */
    private void processOnhandInsert(PurchsReceiptDetailResponse detail, String officeId, String orgId) {
        MtlOnhandDto dto = buildMtlOnhandDto(detail, officeId, orgId);

        int count = inventoryTransactionMapper.selectMtlOnhandCount(dto);
        if (count == 0) {
            inventoryTransactionMapper.insertMtlOnhand(dto);
        } else {
            inventoryTransactionMapper.updateMtlOnhandAdd(dto);
        }
    }

    /**
     * UPDATE 시 현재고 반영
     */
    private void processOnhandUpdate(PurchsReceiptDetailResponse newDetail,
                                     PurchsReceiptDetailResponse oldDetail,
                                     String officeId, String orgId) {
        // 위치 변경 여부 확인
        boolean locationChanged = isLocationChanged(newDetail, oldDetail);

        if (locationChanged) {
            // 기존 위치 차감
            MtlOnhandDto oldDto = buildMtlOnhandDto(oldDetail, officeId, orgId);
            inventoryTransactionMapper.updateMtlOnhandSubtract(oldDto);

            // 신규 위치 가산
            MtlOnhandDto newDto = buildMtlOnhandDto(newDetail, officeId, orgId);
            int count = inventoryTransactionMapper.selectMtlOnhandCount(newDto);
            if (count == 0) {
                inventoryTransactionMapper.insertMtlOnhand(newDto);
            } else {
                inventoryTransactionMapper.updateMtlOnhandAdd(newDto);
            }
        } else {
            // 변경분만 반영
            BigDecimal newQty = newDetail.getQty() != null ? newDetail.getQty() : BigDecimal.ZERO;
            BigDecimal oldQty = oldDetail.getQty() != null ? oldDetail.getQty() : BigDecimal.ZERO;
            BigDecimal diffQty = newQty.subtract(oldQty);

            if (diffQty.compareTo(BigDecimal.ZERO) != 0) {
                MtlOnhandDto dto = buildMtlOnhandDto(newDetail, officeId, orgId);
                dto.setQty(diffQty);

                int count = inventoryTransactionMapper.selectMtlOnhandCount(dto);
                if (count == 0 && diffQty.compareTo(BigDecimal.ZERO) > 0) {
                    dto.setQty(newQty);
                    inventoryTransactionMapper.insertMtlOnhand(dto);
                } else {
                    inventoryTransactionMapper.updateMtlOnhandAdd(dto);
                }
            }
        }
    }

    /**
     * DELETE 시 현재고 차감
     */
    private void processOnhandDelete(PurchsReceiptDetailResponse detail, String officeId, String orgId) {
        MtlOnhandDto dto = buildMtlOnhandDto(detail, officeId, orgId);
        inventoryTransactionMapper.updateMtlOnhandSubtract(dto);
    }

    /**
     * 위치 변경 여부 확인 (품목, 창고, LOT, 저장위치)
     */
    private boolean isLocationChanged(PurchsReceiptDetailResponse newDetail, PurchsReceiptDetailResponse oldDetail) {
        if (!nullSafeEquals(newDetail.getMatcode(), oldDetail.getMatcode())) return true;
        if (!nullSafeEquals(newDetail.getSubinv(), oldDetail.getSubinv())) return true;
        if (!nullSafeEquals(nvl(newDetail.getLotNo(), "0"), nvl(oldDetail.getLotNo(), "0"))) return true;
        if (!nullSafeEquals(nvl(newDetail.getLocNo(), "0"), nvl(oldDetail.getLocNo(), "0"))) return true;
        return false;
    }

    /**
     * MtlOnhandDto 빌드
     */
    private MtlOnhandDto buildMtlOnhandDto(PurchsReceiptDetailResponse detail, String officeId, String orgId) {
        MtlOnhandDto dto = new MtlOnhandDto();
        dto.setOfficeId(officeId);
        dto.setOrgId(orgId);
        dto.setMatcode(detail.getMatcode());
        dto.setSubinv(detail.getSubinv());
        dto.setLotNo(nvl(detail.getLotNo(), "0"));
        dto.setLocNo(nvl(detail.getLocNo(), "0"));
        dto.setQty(detail.getQty());
        dto.setCreatedBy(detail.getCreatedBy());
        dto.setLastUpdatedBy(detail.getLastUpdatedBy());
        dto.setTerminalId(detail.getTerminalId());
        dto.setProgramId(detail.getProgramId());
        return dto;
    }

    // =========================================================================
    // 수불 내역(MTL_TRANS) 처리
    // =========================================================================

    /**
     * 수불 내역 등록
     */
    private void processMtlTransInsert(PurchsReceiptDetailResponse detail,
                                       String officeId, String orgId,
                                       Date inputDate, String inputNo, String deptCode,
                                       Long mtlTransId, String inputSheetHId) {
        String tSourceTypeId = inventoryTransactionMapper.selectTSourceTypeId(officeId, T_TYPE_ID_PURCHASE_RECEIPT);

        MtlTransDto dto = new MtlTransDto();
        dto.setMtlTransId(mtlTransId);
        dto.setOfficeId(officeId);
        dto.setOrgId(orgId);
        dto.setTTypeId(T_TYPE_ID_PURCHASE_RECEIPT);
        dto.setTDate(inputDate);
        dto.setTNo(inputNo);
        dto.setTSeq(detail.getSeq());
        dto.setSeq(1);
        dto.setMatcode(detail.getMatcode());
        dto.setSubinv(detail.getSubinv());
        dto.setLotNo(nvl(detail.getLotNo(), "0"));
        dto.setLocNo(nvl(detail.getLocNo(), "0"));
        dto.setQty(detail.getQty());
        dto.setRemark(detail.getRemark());
        dto.setDeptCode(deptCode);
        dto.setTSourceTypeId(tSourceTypeId);
        dto.setCreatedBy(detail.getCreatedBy());
        dto.setCreationDate(new Date());
        dto.setLastUpdatedBy(detail.getLastUpdatedBy());
        dto.setLastUpdateDate(new Date());
        dto.setProgramId(detail.getProgramId());
        dto.setTerminalId(detail.getTerminalId());
        dto.setSourceId(parseLongOrNull(detail.getInputSheetDId()));
        dto.setSourceHId(parseLongOrNull(inputSheetHId));

        inventoryTransactionMapper.insertMtlTrans(dto);
    }

    // =========================================================================
    // LOT 수불(MTL_TRANS_LOT) 처리
    // =========================================================================

    /**
     * LOT 수불 등록
     */
    private void processMtlTransLotInsert(PurchsReceiptDetailResponse detail,
                                          String officeId, String orgId,
                                          Long mtlTransId, Long mtlTransLotId,
                                          String inputSheetHId) {
        MtlTransLotDto dto = new MtlTransLotDto();
        dto.setMtlTransLotId(mtlTransLotId);
        dto.setMtlTransId(mtlTransId);
        dto.setOfficeId(officeId);
        dto.setOrgId(orgId);
        dto.setMatcode(detail.getMatcode());
        dto.setSubinv(detail.getSubinv());
        dto.setLotNo(nvl(detail.getLotNo(), "0"));
        dto.setLocNo(nvl(detail.getLocNo(), "0"));
        dto.setQty(detail.getQty());
        dto.setCreatedBy(detail.getCreatedBy());
        dto.setCreationDate(new Date());
        dto.setLastUpdatedBy(detail.getLastUpdatedBy());
        dto.setLastUpdateDate(new Date());
        dto.setProgramId(detail.getProgramId());
        dto.setTerminalId(detail.getTerminalId());
        dto.setSourceId(parseLongOrNull(detail.getInputSheetDId()));
        dto.setSourceHId(parseLongOrNull(inputSheetHId));

        inventoryTransactionMapper.insertMtlTransLot(dto);
    }

    // =========================================================================
    // 선입선출(INOUT_FIFO) 처리
    // =========================================================================

    /**
     * 선입선출 등록
     * <p>
     * 트리거와 동일한 동작:
     * - INOUT_FIFO INSERT 실패(NO_DATA_FOUND) 시 INOUT_FIFO_CHECK에 에러 로그 기록 후 계속 진행
     * - BL_NO가 null이어도 INSERT 시도 (트리거 원본과 동일)
     * - START_DATE/LAST_DATE는 creation_date 기준 (트리거 원본과 동일)
     */
    private void processInoutFifoInsert(PurchsReceiptDetailResponse detail,
                                        String officeId, String orgId,
                                        String inputNo, String custno, String blNoFromHeader,
                                        String inputSheetHId, String iudType) {
        // 대상 품목 확인
        if (!isFifoTargetMatcode(detail.getMatcode())) {
            return;
        }

        // 선적 또는 구매결의 연결 확인
        Long loadShipDId = parseLongOrNull(detail.getLoadShipDId());
        Long purkpoDId = parseLongOrNull(detail.getPurkpoDId());
        if (loadShipDId == null && purkpoDId == null) {
            return;
        }

        Long inputSheetDId = parseLongOrNull(detail.getInputSheetDId());

        // 기존 데이터 삭제
        inventoryTransactionMapper.deleteInoutFifoCheck();
        if (inputSheetDId != null) {
            inventoryTransactionMapper.deleteInoutFifo("I", inputSheetDId);
        }

        // BL_NO 조회 (선적 → 입고헤더 순으로 확인)
        String blNo = null;
        if (loadShipDId != null) {
            blNo = inventoryTransactionMapper.selectBlNoFromLoadShip(loadShipDId);
        }
        if (blNo == null || blNo.isEmpty()) {
            blNo = blNoFromHeader;
        }

        // FIFO ID 생성
        Long fifoId = inventoryTransactionMapper.selectInoutFifoNextVal();

        // 입고일자 (YYYYMMDD)
        Map<String, Object> headerInfo = inventoryTransactionMapper.selectHeaderInfo(inputSheetHId);
        Date inputDate = getDateValue(headerInfo, "inputDate");
        String rapDate = new java.text.SimpleDateFormat("yyyyMMdd").format(inputDate);

        // creation_date (YYYYMMDD) - 트리거 원본: to_char(:new.creation_date, 'yyyymmdd')
        String creationDateStr = new java.text.SimpleDateFormat("yyyyMMdd").format(new Date());

        // FIFO DTO 빌드
        InoutFifoDto dto = new InoutFifoDto();
        dto.setFifoId(fifoId);
        dto.setRapDate(rapDate);
        dto.setRapType("I");
        dto.setRapNo(inputNo);
        dto.setRapSeq(detail.getSeq());
        dto.setMatcode(detail.getMatcode());
        dto.setQty(detail.getQty());
        dto.setPrice(detail.getPrice());
        dto.setAmt(detail.getAmount());
        dto.setBlNo(blNo);
        dto.setCustno(custno);
        dto.setRSourceId(inputSheetDId);
        dto.setRSourceNo(inputNo);
        dto.setRSourceSeq(detail.getSeq());
        dto.setKcalIn(detail.getKcalIn());
        dto.setStartDate(creationDateStr);
        dto.setLastDate(creationDateStr);
        dto.setUserId(detail.getCreatedBy());
        dto.setTerminalId(detail.getTerminalId());
        dto.setWinId("INVBA104E0");
        dto.setTDate(rapDate);

        // 트리거와 동일: INSERT 실패 시 INOUT_FIFO_CHECK에 에러 로그 기록 후 계속 진행
        try {
            inventoryTransactionMapper.insertInoutFifo(dto);
        } catch (Exception e) {
            log.warn("선입선출 INSERT 실패, 에러 로그 기록. matcode={}, inputSheetDId={}, error={}",
                    detail.getMatcode(), inputSheetDId, e.getMessage());
            try {
                // 트리거 원본: RAP_TYPE = 'I' || I_U_D_TYPE ('II' or 'IU')
                dto.setRapType("I" + iudType);
                inventoryTransactionMapper.insertInoutFifoCheck(dto);
            } catch (Exception checkEx) {
                log.error("선입선출 체크 로그 기록도 실패. matcode={}, error={}", detail.getMatcode(), checkEx.getMessage());
            }
        }
    }

    /**
     * 선입선출 대상 품목인지 확인
     */
    private boolean isFifoTargetMatcode(String matcode) {
        return matcode != null && FIFO_TARGET_MATCODES.contains(matcode);
    }

    // =========================================================================
    // 유틸리티 메서드
    // =========================================================================

    /**
     * Map에서 String 값을 가져옴 (대소문자 구분 없이)
     * Oracle + MyBatis resultType="map" 조합 시 키가 대문자로 반환되는 문제 해결
     */
    private String getStringValue(Map<String, Object> map, String key) {
        if (map == null) return null;

        // 원래 키로 시도
        Object value = map.get(key);
        if (value != null) return value.toString();

        // 대문자 키로 시도
        value = map.get(key.toUpperCase());
        if (value != null) return value.toString();

        // 소문자 키로 시도
        value = map.get(key.toLowerCase());
        if (value != null) return value.toString();

        // 언더스코어 형식으로 시도 (officeId -> OFFICE_ID)
        String underscoreKey = camelToUpperSnake(key);
        value = map.get(underscoreKey);
        if (value != null) return value.toString();

        return null;
    }

    /**
     * Map에서 Date 값을 가져옴 (대소문자 구분 없이)
     */
    private Date getDateValue(Map<String, Object> map, String key) {
        if (map == null) return null;

        // 원래 키로 시도
        Object value = map.get(key);
        if (value instanceof Date) return (Date) value;

        // 대문자 키로 시도
        value = map.get(key.toUpperCase());
        if (value instanceof Date) return (Date) value;

        // 소문자 키로 시도
        value = map.get(key.toLowerCase());
        if (value instanceof Date) return (Date) value;

        // 언더스코어 형식으로 시도 (inputDate -> INPUT_DATE)
        String underscoreKey = camelToUpperSnake(key);
        value = map.get(underscoreKey);
        if (value instanceof Date) return (Date) value;

        return null;
    }

    /**
     * camelCase를 UPPER_SNAKE_CASE로 변환
     */
    private String camelToUpperSnake(String camelCase) {
        if (camelCase == null) return null;
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < camelCase.length(); i++) {
            char c = camelCase.charAt(i);
            if (Character.isUpperCase(c) && i > 0) {
                result.append('_');
            }
            result.append(Character.toUpperCase(c));
        }
        return result.toString();
    }

    private Long parseLongOrNull(String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private String nvl(String value, String defaultValue) {
        return (value == null || value.isEmpty()) ? defaultValue : value;
    }

    private boolean nullSafeEquals(Object a, Object b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.equals(b);
    }
}
