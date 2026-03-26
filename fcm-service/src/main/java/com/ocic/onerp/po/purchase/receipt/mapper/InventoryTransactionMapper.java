/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InventoryTransactionMapper.java
 * 설명        : 재고 트랜잭션 Mapper (트리거 대체용)
 * 변경이력    :
 * - 2026.02.13 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.receipt.mapper;

import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.po.purchase.receipt.dto.inventory.InoutFifoDto;
import com.ocic.onerp.po.purchase.receipt.dto.inventory.MtlOnhandDto;
import com.ocic.onerp.po.purchase.receipt.dto.inventory.MtlTransDto;
import com.ocic.onerp.po.purchase.receipt.dto.inventory.MtlTransLotDto;

/**
 * 재고 트랜잭션 Mapper
 * <p>
 * INPUT_SHEET_D_TRG 트리거 로직을 Java로 전환하기 위한 Mapper
 */
@Mapper
public interface InventoryTransactionMapper {

    // =========================================================================
    // 기본 정보 조회
    // =========================================================================

    /**
     * 입고 헤더 정보 조회 (office_id, org_id, input_date, input_no, dept_code)
     */
    Map<String, Object> selectHeaderInfo(@Param("inputSheetHId") String inputSheetHId);

    /**
     * LOT 관리 여부 조회
     */
    String selectLotGb(@Param("officeId") String officeId,
                       @Param("orgId") String orgId,
                       @Param("matcode") String matcode);

    /**
     * 트랜잭션 소스 유형 ID 조회
     */
    String selectTSourceTypeId(@Param("officeId") String officeId,
                               @Param("tTypeId") String tTypeId);

    // =========================================================================
    // 구매 Close 복구
    // =========================================================================

    /**
     * 구매결의 Close 상태 업데이트
     */
    int updatePurkpoCloseYn(@Param("purkpoDId") Long purkpoDId,
                            @Param("closeYn") String closeYn);

    /**
     * 선적 D ID로 구매결의 D ID 조회
     */
    Long selectPurkpoDIdByLoadShipDId(@Param("loadShipDId") Long loadShipDId);

    // =========================================================================
    // 현재고(MTL_ONHAND) 처리
    // =========================================================================

    /**
     * 현재고 존재 여부 확인
     */
    int selectMtlOnhandCount(MtlOnhandDto dto);

    /**
     * 현재고 등록
     */
    int insertMtlOnhand(MtlOnhandDto dto);

    /**
     * 현재고 가산
     */
    int updateMtlOnhandAdd(MtlOnhandDto dto);

    /**
     * 현재고 차감
     */
    int updateMtlOnhandSubtract(MtlOnhandDto dto);

    // =========================================================================
    // 수불 내역(MTL_TRANS) 처리
    // =========================================================================

    /**
     * MTL_TRANS 시퀀스 조회
     */
    Long selectMtlTransNextVal();

    /**
     * 수불 내역 삭제
     */
    int deleteMtlTrans(@Param("mtlTransId") Long mtlTransId);

    /**
     * 수불 내역 등록
     */
    int insertMtlTrans(MtlTransDto dto);

    // =========================================================================
    // LOT 수불(MTL_TRANS_LOT) 처리
    // =========================================================================

    /**
     * MTL_TRANS_LOT 시퀀스 조회
     */
    Long selectMtlTransLotNextVal();

    /**
     * LOT 수불 삭제
     */
    int deleteMtlTransLot(@Param("mtlTransLotId") Long mtlTransLotId);

    /**
     * LOT 수불 등록
     */
    int insertMtlTransLot(MtlTransLotDto dto);

    // =========================================================================
    // 선입선출(INOUT_FIFO) 처리
    // =========================================================================

    /**
     * 선적 헤더에서 BL_NO 조회
     */
    String selectBlNoFromLoadShip(@Param("loadShipDId") Long loadShipDId);

    /**
     * INOUT_FIFO 시퀀스 조회
     */
    Long selectInoutFifoNextVal();

    /**
     * 선입선출 체크 로그 삭제 (chk_id 100~199)
     */
    int deleteInoutFifoCheck();

    /**
     * 선입선출 삭제
     */
    int deleteInoutFifo(@Param("rapType") String rapType,
                        @Param("rSourceId") Long rSourceId);

    /**
     * 선입선출 등록
     */
    int insertInoutFifo(InoutFifoDto dto);

    /**
     * 선입선출 체크 로그 등록 (에러 시)
     */
    int insertInoutFifoCheck(InoutFifoDto dto);
}
