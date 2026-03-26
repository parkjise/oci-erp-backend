/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DepositSlipCreatMapper.java
 * 설명        : 입금전표 입력 Mapper 인터페이스
 * AS-IS Ref   : PowerBuilder W_TR_BA203E0
 *               P_TREASURY_SLIP_PKG (deposit_shortterm_d_slip_create, tr_slip_delete_shortterm)
 * 변경이력    :
 * - 2026.03.09 : (최초 작성)
 * - 2026.03.18 : GL_INTERFACE → TR_INTERFACE 교체
 */
package com.ocic.onerp.tr.deposit.deposit.mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.tr.deposit.deposit.dto.request.DepositSlipSearchRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.DepositSlipSaveRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.response.DepositSlipResponse;

@Mapper
public interface DepositSlipCreatMapper {

    /** 전표생성 대상 목록 조회 (d_slip_id IS NULL) */
    List<DepositSlipResponse> selectSlipCreateList(DepositSlipSearchRequest request);

    /** 전표취소 대상 목록 조회 (d_slip_id IS NOT NULL AND w_slip_id IS NULL) */
    List<DepositSlipResponse> selectSlipCancelList(DepositSlipSearchRequest request);

    /** CTR_DEPOSIT 수정 (입금은행 관련 5개 필드) */
    int updateDeposit(DepositSlipSaveRequest.DepositItem item);

    /** CMBANK 계좌 정보 조회 */
    Map<String, Object> selectBankAccountInfo(@Param("officeId") String officeId,
                                              @Param("accNbrName") String accNbrName);

    /** 상품구분 목록 조회 (금융기관별) */
    List<String> selectBkGubunList(@Param("officeId") String officeId,
                                   @Param("bankCode") String bankCode);

    /** 전표 생성용 CTR_DEPOSIT 단건 조회 */
    DepositSlipResponse selectDepositForSlip(@Param("depositId") Long depositId);

    /** TR_INTERFACE_S 시퀀스 NEXTVAL */
    Long selectTrInterfaceSeqNextVal();

    /** 회계부서 코드 조회 (CMETC + CMDEPTCD JOIN) */
    String selectAccDeptInfo(@Param("officeId") String officeId);

    /** 부서 사업부 정보 조회 */
    Map<String, String> selectDeptOrgInfo(@Param("officeId") String officeId,
                                          @Param("accDept") String accDept);

    /** TR전표번호 조회 (F_GET_TR_SLIP_NO) */
    String selectTrSlipNo(@Param("slpHeaderId") BigDecimal slpHeaderId);

    /** 전표 생성 후 d_slip_id, attribute1 업데이트 */
    int updateDepositSlipId(@Param("depositId") Long depositId,
                            @Param("slpHeaderId") Long slpHeaderId,
                            @Param("slipNo") String slipNo);

    /** 전표 삭제 후 d_slip_id, attribute1 초기화 */
    int clearDepositSlipId(@Param("depositId") Long depositId);

    /** 은행명 조회 (F_GET_CMETC_NAME) */
    String selectBankName(@Param("officeId") String officeId,
                          @Param("bankCode") String bankCode);

    /** 환율 조회 (F_GET_EXCHANGE_RATE2) */
    BigDecimal selectExchangeRate(@Param("exchgDate") String exchgDate,
                                  @Param("currUnit") String currUnit);
}
