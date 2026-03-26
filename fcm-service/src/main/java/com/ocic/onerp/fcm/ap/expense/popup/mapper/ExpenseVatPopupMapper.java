/**
 * 프로젝트 명 : ONERP
 * 파일 명 : ExpenseVatPopupMapper.java
 * 설명 : 지출결의 부가세 팝업 Mapper 인터페이스
 * 변경이력 :
 * - 2026.02.09 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.mapper;

import com.ocic.onerp.fcm.ap.expense.popup.dto.ExpenseVatPopupDto;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.ExpenseVatPopupSrchRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ExpenseVatPopupMapper {

    /**
     * 부가세 데이터 조회
     */
    List<ExpenseVatPopupDto> selectExpenseVatPopup(ExpenseVatPopupSrchRequest request);

    /**
     * 부가세 데이터 등록
     */
    int insertExpenseVatPopup(@Param("data") ExpenseVatPopupDto data);

    /**
     * 부가세 데이터 수정
     */
    int updateExpenseVatPopup(@Param("data") ExpenseVatPopupDto data);

    /**
     * 부가세 데이터 삭제
     */
    int deleteExpenseVatPopup(@Param("data") ExpenseVatPopupDto data);

    /**
     * 부가세 데이터 취소
     */
    int cancelExpenseVatPopup(@Param("data") ExpenseVatPopupDto data);

    /**
     * 부가세 데이터 전표화
     */
    int slipExpenseVatPopup(@Param("data") ExpenseVatPopupDto data);

    /**
     * 부가세 데이터 역분개
     */
    int reverseExpenseVatPopup(@Param("data") ExpenseVatPopupDto data);
}
