/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CalculateTaxMapper.java (fcm-service)
 * 설명        : P_ACCRD_CAL_TAX Mapper 인터페이스
 * 변경이력    :
 * - 2026.03.03 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.mapper;

import com.ocic.onerp.fcm.ap.evidence.dto.request.AcpayctfdDto;
import com.ocic.onerp.fcm.ap.evidence.dto.request.AcvatData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.CalculateTaxRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.response.ApInvoiceInterfaceVatDto;
import com.ocic.onerp.fcm.ap.evidence.dto.response.VatInitInfoDto;
import com.ocic.onerp.fcm.ap.evidence.dto.response.VatLogicInfoDto;
import com.ocic.onerp.fcm.ap.evidence.dto.response.VatTargetDto;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Mapper
public interface CalculateTaxMapper {

    /**
     * 초기 정보 조회 (v_max_seq, v_g_curr_deci, v_org_cnt)
     */
    VatInitInfoDto selectVatInitInfo(CalculateTaxRequest request);

    /**
     * 부가세 대상 목록 조회
     */
    List<VatTargetDto> selectVatTargetList(CalculateTaxRequest request);

    /**
     * 부가세를 위한 추가 정보 조회 (GL_DATE, InvoiceLineID 등)
     */
    LocalDate selectApInvGlDate(CalculateTaxRequest request);

    /**
     * ACPAYCTFD 시퀀스 조회
     */
    BigDecimal selectAcpayctfdNextVal();

    /**
     * AP_INVOICE_INTERFACE 에서 부가세 정보 조회
     */
    ApInvoiceInterfaceVatDto selectVatInterfaceData(
            @Param("officeId") String officeId,
            @Param("dept") String dept,
            @Param("date") String date,
            @Param("ser") BigDecimal ser,
            @Param("seq") Integer seq
    );

    /**
     * 부가가치세를 위한 DB 함수 호출 결과 통합 조회
     */
    VatLogicInfoDto selectVatLogicInfo(
            @Param("officeId") String officeId,
            @Param("taxOrg") String taxOrg,
            @Param("taxType") String taxType

    );

    String getVatDeptOrg(
        @Param("officeId") String officeId,
        @Param("orgId") String orgId
    );

    String getOrgCde(
        @Param("officeId") String officeId,
        @Param("pssnDept") String pssnDept
    );

    String getAccName(
        @Param("officeId") String officeId,
        @Param("taxAccCde") String taxAccCde
    );

    /**
     * 부가세 라인 삽입 (ACPAYCTFD)
     */
    void insertAcpayctfd(AcpayctfdDto dto);

    /**
     * 부가세 상세 삽입 (ACVAT)
     */
    void insertAcvat(AcvatData dto);

    /**
     * 자동계산 Flag 갱신
     */
    void updateAcpayctfdOptNum(
            @Param("officeId") String officeId,
            @Param("dept") String dept,
            @Param("date") String date,
            @Param("ser") BigDecimal ser,
            @Param("taxType") String taxType
    );

    /**
     * 지결 헤더 합계 금액 갱신
     */
    void updateAcpayctfhAmt(CalculateTaxRequest request);
}
