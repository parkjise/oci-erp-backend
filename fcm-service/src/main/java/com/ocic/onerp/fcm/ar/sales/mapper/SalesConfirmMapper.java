/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesConfirmMapper.java (fcm-service)
 * 설명        : 매출 확정 Mapper Interface
 * 변경이력    :
 * - 2026.01.28 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.mapper;

import com.ocic.onerp.fcm.ar.sales.dto.request.SalesConfirmCreditListSrchRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.SalesConfirmSrchRequest;
import com.ocic.onerp.fcm.ar.sales.dto.response.SalesConfirmCreditListResponse;
import com.ocic.onerp.fcm.ar.sales.dto.response.SalesConfirmListResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SalesConfirmMapper {

    /**
     * 매출 확정 리스트 조회
     */
    List<SalesConfirmListResponse> selectSalesConfirmList(SalesConfirmSrchRequest request);

    /**
     * Credit 리스트 조회
     */
    List<SalesConfirmCreditListResponse> selectCreditList(SalesConfirmCreditListSrchRequest request);

    /**
     * Credit 확정일 업데이트
     */
    int updateCreditDate(@Param("creditDate") String creditDate, 
                        @Param("slsMstId") Long slsMstId,
                        @Param("userId") String userId);

    /**
     * 전표 삭제 후 매출 마스터 업데이트
     */
    int updateSalesMasterAfterDeleteGlSlip(@Param("slsMstId") Long slsMstId,
                                          @Param("userId") String userId);

    /**
     * 전표 헤더 ID로 매출 마스터 ID 조회
     */
    Long selectSlsMstIdByAccSlpId(@Param("accSlpId") Long accSlpId);

    /**
     * 이관 취소 - 매출 상세 삭제
     */
    int deleteSalesDetail(@Param("slsMstId") Long slsMstId);

    /**
     * 이관 취소 - 매출 마스터 삭제
     */
    int deleteSalesMaster(@Param("slsMstId") Long slsMstId);

    /**
     * 이관 취소 - 매출 Pre 상세 삭제
     */
    int deleteSalesPreDetail(@Param("slsMstPreId") Long slsMstPreId);

    /**
     * 이관 취소 - 매출 Pre 마스터 삭제
     */
    int deleteSalesPreMaster(@Param("slsMstPreId") Long slsMstPreId);

    /**
     * 이관 취소 - 출하 Lot 상태 업데이트
     */
    int updateShipLotStatus(@Param("slsMstPreId") Long slsMstPreId);

    /**
     * 이관 취소 - 출하 데이터 업데이트
     */
    int updateShipData(@Param("slsMstPreId") Long slsMstPreId, @Param("userId") String userId);
}
