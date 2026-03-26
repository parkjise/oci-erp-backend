/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WithdrawalSlipCreatMapper.java
 * 설명        : 출금전표 입력 Mapper 인터페이스
 * AS-IS Ref   : PowerBuilder W_TR_BA205E0
 *               P_TREASURY_SLIP_PKG (deposit_shortterm_w_slip_create, tr_slip_delete_shortterm)
 * 변경이력    :
 * - 2026.03.13 : (최초 작성)
 * - 2026.03.18 : GL_INTERFACE → TR_INTERFACE 교체
 */
package com.ocic.onerp.tr.deposit.deposit.mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.tr.deposit.deposit.dto.request.WithdrawalSlipSearchRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.request.WithdrawalSlipSaveRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.response.WithdrawalSlipResponse;

@Mapper
public interface WithdrawalSlipCreatMapper {

    /** 전표생성 대상 목록 조회 */
    List<WithdrawalSlipResponse> selectSlipCreateList(WithdrawalSlipSearchRequest request);

    /** 전표취소 대상 목록 조회 */
    List<WithdrawalSlipResponse> selectSlipCancelList(WithdrawalSlipSearchRequest request);

    /** CTR_DEPOSIT 수정 */
    int updateWithdrawal(WithdrawalSlipSaveRequest.WithdrawalItem item);

    /** 전표 생성용 CTR_DEPOSIT 단건 조회 */
    WithdrawalSlipResponse selectDepositForSlip(@Param("depositId") Long depositId);

    /** TR_INTERFACE_S 시퀀스 NEXTVAL */
    Long selectTrInterfaceSeqNextVal();

    /** 회계부서 코드 조회 */
    String selectAccDeptInfo(@Param("officeId") String officeId);

    /** 부서 사업부 정보 조회 */
    Map<String, String> selectDeptOrgInfo(@Param("officeId") String officeId,
                                          @Param("accDept") String accDept);

    /** TR전표번호 조회 (F_GET_TR_SLIP_NO) */
    String selectTrSlipNo(@Param("slpHeaderId") BigDecimal slpHeaderId);

    /** 전표 생성 후 w_slip_id, attribute2, complete_yn='Y' 업데이트 */
    int updateWithdrawalSlipId(@Param("depositId") Long depositId,
                               @Param("slpHeaderId") Long slpHeaderId,
                               @Param("slipNo") String slipNo);

    /** 전표 삭제 후 w_slip_id, attribute2 초기화 + complete_yn='N' */
    int clearWithdrawalSlipId(@Param("depositId") Long depositId);

    /** 은행 CMETC segment4 조회 */
    String selectBankSegment4(@Param("bankCodeD") String bankCodeD);

    /** 은행명 조회 */
    String selectBankName(@Param("officeId") String officeId,
                          @Param("bankCode") String bankCode);

    /** 환율 조회 */
    BigDecimal selectExchangeRate(@Param("exchgDate") String exchgDate,
                                  @Param("currUnit") String currUnit);
}
