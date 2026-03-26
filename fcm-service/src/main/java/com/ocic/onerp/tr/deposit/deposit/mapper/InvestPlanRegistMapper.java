/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvestPlanRegistMapper.java
 * 설명        : 투자계획수립 Mapper 인터페이스
 * AS-IS Ref   : PowerBuilder W_TR_BA201E0 (DataWindow SQL)
 * 변경이력    :
 * - 2026.03.05 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.tr.deposit.deposit.dto.request.InvestPlanHeaderSearchRequest;
import com.ocic.onerp.tr.deposit.deposit.dto.response.InvestPlanDetailResponse;
import com.ocic.onerp.tr.deposit.deposit.dto.response.InvestPlanHeaderResponse;

/**
 * 투자계획수립 Mapper 인터페이스
 */
@Mapper
public interface InvestPlanRegistMapper {

    /**
     * 헤더 목록 조회
     *
     * @param request 검색 조건 (officeId, dateFr, dateTo)
     * @return 헤더 목록
     */
    List<InvestPlanHeaderResponse> selectHeaderList(InvestPlanHeaderSearchRequest request);

    /**
     * 단건 헤더 조회 (폼용)
     *
     * @param investId 투자계획 ID
     * @param officeId 회사 ID
     * @return 헤더 정보
     */
    InvestPlanHeaderResponse selectHeader(@Param("investId") Long investId, @Param("officeId") String officeId);

    /**
     * 상세 목록 조회
     *
     * @param investId 투자계획 ID
     * @return 상세 목록
     */
    List<InvestPlanDetailResponse> selectDetailList(@Param("investId") Long investId);

    /**
     * 다음 투자계획 ID 채번 (CTR_INVEST_H_S.NEXTVAL)
     *
     * @return 새 투자계획 ID
     */
    Long selectNextInvestId();

    /**
     * 동일 날짜 건수 조회 (date_num 채번용)
     *
     * @param dateH    작성일 (YYYYMMDD)
     * @param officeId 회사 ID
     * @return 건수
     */
    int selectDateNumCount(@Param("dateH") String dateH, @Param("officeId") String officeId);

    /**
     * 헤더 등록
     *
     * @param header 헤더 정보
     * @return 등록 건수
     */
    int insertHeader(InvestPlanHeaderResponse header);

    /**
     * 헤더 수정
     *
     * @param header 헤더 정보
     * @return 수정 건수
     */
    int updateHeader(InvestPlanHeaderResponse header);

    /**
     * 헤더 삭제
     *
     * @param investId 투자계획 ID
     * @return 삭제 건수
     */
    int deleteHeader(@Param("investId") Long investId);

    /**
     * 상세 등록
     *
     * @param detail 상세 정보
     * @return 등록 건수
     */
    int insertDetail(InvestPlanDetailResponse detail);

    /**
     * 상세 수정
     *
     * @param detail 상세 정보
     * @return 수정 건수
     */
    int updateDetail(InvestPlanDetailResponse detail);

    /**
     * 상세 개별 삭제 (복합 PK: DATE_H, DATE_NUM, DETAIL_NUM)
     *
     * @param detail 상세 정보
     * @return 삭제 건수
     */
    int deleteDetail(InvestPlanDetailResponse detail);

    /**
     * 상세 일괄 삭제 (헤더 삭제 시)
     *
     * @param investId 투자계획 ID
     * @return 삭제 건수
     */
    int deleteDetailsByInvestId(@Param("investId") Long investId);

    /**
     * 문서복사 - 헤더 INSERT
     *
     * @param params 복사 파라미터
     * @return 등록 건수
     */
    int copyInsertHeader(Map<String, Object> params);

    /**
     * 문서복사 - 상세 INSERT...SELECT
     *
     * @param params 복사 파라미터
     * @return 등록 건수
     */
    int copyInsertDetails(Map<String, Object> params);

    /**
     * 투자실행용 헤더 조회 (maturedDate, amount, curr)
     *
     * @param investId 투자계획 ID
     * @return 헤더 정보
     */
    InvestPlanHeaderResponse selectHeaderForInvest(@Param("investId") Long investId);

    /**
     * 다음 정기예금 ID 채번 (CTR_DEPOSIT_MASTER_S.NEXTVAL)
     *
     * @return 새 정기예금 ID
     */
    Long selectNextDepositId();

    /**
     * 환율 조회
     *
     * @param dateH 작성일 (YYYYMMDD)
     * @param curr  통화코드
     * @return 환율
     */
    BigDecimal selectExchangeRate(@Param("dateH") String dateH, @Param("curr") String curr);

    /**
     * 일수 계산 (만기일 - 작성일)
     *
     * @param maturedDate 만기일 (YYYYMMDD)
     * @param dateH       작성일 (YYYYMMDD)
     * @return 일수
     */
    Integer selectCalcDays(@Param("maturedDate") String maturedDate, @Param("dateH") String dateH);

    /**
     * 정기예금 등록 (투자실행)
     *
     * @param params 정기예금 정보
     * @return 등록 건수
     */
    int insertDeposit(Map<String, Object> params);

    /**
     * 은행별 운용잔액 합계 조회
     *
     * @param bankCode 은행코드
     * @return 운용잔액 합계
     */
    BigDecimal selectBankTotalAmt(@Param("bankCode") String bankCode);

    /**
     * 투자실행 중복 체크 (investId + detailNum 기준으로 CTR_DEPOSIT 존재 여부)
     *
     * @param investId  투자계획 ID
     * @param detailNum 상세번호
     * @return 존재 건수
     */
    int selectDepositExistsByInvest(@Param("investId") Long investId, @Param("detailNum") String detailNum);

}
