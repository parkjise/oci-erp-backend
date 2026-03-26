/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InputSalesRegistMapper.java (fcm-service)
 * 설명        : 입력매출 등록 Mapper Interface
 * 변경이력    :
 * - 2026.01.14 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.mapper;

import com.ocic.onerp.fcm.ar.sales.dto.accounting.GlInterfaceDto;
import com.ocic.onerp.fcm.ar.sales.dto.request.InputSalesRegistDetailRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.InputSalesRegistHeaderRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.InputSalesRegistSrchRequest;
import com.ocic.onerp.fcm.ar.sales.dto.response.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Mapper
public interface InputSalesRegistMapper {

    /**
     * 매출 마스터 ID 시퀀스 조회
     */
    Long selectSlsMstId();

    /**
     * 매출 상세 ID 시퀀스 조회
     */
    Long selectSlsDtlId();

    /**
     * 매출 헤더 조회 (AS-IS 호환)
     */
    InputSalesRegistHeaderResponse selectSalesHeader(InputSalesRegistSrchRequest request);

    /**
     * 매출 헤더 조회 (매출번호로 - AS-IS 호환)
     */
    InputSalesRegistHeaderResponse selectSalesHeaderBySalesNo(InputSalesRegistSrchRequest request);

    /**
     * 매출 상세 목록 조회 (AS-IS 호환)
     */
    List<InputSalesRegistDetailResponse> selectSalesDetailList(InputSalesRegistSrchRequest request);

    /**
     * 매출 헤더 등록
     */
    int insertSalesHeader(InputSalesRegistHeaderRequest request);

    /**
     * 매출 헤더 수정
     */
    int updateSalesHeader(InputSalesRegistHeaderRequest request);

    /**
     * 매출 헤더 삭제
     */
    int deleteSalesHeader(@Param("slsMstId") Long slsMstId);

    /**
     * 매출 상세 등록
     */
    int insertSalesDetail(InputSalesRegistDetailRequest request);

    /**
     * 매출 상세 수정
     */
    int updateSalesDetail(InputSalesRegistDetailRequest request);

    /**
     * 매출 상세 삭제 (AS-IS와 동일 - slsMstId, slsDtlId 모두 필요)
     */
    int deleteSalesDetail(@Param("slsMstId") Long slsMstId, @Param("slsDtlId") Long slsDtlId);

    /**
     * 매출 상세 전체 삭제 (AS-IS와 동일 - deleteDetailAll)
     */
    int deleteSalesDetailAll(@Param("slsMstId") Long slsMstId, @Param("slsDtlId") Long slsDtlId);

    /**
     * 매출 확정 처리
     */
    int updateSalesComplete(@Param("slsMstId") Long slsMstId, @Param("complete") String complete, @Param("lastUpdatedBy") String lastUpdatedBy);

    /**
     * 매출 전기 처리
     */
    int updateSalesPost(Map<String, Object> params);

    /**
     * 매출처 관련 정보 조회 (AS-IS: selectCustnoEtc)
     */
    CustomerInfoResponse selectCustomerInfo(@Param("asCustno") String asCustno,
                                            @Param("asOfficeId") String asOfficeId,
                                            @Param("asGldate") String asGldate);

    /**
     * 수금예정일 조회
     */
    String selectDueDate(@Param("asOfficeId") String asOfficeId,
                         @Param("asGldate") String asGldate,
                         @Param("asPaymentTerms") String asPaymentTerms);

    /**
     * 영업부서 관련 정보 조회 (AS-IS: selectSalesDeptEtc)
     */
    SalesDeptInfoResponse selectSalesDeptInfo(@Param("asOfficeId") String asOfficeId,
                                               @Param("asUserDept") String asUserDept);

    /**
     * 종사업장 정보 조회 (AS-IS: selectDisposalOrgId)
     */
    DisposalOrgInfoResponse selectDisposalOrgInfo(@Param("asOfficeId") String asOfficeId,
                                                   @Param("asDisposalOrgId") String asDisposalOrgId);

    /**
     * 영업사원 조직 구분 조회 (AS-IS: selectSalesPersonOrgDvs)
     */
    SalesPersonOrgDvsResponse selectSalesPersonOrgDvs(@Param("asOfficeId") String asOfficeId,
                                                       @Param("asSalesDept") String asSalesDept);

    /**
     * 부가세 정보 조회 (AS-IS: selectVat)
     */
    VatInfoResponse selectVatInfo(@Param("asOfficeId") String asOfficeId,
                                   @Param("asVatCode") String asVatCode);

    // ========================================
    // Credit & Copy 관련 메서드
    // ========================================

    /**
     * Detail 금액 합계 조회 (차이 계산용)
     */
    Map<String, Object> selectDetailSummary(@Param("slsMstId") Long slsMstId);

    /**
     * Detail 금액 차이 보정
     */
    int updateDetailAmountDifference(Map<String, Object> params);

    /**
     * Master 금액 재집계 (Detail 합계 기준)
     */
    int updateHeaderAmountsFromDetails(@Param("slsMstId") Long slsMstId);

    /**
     * 원본 매출 Receipt 금액 업데이트 (Apply 합계 기준)
     */
    int updateHeaderReceiptAmounts(@Param("slsMstId") Long slsMstId);

    /**
     * 출하 데이터 상태 복원 (매출이관 취소)
     */
    int updateShipStatusToConfirmed(Map<String, Object> params);

    /**
     * Apply ID 시퀀스 조회
     */
    Long selectApplyId();

    /**
     * Apply 정보 생성 (Credit 정산)
     */
    int insertApply(Map<String, Object> params);

    /**
     * Master에 Apply ID 기록
     */
    int updateHeaderAttribute9(Map<String, Object> params);

    /**
     * Credit 가능 금액 조회
     */
    InputSalesRegistCreditAvailableResponse selectCreditAvailableAmount(@Param("asOldSlsMstId") Long asOldSlsMstId);

    // ========================================
    // 회계전표 생성 관련 메서드
    // ========================================

    /**
     * GL Interface Sequence 조회
     */
    Long selectGlInterfaceSeq();

    /**
     * GL Interface 데이터 INSERT
     */
    int insertGlInterface(GlInterfaceDto dto);

    /**
     * 계정코드 옵션 조회 (관리항목/제품군)
     */
    List<Map<String, Object>> selectAcctCodeOptions(@Param("officeId") String officeId,
                                                    @Param("accCodes") List<String> accCodes);

    /**
     * 부가세 전용 부서 조회
     */
    String selectVatDeptOrg(@Param("officeId") String officeId,
                            @Param("orgId") String orgId);

    /**
     * DVS 코드 조회
     */
    String selectDvsCode(@Param("officeId") String officeId,
                         @Param("deptCode") String deptCode);

    /**
     * 매출 마스터에 전표 ID 업데이트
     */
    int updateSalesSlipId(@Param("slsMstId") Long slsMstId,
                          @Param("accSlpId") Long accSlpId,
                          @Param("lastUpdatedBy") String lastUpdatedBy);

    /**
     * 매출 전표 초기화 (확정 취소)
     */
    int resetSalesSlip(@Param("slsMstId") Long slsMstId,
                       @Param("lastUpdatedBy") String lastUpdatedBy);

    /**
     * 자동전기 여부 조회
     */
    String selectAutoPostYn(@Param("officeId") String officeId,
                            @Param("postType") String postType);

    /**
     * 전표 전기 여부 조회
     */
    String selectPostYn(@Param("accSlpId") Long accSlpId);

    /**
     * 전표 라인 삭제
     */
    int deleteSlipLines(@Param("accSlpId") Long accSlpId);

    /**
     * 전표 헤더 삭제
     */
    int deleteSlipHeader(@Param("accSlpId") Long accSlpId);

    /**
     * Apply 정보 조회 (Credit 삭제용)
     */
    Map<String, Object> selectApplyInfo(@Param("applyId") Long applyId);

    /**
     * Apply 삭제 (Credit 삭제용)
     */
    int deleteApplyById(@Param("applyId") Long applyId);

    /**
     * 원본 매출 수금금액 복구 (Credit 삭제용)
     */
    int updateReceiptAmountsForDeleteCredit(@Param("slsMstId") Long slsMstId,
                                            @Param("currDeci") Integer currDeci,
                                            @Param("gCurrDeci") Integer gCurrDeci,
                                            @Param("receivableAmt") BigDecimal receivableAmt,
                                            @Param("receivableAmtKr") BigDecimal receivableAmtKr,
                                            @Param("lastUpdatedBy") String lastUpdatedBy);

    /**
     * Transaction Type 조회 (차대구분)
     */
    Map<String, Object> selectTransactionType(@Param("transactionId") Long transactionId,
                                               @Param("accCode") String accCode);

    /**
     * 전자결재 조회 (AS-IS: selectApprovalList)
     */
    List<InputSalesRegistApprovalResponse> selectApprovalList(@Param("slsMstId") Long slsMstId);
}
