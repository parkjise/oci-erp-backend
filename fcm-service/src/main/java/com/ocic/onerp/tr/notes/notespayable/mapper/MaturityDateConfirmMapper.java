/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MaturityDateConfirmMapper.java (fcm-service)
 * 설명        : 만기일자확정 입력 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2026.03.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.tr.notes.notespayable.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.tr.notes.notespayable.dto.MaturityDateConfirmResponse;
import com.ocic.onerp.tr.notes.notespayable.dto.MaturityDateConfirmSrchRequest;
import com.ocic.onerp.tr.notes.notespayable.dto.MaturityDateConfirmSaveRequest.MaturityDateConfirmItemRequest;

/**
 * 만기일자확정 입력 - MyBatis Mapper 인터페이스
 *
 * <pre>
 * 대상 테이블: CTR_NOTE_PAYABLE
 * 매핑 XML  : mapper/tr/notes/notespayable/MaturityDateConfirmMapper.xml
 * </pre>
 */
@Mapper
public interface MaturityDateConfirmMapper {

    /**
     * 만기일자확정 목록 조회
     *
     * @param request 검색 조건 (사무소 ID, 사업부, 발행일자, 매입구분, 지급방법, 등록/취소 구분)
     * @return 지급어음 목록 (만기일자 포함)
     */
    List<MaturityDateConfirmResponse> selectMaturityDateConfirmList(MaturityDateConfirmSrchRequest request);

    /**
     * 만기일자확정 저장 (만기일자 및 확정여부 UPDATE)
     *
     * @param item 저장 대상 지급어음 항목 (notePayableId, matureDateConfirm, matureDate)
     */
    void saveMaturityDateConfirm(MaturityDateConfirmItemRequest item);
}
